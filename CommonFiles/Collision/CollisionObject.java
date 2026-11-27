 package CommonFiles.Collision;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import CommonFiles.Collision.ColReader.CollisionSize;
import bFM.Data;
import bFM.RotationMatrix;
import bFM.Utils;

public class CollisionObject implements Data
{
	protected static enum CollisionOffsets
	{
		INDEX_POS(32),
		PARENT_INDEX_POS(36),
		COL_ATTRIBUTE_COUNT_POS(40),
		COL_ATTRIBUTE_POINTER_POS(44),
		TRANSFORMATION_MATRIX_POS(48),
		VERTEX_COUNT_POS(112),
		VERTEX_POINTER_POS(116),
		HEADER_COUNT_POS(120),
		HEADER_POINTER_POS(124),
		VAL5_COUNT_POS(128),
		VAL6_POINTER_POS(132),
		X_MAX_POS(136),
		Y_MAX_POS(140),
		Z_MAX_POS(144),
		X_MIN_POS(148),
		Y_MIN_POS(152),
		Z_MIN_POS(156);
		protected final int ofs;
		private CollisionOffsets(int ofs)
		{
			this.ofs = ofs;
		}
	}
	
	ColReader file;
	
	String name;
	CollisionObject parent;
	ArrayList<CollisionMaterial> Attributes = new ArrayList<CollisionMaterial>();
	CollisionHeader Header;
	ArrayList<CollisionVertex> Verticies = new ArrayList<CollisionVertex>();
	RotationMatrix position;
	
