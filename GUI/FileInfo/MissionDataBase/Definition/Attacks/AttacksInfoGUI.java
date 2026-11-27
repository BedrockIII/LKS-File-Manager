package GUI.FileInfo.MissionDataBase.Definition.Attacks;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class AttacksInfoGUI extends GenericFileInfoGUI 
{
	MobAttackManager object = null;
	JLabel attackCount;
	JLabel elementCount;
	public AttacksInfoGUI(MobAttackManager attacks) 
	{
		object = attacks;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		attackCount = new JLabel("" + object.getAttacks().size());
		elementCount = new JLabel("" + object.getElements().size());
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(new LabeledInputBox("Attack Count: ",  attackCount), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Element Count: ",  elementCount), layout);
	}
	public void update()
	{
		attackCount.setText("" + object.getAttacks().size());
		elementCount.setText("" + object.getElements().size());
		super.update();
	}
}