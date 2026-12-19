package GUI.FileList.Resources.MissionDB.Placement.Area;

import javax.swing.JMenuItem;

import GUI.GUI;
import GUI.FileInfo.MissionDataBase.RandomPositionGUI;
import GUI.FileList.FileList;
import ResourceManagers.MSDBManager.Placement.MobRandomPoint;

public class RandomPointListGUI extends FileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 8577697848552492046L;
	MobRandomPoint data;
	RandomAreaListGUI parent;
	public RandomPointListGUI(MobRandomPoint file, int padding, RandomAreaListGUI parent) 
	{
		this.parent = parent;
		data = file;
		this.padding = padding;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Random Point");
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new RandomPositionGUI(data);
	}
	protected void addActions() 
	{
		//TODO move up, move down
		addDeleteAction();
		add(actions);
		addMouseListener();
	}
	protected void addDeleteAction()
	{
		JMenuItem removeElem = new JMenuItem("Delete Point");
		removeElem.addActionListener(e -> {
			parent.removePoint(this);
			GUI.update();
		});
		actions.add(removeElem);
	}
}