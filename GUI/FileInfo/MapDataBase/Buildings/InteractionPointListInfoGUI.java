package GUI.FileInfo.MapDataBase.Buildings;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.Building.InteractionPoints.InteractionPointList;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class InteractionPointListInfoGUI extends GenericFileInfoGUI
{
	InteractionPointList object;
	LabeledInputBox ObjectCount;
	JTextField num;
	public InteractionPointListInfoGUI(InteractionPointList file)
	{
		this.object = file;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		num = GUIUtils.createUpdatingIntTextField(object.getIndex(), object::setIndex);
		ObjectCount = new LabeledInputBox("Point Amount", new JLabel("" + object.getPoints().size()));
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(ObjectCount, layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("List Index", num), layout);
	}
	public void update() 
	{
		ObjectCount.setRightComponent(new JLabel("" + object.getPoints().size()));
		addGUI();
	}
}
