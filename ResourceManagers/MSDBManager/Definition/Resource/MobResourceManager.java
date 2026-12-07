package ResourceManagers.MSDBManager.Definition.Resource;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import bFM.Data;
import bFM.Utils;

public class MobResourceManager implements Data
{
	ArrayList<MobRes> Res = new ArrayList<MobRes>();
	public MobResourceManager(byte[] res, byte[] mod)
	{
		initializeResources(res);
		initializeModifications(mod);
	}
	private void initializeResources(byte[] data)
	{
		if(data.length<4) return;
		for(int i = 4; i<data.length-99; i+=104)
		{
			Res.add(new MobRes(Arrays.copyOfRange(data, i, i+104)));
		}
	}
	private void initializeModifications(byte[] data)
	{
		for(int i = 4; i<data.length-51; i+=88)
		{
			new MobMod(Arrays.copyOfRange(data, i, i+88), this); //It Deals with it within it's constructor
		}
	}
	public byte[] toResourceBytes()
	{
		byte[] ret = ByteBuffer.allocate(2).putShort((short)1).array();
		ret = Utils.mergeArrays(ret, ByteBuffer.allocate(2).putShort((short)Res.size()).array());
		for(MobRes res : Res)
		{
			ret = Utils.mergeArrays(ret, res.toBytes());
		}
		return ret;
	}
	public byte[] toModificationBytes()
	{
		byte[] ret = ByteBuffer.allocate(2).putShort((short)1).array();
		ArrayList<MobMod> Mod = new ArrayList<MobMod>();
		for(MobRes res : Res)
		{
			Mod.addAll(res.getModifications());
		}
		ret = Utils.mergeArrays(ret, ByteBuffer.allocate(2).putShort((short)Mod.size()).array());
		for(MobMod mod : Mod)
		{
			ret = Utils.mergeArrays(ret, mod.toBytes());
		}
		return ret;
	}
	public ArrayList<MobRes> getResources()
	{
		return Res;
	}
	public MobRes getResource(int ModelResourceID)
	{
		for(MobRes Resource : Res)
		{
			if(Resource.code == ModelResourceID)
				return Resource;
		}
		return Res.get(0);
		//throw new IllegalArgumentException("Model Resource ID does not exist: " + ModelResourceID);
	}
	public String getModCodeByName(int code)
	{
		for(MobRes res : Res)
		{
			for(MobMod mod : res.getModifications())
			{
				if(mod.modCode == code)
					return mod.name;
			}
		}
		return "Invalid ID";
	}
	public void setData(byte[] data) 
	{
		throw new UnsupportedOperationException("setData(byte[] data) should not be called on type " + this.getClass());
	}
	public byte[] toBytes() 
	{
		throw new UnsupportedOperationException("toBytes() should not be called on type " + this.getClass());
	}
	public int getSize() 
	{
		throw new UnsupportedOperationException("getSize() should not be called on type " + this.getClass());
	}
	public void importLng(byte[] data)
	{
		List<String> lines = Utils.bytesToStrs(data);
		for(String line : lines)
		{
			if(line.indexOf("Resource") != -1)
			{
				String[] datum = Utils.toStrArr(line);
				int code = Utils.formatInt(datum[1]);
				for(MobRes res : Res)
				{
					if(res.code == code)
					{
						res.name = datum[2];
					}
				}
			}
			else if(line.indexOf("Definition") != -1)
			{
				String[] datum = Utils.toStrArr(line);
				int code = Utils.formatInt(datum[1]);
				for(MobRes res : Res)
				{
					for(MobMod mod : res.getModifications())
					{
						if(mod.modCode == code)
						{
							mod.name = datum[2];
						}
					}
				}
			}
		}
	}
	public byte[] toLng()
	{
		String ret = "";
		for(MobRes res : Res)
		{
			ret += "Resource, " + res.code + ", "+ res.name + "\n";
			for(MobMod mod : res.getModifications())
			{
				ret += "Definition, " + mod.modCode + ", "+ mod.name + "\n";
			}
		}
		return Utils.encodeStringToBytes(ret);
	}
}
