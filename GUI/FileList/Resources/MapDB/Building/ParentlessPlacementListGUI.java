package GUI.FileList.Resources.MapDB.Building;

import GUI.FileInfo.MapDataBase.Buildings.ExteriorPlacementInfoGUI;
import GUI.FileList.FileList;
import ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement.ExteriorPlacement;
import bFM.Settings;

@SuppressWarnings("serial")
public class ParentlessPlacementListGUI extends FileList
{
	ExteriorPlacement file;
	PlacementType0ListGUI parent;
	public ParentlessPlacementListGUI(ExteriorPlacement entry, PlacementType0ListGUI parent)
	{
		padding = parent.getPadding() + Settings.indentSize;
		this.file = entry;
		super.file = entry;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Placement: " + file.getPlaceCode());
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		setInfoGUI(new ExteriorPlacementInfoGUI(file));
	}
	protected void addActions() 
	{
		addDeleteAction("Delete Placement", parent, parent.placements);
		addMoveUpAction(parent, parent.placements);
		addMoveDownAction(parent, parent.placements);
		add(actions);
		addMouseListener();
	}
	public void update()
	{
		fileName.setText("Placement: " + file.getPlaceCode());
		super.update();
	}
}