package GUI.FileList.Resources.MapDB.Building;

import java.util.ArrayList;

import GUI.FileInfo.MapDataBase.Buildings.ExteriorPlacementManagerInfoGUI;
import GUI.FileList.CollapseableFileList;
import ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement.ExteriorPlacement;
import bFM.Settings;

@SuppressWarnings("serial")
public class PlacementType0ListGUI extends CollapseableFileList
{
	ArrayList<ExteriorPlacement> placements;
	BuildingManagerFileList parent;
	public PlacementType0ListGUI(ArrayList<ExteriorPlacement> placements, BuildingManagerFileList parent) 
	{
		this.parent = parent;
		this.placements = placements;
		this.padding = parent.getPadding() + Settings.indentSize;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Parentless Placements");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	public void initializeSubGUI()
	{
		subEntries.removeAll(subEntries);
		for(ExteriorPlacement object : placements)
		{
			subEntries.add(new ParentlessPlacementListGUI(object, this));
		}
	}
	protected void initializeInfoGUI()
	{
		setInfoGUI(new ExteriorPlacementManagerInfoGUI(placements));
	}
	protected void addActions() 
	{
		addExportAction();
		addChildAction("Add Placement", placements, ExteriorPlacement::new, ParentlessPlacementListGUI::new);
		add(actions);
		addMouseListener();
	}
}
