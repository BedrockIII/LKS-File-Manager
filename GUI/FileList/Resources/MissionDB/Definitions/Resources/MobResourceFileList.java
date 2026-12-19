package GUI.FileList.Resources.MissionDB.Definitions.Resources;

import GUI.FileList.CollapseableFileList;
import ResourceManagers.MSDBManager.Definition.Resource.MobMod;
import ResourceManagers.MSDBManager.Definition.Resource.MobRes;
import bFM.Settings;

class MobResourceFileList extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -6230692718491981233L;
	MobResourceManagerFileList parent;
	
	MobRes Resource;
	
	public MobResourceFileList(MobRes file, MobResourceManagerFileList parent)
	{
		this.parent = parent;
		this.file = file;
		Resource = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		initializeAll();
	}
	public void initializeSubGUI()
	{
		for(MobMod Definition : Resource.getModifications())
		{
			subEntries.add(new MobModificationFileList(Definition, this));
		}
	}
	protected void initializeAll()
	{
		initializeListGUI("Resource: " + Resource.getName());
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI()
	{//TODO
		//infoGUI = new MobAttackInfoGUI(Attack);
	}
	protected void addActions()
	{
		addChildAction("Add Collision", Resource.getModifications(), MobMod::new, MobModificationFileList::new);
		addDeleteAction("Delete Attack", parent, parent.Resources.getResources());
		addMoveUpAction(parent, parent.Resources.getResources());
		addMoveDownAction(parent, parent.Resources.getResources());
		add(actions);
		addMouseListener();
	}
	public void update()
	{
		fileName.setText("Resource: " + Resource.getName());
		super.update();
	}
}