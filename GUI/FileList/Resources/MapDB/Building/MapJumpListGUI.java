package GUI.FileList.Resources.MapDB.Building;

import GUI.FileList.FileList;
import ResourceManagers.MapDatabaseManager.Building.BuildingResource.MapJump;
import bFM.Settings;

@SuppressWarnings("serial")
public class MapJumpListGUI extends FileList
{
	MapJump file;
	MapJumpManagerListGUI parent;
	public MapJumpListGUI(MapJump object, MapJumpManagerListGUI parent)
	{
		padding = parent.getPadding() + Settings.indentSize;
		this.file = object;
		super.file = object;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Map Jump");
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		//TODO
		//infoGUI = new MovieInfoGUI(file);
	}
	protected void addActions() 
	{
		addDeleteAction("Delete Placement", parent, parent.MapJumps);
		addMoveUpAction(parent, parent.MapJumps);
		addMoveDownAction(parent, parent.MapJumps);
		add(actions);
		addMouseListener();
	}
}