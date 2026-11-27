package ResourceManagers.MSDBManager.Definition.AI;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import bFM.OpenedFile;
import bFM.Utils;

public class MobAiManager implements OpenedFile
{
	short startNum1 = 0;//first 2 bytes,always 0001
	short startNum2 = 0;//next 2 bytes amount of things in list
	ArrayList<MobAi> Ai = new ArrayList<MobAi>();
	public MobAiManager(byte[] data)
	{
		if(data.length<4) return;
		startNum1 = ByteBuffer.wrap(data).order(ByteOrder.BIG_ENDIAN).getShort();
		startNum2 = ByteBuffer.wrap(data).order(ByteOrder.BIG_ENDIAN).getShort(2);
		for(int i = 4; i<data.length-51; i+=52)
		{
			Ai.add(new MobAi(Arrays.copyOfRange(data, i, i+52)));
		}
	}
	public String toString()
	{
		String ret = "Num " + startNum2 + "\n";
		for(int i = 0; i<Ai.size(); i++)
		{
			ret = ret + Ai.get(i).toString();
		}
		return ret;
	}
	public byte[] toBytes() 
	{
		byte[] ret = new byte[]{0,1};
		ret = Utils.mergeArrays(ret, Utils.toByteArr(Ai.size(), 2));
		for(MobAi ai : Ai)
			ret = Utils.mergeArrays(ret, ai.toBytes());
		return ret;
	}
	public int getSize()
	{
		return toBytes().length;
	}
	public void setData(byte[] data)
	{
		if(data.length<4) return;
		startNum1 = ByteBuffer.wrap(data).order(ByteOrder.BIG_ENDIAN).getShort();
		startNum2 = ByteBuffer.wrap(data).order(ByteOrder.BIG_ENDIAN).getShort(2);
		for(int i = 4; i<data.length-51; i+=52)
		{
			Ai.add(new MobAi(Arrays.copyOfRange(data, i, i+52)));
		}
	}
	public ArrayList<MobAi> getAI()
	{
		return Ai;
	}
	public boolean equals(String name) 
	{
		throw new UnsupportedOperationException("equals() should not be called on type " + this.getClass());
	}
	public void setName(String name) 
	{
		throw new UnsupportedOperationException("setName(String name) should not be called on type " + this.getClass());
	}
	public String getName() 
	{
		return "MOB_24_AI.lst";
	}
	public byte[] toCSV()
	{
		String ret = "Ai ID, Name, Num0, Num1, Num2a, Num2b, Num3a, Num3b, Num4a, Num4b, Num5a, Num5b, Num6, Num7, Num8\n";
		for(MobAi ai : Ai)
		{
			ret += ai.toCSV();
		}
		try {
			return Utils.encodeStringToBytes(ret, Charset.forName("Shift-JIS"));
		} catch (Exception e)
		{
			return ret.getBytes(Charset.forName("Shift-JIS"));
		}
	}
}
