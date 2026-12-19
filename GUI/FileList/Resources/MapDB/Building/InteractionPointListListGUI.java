package GUI.FileList.Resources.MapDB.Building;

import GUI.FileInfo.MapDataBase.Buildings.InteractionPointListInfoGUI;
import GUI.FileList.CollapseableFileList;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPoint;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPointList;
import bFM.Settings;

@SuppressWarnings("serial")
public class InteractionPointListListGUI extends CollapseableFileList
{
	InteractionPointList file;
	InteractionPointGroupListGUI parent;
	public InteractionPointListListGUI(InteractionPointList object, InteractionPointGroupListGUI parent)
	{
		padding = parent.getPadding() + Settings.indentSize;
		this.file = object;
		super.file = object;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("List "+ file.getIndex());
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI() 
	{
		setInfoGUI(new InteractionPointListInfoGUI(file));
	}
	protected void addActions() 
	{
		addDeleteAction("Delete List", parent, parent.file.getLists());
		addMoveUpAction(parent, parent.file.getLists());
		addMoveDownAction(parent, parent.file.getLists());
		addChildAction("Add Point", file.getPoints(), InteractionPoint::new, InteractionPointListGUI::new);
		add(actions);
		addMouseListener();
	}
	public void initializeSubGUI()
	{
		subEntries.removeAll(subEntries);
		for(InteractionPoint object : file.getPoints())
		{
			subEntries.add(new InteractionPointListGUI(object, this));
		}
	}
	public void update()
	{
		fileName.setText("List "+ file.getIndex());
		super.update();
	}
}