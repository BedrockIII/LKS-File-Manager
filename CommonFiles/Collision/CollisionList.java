package CommonFiles.Collision;

import java.nio.ByteBuffer;

public class CollisionList
{
	ColReader file;
	
	CollisionTree Tree;
	public CollisionList(ColReader file, ByteBuffer data, int ofs) 
	{
		this.file = file;
		ColReader.DebugPrint("List Position: " + ofs);
		
		int treePos = data.getInt(ofs);
		if(treePos > 0)
		{
			bFM.Utils.DebugPrint("Tree Position: " + treePos);
			if(treePos>0)
			{
				Tree = new CollisionTree(file, data, treePos, 0);
				file.register(Tree);
			}
		}
	}
	public CollisionList(ColReader file)
	{
		this.file = file;
		Tree = new CollisionTree(file);
		file.register(Tree);
	}
	public byte[] toBytes()
	{
		ByteBuffer ret = ByteBuffer.allocate(32);
		ret.putInt(4, 0);
		ret.putInt(0, file.getIndex(Tree));
		ret.putInt(8, 0xaaaaaaaa);
		ret.putInt(12, 0xaaaaaaaa);
		ret.putInt(16, 0xaaaaaaaa);
		ret.putInt(20, 0xaaaaaaaa);
		ret.putInt(24, 0xaaaaaaaa);
		ret.putInt(28, 0xaaaaaaaa);
		return ret.array();
	}
}
