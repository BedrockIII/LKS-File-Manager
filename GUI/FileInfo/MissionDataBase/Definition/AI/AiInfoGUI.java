package GUI.FileInfo.MissionDataBase.Definition.AI;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JTextField;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MSDBManager.Definition.AI.MobAi;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class AiInfoGUI extends GenericFileInfoGUI 
{
	MobAi object = null;
	JTextField name;
	JTextField num0;
	JTextField num1;
	JTextField num2a;
	JTextField num2b;
	JTextField num3a;
	JTextField num3b;
	JTextField num4a;
	JTextField num4b;
	JTextField num5a;
	JTextField num5b;
	JTextField num6;
	JTextField num7;
	JTextField num8;
	JTextField aiId;
	public AiInfoGUI(MobAi data) 
	{
		object = data;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		name = GUIUtils.createNameTextField(object.getName(), object::setName);
		num0 = GUIUtils.createIntTextField(object.getNum0(), object::setNum0);
		num1 = GUIUtils.createIntTextField(object.getNum1(), object::setNum1);
		num2a = GUIUtils.createIntTextField(object.getNum2a(), object::setNum2a);
		num2b = GUIUtils.createIntTextField(object.getNum2b(), object::setNum2b);
		num3a = GUIUtils.createIntTextField(object.getNum3a(), object::setNum3a);
		num3b = GUIUtils.createIntTextField(object.getNum3b(), object::setNum3b);
		num4a = GUIUtils.createIntTextField(object.getNum4a(), object::setNum4a);
		num4b = GUIUtils.createIntTextField(object.getNum4b(), object::setNum4b);
		num5a = GUIUtils.createIntTextField(object.getNum5a(), object::setNum5a);
		num5b = GUIUtils.createIntTextField(object.getNum5b(), object::setNum5b);
		num6 = GUIUtils.createIntTextField(object.getNum6(), object::setNum6);
		num7 = GUIUtils.createIntTextField(object.getNum7(), object::setNum7);
		num8 = GUIUtils.createIntTextField(object.getNum8(), object::setNum8);
		aiId = GUIUtils.createIntTextField(object.getAiId(), object::setAiId);
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(new LabeledInputBox("AI Name: ",  name), layout);
		add(new LabeledInputBox("AI ID: ",  aiId), layout);
		add(new LabeledInputBox("Number 0: ",  num0), layout);
		add(new LabeledInputBox("Number 1: ",  num1), layout);
		add(new LabeledInputBox("Number 2a: ",  num2a), layout);
		add(new LabeledInputBox("Number 2b: ",  num2b), layout);
		add(new LabeledInputBox("Number 3a: ",  num3a), layout);
		add(new LabeledInputBox("Number 3b: ",  num3b), layout);
		add(new LabeledInputBox("Number 4a: ",  num4a), layout);
		add(new LabeledInputBox("Number 4b: ",  num4b), layout);
		add(new LabeledInputBox("Number 5a: ",  num5a), layout);
		add(new LabeledInputBox("Number 5b: ",  num5b), layout);
		add(new LabeledInputBox("Number 6: ",  num6), layout);
		add(new LabeledInputBox("Number 7: ",  num7), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Number 8: ",  num8), layout);
	}
}