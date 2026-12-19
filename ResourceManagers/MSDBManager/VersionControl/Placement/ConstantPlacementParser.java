package ResourceManagers.MSDBManager.VersionControl.Placement;

import java.nio.ByteBuffer;
import java.util.ArrayList;

import ResourceManagers.MSDBManager.Placement.MobConstantPlace;
import bFM.Utils;

public class ConstantPlacementParser
{
	public static ArrayList<MobConstantPlace> Parse(byte[] file, int version)
	{
		ByteBuffer data = ByteBuffer.wrap(file);
		int size = data.getShort(2);
		data.position(4);
		ArrayList<MobConstantPlace> ret = new ArrayList<MobConstantPlace>();
		if(version < 10)
		{
			while(ret.size() < size)
			{
				ret.add(initializeVersion3(data));
			}
		}
		else if(version < 12)
		{
			while(ret.size() < size)
			{
				ret.add(initializeVersion10(data));
			}
		}
		else 
		{
			while(ret.size() < size)
			{
				ret.add(initializeVersion12(data));
			}
		}
		return ret;
	}

	@SuppressWarnings("unused")
	private static void initializeVersion1(ByteBuffer data) 
	{
		// DNE
		
	}
	private static MobConstantPlace initializeVersion3(ByteBuffer data) 
	{
		float xPos = data.getFloat();
		float yPos = data.getFloat();
		float zPos = data.getFloat();
		float rotation = data.getFloat();
		float spawnRadius = data.getFloat();
		float despawnRadius = 0f;
		int PlacementID = Utils.getShort(data);
		int activationFlag1 = Utils.getShort(data);
		int GroupID = Utils.getShort(data);
		int activationFlag2 = Utils.getShort(data);
		int clearFlag = Utils.getShort(data);
		int deactivationFlag = -1;
		int ItemCode = 0;
		int num12 = Utils.getShort(data);
		return new MobConstantPlace(xPos, yPos, zPos, rotation, spawnRadius, 
				despawnRadius, PlacementID, activationFlag1, GroupID, activationFlag2, clearFlag, deactivationFlag,
				ItemCode, num12);
	}
	private static MobConstantPlace initializeVersion10(ByteBuffer data) 
	{
		float xPos = data.getFloat();
		float yPos = data.getFloat();
		float zPos = data.getFloat();
		float rotation = data.getFloat();
		float spawnRadius = data.getFloat();
		float despawnRadius = 0f;
		int PlacementID = Utils.getShort(data);
		int activationFlag1 = Utils.getShort(data);
		int GroupID = Utils.getShort(data);
		int activationFlag2 = Utils.getShort(data);
		int clearFlag = Utils.getShort(data);
		int deactivationFlag = Utils.getShort(data);
		int ItemCode = Utils.getShort(data);
		int num12 = Utils.getShort(data);
		return new MobConstantPlace(xPos, yPos, zPos, rotation, spawnRadius, 
				despawnRadius, PlacementID, activationFlag1, GroupID, activationFlag2, clearFlag, deactivationFlag,
				ItemCode, num12);
	}
	private static MobConstantPlace initializeVersion12(ByteBuffer data) 
	{
		float xPos = data.getFloat();
		float yPos = data.getFloat();
		float zPos = data.getFloat();
		float rotation = data.getFloat();
		float spawnRadius = data.getFloat();
		float despawnRadius = data.getFloat();
		int PlacementID = Utils.getShort(data);
		int activationFlag1 = Utils.getShort(data);
		int GroupID = Utils.getShort(data);
		int activationFlag2 = Utils.getShort(data);
		int clearFlag = Utils.getShort(data);
		int deactivationFlag = Utils.getShort(data);
		int ItemCode = Utils.getShort(data);
		int num12 = Utils.getShort(data);
		System.out.println("Group ID " + GroupID);
		return new MobConstantPlace(xPos, yPos, zPos, rotation, spawnRadius, 
				despawnRadius, PlacementID, GroupID, activationFlag1, activationFlag2, clearFlag, deactivationFlag,
				ItemCode, num12);
	}
}
