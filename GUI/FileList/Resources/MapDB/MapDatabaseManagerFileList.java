package GUI.FileList.Resources.MapDB;

import javax.swing.filechooser.FileNameExtensionFilter;

import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.MapDB.AreaData.AreaDataManagerFileList;
import GUI.FileList.Resources.MapDB.Building.BuildingManagerFileList;
import GUI.FileList.Resources.MapDB.CollisionAttribute.CollisionAttributeManagerFileList;
import GUI.FileList.Resources.MapDB.GroundConfiguration.GroundConfigurationFileList;
import GUI.FileList.Resources.MapDB.PlaceObject.PlacementObjectManagerListGUI;
import ResourceManagers.MapDatabaseManager.MapDataBaseManager;

@SuppressWarnings("serial")
public class MapDatabaseManagerFileList extends CollapseableFileList
{
	MapDataBaseManager file;
	public MapDatabaseManagerFileList(MapDataBaseManager file, int padding) 
	{
		this.padding = padding;
		this.file = file;
		super.file = file;
		initializeAll();
	}
	protected void initializeAll()
	{
		System.out.print("Opening Map DB Package File: ");
		fileTypes = new FileNameExtensionFilter("Map DB Package File", "pac");
		initializeListGUI("Map Database Manager");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	protected void addActions()
	{
		addExportAction();
		addMouseListener();
		add(actions);
		update();
	}
	protected void initializeInfoGUI() 
	{
		//TODO
		//this.infoGUI = new CharacterDataBaseInfoGUI((CharacterDataBaseManager)file);
	}
	public void initializeSubGUI()  
	{
		subEntries.add(new BuildingManagerFileList(file.getBuildings(), this));
		subEntries.add(new GroundConfigurationFileList(file.getGroundConfiguration(), this));
		subEntries.add(new PlacementObjectManagerListGUI(file.getPlacementObjects(), this));
		subEntries.add(new CollisionAttributeManagerFileList(file.getCollisionAttributes(), this));
		subEntries.add(new AreaDataManagerFileList(file.getAreaPlans(), this));
	}
}
