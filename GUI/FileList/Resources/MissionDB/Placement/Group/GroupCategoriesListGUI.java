package GUI.FileList.Resources.MissionDB.Placement.Group;

import java.util.ArrayList;

import javax.swing.JMenuItem;

import GUI.GUI;
import GUI.FileInfo.MissionDataBase.GroupListInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.FileList;
import GUI.FileList.Resources.MissionDB.Placement.MOPlacementListGUI;
import GUI.PopupWindows.NewMobGroupTypeWindow;
import ResourceManagers.MSDBManager.Placement.MissionObjectPlacementManager;
import ResourceManagers.MSDBManager.Placement.MobGroup;
import bFM.Settings;

public class GroupCategoriesListGUI extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 2970112711256432145L;
	MissionObjectPlacementManager data;
	public MOPlacementListGUI parent;
	public GroupCategoriesListGUI(MissionObjectPlacementManager file, int padding, MOPlacementListGUI parent) 
	{
		this.parent = parent;
		data = file;
		this.padding = padding;
		initializeAll();
	}
	public void initializeSubGUI() 
	{
		//System.out.println("Initializing Group Sub-GUI");
		for(int code : data.getGroupCodes())
		{
			subEntries.add(new GroupCategoryListGUI(data.getGroupsByCode(code), padding + Settings.indentSize, this));
			//System.out.print(".");
		}
		//System.out.println("\nFinished");
	}
	protected void initializeAll() 
	{
		initializeListGUI("Mission Groups");
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new GroupListInfoGUI(data);
	}
	protected void addActions() 
	{
		addExpandAllAction();
		addCollapseAllAction();
		addGroupCategoryAction();
		add(actions);
		addMouseListener();
	}
	private void addGroupCategoryAction()
	{
		JMenuItem removeElem = new JMenuItem("Add Group Category");
		removeElem.addActionListener(e -> {
			new NewMobGroupTypeWindow(this);
			GUI.update();
		});
		actions.add(removeElem);
	}
	public void newGroupCategory(int code)
	{
		subEntries.add(new GroupCategoryListGUI(code, padding + Settings.indentSize, this));
		reAddComponents();
	}
	public void addGroupGUI(GroupListGUI newGUI)
	{
		for(FileList gui : subEntries)
		{
			if(gui instanceof GroupCategoryListGUI)
			{
				if(((GroupCategoryListGUI)gui).getGroupCategoryID()==newGUI.data.getGroupCategoryID())
				{
					
					newGUI.parent.removeGroupFromCategory(newGUI);
					((GroupCategoryListGUI)gui).addGroup(newGUI);
					reAddComponents();
					return;
				}
			}
		}
	}
	public void reOrganizeByCategory()
	{
		MissionObjectPlacementManager db = parent.data;
		ArrayList<MobGroup> Groups = db.getMobGroups();
		Groups.removeAll(Groups);
		for(FileList gui : subEntries)
		{
			if(gui instanceof GroupCategoryListGUI)
			{
				Groups.addAll(((GroupCategoryListGUI)gui).data);
			}
		}
	}
	public ArrayList<FileList> getSubEntries()
	{
		return subEntries;
	}
}