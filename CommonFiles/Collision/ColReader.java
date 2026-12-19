package CommonFiles.Collision;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import CommonFiles.Main;
import bFM.OpenedFile;
import bFM.Utils;

public class ColReader implements OpenedFile
{
	protected static final boolean EnableCollisionDebugPrinting = true;
	static void DebugPrint(String str)
	{
		if(EnableCollisionDebugPrinting)
			Utils.DebugPrint(str);
	}
	protected static enum CollisionSize
	{
		COL_FILE_HEADER(96),
		COL_OBJECT(160),
		COL_ATTRIBUTE(160),
		COL_HEADER(32),
		//COL_LIST(32),
		COL_TREE(48),
		COL_INDEX(6),
		COL_VERTEX(16);
		protected final int size;
		private CollisionSize(int size)
		{
			this.size = size;
		}
	}
	private String name;
	static final String type = "MDF_COL_WII_100";
	int index = 0;
	String colName = "all_field";
	ArrayList<CollisionObject> CollisionObjects = new ArrayList<CollisionObject>();
	ArrayList<CollisionMaterial> CollisionAttributes = new ArrayList<CollisionMaterial>();
	ArrayList<CollisionHeader> CollisionHeaders = new ArrayList<CollisionHeader>();
	ArrayList<CollisionList> CollisionLists = new ArrayList<CollisionList>();
	ArrayList<CollisionTree> CollisionTrees = new ArrayList<CollisionTree>();
	ArrayList<CollisionIndex> CollisionIndicies = new ArrayList<CollisionIndex>();
	ArrayList<CollisionVertex> CollisionVerticies = new ArrayList<CollisionVertex>();
	public ColReader()
	{
		name = "New Collision.col";
	}
	public ColReader(byte[] file)
	{
		name = "";
		initializeFromBytes(file);
	}
	public ColReader(String name)
	{
		this.name = name;
		CollisionObjects.add(new CollisionObject("Collision",-1, 0, this));
		CollisionObjects.add(new CollisionObject("Ground", 0, 1, this));
		CollisionObjects.add(new CollisionObject("Wall", 0, 2, this));
	}
	public ColReader(byte[] file, String name)
	{
		this.name = name;
		initializeFromBytes(file);
	}
	
	
	
