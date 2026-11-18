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
		//ColReader.DebugPrint("List Exists: " + ());
		
		
		int treePos = data.getInt(ofs);
		//bFM.Utils.DebugPrint("Tree Position Position: " + listPos);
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
}
