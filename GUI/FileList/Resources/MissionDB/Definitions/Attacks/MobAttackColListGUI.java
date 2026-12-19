package GUI.FileList.Resources.MissionDB.Definitions.Attacks;

import GUI.FileInfo.MissionDataBase.Definition.Attacks.AttackCollisionInfoGUI;
import GUI.FileList.FileList;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackCol;
import bFM.Settings;

public class MobAttackColListGUI extends FileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -2755270090143451341L;
	MobAttackCol Collision;
	MobAttackListGUI parent;
	public MobAttackColListGUI(MobAttackCol file, MobAttackListGUI parent)
	{
		this.parent = parent;
		this.file = file;
		Collision = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		initializeAll();
	}
	protected void initializeAll()
	{
		initializeListGUI("Bone: " + Collision.getName());
		addActions();
	}
	protected void initializeInfoGUI()
	{
		infoGUI = new AttackCollisionInfoGUI(Collision, this);
	}
	protected void addActions()
	{
		addDeleteAction("Delete Collision", parent, parent.Attack.getCollisions());
		addMoveUpAction(parent, parent.Attack.getCollisions());
		addMoveDownAction(parent, parent.Attack.getCollisions());
		add(actions);
		addMouseListener();
	}
	public void update()
	{
		fileName.setText("Bone: " + Collision.getName());
		super.update();
	}
	public void setInfoGUIToAttackElementByID()
	{
		parent.parent.parent.setInfoGUIToAttackElementByID(Collision.getAttackElementID());
	}
}