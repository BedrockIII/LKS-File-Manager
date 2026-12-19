package GUI.FileList.Resources.MissionDB.Definitions.Elements;

import GUI.FileInfo.MissionDataBase.Definition.Attacks.MobAttackElementInfoGUI;
import GUI.FileList.FileList;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackElem;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackElem.AttackElementalEffect;
import bFM.Settings;

class MobAttackElementListGUI extends FileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -6230692718491981233L;
	MobAttackElementsListGUI parent;
	
	MobAttackElem Attack;
	
	public MobAttackElementListGUI(MobAttackElem file, MobAttackElementsListGUI parent)
	{
		this.parent = parent;
		this.file = file;
		Attack = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		initializeAll();
	}
	protected void initializeAll()
	{
		initializeListGUI("Attack Element: " + Attack.getElementID());
		addActions();
	}
	protected void initializeInfoGUI()
	{
		infoGUI = new MobAttackElementInfoGUI(Attack);
	}
	protected void addActions()
	{
		addDeleteAction("Delete Element", parent, parent.Attacks.getElements());
		addMoveUpAction(parent, parent.Attacks.getElements());
		addMoveDownAction(parent, parent.Attacks.getElements());
		add(actions);
		addMouseListener();
	}
	public void update()
	{
		fileName.setText("Attack Element: " + Attack.getElementID());
		super.update();
	}
	public String getSearchName()
	{
		return fileName.getText() + " " + Attack.getSoundEffect() + " "
	+ AttackElementalEffect.getAttackElementalEffect(Attack.getElementalType());
	}
}