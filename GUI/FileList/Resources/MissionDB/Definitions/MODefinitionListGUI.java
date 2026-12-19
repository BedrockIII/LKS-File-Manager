package GUI.FileList.Resources.MissionDB.Definitions;

import GUI.FileInfo.MissionDataBase.Definition.MobDefinitionsInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.MissionObjectDatabase;
import GUI.FileList.Resources.MissionDB.Definitions.AI.MobAiManagerListGUI;
import GUI.FileList.Resources.MissionDB.Definitions.Attacks.MobAttacksListGUI;
import GUI.FileList.Resources.MissionDB.Definitions.Elements.MobAttackElementsListGUI;
import GUI.FileList.Resources.MissionDB.Definitions.Resources.MobResourceManagerFileList;
import ResourceManagers.MSDBManager.Definition.MissionObjectDefinitionManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class MODefinitionListGUI extends CollapseableFileList
{
	MissionObjectDatabase parent;
	MissionObjectDefinitionManager Definitions;
	
	
	//Things
	MobResourceManagerFileList Resources;
	MobAttacksListGUI Attacks;
	MobAttackElementsListGUI Elements;
	MobAiManagerListGUI AiManager;
	public MODefinitionListGUI(MissionObjectDefinitionManager file, int padding, MissionObjectDatabase parent) 
	{
		this.parent = parent;
		this.file = file;
		Definitions = file;
		this.padding = padding;
		initializeAll();
	}
	public void initializeSubGUI()
	{
		// TODO Auto-generated method stub
		//Res
		//    Mod
		//DMG
		subEntries.removeAll(subEntries);
		Resources = new MobResourceManagerFileList(Definitions.getResources(), padding + Settings.indentSize, this);
		Attacks = new MobAttacksListGUI(Definitions.getAttacks(), padding + Settings.indentSize, this);
		Elements = new MobAttackElementsListGUI(Definitions.getAttacks(), padding + Settings.indentSize, this);
		AiManager = new MobAiManagerListGUI(Definitions.getAis(), padding + Settings.indentSize, this);
		subEntries.add(Resources);
		subEntries.add(Attacks);
		subEntries.add(Elements);
		subEntries.add(AiManager);
	}
	protected void initializeAll()
	{
		initializeListGUI("Mission Object Definitions");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI()
	{
		infoGUI = new MobDefinitionsInfoGUI(Definitions);
	}
	protected void addActions()
	{
		addExpandAllAction();
		addCollapseAllAction();
		add(actions);
		addMouseListener();
	}
	public void setInfoGUIToAttackElementByID(int AttackElementID)
	{
		Elements.setInfoGUIToAttackElementByID(AttackElementID);
	}
}
