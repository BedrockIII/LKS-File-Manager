package GUI.FileInfo.MapDataBase.AreaPlans;

import java.awt.GridBagConstraints;

import javax.swing.JTextField;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.AreaPlan.AreaPlan;
import bFM.Settings;

@SuppressWarnings("serial")
public class AreaPlanInfoGUI extends GenericFileInfoGUI
{
	AreaPlan file;
	JTextField index = null;
	JTextField num1 = null;
	JTextField num2 = null;
	JTextField num3 = null;
	JTextField num4 = null;
	JTextField num5 = null;
	JTextField num6 = null;
	JTextField num7 = null;
	JTextField num8 = null;
	public AreaPlanInfoGUI(AreaPlan file) 
	{
		this.file = file;
		makeGUI();
		addGUI();
	}
	private void addGUI() 
	{
		GridBagConstraints layout = Settings.getDefaultConstraints();
		removeAll();
		add(new LabeledInputBox("Name: ", index), layout);
		add(new LabeledInputBox("Number 1: ", num1), layout);
		add(new LabeledInputBox("Number 2: ", num2), layout);
		add(new LabeledInputBox("Number 3: ", num3), layout);
		add(new LabeledInputBox("Number 4: ", num4), layout);
		add(new LabeledInputBox("Number 5: ", num5), layout);
		add(new LabeledInputBox("Number 6: ", num6), layout);
		add(new LabeledInputBox("Number 7: ", num7), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Number 8: ", num8), layout);
	}
	private void makeGUI()
	{
		index = bFM.GUIUtils.createUpdatingIntTextField(file.getIndex(), file::setIndex);
		num1 = bFM.GUIUtils.createIntTextField(file.getNum1(), file::setNum1);
		num2 = bFM.GUIUtils.createIntTextField(file.getNum2(), file::setNum2);
		num3 = bFM.GUIUtils.createIntTextField(file.getNum3(), file::setNum3);
		num4 = bFM.GUIUtils.createIntTextField(file.getNum4(), file::setNum4);
		num5 = bFM.GUIUtils.createIntTextField(file.getNum5(), file::setNum5);
		num6 = bFM.GUIUtils.createIntTextField(file.getNum6(), file::setNum6);
		num7 = bFM.GUIUtils.createIntTextField(file.getNum7(), file::setNum7);
		num8 = bFM.GUIUtils.createIntTextField(file.getNum8(), file::setNum8);
	}
}
