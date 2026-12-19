package GUI.FileList.Resources.MissionDB.Definitions.AI;

import GUI.FileInfo.MissionDataBase.Definition.AI.AiInfoGUI;
import GUI.FileList.FileList;
import ResourceManagers.MSDBManager.Definition.AI.MobAi;
import bFM.Settings;

public class MobAiListGUI extends FileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -2755270090143451341L;
	MobAi AI;
	MobAiManagerListGUI parent;
	public MobAiListGUI(MobAi file, MobAiManagerListGUI parent)
	{
		this.parent = parent;
		this.file = file;
		AI = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		initializeAll();
	}
	protected void initializeAll()
	{
		initializeListGUI("AI: " + AI.getName());
		addActions();
	}
	protected void initializeInfoGUI()
	{
		infoGUI = new AiInfoGUI(AI);
	}
	protected void addActions()
	{
		addDeleteAction("Delete AI", parent, parent.AiManager.getAI());
		addMoveUpAction(parent, parent.AiManager.getAI());
		addMoveDownAction(parent, parent.AiManager.getAI());
		add(actions);
		addMouseListener();
	}
	public void update()
	{
		fileName.setText("AI: " + AI.getName());
		super.update();
	}
}