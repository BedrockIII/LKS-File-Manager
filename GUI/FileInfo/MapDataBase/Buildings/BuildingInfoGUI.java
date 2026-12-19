package GUI.FileInfo.MapDataBase.Buildings;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JTextField;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.Building.Building;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class BuildingInfoGUI extends GenericFileInfoGUI
{
	Building object;
	JTextField buildingCode;
	JTextField interactionType;
	JTextField num0;
	JTextField num02;
	JTextField width;
	JTextField depth;
	JTextField linkCode1;
	JTextField linkCode2;
	JTextField trainCode;
	JTextField num1;
	JTextField num2;
	JTextField speakCode;
	JTextField num3;
	JTextField num4;
	JTextField filePath;
	JTextField name;
	JTextField mobCode;
	JTextField secondMobCode;
	JTextField mobCodeHP;
	JTextField num5;
	JTextField num6;
	
	public BuildingInfoGUI(Building object)
	{
		this.object = object;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		buildingCode = GUIUtils.createIntTextField(object.getBuildingCode(), object::setBuildingCode);
		trainCode = GUIUtils.createIntTextField(object.resource.getTrainCode(), object.resource::setTrainCode);
		interactionType = GUIUtils.createIntTextField(object.resource.getInteractionType(), object.resource::setInteractionType);
		num0 = GUIUtils.createIntTextField(object.resource.getNum0(), object.resource::setNum0);
		num02 = GUIUtils.createIntTextField(object.resource.getNum02(), object.resource::setNum02);
		width = GUIUtils.createIntTextField(object.resource.getWidth(), object.resource::setWidth);
		depth = GUIUtils.createIntTextField(object.resource.getDepth(), object.resource::setDepth);
		linkCode1 = GUIUtils.createIntTextField(object.resource.getLinkCode1(), object.resource::setLinkCode1);
		linkCode2 = GUIUtils.createIntTextField(object.resource.getLinkCode2(), object.resource::setLinkCode2);
		trainCode = GUIUtils.createIntTextField(object.resource.getTrainCode(), object.resource::setTrainCode);
		num1 = GUIUtils.createIntTextField(object.resource.getNum1(), object.resource::setNum1);
		num2 = GUIUtils.createIntTextField(object.resource.getNum2(), object.resource::setNum2);
		speakCode = GUIUtils.createIntTextField(object.resource.getSpeakCode(), object.resource::setSpeakCode);
		num3 = GUIUtils.createIntTextField(object.resource.getNum3(), object.resource::setNum3);
		num4 = GUIUtils.createIntTextField(object.resource.getNum4(), object.resource::setNum4);
		filePath = GUIUtils.createStringTextField(object.resource.getFilePath(), object.resource::setFilePath);
		name = GUIUtils.createNameTextField(object.resource.getName(), object.resource::setName);
		mobCode = GUIUtils.createIntTextField(object.resource.getMobCode(), object.resource::setMobCode);
		secondMobCode = GUIUtils.createIntTextField(object.resource.getSecondMobCode(), object.resource::setSecondMobCode);
		mobCodeHP = GUIUtils.createIntTextField(object.resource.getMobCodeHP(), object.resource::setMobCodeHP);
		num5 = GUIUtils.createIntTextField(object.resource.getNum5(), object.resource::setNum5);
		num6 = GUIUtils.createIntTextField(object.resource.getNum6(), object.resource::setNum6);
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(new LabeledInputBox("Name", name), layout);
		add(new LabeledInputBox("File Path", filePath), layout);
		add(new LabeledInputBox("Building Code", buildingCode), layout);
		add(new LabeledInputBox("Interaction Type", interactionType), layout);
		add(new LabeledInputBox("Number 0", num0), layout);
		add(new LabeledInputBox("Number 02", num02), layout);
		add(new LabeledInputBox("Width", width), layout);
		add(new LabeledInputBox("Depth", depth), layout);
		add(new LabeledInputBox("Link Code 1", linkCode1), layout);
		add(new LabeledInputBox("Link Code 2", linkCode2), layout);
		add(new LabeledInputBox("Train Code", trainCode), layout);
		add(new LabeledInputBox("Number 1", num1), layout);
		add(new LabeledInputBox("Number 2", num2), layout);
		add(new LabeledInputBox("Speak Code", speakCode), layout);
		add(new LabeledInputBox("Number 3", num3), layout);
		add(new LabeledInputBox("Number 4", num4), layout);
		add(new LabeledInputBox("Mob Code", mobCode), layout);
		add(new LabeledInputBox("Second Mob Code", secondMobCode), layout);
		add(new LabeledInputBox("Mob Code HP", mobCodeHP), layout);
		add(new LabeledInputBox("Number 5", num5), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Number 6", num6), layout);
	}
}