	private void initializeFromBytes(byte[] file)
	{
		if(!isCollisionFile(file))
		{
			throw new IllegalArgumentException("Collision File Header is Wrong");
		}
		
		ByteBuffer data = ByteBuffer.wrap(file);
		data.position(32);
		byte chara = data.get();
		
		colName = "";
		while(chara!=0)
		{
			colName += (char)chara;
			chara = data.get();
		}
		int ObjectCount = data.getInt(64);
		for(int i = 0; i<ObjectCount; i++)
		{
			int offset = CollisionSize.COL_FILE_HEADER.size + CollisionSize.COL_OBJECT.size * i;
			DebugPrint("File Index: " + i);
			try
			{
				CollisionObjects.add(new CollisionObject(this, data, offset));
			}
			catch(IllegalArgumentException e)
			{
				System.err.println("Failed to Parse Collision Object at Index: " + i);
				e.printStackTrace();
			}
		}
	}
	public byte[] toBytes()
	{
		for(int i = CollisionObjects.size()-1; i >=0; i--)
		{
			if(CollisionObjects.get(i) == null) CollisionObjects.remove(i);
		}
		for(int i = CollisionAttributes.size()-1; i >=0; i--)
		{
			if(CollisionAttributes.get(i) == null) CollisionAttributes.remove(i);
		}
		for(int i = CollisionHeaders.size()-1; i >=0; i--)
		{
			if(CollisionHeaders.get(i) == null) CollisionHeaders.remove(i);
		}
		for(int i = CollisionLists.size()-1; i >=0; i--)
		{
			if(CollisionLists.get(i) == null) CollisionLists.remove(i);
		}
		for(int i = CollisionTrees.size()-1; i >=0; i--)
		{
			if(CollisionTrees.get(i) == null) CollisionTrees.remove(i);
		}
		byte[] ret = new byte[CollisionSize.COL_FILE_HEADER.size];
		for(int i = 0; i<type.length(); i++)
		{
			ret[i] = (byte) type.charAt(i);
		}
		for(int i = 0; i<colName.length(); i++)
		{
			ret[i+32] = (byte) colName.charAt(i);
		}
		byte[] num = Utils.longToBytes(CollisionObjects.size(), 4);
		for(int i = 0; i<num.length; i++)
		{
			ret[67-i] = num[num.length-i-1];
		}
		num = Utils.longToBytes(CollisionSize.COL_FILE_HEADER.size, 4);
		for(int i = 0; i<num.length; i++)
		{
			ret[71-i] = num[num.length-i-1];
		}
		for(CollisionObject c : CollisionObjects)
		{
			if(c != null)
				ret = bFM.Utils.mergeArrays(ret, c.toBytes());
		}
		for(CollisionMaterial a : CollisionAttributes)
		{
			ret = bFM.Utils.mergeArrays(ret, a.toBytes());
		}
		ret = bFM.Utils.mergeArrays(ret, bFM.Utils.mergeArrays(Utils.encodeStringToBytes("HEAD"), new byte[28]));
		for(CollisionHeader h : CollisionHeaders)
		{
			ret = bFM.Utils.mergeArrays(ret, h.toBytes());
		}
		ret = bFM.Utils.mergeArrays(ret, bFM.Utils.mergeArrays(Utils.encodeStringToBytes("LIST"), new byte[28]));
		for(CollisionList l : CollisionLists)
		{
			ret = bFM.Utils.mergeArrays(ret, l.toBytes());
		}
		ret = bFM.Utils.mergeArrays(ret, bFM.Utils.mergeArrays(Utils.encodeStringToBytes("TREE"), new byte[28]));
		for(CollisionTree t : CollisionTrees)
		{
			ret = bFM.Utils.mergeArrays(ret, t.toBytes());
		}
		if(ret.length % 32 != 0)
		{
			int remainder = (((ret.length + 31) / 32) * 32) - ret.length;
			ret = bFM.Utils.mergeArrays(ret, new byte[remainder]);
		}
		ret = bFM.Utils.mergeArrays(ret, bFM.Utils.mergeArrays(Utils.encodeStringToBytes("INDEX"), new byte[27]));
		for(CollisionTree t : CollisionTrees)
		{
			ret = bFM.Utils.mergeArrays(ret, t.getIndex());
		}
		ret = bFM.Utils.mergeArrays(ret, bFM.Utils.mergeArrays(Utils.encodeStringToBytes("VERTEX"), new byte[26]));
		for(CollisionObject o : CollisionObjects)
		{
			if(o != null)
				ret = bFM.Utils.mergeArrays(ret, o.getVertexBytes());
		}
		return ret;
	}
	private void importOBJ(List<String> lines)
	{
		int vertexCount = 1;
		int totalVertexCount = 1;
		String nameForChunks = "all_field";
		String colCode = name;
		if(colCode.indexOf(".col")!=-1)
		{
			colCode = colCode.substring(0, colCode.indexOf(".col"));
		}
		if(Main.grid || colName.equals(nameForChunks))
		{
			//A Chunk
			CollisionObjects.add(new CollisionObject("col" + colCode, -1, CollisionObjects.size(), this));
			CollisionObjects.add(new CollisionObject("Ground_"+colCode, 0, CollisionObjects.size(), this));
			CollisionObjects.add(new CollisionObject("Wall_"+colCode, 0, CollisionObjects.size(), this));
		}
		else
		{
			//A Buidling
			CollisionObjects.add(new CollisionObject(colCode, -1, CollisionObjects.size(), this));
			CollisionObjects.add(new CollisionObject("Ground", 0, CollisionObjects.size(), this));
			CollisionObjects.add(new CollisionObject("Wall", 0, CollisionObjects.size(), this));
		}

		CollisionObject lastColObject = null;
		
		
		for(String line : lines)
		{
			if (line.length() < 2)
			{
				//If line is empty, do nothing
			}
			else if(line.charAt(0)=='o')
			{
				//If it is an object line
				line = line.substring(2);
				if(line.indexOf("Ground") != -1)
				{
					lastColObject = new CollisionObject(line, 1, CollisionObjects.size(), this);
				}
				else if(line.indexOf("Wall") != -1)
				{
					lastColObject = new CollisionObject(line, 2, CollisionObjects.size(), this);
				}
				else
				{
					if(CollisionObjects.size()<4)
					{
						//likely a header
						System.err.println("Objects must be named with either \"Ground\" or \"Wall\" in their names while this object was named: " + line);
					}
					else
					{
						throw(new IllegalArgumentException("Objects must be named with either \"Ground\" or \"Wall\" in their names while this object was named: " + line));
					}
				}
				totalVertexCount = vertexCount;
				CollisionObjects.add(lastColObject);
			}
			else if(line.charAt(0)=='v'&&line.charAt(1)==' ')
			{
				lastColObject.addVertexLine(line);
				vertexCount++;
			
			}
			else if(line.charAt(0)=='f')
			{
				lastColObject.addFaceLine(line, totalVertexCount-1);
			}
		}
	}
	public void importOBJ(Path file) throws IOException
	{
		List<String> lines = Files.readAllLines(file);
		importOBJ(lines);
	}
	public String toString()
	{
		String ret = "LKS Collision File \n";
		int vertOffset = 1;
		for(int i = 0; i<CollisionObjects.size();i++)
		{
			ret = ret + CollisionObjects.get(i).toOBJ(vertOffset);
			vertOffset+= CollisionObjects.get(i).getVertexAmount();
			//System.out.println(vertOffset);
		}
		return ret;
	}
	public String getName()
	{
		return name;
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	public ArrayList<CollisionObject> getObjects()
	{
		return CollisionObjects;
	}
	public void replaceFromOBJ(byte[] data) 
	{
		List<String> lines = bFM.Utils.bytesToStrs(data);
		CollisionObjects.removeAll(CollisionObjects);
		CollisionAttributes.removeAll(CollisionAttributes);
		CollisionHeaders.removeAll(CollisionHeaders);
		CollisionLists.removeAll(CollisionLists);
		CollisionTrees.removeAll(CollisionTrees);
		CollisionIndicies.removeAll(CollisionIndicies);
		CollisionVerticies.removeAll(CollisionVerticies);
		importOBJ(lines);
	}
	public byte[] toOBJ()
	{
		return Utils.encodeStringToBytes(toString());
	}
	public int getSize()
	{
		return toBytes().length;
	}
	public boolean equals(String name)
	{
		return name.equals(this.name);
	}
	public static boolean isCollisionFile(byte[] data)
	{
		String header = "MDF_COL_WII_100";
		if(data.length<header.length())
		{
			return false;
		}
		for(int i = 0; i < header.length(); i++)
		{
			if((char)(data[i])!=header.charAt(i))
			{
				return false;
			}
		}
		return true;
	}
	protected CollisionObject getObjectFromIndex(int index)
	{
		if(index >= CollisionObjects.size())
		{
			throw new IllegalArgumentException(String.format("Collision Object Index (%d), is Greater than Amount of Objects Defined (%d)", index, CollisionObjects.size()));
		}
		if(index == -1) return null;
		
		return CollisionObjects.get(index);
	}
	protected void register(CollisionObject object)
	{
		CollisionObjects.add(object);
	}
	protected void register(CollisionMaterial attribute)
	{
		CollisionAttributes.add(attribute);
	}
	protected void register(CollisionVertex vertex)
	{
		CollisionVerticies.add(vertex);
	}
	public void register(CollisionList list)
	{
		CollisionLists.add(list);
	}
	public void register(CollisionTree tree)
	{
		if(CollisionTrees.indexOf(tree)==-1)
			CollisionTrees.add(tree);
	}
	public void register(CollisionIndex list)
	{
		CollisionIndicies.add(list);
	}
	public void register(CollisionHeader header)
	{
		CollisionHeaders.add(header);
	}
	protected int getIndex(CollisionObject object)
	{
		if(CollisionObjects.indexOf(object) == -1)
		{
			throw new IllegalArgumentException("Object Has Not Been Registered to Collision File");
		}
		return CollisionSize.COL_FILE_HEADER.size + CollisionSize.COL_OBJECT.size * CollisionObjects.indexOf(object);
	}
	protected int getIndex(CollisionMaterial object)
	{
		if(CollisionAttributes.indexOf(object) == -1)
		{
			throw new IllegalArgumentException("Attribute Has Not Been Registered to Collision File");
		}
		return CollisionSize.COL_FILE_HEADER.size
				+ CollisionSize.COL_OBJECT.size * CollisionObjects.size()
				+ CollisionSize.COL_ATTRIBUTE.size * CollisionAttributes.indexOf(object);
	}
	protected int getIndex(CollisionHeader object)
	{
		if(CollisionHeaders.indexOf(object) == -1)
		{
			throw new IllegalArgumentException("Header Has Not Been Registered to Collision File");
		}
		return CollisionSize.COL_FILE_HEADER.size
				+ CollisionSize.COL_OBJECT.size * CollisionObjects.size()
				+ CollisionSize.COL_ATTRIBUTE.size * CollisionAttributes.size()
				+ 32 //Header File
				+ CollisionSize.COL_HEADER.size * CollisionHeaders.indexOf(object);
	}
	protected int getIndex(CollisionList object)
	{
		if(CollisionLists.indexOf(object) == -1)
		{
			throw new IllegalArgumentException("List Has Not Been Registered to Collision File");
		}
		int ret =  CollisionSize.COL_FILE_HEADER.size
				+ CollisionSize.COL_OBJECT.size * CollisionObjects.size()
				+ CollisionSize.COL_ATTRIBUTE.size * CollisionAttributes.size()
				+ 32 //Header File
				+ CollisionSize.COL_HEADER.size * CollisionHeaders.size()
				+ 32; //List Header
		for(CollisionObject o : CollisionObjects)
		{
			if(o == object.header.object)
			{
				ret = ((ret + 31) / 32) * 32;
				return ret;
			}
			else if(o != null && o.Header != null && o.Header.List != null)
				ret += o.Header.List.getSize();
		}
		throw new IllegalArgumentException("List Has Not Been Registered to Collision File");
	}
	protected int getIndex(CollisionTree object)
	{
		if(CollisionTrees.indexOf(object) == -1)
		{
			throw new IllegalArgumentException("Tree Has Not Been Registered to Collision File");
		}
		int ret = CollisionSize.COL_FILE_HEADER.size
				+ CollisionSize.COL_OBJECT.size * CollisionObjects.size()
				+ CollisionSize.COL_ATTRIBUTE.size * CollisionAttributes.size()
				+ 32 //Header File
				+ CollisionSize.COL_HEADER.size * CollisionHeaders.size()
				+ 32; //List Header
		for(CollisionObject o : CollisionObjects)
		{
			if(o.Header != null && o.Header.List != null)
			{
				ret += o.Header.List.getSize();
			}
		}
		//+ CollisionSize.COL_LIST.size * CollisionLists.size()
		ret += 32 //Tree Header
				+ CollisionSize.COL_TREE.size * CollisionTrees.indexOf(object);
		return ret;
	}
	protected int getIndex(CollisionIndex object)
	{
		if(CollisionIndicies.indexOf(object) == -1)
		{
			throw new IllegalArgumentException("Index Has Not Been Registered to Collision File");
		}
		int ret =  CollisionSize.COL_FILE_HEADER.size
				+ CollisionSize.COL_OBJECT.size * CollisionObjects.size()
				+ CollisionSize.COL_ATTRIBUTE.size * CollisionAttributes.size()
				+ 32 //Header File
				+ CollisionSize.COL_HEADER.size * CollisionHeaders.size()
				+ 32 //List Header
				//+ CollisionSize.COL_LIST.size * CollisionLists.size()
				+ 32 //Tree Header
				+ CollisionSize.COL_TREE.size * CollisionTrees.size()
				+ 32;//Face Header
		for(CollisionObject o : CollisionObjects)
		{
			if(o.Header != null && o.Header.List != null)
			{
				ret += o.Header.List.getSize();
			}
		}
			//ret = ((ret + 15) / 16) * 16;
			for(CollisionTree t : CollisionTrees)
			{
				if(t == object.tree)
				{
					ret = ((ret + 31) / 32) * 32;
					return ret;
				}
				else
					ret += t.getIndexDataSize();
			}
			throw new IllegalArgumentException("Index Has Not Been Registered to Collision File");
	}
	protected int getIndex(CollisionVertex object)
	{
		if(CollisionVerticies.indexOf(object) == -1)
		{
			throw new IllegalArgumentException("Index Has Not Been Registered to Collision File");
		}
		int ret =  CollisionSize.COL_FILE_HEADER.size
				+ CollisionSize.COL_OBJECT.size * CollisionObjects.size()
				+ CollisionSize.COL_ATTRIBUTE.size * CollisionAttributes.size()
				+ 32 //Header File
				+ CollisionSize.COL_HEADER.size * CollisionHeaders.size()
				+ 32 //List Header
				//+ CollisionSize.COL_LIST.size * CollisionLists.size()
				+ 32 //Tree Header
				+ CollisionSize.COL_TREE.size * CollisionTrees.size()
				+ 32;//Face Header
		for(CollisionObject o : CollisionObjects)
		{
			if(o.Header != null && o.Header.List != null)
			{
				ret += o.Header.List.getSize();
			}
		}
		//ret = ((ret + 15) / 16) * 16;
		for(CollisionTree t : CollisionTrees)
		{
			ret += t.getIndexDataSize();
		}
		ret += 32;//Vertex Header
		for(CollisionObject o : CollisionObjects)
		{
			if(o == object.object)
			{
				ret = ((ret + 31) / 32) * 32;
				return ret;
			}
			else if(o != null)
				ret += o.getVertexSize();
		}
		return ret;
	}
	public void setData(byte[] data)
	{
		initializeFromBytes(data);
	}
}
