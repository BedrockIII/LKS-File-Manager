package GUI.FileList.Resources.MapDB.AreaData;

import GUI.FileInfo.MapDataBase.AreaPlans.AreaPlanInfoGUI;
import GUI.FileList.FileList;
import ResourceManagers.MapDatabaseManager.AreaPlan.AreaPlan;
import bFM.Settings;

@SuppressWarnings("serial")
public class AreaDataListGUI extends FileList
{
	AreaPlan file;
	AreaDataManagerFileList parent;
	public AreaDataListGUI(AreaPlan entry, AreaDataManagerFileList parent)
	{
		padding = parent.getPadding() + Settings.indentSize;
		this.file = entry;
		super.file = entry;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Area Plan: " + file.getIndex());
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new AreaPlanInfoGUI(file);
	}
	protected void addActions() 
	{
		addDeleteAction("Delete Attribute", parent, parent.manager.getAreas());
		addMoveUpAction(parent, parent.manager.getAreas());
		addMoveDownAction(parent, parent.manager.getAreas());
		add(actions);
		addMouseListener();
	}
	public void update()
	{
		fileName.setText("Area Plan: " + file.getIndex());
		super.update();
	}
}