package GUI.FileInfo.MapDataBase.Buildings;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;

import javax.swing.JLabel;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement.ExteriorPlacement;
import bFM.Settings;

@SuppressWarnings("serial")
public class ExteriorPlacementManagerInfoGUI extends GenericFileInfoGUI
{
	ArrayList<ExteriorPlacement> object;
	LabeledInputBox ObjectCount;
	public ExteriorPlacementManagerInfoGUI(ArrayList<ExteriorPlacement> manager)
	{
		this.object = manager;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		ObjectCount = new LabeledInputBox("Exterior Placement Count", new JLabel("" + object.size()));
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
