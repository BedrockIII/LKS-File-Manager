package GUI.FileInfo.MapDataBase.Buildings;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JTextField;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPoint;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class InteractionPointInfoGUI extends GenericFileInfoGUI
{
	InteractionPoint object;
	JTextField xPos;
	JTextField yPos;
	JTextField zPos;
	JTextField rotation;
	public InteractionPointInfoGUI(InteractionPoint object)
	{
		this.object = object;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		xPos = GUIUtils.createFloatTextField(object.getxPos(), object::setxPos);
		yPos = GUIUtils.createFloatTextField(object.getyPos(), object::setyPos);
		zPos = GUIUtils.createFloatTextField(object.getzPos(), object::setzPos);
		rotation = GUIUtils.createFloatTextField(object.getRotation(), object::setRotation);
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(new LabeledInputBox("X Position", xPos), layout);
		add(new LabeledInputBox("Y Position", yPos), layout);
		add(new LabeledInputBox("Z Position", zPos), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Rotation", rotation), layout);
	}
}
