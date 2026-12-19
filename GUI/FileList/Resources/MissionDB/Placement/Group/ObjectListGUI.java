package GUI.FileList.Resources.MissionDB.Placement.Group;

import javax.swing.JMenuItem;

import GUI.FileInfo.MissionDataBase.ObjectInfoGUI;
import GUI.FileList.FileList;
import ResourceManagers.MSDBManager.Placement.MobObject;
import bFM.Settings;

public class ObjectListGUI extends FileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -6187313124868220078L;
	MobObject data;
	GroupListGUI parent;
	JMenuItem moveUp = null;
	JMenuItem moveDown = null;
	public ObjectListGUI(MobObject file, GroupListGUI parent) 
	{
		this.parent = parent;
		data = file;
		this.file = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Mission Object");
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new ObjectInfoGUI(data, parent.parent.parent.parent.parent.MonsterDataPack, this);
	}
	protected void addActions() 
	{
		addMoveDownAction(parent, parent.data.getObjects());
		addMoveUpAction(parent, parent.data.getObjects());
		addDeleteAction("Delete Object", parent, parent.data.getObjects());
		add(actions);
		addMouseListener();
	}
	public void update()
	{
		fileName.setText(parent.parent.parent.parent.parent.MonsterDataPack.getModCodeByName(this.data.getModCode()));
		super.update();
	}
	public String getSearchName()
	{
		return super.getSearchName() + " " + data.getItemDrop();
	}
}