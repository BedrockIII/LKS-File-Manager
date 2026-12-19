package GUI.FileList.Resources.MapDB.PlaceObject;

import GUI.FileInfo.MapDataBase.PlacementObjects.PlacementObjectManagerInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.MapDB.MapDatabaseManagerFileList;
import ResourceManagers.MapDatabaseManager.PlaceObject.PlacementObject;
import ResourceManagers.MapDatabaseManager.PlaceObject.PlacementObjectManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class PlacementObjectManagerListGUI extends CollapseableFileList
{
	MapDatabaseManagerFileList parent;
	PlacementObjectManager manager;
	public PlacementObjectManagerListGUI(PlacementObjectManager file, MapDatabaseManagerFileList parent) 
	{
		this.parent = parent;
		manager = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		this.file = file;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Placement Object Manager");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	public void initializeSubGUI()
	{
		subEntries.removeAll(subEntries);
		for(PlacementObject object : manager.getObjects())
		{
			subEntries.add(new PlacementObjectListGUI(object, this));
		}
	}
	protected void initializeInfoGUI()
	{
		setInfoGUI(new PlacementObjectManagerInfoGUI(manager));
	}
	protected void addActions() 
	{
		addExportAction();
		addChildAction("Add Placement Object", manager.getObjects(), PlacementObject::new, PlacementObjectListGUI::new);
		add(actions);
		addMouseListener();
	}
}
