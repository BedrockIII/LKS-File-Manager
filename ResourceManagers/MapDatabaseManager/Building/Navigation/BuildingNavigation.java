package ResourceManagers.MapDatabaseManager.Building.Navigation;

import java.nio.ByteBuffer;

import CommonFiles.Navigation.Navigation;

public class BuildingNavigation extends Navigation
{
	int buildingCode;
	public BuildingNavigation(int buildingCode, byte[] data)
	{
		this.buildingCode = buildingCode;
		initializeFromBytes(data);
	}
	public BuildingNavigation(int buildingCode, int collumns, int rows)
	{
		this.buildingCode = buildingCode;
		coordinates = new boolean[collumns][rows];
		for(int i = 0; i < rows; i++)
		{
			for(int j = 0; j < collumns; j++)
			{
				coordinates[j][i] = true;
			}
		}
	}
	private void initializeFromBytes(byte[] data)
	{
		short rows;
		short collumns;
		ByteBuffer file = ByteBuffer.wrap(data);
		rows = file.getShort(0);
		collumns = file.getShort(2);
		if(file.getInt(4) != 0)
		{
			throw new IllegalArgumentException("You were wrong bedrock, this isnt always 0. Investigate: " + buildingCode + ".bin");
		}
		coordinates = new boolean[rows][collumns];
		for(int i = 0; i < rows*collumns; i++)
		{
			boolean state;
			byte datum = file.get(i + 8);
			if(datum == 0x01)
			{
				state = false;
			}
			else if(datum ==0x10)
			{
				state = true;
			}
			else
			{
				throw new IllegalArgumentException("You were wrong bedrock, this isnt always 0x01 or 0x10. Investigate: " + buildingCode + ".bin");
			}
			
			coordinates[i/collumns][i%collumns] = state;
		}
	}
	public void setData(byte[] data) 
	{
		initializeFromBytes(data);
	}
	public byte[] toBytes() 
	{
		ByteBuffer ret = ByteBuffer.allocate(getSize());
		short rows = (short) coordinates.length;
		short collumns = (short) coordinates[0].length;
		
		ret.putShort(0, rows);
		ret.putShort(2, collumns);
		
		for(int i = 0; i < rows * collumns; i++)
		{
			boolean state = coordinates[i/collumns][i%collumns];
			if(state)
			{
				//0x10
				ret.put(i+8, (byte) 0x10);
			}
			else
			{
				//0x01
				ret.put(i+8, (byte) 0x01);
			}
		}
		return ret.array();
	}
	public int getBuildingCode()
	{
		return buildingCode;
	}
	public void setBuildingCode(int buildingCode)
	{
		this.buildingCode = buildingCode;
	}
	public int getSize()
	{
		return super.getSize() + 8;
	}
}
