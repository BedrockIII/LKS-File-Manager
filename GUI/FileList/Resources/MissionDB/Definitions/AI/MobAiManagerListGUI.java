package GUI.FileList.Resources.MissionDB.Definitions.AI;

import GUI.FileInfo.MissionDataBase.Definition.AI.AiManagerInfoGUI;
import GUI.FileInfo.MissionDataBase.Definition.Attacks.AttacksInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.MissionDB.Definitions.MODefinitionListGUI;
import GUI.FileList.SystemData.AnimalBook.AnimalGUI;
import ResourceManagers.MSDBManager.Definition.AI.MobAi;
import ResourceManagers.MSDBManager.Definition.AI.MobAiManager;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackInfo;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackManager;
import SystemDataManagers.MenuDB.Books.AnimalBook.AnimalEntry;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("unused")
public class MobAiManagerListGUI extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5033204471168833590L;
	MODefinitionListGUI parent;
	MobAiManager AiManager;
	public MobAiManagerListGUI(MobAiManager file, int padding,
			MODefinitionListGUI parent)
	{
		this.parent = parent;
		this.file = file;
		AiManager = file;
		this.padding = padding;
		initializeAll();
	}
	public void initializeSubGUI()
	{
		for(MobAi Attack : AiManager.getAI())
		{
			subEntries.add(new MobAiListGUI(Attack, this));
		}
	}
	protected void initializeAll()
	{
		initializeListGUI("Mission Object AIs");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI()
	{
		infoGUI = new AiManagerInfoGUI(AiManager);
	}
	protected void addActions()
	{
		addChildAction("Add AI", AiManager.getAI(), MobAi::new, MobAiListGUI::new);
		addReplaceRawAction();
		addExportAsCSVAction();
		addExportAction();
		addExpandAllAction();
		addCollapseAllAction();
		add(actions);
		addMouseListener();
	}
	private void addReplaceRawAction()
	{
		actions.add(GUIUtils.createImportAction("Replace AI from raw MOB_24_AI.lst file", "Mission Object AI Binary File", "bin", AiManager::setData, this));
	}
	private void addExportAsCSVAction()
	{
		actions.add(GUIUtils.createExportAction("Export As CSV", "Ai.csv", "CSV FIle", AiManager::toCSV));
	}
}