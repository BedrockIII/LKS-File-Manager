package GUI.FileInfo.MapDataBase.Buildings;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JTextField;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.Building.BuildingResource.MapJump;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class MapJumpInfoGUI extends GenericFileInfoGUI
{
	MapJump object;
	JTextField StartBuildingCode;
	JTextField StartBuildingPoint;
	JTextField EndBuildingCode;
	JTextField EndBuildingPoint;
	JTextField Number;
	public MapJumpInfoGUI(MapJump object)
	{
		this.object = object;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		StartBuildingCode = GUIUtils.createIntTextField(object.getBuildingCode1(), object::setBuildingCode1);
		EndBuildingCode = GUIUtils.createIntTextField(object.getBuildingCode2(), object::setBuildingCode2);
		StartBuildingPoint = GUIUtils.createIntTextField(object.getBuildingPoint1(), object::setBuildingPoint1);
		EndBuildingPoint = GUIUtils.createIntTextField(object.getBuildingPoint2(), object::setBuildingPoint2);
		Number = GUIUtils.createIntTextField(object.getNum5(), object::setNum5);
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(new LabeledInputBox("Origin Building Code", StartBuildingCode), layout);
		add(new LabeledInputBox("Origin Point Index", StartBuildingPoint), layout);
		add(new LabeledInputBox("Destination Building Code", EndBuildingCode), layout);
		add(new LabeledInputBox("Destination Point Index", EndBuildingPoint), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Number 5", Number), layout);
	}
}
