package GUI.FileList.Resources.MapDB.Building;

import java.util.ArrayList;

import GUI.FileInfo.MapDataBase.Buildings.MapJumpManagerInfoGUI;
import GUI.FileList.CollapseableFileList;
import ResourceManagers.MapDatabaseManager.Building.BuildingResource.MapJump;
import bFM.Settings;

@SuppressWarnings("serial")
public class MapJumpManagerListGUI extends CollapseableFileList
{
	ArrayList<MapJump> MapJumps;
	BuildingManagerFileList parent;
	public MapJumpManagerListGUI(ArrayList<MapJump> MapJumps, BuildingManagerFileList parent) 
	{
		this.parent = parent;
		this.MapJumps = MapJumps;
		this.padding = parent.getPadding() + Settings.indentSize;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Interior-Exterior Connections");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	public void initializeSubGUI()
	{
		subEntries.removeAll(subEntries);
		for(MapJump object : MapJumps)
		{
			subEntries.add(new MapJumpListGUI(object, this));
		}
	}
	protected void initializeInfoGUI()
	{
		setInfoGUI(new MapJumpManagerInfoGUI(MapJumps));
	}
	protected void addActions() 
	{
		addExportAction();
		addChildAction("Add Connection", MapJumps, MapJump::new, MapJumpListGUI::new);
		add(actions);
		addMouseListener();
	}
}
