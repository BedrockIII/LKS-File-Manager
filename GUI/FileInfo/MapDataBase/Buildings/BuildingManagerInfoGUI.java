package GUI.FileInfo.MapDataBase.Buildings;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JLabel;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.Building.BuildingManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class BuildingManagerInfoGUI extends GenericFileInfoGUI
{
	BuildingManager object;
	LabeledInputBox BuildingCount;
	LabeledInputBox PlacementCount;
	LabeledInputBox JumpCount;
	public BuildingManagerInfoGUI(BuildingManager manager)
	{
		this.object = manager;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		BuildingCount = new LabeledInputBox("Building Count", new JLabel("" + object.getBuildings().size()));
		PlacementCount = new LabeledInputBox("Unpaired Exterior Placements Count", new JLabel("" + object.getParentlessPlacements().size()));
		JumpCount = new LabeledInputBox("Interior-Exterior Connection Count", new JLabel("" + object.getMapJumps().size()));
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(BuildingCount, layout);
		add(PlacementCount, layout);
		layout.weighty = 1.0;
		add(JumpCount, layout);
	}
	public void update() 
	{
		BuildingCount.setRightComponent(new JLabel("" + object.getBuildings().size()));
		BuildingCount.setRightComponent(new JLabel("" + object.getParentlessPlacements().size()));
		BuildingCount.setRightComponent(new JLabel("" + object.getMapJumps().size()));
		addGUI();
	}
}
