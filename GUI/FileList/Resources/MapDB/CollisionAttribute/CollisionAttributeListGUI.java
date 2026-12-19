package GUI.FileList.Resources.MapDB.CollisionAttribute;

import GUI.FileInfo.MapDataBase.CollisionAttributes.CollisionAttributeInfoGUI;
import GUI.FileList.FileList;
import ResourceManagers.MapDatabaseManager.CollisionAttributes.CollisionAttribute;
import bFM.Settings;

@SuppressWarnings("serial")
public class CollisionAttributeListGUI extends FileList
{
	CollisionAttribute file;
	CollisionAttributeManagerFileList parent;
	public CollisionAttributeListGUI(CollisionAttribute entry, CollisionAttributeManagerFileList parent)
	{
		padding = parent.getPadding() + Settings.indentSize;
		this.file = entry;
		super.file = entry;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Collision Attribute: \"" + file.getName() + "\"");
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new CollisionAttributeInfoGUI(file);
	}
	protected void addActions() 
	{
		addDeleteAction("Delete Attribute", parent, parent.manager.getAttributes());
		addMoveUpAction(parent, parent.manager.getAttributes());
		addMoveDownAction(parent, parent.manager.getAttributes());
		add(actions);
		addMouseListener();
	}
	public void update()
	{
		fileName.setText("Collision Attribute: \"" + file.getName() + "\"");
		super.update();
	}
}