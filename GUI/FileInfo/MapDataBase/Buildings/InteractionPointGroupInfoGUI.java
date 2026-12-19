package GUI.FileInfo.MapDataBase.Buildings;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JLabel;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPointBuildingDefinition;
import bFM.Settings;

@SuppressWarnings("serial")
public class InteractionPointGroupInfoGUI extends GenericFileInfoGUI
{
	InteractionPointBuildingDefinition object;
	LabeledInputBox ObjectCount;
	public InteractionPointGroupInfoGUI(InteractionPointBuildingDefinition file)
	{
		this.object = file;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		ObjectCount = new LabeledInputBox("List Amount", new JLabel("" + object.getLists().size()));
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
		ObjectCount.setRightComponent(new JLabel("" + object.getLists().size()));
		addGUI();
	}
}
