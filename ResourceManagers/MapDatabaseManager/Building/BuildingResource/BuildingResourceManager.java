package ResourceManagers.MapDatabaseManager.Building.BuildingResource;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

import bFM.Data;
import bFM.Utils;

public class BuildingResourceManager implements Data
{
	ArrayList<BuildingResource> Buildings = new ArrayList<BuildingResource>();
	ArrayList<MapJump> Connections = new ArrayList<MapJump>();
	public BuildingResourceManager(List<String> lines)
	{
		initializeFromLines(lines);
	}
	public BuildingResourceManager(ArrayList<MapJump> MapJumps)
	{
		Connections = MapJumps;
	}
	private void initializeFromLines(List<String> lines)
	{
		BuildingResource LastBuilding = null;
		for(String line : lines)
		{
			if(line.indexOf("MPJP_NUM ")!=-1)
			{
				//Ignore
			}
			else if(line.indexOf("NUM ")!=-1)
			{
				//Ignore
			}
			else if(line.indexOf("MPJP ")!=-1)
			{
				Connections.add(new MapJump(line));
			}
			else if(line.indexOf("DAT ")!=-1)
			{
				LastBuilding = new BuildingResource(line);
				Buildings.add(LastBuilding);
			}
			else
			{
				LastBuilding.addLine(line);
			}
		}
	}
	public BuildingResource getBuilding(int buildingCode)
	{
		for(BuildingResource Building : Buildings)
		{
			if(Building.getCode()==buildingCode)
			{
				return Building;
			}
		}
		return null;
	}
	public String toString()
	{
		String ret = "NUM " + Buildings.size() + ";\r\n";
		for(BuildingResource bld : Buildings)
			ret += bld;
		ret += "MPJP_NUM " + (Connections.size()+1) +";\r\n";
		for(MapJump mpjp : Connections)
			ret += mpjp.toString();
		return ret.stripTrailing();
	}
	public byte[] toBytes()
	{
		try
		{
			return Utils.encodeStringToBytes(toString(), Charset.forName("Shift-JIS"));
		} catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}
	public void setData(byte[] data)
	{
		Buildings.removeAll(Buildings);
		Connections.removeAll(Connections);
		initializeFromLines(Utils.bytesToStrs(data));
	}
	public int getSize()
	{
		return toBytes().length;
	}
	public ArrayList<BuildingResource> getBuildingResources()
	{
		return Buildings;
	}
	public ArrayList<MapJump> getMapJumps()
	{
		return Connections;
	}
}
