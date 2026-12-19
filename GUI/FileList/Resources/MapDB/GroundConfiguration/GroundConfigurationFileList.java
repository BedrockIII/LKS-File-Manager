package GUI.FileList.Resources.MapDB.GroundConfiguration;

import GUI.FileInfo.MapDataBase.GroundMemoryAssignmentInfoGUI;
import GUI.FileList.FileList;
import GUI.FileList.Resources.MapDB.MapDatabaseManagerFileList;
import ResourceManagers.MapDatabaseManager.GroundConfiguration.GroundMemoryAssignmentManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class GroundConfigurationFileList extends FileList
{
	GroundMemoryAssignmentManager file;
	MapDatabaseManagerFileList parent;
	public GroundConfigurationFileList(GroundMemoryAssignmentManager entry, MapDatabaseManagerFileList parent)
	{
		padding = parent.getPadding() + Settings.indentSize;
		this.file = entry;
		super.file = entry;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Ground Memory Assignment Manager");
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		setInfoGUI(new GroundMemoryAssignmentInfoGUI(file));
	}
	protected void addActions() 
	{
		add(actions);
		addMouseListener();
	}
}