package ResourceManagers.MapDatabaseManager;

import PCKGManager.PCKGManager;
import ResourceManagers.MapDatabaseManager.AreaPlan.AreaPlanManager;
import ResourceManagers.MapDatabaseManager.Building.BuildingManager;
import ResourceManagers.MapDatabaseManager.Building.BuildingResource.BuildingResourceManager;
import ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement.ExteriorPlacementManager;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPointManager;
import ResourceManagers.MapDatabaseManager.Building.Navigation.NavigationManager;
import ResourceManagers.MapDatabaseManager.CollisionAttributes.CollisionAttributeManager;
import ResourceManagers.MapDatabaseManager.DebugCollision.DebugCollisionManager;
import ResourceManagers.MapDatabaseManager.GroundConfiguration.GroundMemoryAssignmentManager;
import ResourceManagers.MapDatabaseManager.PlaceObject.PlacementObjectManager;
import bFM.OpenedFile;
import bFM.Utils;

public class MapDataBaseManager implements OpenedFile
{
	BuildingManager Buildings = null;
	GroundMemoryAssignmentManager groundConfig = null;
	PlacementObjectManager placeObj = null;
	CollisionAttributeManager colAttr = null;
	DebugCollisionManager dbgCol = null;
	AreaPlanManager areaPlan = null;
	public MapDataBaseManager(byte[] data)
	{
		initializeFromBytes(data);
	}
	private void initializeFromBytes(byte[] data)
	{
		PCKGManager MapDataBase = new PCKGManager(data);
		BuildingResourceManager buildingList = null;
		ExteriorPlacementManager exteriorPlaces = null;
		InteractionPointManager points = null;
		NavigationManager BRoot = null;
		buildingList = new BuildingResourceManager(Utils.bytesToStrs(MapDataBase.getFile("building0.lst")));
		exteriorPlaces = new ExteriorPlacementManager(Utils.bytesToStrs(MapDataBase.getFile("extPlace1.lst")));
		groundConfig = new GroundMemoryAssignmentManager(MapDataBase.getFile("grnd2.cfg"));
		placeObj = new PlacementObjectManager(MapDataBase.getFile("placeObj3.bin"));
		points = new InteractionPointManager(MapDataBase.getFile("buildPos0.lst"));
		colAttr = new CollisionAttributeManager(MapDataBase.getFile("colAttr0.bin"));
		dbgCol = new DebugCollisionManager(MapDataBase.getFile("dbCol0.lst"));
		areaPlan = new AreaPlanManager(MapDataBase.getFile("areaplan3.bin"));
		BRoot = new NavigationManager(MapDataBase.getFile("BRoot3.pac"));
		Buildings = new BuildingManager(buildingList, exteriorPlaces, points, BRoot);
	}
	public BuildingManager getBuildings() 
	{
		return Buildings;
	}
	public GroundMemoryAssignmentManager getGroundConfiguration()
	{
		return groundConfig;
	}
	public PlacementObjectManager getPlacementObjects()
	{
		return placeObj;
	}
	public CollisionAttributeManager getCollisionAttributes()
	{
		return colAttr;
	}
	public DebugCollisionManager getDebugCollisions()
	{
		return dbgCol;
	}
	public AreaPlanManager getAreaPlans()
	{
		return areaPlan;
	}
	public boolean equals(String name) 
	{
		throw new UnsupportedOperationException("equals() should not be called on type " + this.getClass());
	}
	public void setData(byte[] data) 
	{
		throw new UnsupportedOperationException("setData(byte[] data) should not be called on type " + this.getClass());
	}
	public byte[] toBytes() 
	{
		PCKGManager MapDataBase = new PCKGManager();
		MapDataBase.addFile("building0.lst", Buildings.getBuildingResourceData());
		MapDataBase.addFile("BRoot3.pac", Buildings.getNavigationData());
		MapDataBase.addFile("buildPos0.lst", Buildings.getInteractionPointData());
		MapDataBase.addFile("colAttr0.bin", colAttr.toBytes());
		MapDataBase.addFile("placeObj3.bin", placeObj.toBytes());
		MapDataBase.addFile("grnd2.cfg", groundConfig.toBytes());
		MapDataBase.addFile("areaplan3.bin", areaPlan.toBytes());
		MapDataBase.addFile("extPlace1.lst", Buildings.getPlacementData());
		MapDataBase.addFile("dbCol0.lst", dbgCol.toBytes());
		return MapDataBase.getFile();
	}
	public void setName(String name) 
	{
		throw new UnsupportedOperationException("setName(String name) should not be called on type " + this.getClass());
	}
	public String getName() 
	{
		return "mapDB0.pac";
	}
	public int getSize() 
	{
		return toBytes().length;
	}
}
