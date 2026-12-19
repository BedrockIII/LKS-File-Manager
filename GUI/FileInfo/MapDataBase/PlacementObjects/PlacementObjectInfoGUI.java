package GUI.FileInfo.MapDataBase.PlacementObjects;

import java.awt.GridBagConstraints;

import javax.swing.JTextField;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.PlaceObject.PlacementObject;
import bFM.Settings;

@SuppressWarnings("serial")
public class PlacementObjectInfoGUI extends GenericFileInfoGUI
{
	PlacementObject file;
	JTextField Name = null;
	JTextField FilePath = null;
	JTextField num1 = null;
	JTextField num1b = null;
	JTextField num1c = null;
	JTextField num2 = null;
	JTextField num3 = null;
	JTextField num4 = null;
	JTextField num5 = null;
	public PlacementObjectInfoGUI(PlacementObject file) 
	{
		this.file = file;
		makeGUI();
		addGUI();
	}
	private void addGUI() 
	{
		GridBagConstraints layout = Settings.getDefaultConstraints();
		removeAll();
		add(new LabeledInputBox("Name: ", Name), layout);
		add(new LabeledInputBox("File Path: ", FilePath), layout);
		add(new LabeledInputBox("Placement ID: ", num1), layout);
		add(new LabeledInputBox("Child Placement ID: ", num1c), layout);
		add(new LabeledInputBox("Number 2: ", num1b), layout);
		add(new LabeledInputBox("Memory Assigned: ", num2), layout);
		add(new LabeledInputBox("X Width: ", num3), layout);
		add(new LabeledInputBox("Z Width: ", num4), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Visibility Range: ", num5), layout);
	}
	private void makeGUI()
	{
		Name = bFM.GUIUtils.createNameTextField(file.getName(), file::setName);
		FilePath = bFM.GUIUtils.createStringTextField(file.getFilePath(), file::setFilePath);
		num1 = bFM.GUIUtils.createIntTextField(file.getNum1(), file::setNum1);
		num1b = bFM.GUIUtils.createIntTextField(file.getNum1b(), file::setNum1b);
		num1c = bFM.GUIUtils.createIntTextField(file.getNum1c(), file::setNum1c);
		num2 = bFM.GUIUtils.createIntTextField(file.getNum2(), file::setNum2);
		num3 = bFM.GUIUtils.createIntTextField(file.getNum3(), file::setNum3);
		num4 = bFM.GUIUtils.createIntTextField(file.getNum4(), file::setNum4);
		num5 = bFM.GUIUtils.createIntTextField(file.getNum5(), file::setNum5);
	}
}
