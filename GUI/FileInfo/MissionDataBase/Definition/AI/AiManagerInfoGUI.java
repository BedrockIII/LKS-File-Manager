package GUI.FileInfo.MissionDataBase.Definition.AI;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MSDBManager.Definition.AI.MobAiManager;
import bFM.Settings;

@SuppressWarnings("serial")
public class AiManagerInfoGUI extends GenericFileInfoGUI 
{
	MobAiManager object = null;
	JLabel aiCount;
	public AiManagerInfoGUI(MobAiManager attacks) 
	{
		object = attacks;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		aiCount = new JLabel("" + object.getAI().size());
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		layout.weighty = 1.0;
		add(new LabeledInputBox("AI Count: ",  aiCount), layout);
	}
	public void update()
	{
		aiCount.setText("" + object.getAI().size());
		super.update();
	}
}