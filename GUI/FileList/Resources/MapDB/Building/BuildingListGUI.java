package GUI.FileList.Resources.MapDB.Building;

import GUI.FileList.CollapseableFileList;
import ResourceManagers.MapDatabaseManager.Building.Building;
import ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement.ExteriorPlacement;
import bFM.Settings;

@SuppressWarnings("serial")
public class BuildingListGUI extends CollapseableFileList
{
	BuildingManagerFileList parent;
	Building manager;
	public BuildingListGUI(Building file, BuildingManagerFileList parent) 
	{
		this.parent = parent;
		manager = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		this.file = file;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI( manager.resource.getName());
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	public void initializeSubGUI()
	{
		//TODO:
		//Interaction Points
		subEntries.removeAll(subEntries);
		if(manager.InteractionPoint != null)
		{
			subEntries.add(new InteractionPointGroupListGUI(manager.InteractionPoint, this));
		}
		if(manager.Navigation != null)
		{
			subEntries.add(new NavigationListGUI(manager.Navigation, this));
		}
		for(ExteriorPlacement object : manager.Placements)
		{
			subEntries.add(new PlacementListGUI(object, this));
		}
		
	}
	protected void initializeInfoGUI()
	{
		//TODO
		//infoGUI = new MovieBookManagerInfoGUI(manager);
	}
	protected void addActions() 
	{
		addExportAction();
		addChildAction("Add Placement", manager.Placements, ExteriorPlacement::new, PlacementListGUI::new);
		add(actions);
		addMouseListener();
	}
}
