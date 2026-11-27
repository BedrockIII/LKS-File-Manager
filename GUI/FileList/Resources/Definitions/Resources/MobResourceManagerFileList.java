package GUI.FileList.Resources.Definitions.Resources;

import GUI.FileInfo.MissionDataBase.Definition.Attacks.AttacksInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.Definitions.MODefinitionListGUI;
import GUI.FileList.SystemData.AnimalBook.AnimalGUI;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackInfo;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackManager;
import ResourceManagers.MSDBManager.Definition.Resource.MobRes;
import ResourceManagers.MSDBManager.Definition.Resource.MobResourceManager;
import SystemDataManagers.MenuDB.Books.AnimalBook.AnimalEntry;
import bFM.GUIUtils;
import bFM.Nameable;
import bFM.Settings;

@SuppressWarnings("unused")
public class MobResourceManagerFileList extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5033204471168833590L;
	MODefinitionListGUI parent;
	MobResourceManager Resources;
	public MobResourceManagerFileList(MobResourceManager file, int padding,
			MODefinitionListGUI parent)
	{
		this.parent = parent;
		this.file = file;
		Resources = file;
		this.padding = padding;
		initializeAll();
	}
	public void initializeSubGUI()
	{
		for(MobRes Resource : Resources.getResources())
		{
			subEntries.add(new MobResourceFileList(Resource, this));
		}
	}
	protected void initializeAll()
	{
		initializeListGUI("Mission Object Resources");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI()
	{
		//TODO
		//infoGUI = new AttacksInfoGUI(Attacks);
	}
	protected void addActions()
	{
		addChildAction("Add Resource", Resources.getResources(), MobRes::new, MobResourceFileList::new);
		addExpandAllAction();
		addCollapseAllAction();
		add(actions);
		addMouseListener();
	}
}