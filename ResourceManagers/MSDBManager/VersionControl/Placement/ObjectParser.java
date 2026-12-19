package ResourceManagers.MSDBManager.VersionControl.Placement;

import java.nio.ByteBuffer;
import java.util.ArrayList;

import ResourceManagers.MSDBManager.Placement.MobObject;
import bFM.Utils;

public class ObjectParser 
{
	public static ArrayList<MobObject> Parse(byte[] file, int version)
	{
		ByteBuffer data = ByteBuffer.wrap(file);
		int size = data.getShort(2);
		data.position(4);
		ArrayList<MobObject> ret = new ArrayList<MobObject>();
		if(version < 5)
		{
			while(ret.size() < size)
			{
				ret.add(initializeVersion3(data));
			}
		}
		else if(version < 7)
		{
			while(ret.size() < size)
			{
				ret.add(initializeVersion5(data));
			}
		}
		else 
		{
			while(ret.size() < size)
			{
				ret.add(initializeVersion7(data));
			}
		}
		return ret;
	}

	private static MobObject initializeVersion5(ByteBuffer data) 
	{
		float xOffset = data.getFloat();
		float yOffset = data.getFloat();
		float zOffset = data.getFloat();
		float rotation = data.getFloat();
		float num4 = data.getFloat();
		int mobModNumber = Utils.getShort(data);
		int numberOfSubObjects = Utils.getShort(data);
		float RadiusOfView = data.getFloat();
		float DegreesOfView = data.getFloat();
		int AiCode = Utils.getShort(data);
		int ScriptType = Utils.getShort(data);
		int enemyDrop = 0;
		int itemDrop = 0;
		return new MobObject(xOffset, yOffset, zOffset, rotation, num4, mobModNumber, numberOfSubObjects,
				RadiusOfView, DegreesOfView, AiCode, ScriptType, enemyDrop, itemDrop);
	}

	private static MobObject initializeVersion3(ByteBuffer data) 
	{
		float xOffset = data.getFloat();
		float yOffset = data.getFloat();
		float zOffset = data.getFloat();
		float rotation = data.getFloat();
		float num4 = data.getFloat();
		int mobModNumber = Utils.getShort(data);
		int numberOfSubObjects = Utils.getShort(data);
		float RadiusOfView = 0;
		float DegreesOfView = 0;
		int AiCode = 0;
		int ScriptType = 0;
		int enemyDrop = 0;
		int itemDrop = 0;
		return new MobObject(xOffset, yOffset, zOffset, rotation, num4, mobModNumber, numberOfSubObjects,
				RadiusOfView, DegreesOfView, AiCode, ScriptType, enemyDrop, itemDrop);
	}
	private static MobObject initializeVersion7(ByteBuffer data) 
	{
		float xOffset = data.getFloat();
		float yOffset = data.getFloat();
		float zOffset = data.getFloat();
		float rotation = data.getFloat();
		float num4 = data.getFloat();
		int mobModNumber = Utils.getShort(data);
		int numberOfSubObjects = Utils.getShort(data);
		float RadiusOfView = data.getFloat();
		float DegreesOfView = data.getFloat();
		int AiCode = Utils.getShort(data);
		int ScriptType = Utils.getShort(data);
		int enemyDrop = Utils.getShort(data);
		int itemDrop = Utils.getShort(data);
		return new MobObject(xOffset, yOffset, zOffset, rotation, num4, mobModNumber, numberOfSubObjects,
				RadiusOfView, DegreesOfView, AiCode, ScriptType, enemyDrop, itemDrop);
	}
}
