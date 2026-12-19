package GUI.FileList.Resources.MissionDB.Placement.Area;

import javax.swing.JMenuItem;

import GUI.FileInfo.MissionDataBase.RandomAreaInfoGUI;
import GUI.FileList.CollapseableFileList;
import ResourceManagers.MSDBManager.Placement.MobRandomArea;
import ResourceManagers.MSDBManager.Placement.MobRandomPoint;
import bFM.Settings;

public class RandomAreaListGUI extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -3698420346876122386L;
	MobRandomArea data;
	RandomAreasListGUI parent;
	public RandomAreaListGUI(MobRandomArea file, int padding, RandomAreasListGUI parent) 
	{
		this.parent = parent;
		data = file;
		this.padding = padding;
		initializeAll();
	}
	public void initializeSubGUI() 
	{
		for(MobRandomPoint Point : data.getPoints())
		{
			subEntries.add(new RandomPointListGUI(Point, padding + Settings.indentSize, this));
		}
	}
	protected void initializeAll() 
	{
		initializeListGUI("Random Area " + data.getCode());
		initializeSubGUI();
		//initializeInfoGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new RandomAreaInfoGUI(data, this);
	}
	protected void addActions() 
	{
		//TODO move up, move down, Add Point
		addPointAction();
		addDeleteAction();
		add(actions);
		addMouseListener();
	}
	protected void addPointAction()
	{
		JMenuItem removeElem = new JMenuItem("Add Point");
		removeElem.addActionListener(e -> {
			MobRandomPoint p = new MobRandomPoint();
			data.getPoints().add(p);
			subEntries.add(new RandomPointListGUI(p, padding + Settings.indentSize, this));
			reAddComponents();
		});
		actions.add(removeElem);
	}
	protected void addDeleteAction()
	{
		JMenuItem removeElem = new JMenuItem("Delete Area");
		removeElem.addActionListener(e -> {
			parent.removeArea(this);
			reAddComponents();
		});
		actions.add(removeElem);
	}
	public void removePoint(RandomPointListGUI point) 
	{
		data.getPoints().remove(point.data);
		subEntries.remove(point);
		reAddComponents();
	}
}