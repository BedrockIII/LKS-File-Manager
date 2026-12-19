package GUI.FileInfo.MapDataBase.PlacementObjects;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JLabel;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.PlaceObject.PlacementObjectManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class PlacementObjectManagerInfoGUI extends GenericFileInfoGUI
{
	PlacementObjectManager object;
	LabeledInputBox ObjectCount;
	public PlacementObjectManagerInfoGUI(PlacementObjectManager object)
	{
		this.object = object;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		ObjectCount = new LabeledInputBox("Placement Object Count", new JLabel("" + object.getObjects().size()));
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
		ObjectCount.setRightComponent(new JLabel("" + object.getObjects().size()));
		addGUI();
	}
}
