package GUI.FileList.Resources.MissionDB.Definitions.Attacks;

import GUI.FileInfo.MissionDataBase.Definition.Attacks.MobAttackInfoGUI;
import GUI.FileList.CollapseableFileList;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackCol;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackInfo;
import bFM.Settings;

class MobAttackListGUI extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -6230692718491981233L;
	MobAttacksListGUI parent;
	
	MobAttackInfo Attack;
	
	public MobAttackListGUI(MobAttackInfo file, MobAttacksListGUI parent)
	{
		this.parent = parent;
		this.file = file;
		Attack = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		initializeAll();
	}
	public void initializeSubGUI()
	{
		for(MobAttackCol AttackCol : Attack.getCollisions())
		{
			subEntries.add(new MobAttackColListGUI(AttackCol, this));
		}
	}
	protected void initializeAll()
	{
		initializeListGUI("Attack: " + Attack.getAttackCode());
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI()
	{
		infoGUI = new MobAttackInfoGUI(Attack);
	}
	protected void addActions()
	{
		addChildAction("Add Collision", Attack.getCollisions(), MobAttackCol::new, MobAttackColListGUI::new);
		addDeleteAction("Delete Attack", parent, parent.Attacks.getAttacks());
		addMoveUpAction(parent, parent.Attacks.getAttacks());
		addMoveDownAction(parent, parent.Attacks.getAttacks());
		add(actions);
		addMouseListener();
	}
	public void update()
	{
		fileName.setText("Attack: " + Attack.getAttackCode());
		super.update();
	}
}