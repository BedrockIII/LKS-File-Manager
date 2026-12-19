package GUI.FileList.Resources.MissionDB.Placement.Area;

import java.util.ArrayList;

import javax.swing.JMenuItem;

import GUI.GUI;
import GUI.FileInfo.MissionDataBase.RandomAreaListInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.MissionDB.Placement.MOPlacementListGUI;
import GUI.PopupWindows.NewMobRandomAreaWindow;
import ResourceManagers.MSDBManager.Placement.MobRandomArea;
import bFM.Settings;

public class RandomAreasListGUI extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 2609808855008932731L;
	ArrayList<MobRandomArea> data;
	MOPlacementListGUI parent;
	public RandomAreasListGUI(ArrayList<MobRandomArea> file, int padding, MOPlacementListGUI parent) 
	{
		this.parent = parent;
		data = file;
		this.padding = padding;
		initializeAll();
	}
	public void initializeSubGUI() 
	{
		for(MobRandomArea Area : data)
		{
			subEntries.add(new RandomAreaListGUI(Area, padding + Settings.indentSize, this));
		}
	}
	protected void initializeAll() 
	{
		initializeListGUI("Random Spawning Areas");
		initializeSubGUI();
		//initializeInfoGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new RandomAreaListInfoGUI(data);
	}
	protected void addActions() 
	{
		addExpandAllAction();
		addCollapseAllAction();
		addAreaAction();
		add(actions);
		addMouseListener();
	}
	protected void addAreaAction()
	{
		JMenuItem removeElem = new JMenuItem("Add Area");
		removeElem.addActionListener(e -> {
			new NewMobRandomAreaWindow(this);
			GUI.update();
		});
		actions.add(removeElem);
	}
	public void removeArea(RandomAreaListGUI area) 
	{
		data.remove(area.data);
		subEntries.remove(area);
		reAddComponents();
	}
	public void newArea(int code) 
	{
		MobRandomArea a = new MobRandomArea(code);
		data.add(a);
		subEntries.add(new RandomAreaListGUI(a, padding + Settings.indentSize, this));
		reAddComponents();
	}
}