package CommonFiles.Collision;

import java.nio.ByteBuffer;
import java.util.ArrayList;

public class CollisionList
{
	ColReader file;
	CollisionHeader header;
	ArrayList<CollisionTree> Trees = new ArrayList<CollisionTree>();
	public CollisionList(ColReader file, ByteBuffer data, int ofs, int EntryCount, CollisionHeader parent) 
	{
		header = parent;
		this.file = file;
		ColReader.DebugPrint("List Position: " + ofs);
		ColReader.DebugPrint("List Count: " + EntryCount);
		for(int i = 0; i < EntryCount; i++)
		{
			int treePos = data.getInt(ofs + i*4);
			if(treePos > 0)
			{
				bFM.Utils.DebugPrint("Tree Position: " + treePos);
				CollisionTree Tree = new CollisionTree(file, data, treePos, 0);
				file.register(Tree);
				Trees.add(Tree);
			}
			else
			{
				Trees.add(null);
			}
		}
	}
	public CollisionList(ColReader file, CollisionHeader parent)
	{
		header = parent;
		this.file = file;
		CollisionTree Tree = new CollisionTree(file);
		file.register(Tree);
		Trees.add(Tree);
	}
	public byte[] toBytes()
	{
		ByteBuffer ret = ByteBuffer.allocate(getSize());
		for(CollisionTree Tree : Trees)
		{
			if(Tree != null) ret.putInt(file.getIndex(Tree));
			else ret.putInt(0);
		}
		while(ret.hasRemaining())
		{
			ret.put((byte)0xAA);
		}
		return ret.array();
	}
	public int getSize()
	{
		int ret = Trees.size() * 4;
		ret = (ret + 31) / 31 * 32;
		return ret;
	}
	public int getFaceAmount()
	{
		int ret = 0;
		for(CollisionTree Tree : Trees)
		{
			if(Tree != null) ret += Tree.getFaceAmount();
		}
		return ret;
	}
	public void setBounds(float[] boundingBox)
	{
		for(CollisionTree Tree : Trees)
		{
			if(Tree != null) Tree.setBounds(boundingBox);
		}
	}
	public void toString(int vertexOffset)
	{
		for(CollisionTree Tree : Trees)
		{
			if(Tree != null) Tree.toString(vertexOffset);
		}
	}
}
