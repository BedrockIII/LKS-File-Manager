package GUI.FileInfo.MissionDataBase.Definition.Attacks;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JTextField;

import GUI.CollapseablePanel;
import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackInfo;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class MobAttackInfoGUI extends GenericFileInfoGUI 
{
	MobAttackInfo object = null;
	CollapseablePanel PlacementInfo;
	JTextField AnimationName;
	JTextField DisplayName;
	JTextField attackCode;
	JTextField num0;
	JTextField num1;
	JTextField num2;
	JTextField num3;
	JTextField num4;
	JTextField num5;
	JTextField num6;
	JTextField num7;
	JTextField num8;
	JTextField num9;
	JTextField num10;
	JTextField num11;
	JTextField num16;
	JTextField num18;
	JTextField num20;
	JTextField num21;
	JTextField num17;
	JTextField num19;
	public MobAttackInfoGUI(MobAttackInfo data) 
	{
		object = data;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		attackCode = GUIUtils.createUpdatingIntTextField(object.getAttackCode(), object::setAttackCode);
		AnimationName = GUIUtils.createStringTextField(object.getAnimationName(), object::setAnimationName);
		DisplayName = GUIUtils.createStringTextField(object.getWindUpAnimationName(), object::setWindUpAnimationName);
		num0 = GUIUtils.createFloatTextField(object.getNum0(), object::setNum0);
		num1 = GUIUtils.createFloatTextField(object.getNum1(), object::setNum1);
		num2 = GUIUtils.createFloatTextField(object.getNum2(), object::setNum2);
		num3 = GUIUtils.createFloatTextField(object.getNum3(), object::setNum3);
		num4 = GUIUtils.createFloatTextField(object.getNum4(), object::setNum4);
		num5 = GUIUtils.createFloatTextField(object.getNum5(), object::setNum5);
		num6 = GUIUtils.createFloatTextField(object.getNum6(), object::setNum6);
		num7 = GUIUtils.createFloatTextField(object.getNum7(), object::setNum7);
		num8 = GUIUtils.createFloatTextField(object.getNum8(), object::setNum8);
		num9 = GUIUtils.createFloatTextField(object.getNum9(), object::setNum9);
		num10 = GUIUtils.createFloatTextField(object.getNum10(), object::setNum10);
		num11 = GUIUtils.createFloatTextField(object.getNum11(), object::setNum11);
		num16 = GUIUtils.createIntTextField(object.getNum16(), object::setNum16);
		num18 = GUIUtils.createIntTextField(object.getNum18(), object::setNum18);
		num20 = GUIUtils.createIntTextField(object.getNum20(), object::setNum20);
		num17 = GUIUtils.createIntTextField(object.getNum17(), object::setNum17);
		num19 = GUIUtils.createIntTextField(object.getNum19(), object::setNum19);
		num21 = GUIUtils.createIntTextField(object.getNum21(), object::setNum21);
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(new LabeledInputBox("Attack ID: ",  attackCode), layout);
		add(new LabeledInputBox("Wind Up Animation Name: ",  DisplayName), layout);
		add(new LabeledInputBox("Attack Animation Name: ",  AnimationName), layout);
		add(new LabeledInputBox("Number 0 : ",  num0), layout);
		add(new LabeledInputBox("Number 1: ",  num1), layout);
		add(new LabeledInputBox("Number 2: ",  num2), layout);
		add(new LabeledInputBox("Number 3: ",  num3), layout);
		add(new LabeledInputBox("Number 4: ",  num4), layout);
		add(new LabeledInputBox("Number 5: ",  num5), layout);
		add(new LabeledInputBox("Number 6: ",  num6), layout);
		add(new LabeledInputBox("Number 7: ",  num7), layout);
		add(new LabeledInputBox("Number 8: ",  num8), layout);
		add(new LabeledInputBox("Number 9: ",  num9), layout);
		add(new LabeledInputBox("Number 10: ",  num10), layout);
		add(new LabeledInputBox("Number 11: ",  num11), layout);
		add(new LabeledInputBox("Number 16: ",  num16), layout);
		add(new LabeledInputBox("Number 17: ",  num17), layout);
		add(new LabeledInputBox("Number 18: ",  num18), layout);
		add(new LabeledInputBox("Number 19: ",  num19), layout);
		add(new LabeledInputBox("Number 20: ",  num20), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Number 21: ",  num21), layout);
	}
}