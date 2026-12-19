package GUI.FileList.Resources.MapDB.CollisionAttribute;

import GUI.FileInfo.MapDataBase.CollisionAttributes.CollisionAttributeManagerInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.MapDB.MapDatabaseManagerFileList;
import ResourceManagers.MapDatabaseManager.CollisionAttributes.CollisionAttribute;
import ResourceManagers.MapDatabaseManager.CollisionAttributes.CollisionAttributeManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class CollisionAttributeManagerFileList extends CollapseableFileList
{
	MapDatabaseManagerFileList parent;
	CollisionAttributeManager manager;
	public CollisionAttributeManagerFileList(CollisionAttributeManager file, MapDatabaseManagerFileList parent) 
	{
		this.parent = parent;
		manager = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		this.file = file;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Collision Attribute Manager");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	public void initializeSubGUI()
	{
		subEntries.removeAll(subEntries);
		for(CollisionAttribute object : manager.getAttributes())
		{
			subEntries.add(new CollisionAttributeListGUI(object, this));
		}
	}
	protected void initializeInfoGUI()
	{
		infoGUI = new CollisionAttributeManagerInfoGUI(manager);
	}
	protected void addActions() 
	{
		addExportAction();
		addChildAction("Add Collision Attribute", manager.getAttributes(), CollisionAttribute::new, CollisionAttributeListGUI::new);
		add(actions);
		addMouseListener();
	}
}
