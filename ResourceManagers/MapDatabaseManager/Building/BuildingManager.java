package ResourceManagers.MapDatabaseManager.Building;

import java.util.ArrayList;
import java.util.List;

import ResourceManagers.MapDatabaseManager.Building.BuildingResource.BuildingResource;
import ResourceManagers.MapDatabaseManager.Building.BuildingResource.BuildingResourceManager;
import ResourceManagers.MapDatabaseManager.Building.BuildingResource.MapJump;
import ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement.ExteriorPlacement;
import ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement.ExteriorPlacementManager;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPointBuildingDefinition;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPointManager;
import ResourceManagers.MapDatabaseManager.Building.Navigation.BuildingNavigation;
import ResourceManagers.MapDatabaseManager.Building.Navigation.NavigationManager;
import bFM.Data;
import bFM.Utils;

public class BuildingManager implements Data
{
	ArrayList<Building> Buildings = new ArrayList<Building>();
	ArrayList<MapJump> MapJumps = new ArrayList<MapJump>();
	ArrayList<ExteriorPlacement> Placements = new ArrayList<ExteriorPlacement>();
	public BuildingManager(BuildingResourceManager resources, ExteriorPlacementManager placements, 
			InteractionPointManager points, NavigationManager BRoot)
	{
		MapJumps = resources.getMapJumps();
		for(BuildingResource b : resources.getBuildingResources())
		{
			Buildings.add(new Building(b));
		}
		for(ExteriorPlacement e : placements.getPlacements())
		{
			if(e.getBuildingCode() == 0)
			{
				Placements.add(e);
			}
			else
			{
				for(Building b : Buildings)
				{
					if(b.buildingCode == e.getBuildingCode())
					{
						b.add(e);
						break;
					}
				}
			}
			
		}
		for(InteractionPointBuildingDefinition e : points.getPoints())
		{
			for(Building b : Buildings)
			{
				if(b.buildingCode == e.getBuildingCode())
				{
					b.add(e);
					break;
				}
			}
		}
		for(BuildingNavigation e : BRoot.getNavigations())
		{
			for(Building b : Buildings)
			{
				if(b.buildingCode == e.getBuildingCode())
				{
					b.add(e);
					break;
				}
			}
		}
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
	public byte[] getBuildingResourceData()
	{
		BuildingResourceManager ret = new BuildingResourceManager(MapJumps);
		ArrayList<BuildingResource> r = ret.getBuildingResources();
		for(Building b : Buildings)
		{
			r.add(b.resource);
		}
		return ret.toBytes();
	}
	public byte[] getNavigationData()
	{
		NavigationManager ret = new NavigationManager();
		ArrayList<BuildingNavigation> r = ret.getNavigations();
		for(Building b : Buildings)
		{
			if(b.Navigation != null)
				r.add(b.Navigation);
		}
		return ret.toBytes();
	}
	public byte[] getInteractionPointData()
	{
		InteractionPointManager ret = new InteractionPointManager();
		ArrayList<InteractionPointBuildingDefinition> r = ret.getPoints();
		for(Building b : Buildings)
		{
			if(b.InteractionPoint != null)
				r.add(b.InteractionPoint);
		}
		return ret.toBytes();
	}
	public byte[] getPlacementData()
	{
		ExteriorPlacementManager ret = new ExteriorPlacementManager();
		ArrayList<ExteriorPlacement> r = ret.getPlacements();
		r.addAll(Placements);//For the 0's
		for(Building b : Buildings)
		{
			b.setBuildingCode(b.buildingCode);//Make sure children are correct
			r.addAll(b.Placements);
		}
		return ret.toBytes();
	}
	public ArrayList<Building> getBuildings()
	{
		return Buildings;
	}
	public ArrayList<ExteriorPlacement> getParentlessPlacements()
	{
		return Placements;
	}
	public ArrayList<MapJump> getMapJumps()
	{
		return MapJumps;
	}
	public void importLng(byte[] data)
	{
		List<String> lines = Utils.bytesToStrs(data);
		for(String line : lines)
		{
			if(line.indexOf("Building") != -1)
			{
				String[] datum = Utils.toStrArr(line);
				int code = Utils.formatInt(datum[1]);
				for(Building building : Buildings)
				{
					if(building.buildingCode == code)
					{
						building.resource.setName(datum[2]);
					}
				}
			}
		}
	}
	public byte[] toLng()
	{
		String ret = "";
		for(Building building : Buildings)
		{
			ret += "Building," + building.buildingCode + ","+ building.resource.getName() + "\n";
		}
		return Utils.encodeStringToBytes(ret);
	}
}