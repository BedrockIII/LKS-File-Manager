package GUI.FileList.Resources.MissionDB.Definitions.Attacks;

import GUI.FileInfo.MissionDataBase.Definition.Attacks.AttacksInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.MissionDB.Definitions.MODefinitionListGUI;
import GUI.FileList.SystemData.AnimalBook.AnimalGUI;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackInfo;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackManager;
import SystemDataManagers.MenuDB.Books.AnimalBook.AnimalEntry;
import bFM.GUIUtils;
import bFM.Nameable;
import bFM.Settings;

@SuppressWarnings("unused")
public class MobAttacksListGUI extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5033204471168833590L;
	MODefinitionListGUI parent;
	MobAttackManager Attacks;
	public MobAttacksListGUI(MobAttackManager file, int padding,
			MODefinitionListGUI parent)
	{
		this.parent = parent;
		this.file = file;
		Attacks = file;
		this.padding = padding;
		initializeAll();
	}
	public void initializeSubGUI()
	{
		for(MobAttackInfo Attack : Attacks.getAttacks())
		{
			subEntries.add(new MobAttackListGUI(Attack, this));
		}
	}
	protected void initializeAll()
	{
		initializeListGUI("Mission Object Attacks");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI()
	{
		infoGUI = new AttacksInfoGUI(Attacks);
	}
	protected void addActions()
	{
		addChildAction("Add Attack", Attacks.getAttacks(), MobAttackInfo::new, MobAttackListGUI::new);
		addExportAsCSVAction();
		addExpandAllAction();
		addCollapseAllAction();
		add(actions);
		addMouseListener();
	}
	private void addExportAsCSVAction()
	{
		actions.add(GUIUtils.createExportAction("Export As CSV", "Attacks.csv", "CSV FIle", Attacks::toAttackCSV));
	}
}