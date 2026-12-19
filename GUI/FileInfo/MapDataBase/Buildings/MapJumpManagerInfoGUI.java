package GUI.FileInfo.MapDataBase.Buildings;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;

import javax.swing.JLabel;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.Building.BuildingResource.MapJump;
import bFM.Settings;

@SuppressWarnings("serial")
public class MapJumpManagerInfoGUI extends GenericFileInfoGUI
{
	ArrayList<MapJump> object;
	LabeledInputBox ObjectCount;
	public MapJumpManagerInfoGUI(ArrayList<MapJump> object)
	{
		this.object = object;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		ObjectCount = new LabeledInputBox("Interior-Exterior Connection Count", new JLabel("" + object.size()));
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		layout.weighty = 1.0;
		add(ObjectCount, layout);
	}
	public void update() 
	{
		ObjectCount.setRightComponent(new JLabel("" + object.size()));
		addGUI();
	}
}
