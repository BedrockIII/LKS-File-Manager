package GUI.FileList.Resources.MapDB.Building;

import GUI.FileInfo.MapDataBase.Buildings.BuildingManagerInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.MapDB.MapDatabaseManagerFileList;
import ResourceManagers.MapDatabaseManager.Building.Building;
import ResourceManagers.MapDatabaseManager.Building.BuildingManager;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class BuildingManagerFileList extends CollapseableFileList
{
	BuildingManager manager;
	MapDatabaseManagerFileList parent;
	public BuildingManagerFileList(BuildingManager file, MapDatabaseManagerFileList parent) 
	{
		this.parent = parent;
		manager = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		this.file = file;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Building Manager");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	public void initializeSubGUI()
	{
		subEntries.removeAll(subEntries);
		subEntries.add(new MapJumpManagerListGUI(manager.getMapJumps(), this));
		subEntries.add(new PlacementType0ListGUI(manager.getParentlessPlacements(), this));
		for(Building object : manager.getBuildings())
		{
			subEntries.add(new BuildingListGUI(object, this));
		}
	}
	protected void initializeInfoGUI()
	{
		setInfoGUI(new BuildingManagerInfoGUI(manager));
	}
	protected void addActions() 
	{
		addExportAction();
		addChildAction("Add Building", manager.getBuildings(), Building::new, BuildingListGUI::new);
		addExportTranslationsAction();
		addImportTranslationsAction();
		add(actions);
		addMouseListener();
	}
	private void addExportTranslationsAction()
	{
		actions.add(GUIUtils.createExportAction("Export Translation Data", "Map Building Database " + Settings.getLanguage() + ".lng", "Bedrock's LKS Translation Format", manager::toLng));
	}
	private void addImportTranslationsAction()
	{
		actions.add(GUIUtils.createImportLngAction("Translate From Language File", "Bedrock's LKS Translation Format", manager::importLng, this));
	}
}
