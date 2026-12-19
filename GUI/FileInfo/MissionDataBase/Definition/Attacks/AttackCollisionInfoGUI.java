package GUI.FileInfo.MissionDataBase.Definition.Attacks;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JLabel;
import javax.swing.JTextField;

import GUI.CollapseablePanel;
import GUI.LabeledInputBox;
import GUI.FileInfo.ButtonedInfoBox;
import GUI.FileInfo.GenericFileInfoGUI;
import GUI.FileList.Resources.MissionDB.Definitions.Attacks.MobAttackColListGUI;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackCol;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class AttackCollisionInfoGUI extends GenericFileInfoGUI 
{
	MobAttackColListGUI parent;
	MobAttackCol object = null;
	CollapseablePanel PlacementInfo;
	ButtonedInfoBox ElementLabel;
	JTextField ElementID; //TODO make this a button info
	JTextField name;
	JTextField num1;
	JTextField num2;
	JTextField num3;
	JTextField num4;
	JTextField num5;
	public AttackCollisionInfoGUI(MobAttackCol data, MobAttackColListGUI parent) 
	{
		this.parent = parent;
		object = data;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		name = GUIUtils.createNameTextField(object.getName(), object::setName);
		ElementID = GUIUtils.createIntTextField(object.getAttackElementID(), object::setAttackElementID);
		ElementLabel = new ButtonedInfoBox(this::selectAttackElementButton, new JLabel("Element ID: "), ElementID);
		num1 = GUIUtils.createIntTextField(object.getNum1(), object::setNum1);
		num2 = GUIUtils.createFloatTextField(object.getNum2(), object::setNum2);
		num3 = GUIUtils.createFloatTextField(object.getNum3(), object::setNum3);
		num4 = GUIUtils.createFloatTextField(object.getNum4(), object::setNum4);
		num5 = GUIUtils.createFloatTextField(object.getNum5(), object::setNum5);
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(ElementLabel, layout);
		add(new LabeledInputBox("Reference Bone: ",  name), layout);
		add(new LabeledInputBox("Number 1: ",  num1), layout);
		add(new LabeledInputBox("Number 2: ",  num2), layout);
		add(new LabeledInputBox("Number 3: ",  num3), layout);
		add(new LabeledInputBox("Duration: ",  num4), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Collision Sphere Radius: ",  num5), layout);
	}
	private void selectAttackElementButton()
	{
		parent.setInfoGUIToAttackElementByID();
	}
}