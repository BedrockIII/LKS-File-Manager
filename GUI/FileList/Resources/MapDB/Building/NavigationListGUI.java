package GUI.FileList.Resources.MapDB.Building;

import GUI.FileList.FileList;
import ResourceManagers.MapDatabaseManager.Building.Navigation.BuildingNavigation;
import bFM.Settings;

@SuppressWarnings("serial")
public class NavigationListGUI extends FileList
{
	BuildingNavigation file;
	BuildingListGUI parent;
	public NavigationListGUI(BuildingNavigation entry, BuildingListGUI parent)
	{
		padding = parent.getPadding() + Settings.indentSize;
		this.file = entry;
		super.file = entry;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Navigation Data (Maybe)");
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		//TODO
		//infoGUI = new MovieInfoGUI(file);
	}
	protected void addActions() 
	{
		//Add and remove are both to be done by the building.
		add(actions);
		addMouseListener();
	}
}