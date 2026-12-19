package GUI.FileList.Resources.MapDB.AreaData;

import GUI.FileInfo.MapDataBase.AreaPlans.AreaPlanManagerInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.MapDB.MapDatabaseManagerFileList;
import ResourceManagers.MapDatabaseManager.AreaPlan.AreaPlan;
import ResourceManagers.MapDatabaseManager.AreaPlan.AreaPlanManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class AreaDataManagerFileList extends CollapseableFileList
{
	MapDatabaseManagerFileList parent;
	AreaPlanManager manager;
	public AreaDataManagerFileList(AreaPlanManager file, MapDatabaseManagerFileList parent) 
	{
		this.parent = parent;
		manager = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		this.file = file;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Area Data Manager");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	public void initializeSubGUI()
	{
		subEntries.removeAll(subEntries);
		for(AreaPlan object : manager.getAreas())
		{
			subEntries.add(new AreaDataListGUI(object, this));
		}
	}
	protected void initializeInfoGUI()
	{
		infoGUI = new AreaPlanManagerInfoGUI(manager);
	}
	protected void addActions() 
	{
		addExportAction();
		addChildAction("Add Area Plan", manager.getAreas(), AreaPlan::new, AreaDataListGUI::new);
		add(actions);
		addMouseListener();
	}
}
