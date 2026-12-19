package GUI.FileInfo.MapDataBase.Buildings;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JComboBox;
import javax.swing.JTextField;

import GUI.BitFlagPanel;
import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement.ExteriorPlacement;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class ExteriorPlacementInfoGUI extends GenericFileInfoGUI
{
	private enum Rotation
	{
		NORTH(0, "0 Degrees"),
		EAST(1, "90 Degrees"),
		SOUTH(2, "180 Degrees"),
		WEST(3, "270 Degrees");
		final int value;
		String name;
		private Rotation(int value, String name)
		{
			this.value = value;
			this.name = name;
		}
		public String toString()
		{
			return name;
		}
		public int value()
		{
			return value;
		}
	}
	private enum ConstructionLevel
	{
		DISABLED(0, "Disabled"),
		BUILDING(1, "Constructable"),
		BUILT(2, "Constructed");
		final int value;
		String name;
		private ConstructionLevel(int value, String name)
		{
			this.value = value;
			this.name = name;
		}
		public String toString()
		{
			return name;
		}
		public int value()
		{
			return value;
		}
	}
	ExteriorPlacement object;
	JTextField placementCode;
	JTextField xPos;
	JTextField yPos;
	JTextField zPos;
	JComboBox<Rotation> rotation;//0 to 3 representing 90 degree turns
	BitFlagPanel activationFlag;
	JTextField constructedFlag;
	JComboBox<ConstructionLevel> constructionLevel;
	BitFlagPanel deactivationFlag;
	JTextField areaCode;
	JTextField textCode;
	JTextField num2;
	public ExteriorPlacementInfoGUI(ExteriorPlacement object)
	{
		this.object = object;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		placementCode = GUIUtils.createUpdatingIntTextField(object.getPlaceCode(), object::setPlaceCode);
		xPos = GUIUtils.createIntTextField(object.getxPos(), object::setxPos);
		yPos = GUIUtils.createIntTextField(object.getyPos(), object::setyPos);
		zPos = GUIUtils.createIntTextField(object.getzPos(), object::setzPos);
		rotation = new JComboBox<Rotation>(new Rotation[]{Rotation.NORTH, Rotation.EAST, Rotation.SOUTH, Rotation.WEST});
		rotation.setSelectedIndex(object.getRotation());
		rotation.addItemListener(e ->
		{
			object.setRotation(((Rotation)rotation.getSelectedItem()).value());
		});
		activationFlag = new BitFlagPanel("Activation Flag", object.getActivationFlag(), object::setActivationFlag);
		constructedFlag = GUIUtils.createIntTextField(object.getConstructedFlag(), object::setConstructedFlag);
		constructionLevel = new JComboBox<ConstructionLevel>(new ConstructionLevel[]{ConstructionLevel.DISABLED, ConstructionLevel.BUILDING, ConstructionLevel.BUILT});
		constructionLevel.setSelectedIndex(object.getConstructionLevel());
		constructionLevel.addItemListener(e ->
		{
			object.setConstructionLevel(((ConstructionLevel)constructionLevel.getSelectedItem()).value());
		});
		deactivationFlag = new BitFlagPanel("Deactivation Flag", object.getDeactivationFlag(), object::setDeactivationFlag);
		areaCode = GUIUtils.createIntTextField(object.getAreaCode(), object::setAreaCode);
		textCode = GUIUtils.createIntTextField(object.getTextCode(), object::setTextCode);
		num2 = GUIUtils.createIntTextField(object.getNum2(), object::setNum2);
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(new LabeledInputBox("Placement ID", placementCode), layout);
		add(new LabeledInputBox("X Position", xPos), layout);
		add(new LabeledInputBox("Y Position", yPos), layout);
		add(new LabeledInputBox("Z Position", zPos), layout);
		add(new LabeledInputBox("Rotation", rotation), layout);
		add(activationFlag, layout);
		add(new LabeledInputBox("Save Data Building Array Index", constructedFlag), layout);
		add(new LabeledInputBox("Default Construction Level", constructionLevel), layout);
		add(deactivationFlag, layout);
		add(new LabeledInputBox("Area Code", areaCode), layout);
		add(new LabeledInputBox("Text Code (Signs)", textCode), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Number 2", num2), layout);
	}
}
