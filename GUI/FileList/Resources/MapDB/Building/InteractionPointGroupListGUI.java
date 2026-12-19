package GUI.FileList.Resources.MapDB.Building;

import GUI.FileInfo.MapDataBase.Buildings.InteractionPointGroupInfoGUI;
import GUI.FileList.CollapseableFileList;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPointBuildingDefinition;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPointList;
import bFM.Settings;

@SuppressWarnings("serial")
public class InteractionPointGroupListGUI extends CollapseableFileList
{
	InteractionPointBuildingDefinition file;
	BuildingListGUI parent;
	public InteractionPointGroupListGUI(InteractionPointBuildingDefinition file, BuildingListGUI parent) 
	{
		this.parent = parent;
		this.file = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Interaction Points");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	public void initializeSubGUI()
	{
		subEntries.removeAll(subEntries);
		for(InteractionPointList object : file.getLists())
		{
			subEntries.add(new InteractionPointListListGUI(object, this));
		}
	}
	protected void initializeInfoGUI()
	{
		setInfoGUI(new InteractionPointGroupInfoGUI(file));
	}
	protected void addActions() 
	{
		//Add/Remove done by parent
		addExportAction();
		addChildAction("Add List", file.getLists(), InteractionPointList::new, InteractionPointListListGUI::new);
		add(actions);
		addMouseListener();
	}
}
