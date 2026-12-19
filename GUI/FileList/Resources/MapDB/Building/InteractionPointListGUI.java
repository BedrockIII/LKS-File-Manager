package GUI.FileList.Resources.MapDB.Building;

import GUI.FileInfo.MapDataBase.Buildings.InteractionPointInfoGUI;
import GUI.FileList.FileList;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPoint;
import bFM.Settings;

@SuppressWarnings("serial")
public class InteractionPointListGUI extends FileList
{
	InteractionPoint file;
	InteractionPointListListGUI parent;
	public InteractionPointListGUI(InteractionPoint object, InteractionPointListListGUI parent)
	{
		padding = parent.getPadding() + Settings.indentSize;
		this.file = object;
		super.file = object;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Interaction Point");
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		setInfoGUI(new InteractionPointInfoGUI(file));
	}
	protected void addActions() 
	{
		addDeleteAction("Delete Point", parent, parent.file.getPoints());
		addMoveUpAction(parent, parent.file.getPoints());
		addMoveDownAction(parent, parent.file.getPoints());
		add(actions);
		addMouseListener();
	}
}