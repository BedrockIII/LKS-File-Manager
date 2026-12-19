package GUI.FileInfo.MapDataBase.CollisionAttributes;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JLabel;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.CollisionAttributes.CollisionAttributeManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class CollisionAttributeManagerInfoGUI extends GenericFileInfoGUI
{
	CollisionAttributeManager object;
	LabeledInputBox ObjectCount;
	public CollisionAttributeManagerInfoGUI(CollisionAttributeManager object)
	{
		this.object = object;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		ObjectCount = new LabeledInputBox("Collision Attribute Count", new JLabel("" + object.getAttributes().size()));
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
		ObjectCount.setRightComponent(new JLabel("" + object.getAttributes().size()));
		addGUI();
	}
}
