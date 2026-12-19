package GUI.FileList.Resources.MapDB.PlaceObject;

import GUI.FileInfo.MapDataBase.PlacementObjects.PlacementObjectInfoGUI;
import GUI.FileList.FileList;
import ResourceManagers.MapDatabaseManager.PlaceObject.PlacementObject;
import bFM.Settings;

@SuppressWarnings("serial")
public class PlacementObjectListGUI extends FileList
{
	PlacementObject file;
	PlacementObjectManagerListGUI parent;
	public PlacementObjectListGUI(PlacementObject entry, PlacementObjectManagerListGUI parent)
	{
		padding = parent.getPadding() + Settings.indentSize;
		this.file = entry;
		super.file = entry;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Placement Object: \"" + file.getName() + "\"");
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		setInfoGUI(new PlacementObjectInfoGUI(file));
	}
	protected void addActions() 
	{
		addDeleteAction("Delete Placement", parent, parent.manager.getObjects());
		addMoveUpAction(parent, parent.manager.getObjects());
		addMoveDownAction(parent, parent.manager.getObjects());
		add(actions);
		addMouseListener();
	}
	public void update()
	{
		fileName.setText("Placement Object: \"" + file.getName() + "\"");
		super.update();
	}
}