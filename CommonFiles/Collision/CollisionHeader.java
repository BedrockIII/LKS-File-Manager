package CommonFiles.Collision;

import java.nio.ByteBuffer;

import bFM.Data;

class CollisionHeader implements Data
{
	ColReader file;
	CollisionList List;
	public CollisionHeader(ColReader file, ByteBuffer data, int headerPos) 
	{
		this.file = file;
		ColReader.DebugPrint("Header Position: " + headerPos);
		//ColReader.DebugPrint("List Exists: " + ());
		if(data.getInt(headerPos + 4) != 0)
			List = new CollisionList(file, data, data.getInt(headerPos + 4));
		file.register(List);
	}
	public CollisionHeader(ColReader file)
	{
		this.file = file;
		List = new CollisionList(file);
		file.register(List);
	}
	public void setData(byte[] data) 
	{
		throw new UnsupportedOperationException("setData(byte[] data) should not be called on type " + this.getClass());
	}
	public byte[] toBytes()
	{
		ByteBuffer ret = ByteBuffer.allocate(32);
		ret.putInt(0, 2);
		ret.putInt(4, file.getIndex(List));
		return ret.array();
	}
	public int getSize() 
	{
		return 32;
	}
}