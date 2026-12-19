package ResourceManagers.MapDatabaseManager.Building;

import java.util.ArrayList;

import ResourceManagers.MapDatabaseManager.Building.BuildingResource.BuildingResource;
import ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement.ExteriorPlacement;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPointBuildingDefinition;
import ResourceManagers.MapDatabaseManager.Building.Navigation.BuildingNavigation;
import bFM.Data;
import bFM.Testing;

public class Building implements Data
{
	int buildingCode = -1;
	public BuildingResource resource;
	public ArrayList<ExteriorPlacement> Placements = new ArrayList<ExteriorPlacement>();
	public InteractionPointBuildingDefinition InteractionPoint = null;
	public BuildingNavigation Navigation = null;
	public Building()
	{
		resource = new BuildingResource();
	}
	public Building(BuildingResource b)
	{
		buildingCode = b.getCode();
		resource = b;
	}
	
	public int getBuildingCode()
	{
		return buildingCode;
	}
	public void setBuildingCode(int buildingCode)
	{
		this.buildingCode = buildingCode;
		resource.setCode(buildingCode);
		for(ExteriorPlacement e : Placements)
		{
			e.setBuildingCode(buildingCode);
		}
		if(InteractionPoint != null)
		{
			InteractionPoint.setBuildingCode(buildingCode);
		}
		if(Navigation != null)
		{
			Navigation.setBuildingCode(buildingCode);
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
	public void add(ExteriorPlacement e)
	{
		Placements.add(e);
	}
	public void add(InteractionPointBuildingDefinition e)
	{
		if(InteractionPoint != null)
		{
			throw new IllegalArgumentException("Building " + buildingCode + " Already Has A Interaction Point");
		}
		InteractionPoint = e;
	}
	public void add(BuildingNavigation e)
	{
		if(Navigation != null)
		{
			throw new IllegalArgumentException("Building " + buildingCode + " Already Has Navigation Data");
		}
		Navigation = e;
	}
	public void addNavigationData()
	{
		if(Navigation == null)
		{
			Navigation = new BuildingNavigation(buildingCode, resource.getWidth(), resource.getDepth());
		}
		else
		{
			Testing.Inform("Navigation Data Already Had Navigation Data");
		}
	}
	public void removeNavigationData()
	{
		if(Navigation != null)
		{
			Navigation = null;
		}
		else
		{
			Testing.Inform("Navigation Data Already Lacked Navigation Data");
		}
	}
	public void addInteractionPoint()
	{
		if(InteractionPoint == null)
		{
			InteractionPoint = new InteractionPointBuildingDefinition(buildingCode);
		}
		else
		{
			Testing.Inform("Interaction Points Already Had Navigation Data");
		}
	}
	public void removeInteractionPoint()
	{
		if(InteractionPoint != null)
		{
			InteractionPoint = null;
		}
		else
		{
			Testing.Inform("Interaction Points Already Lacked Navigation Data");
		}
	}
}
