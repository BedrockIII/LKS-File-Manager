package GUI.FileInfo.MapDataBase.AreaPlans;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JLabel;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.AreaPlan.AreaPlanManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class AreaPlanManagerInfoGUI extends GenericFileInfoGUI
{
	AreaPlanManager object;
	LabeledInputBox ObjectCount;
	public AreaPlanManagerInfoGUI(AreaPlanManager object)
	{
		this.object = object;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		ObjectCount = new LabeledInputBox("Area Plan Count", new JLabel("" + object.getAreas().size()));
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
		ObjectCount.setRightComponent(new JLabel("" + object.getAreas().size()));
		addGUI();
	}
}