	ArrayList<CollisionObject> children = new ArrayList<CollisionObject>();
	int val5;
	int val6;
	public CollisionObject(String name, int ref, int value, ColReader file)
	{
		this.file = file;
		this.name = name;
		parent = file.getObjectFromIndex(ref);
		if(ref != -1)parent.registerChild(this);
		Header = new CollisionHeader(file);
		file.register(Header);
		position = new RotationMatrix();
	}
	public CollisionObject(ColReader file, ByteBuffer data, int offset) 
	{
		this.file = file;
		
		data.position(offset);
		byte chara = data.get();
		name = "";
		while(chara!=0)
		{
			name += (char)chara;
			chara = data.get();
		}
		ColReader.DebugPrint("Collision Object: " + name);
		
		parent = file.getObjectFromIndex(data.getInt(offset + CollisionOffsets.PARENT_INDEX_POS.ofs));
		if(parent != null) parent.registerChild(this);
		int AttributeCount = data.getInt(offset + CollisionOffsets.COL_ATTRIBUTE_COUNT_POS.ofs);
		int AttributePointer = data.getInt(offset + CollisionOffsets.COL_ATTRIBUTE_POINTER_POS.ofs);
		if(AttributeCount > 0)
		{
			ColReader.DebugPrint("Attribute Count: " + AttributeCount);
			ColReader.DebugPrint("Attribute Offset: " + AttributePointer);
			for(int i = 0; i < AttributeCount; i++)
			{
				ColReader.DebugPrint("Attribute Position: " + i);
				CollisionMaterial Attribute = new CollisionMaterial(file, data, AttributePointer + i * CollisionSize.COL_ATTRIBUTE.size);
				Attributes.add(Attribute);
				file.register(Attribute);
			}
		}
		
		data.position(offset + CollisionOffsets.TRANSFORMATION_MATRIX_POS.ofs);
		position = new RotationMatrix();
		position.initializeFromBytes(data);
		
		int VertexCount = data.getInt(offset + CollisionOffsets.VERTEX_COUNT_POS.ofs);
		int VertexPointer = data.getInt(offset + CollisionOffsets.VERTEX_POINTER_POS.ofs);
		if(VertexCount > 0)
		{
			ColReader.DebugPrint("Vertex Count: " + VertexCount);
			ColReader.DebugPrint("Vertex Offset: " + VertexPointer);
			for(int i = 0; i < VertexCount; i++)
			{
				ColReader.DebugPrint("Vertex Position: " + i);
				CollisionVertex Vertex = new CollisionVertex(file, data, VertexPointer + i * CollisionSize.COL_VERTEX.size, this);
				Verticies.add(Vertex);
				file.register(Vertex);
			}
		}
		if(data.getInt(offset + CollisionOffsets.HEADER_POINTER_POS.ofs) != 0)
		{
			Header = new CollisionHeader(file, data, data.getInt(offset + CollisionOffsets.HEADER_POINTER_POS.ofs));
			file.register(Header);
		}
		
		val5 = data.getInt(offset + CollisionOffsets.VAL5_COUNT_POS.ofs);
		val6 = data.getInt(offset + CollisionOffsets.VAL6_POINTER_POS.ofs);
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	public String getName() 
	{
		return name;
	}
	public void setData(byte[] data) 
	{
		throw new UnsupportedOperationException("setData(byte[] data) should not be called on type " + this.getClass());
	}
	public byte[] toBytes() 
	{
		ByteBuffer ret = ByteBuffer.allocate(getSize());
		for(int i = 0; i < name.length() && i < 32; i++)
		{
			ret.put(i, (byte) name.charAt(i));
		}
		
		
		ret.putInt(CollisionOffsets.INDEX_POS.ofs, file.CollisionObjects.indexOf(this));
		if(parent == null)
		{
			ret.putInt(CollisionOffsets.PARENT_INDEX_POS.ofs, -1);
		}
		else
		{
			ret.putInt(CollisionOffsets.PARENT_INDEX_POS.ofs, file.CollisionObjects.indexOf(parent));
		}
		ret.putInt(CollisionOffsets.COL_ATTRIBUTE_COUNT_POS.ofs, Attributes.size());
		if(Attributes.size() > 0)
		{
			ret.putInt(CollisionOffsets.COL_ATTRIBUTE_POINTER_POS.ofs, file.getIndex(Attributes.get(0)));
		}
		ret.put(CollisionOffsets.TRANSFORMATION_MATRIX_POS.ofs, position.toArray());
		ret.putInt(CollisionOffsets.VERTEX_COUNT_POS.ofs, Verticies.size());
		if(Verticies.size() > 0)
		{
			ret.putInt(CollisionOffsets.VERTEX_POINTER_POS.ofs, file.getIndex(Verticies.get(0)));
		}
		if(Header != null)
		{
			ret.putInt(CollisionOffsets.HEADER_COUNT_POS.ofs, 1);
			ret.putInt(CollisionOffsets.HEADER_POINTER_POS.ofs, file.getIndex(Header));
		}
		ret.putInt(CollisionOffsets.VAL5_COUNT_POS.ofs, val5);
		ret.putInt(CollisionOffsets.VAL6_POINTER_POS.ofs, val6);
		float[] BoundingBox = getBoundingBox();
		if(Header != null)
		{
			if(Header.List != null)
			{
				if(Header.List.Tree != null)
				{
					Header.List.Tree.setBounds(BoundingBox);
				}
			}
		}
		ret.putFloat(CollisionOffsets.X_MAX_POS.ofs, BoundingBox[0]);
		ret.putFloat(CollisionOffsets.Y_MAX_POS.ofs, BoundingBox[1]);
		ret.putFloat(CollisionOffsets.Z_MAX_POS.ofs, BoundingBox[2]);
		ret.putFloat(CollisionOffsets.X_MIN_POS.ofs, BoundingBox[3]);
		ret.putFloat(CollisionOffsets.Y_MIN_POS.ofs, BoundingBox[4]);
		ret.putFloat(CollisionOffsets.Z_MIN_POS.ofs, BoundingBox[5]);
		return ret.array();
	}
	private float[] getBoundingBox()
	{
		float[] BoundingBox = new float[6];
		float max = -Float.MAX_VALUE;
		for(CollisionVertex v : Verticies)
		{
			if(v.x > max)
			{
				max = v.x;
			}
		}
		BoundingBox[0] = max;
		max = -Float.MAX_VALUE;
		for(CollisionVertex v : Verticies)
		{
			if(v.y > max)
			{
				max = v.y;
			}
		}
		BoundingBox[1] = max;
		max = -Float.MAX_VALUE;
		for(CollisionVertex v : Verticies)
		{
			if(v.z > max)
			{
				max = v.z;
			}
		}
		BoundingBox[2] = max;
		
		float min = Float.MAX_VALUE;
		for(CollisionVertex v : Verticies)
		{
			if(v.x < min)
			{
				min = v.x;
			}
		}
		BoundingBox[3] = min;
		min = Float.MAX_VALUE;
		for(CollisionVertex v : Verticies)
		{
			if(v.y < min)
			{
				min = v.y;
			}
		}
		BoundingBox[4] = min;
		min = Float.MAX_VALUE;
		for(CollisionVertex v : Verticies)
		{
			if(v.z < min)
			{
				min = v.z;
			}
		}
		BoundingBox[5] = min;
		return BoundingBox;
	}
	public int getSize() 
	{
		return ColReader.CollisionSize.COL_OBJECT.size;
	}
	public int getVertexSize()
	{
		if (Verticies==null || Verticies.size() <= 0) return 0;
		int ret = Verticies.size() * ColReader.CollisionSize.COL_VERTEX.size;
		return ((ret + 31) / 32) * 32;
	}
	public byte[] getVertexBytes()
	{
		ByteBuffer ret = ByteBuffer.allocate(getVertexSize());
		for(CollisionVertex v : Verticies)
			ret.put(v.toBytes());
		return ret.array();
	}
	public int getFaceAmount()
	{
		if(Header == null) return 0;
		if(Header.List == null) return 0;
		if(Header.List.Tree == null) return 0;
		return Header.List.Tree.getFaceAmount();
	}
	public int getVertexAmount()
	{
		return Verticies.size();
	}
	public RotationMatrix getTranslationMatrix()
	{
		return position;
	}
	public ArrayList<CollisionObject> getChildren()
	{
		return children;
	}
	private void registerChild(CollisionObject child)
	{
		children.add(child);
	}
	public boolean isParentNode()
	{
		return parent == null;
	}
	public void addVertexLine(String line)
	{
		CollisionVertex v = new CollisionVertex(line, file, this);
		file.register(v);
		Verticies.add(v);
	}
	public void addFaceLine(String line, int totalVertexCount)
	{
		Header.List.Tree.addFaceLine(line, totalVertexCount);
	}
	public String toOBJ(int vertexOffset) 
	{
		String ret = "";
		ret += "o "+ name + "\n";
		if(Verticies!=null)
		{
			for(int i = 0; i < Verticies.size();i++)
			{
				ret = ret + Verticies.get(i).toString();
			}
		}
		if(Header != null)
		{
			if(Header.List != null)
			{
				if(Header.List.Tree != null)
				{
					ret = ret + Header.List.Tree.toString(vertexOffset);
				}
			}
		}
		return ret;
	}
	public byte[] toOBJBytes() 
	{
		return Utils.encodeStringToBytes(toOBJ(1));
	}
}
