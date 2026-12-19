package GUI.FileList.Resources.MissionDB.Definitions.Elements;

import GUI.GUI;
import GUI.FileInfo.MissionDataBase.Definition.Attacks.AttacksInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.FileList;
import GUI.FileList.Resources.MissionDB.Definitions.MODefinitionListGUI;
import GUI.FileList.SystemData.AnimalBook.AnimalGUI;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackElem;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackInfo;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackManager;
import SystemDataManagers.MenuDB.Books.AnimalBook.AnimalEntry;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("unused")
public class MobAttackElementsListGUI extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5033204471168833590L;
	MODefinitionListGUI parent;
	MobAttackManager Attacks;
	public MobAttackElementsListGUI(MobAttackManager file, int padding,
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
		for(MobAttackElem Element : Attacks.getElements())
		{
			subEntries.add(new MobAttackElementListGUI(Element, this));
		}
	}
	protected void initializeAll()
	{
		initializeListGUI("Mission Object Attack Elements");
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
		addChildAction("Add Element", Attacks.getElements(), MobAttackElem::new, MobAttackElementListGUI::new);
		addExportAsCSVAction();
		addExpandAllAction();
		addCollapseAllAction();
		add(actions);
		addMouseListener();
	}
	public void setInfoGUIToAttackElementByID(int AttackElementID)
	{
		for(FileList child : subEntries)
		{
			if(child instanceof MobAttackElementListGUI)
			{
				if(((MobAttackElementListGUI) child).Attack.getElementID() == AttackElementID)
				{
					GUI.setFileInfo(child.getInfoGUI());
				}
			}
		}
	}
	private void addExportAsCSVAction()
	{
		actions.add(GUIUtils.createExportAction("Export As CSV", "Elements.csv", "CSV FIle", Attacks::toElementCSV));
	}
}