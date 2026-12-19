package GUI.FileInfo.MapDataBase.CollisionAttributes;

import java.awt.GridBagConstraints;

import javax.swing.JTextField;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.CollisionAttributes.CollisionAttribute;
import bFM.Settings;

@SuppressWarnings("serial")
public class CollisionAttributeInfoGUI extends GenericFileInfoGUI
{
	CollisionAttribute file;
	JTextField Name = null;
	JTextField String1 = null;
	JTextField String2 = null;
	JTextField num2a = null;
	JTextField num2b = null;
	JTextField num2c = null;
	public CollisionAttributeInfoGUI(CollisionAttribute file) 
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
		add(new LabeledInputBox("String 1: ", String1), layout);
		add(new LabeledInputBox("String 2: ", String2), layout);
		add(new LabeledInputBox("Number 1: ", num2a), layout);
		add(new LabeledInputBox("Number 2: ", num2b), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Number 3: ", num2c), layout);
	}
	private void makeGUI()
	{
		Name = bFM.GUIUtils.createNameTextField(file.getName(), file::setName);
		String1 = bFM.GUIUtils.createStringTextField(file.getString1(), file::setString1);
		String2 = bFM.GUIUtils.createStringTextField(file.getString2(), file::setString2);
		num2a = bFM.GUIUtils.createIntTextField(file.getNum2a(), file::setNum2a);
		num2b = bFM.GUIUtils.createIntTextField(file.getNum2b(), file::setNum2b);
		num2c = bFM.GUIUtils.createIntTextField(file.getNum2c(), file::setNum2c);
	}
}
