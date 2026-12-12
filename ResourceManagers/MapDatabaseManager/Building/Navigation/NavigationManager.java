package ResourceManagers.MapDatabaseManager.Building.Navigation;

import java.util.ArrayList;

import PCKGManager.PCKGManager;
import bFM.Data;
import bFM.OpenedFile;
import bFM.Utils;

public class NavigationManager implements Data
{
	ArrayList<BuildingNavigation> Buildings = new ArrayList<BuildingNavigation>();
	public NavigationManager()
	{
		//Nothing to do
	}
	public NavigationManager(byte[] data)
	{
		initializeFromBytes(data);
	}
	private void initializeFromBytes(byte[] data)
	{
		PCKGManager BRoot = new PCKGManager(data);
		for(OpenedFile file : BRoot.getFiles())
		{
			int buildingCode = Utils.strToInt(file.getName().substring(0, file.getName().indexOf(".")));
			Buildings.add(new BuildingNavigation(buildingCode, file.toBytes()));
		}
	}
	public void setData(byte[] data) 
	{
		initializeFromBytes(data);
	}
	public byte[] toBytes() 
	{
		PCKGManager BRoot = new PCKGManager("BRoot3.pac");
		for(BuildingNavigation file : Buildings)
		{
			BRoot.addFile(String.format("%d.bin", file.getBuildingCode()), file.toBytes());
		}
		return BRoot.toBytes();
	}
	public int getSize() 
	{
		return toBytes().length;
	}
	public ArrayList<BuildingNavigation> getNavigations()
	{
		return Buildings;
	}
}
