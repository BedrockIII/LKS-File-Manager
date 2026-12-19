package GUI.FileList.Resources.MissionDB.Placement.Group;

import java.util.ArrayList;

import javax.swing.JMenuItem;

import GUI.GUI;
import GUI.FileInfo.MissionDataBase.GroupsInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.PopupWindows.SetPlacementClearFlagsPopupWindow;
import ResourceManagers.MSDBManager.Placement.MobConstantPlace;
import ResourceManagers.MSDBManager.Placement.MobGroup;
import ResourceManagers.MSDBManager.Placement.MobObject;
import bFM.GUIUtils;
import bFM.Settings;
import bFM.Utils;
import bFM.InfoManagers.FlagManager;
import bFM.InfoManagers.GroupCategoryManager;

public class GroupCategoryListGUI extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5899885686968129953L;
	int groupID = -1;
	ArrayList<MobGroup> data;
	public GroupCategoriesListGUI parent;
	GroupCategoryListGUI(int code, int padding, GroupCategoriesListGUI parent) 
	{
		this.parent = parent;
		data = new ArrayList<MobGroup>();
		MobGroup g = new MobGroup(parent.data.getIndexForGroup(code), code);
		parent.data.getMobGroups().add(g);
		data.add(g);
		this.padding = padding;
		initializeAll();
	}
	public GroupCategoryListGUI(ArrayList<MobGroup> file, int padding, GroupCategoriesListGUI parent) 
	{
		this.parent = parent;
		data = file;
		this.padding = padding;
		initializeAll();
	}
	public void initializeSubGUI() 
	{
		//System.out.println("Group 2");
		for(MobGroup Group : data)
		{
			subEntries.add(new GroupListGUI(Group, padding + Settings.indentSize, this));
			//System.out.print(".");
		}
		//System.out.println("\nG2 Done");
	}
	protected void initializeAll() 
	{
		groupID = data.get(0).getGroupCategoryID();
		initializeListGUI(GroupCategoryManager.getCategory(groupID).name().toString());
		initializeSubGUI();
		//initializeInfoGUI();
		addActions();
		reAddComponents();
	}
	public void update()
	{
		if(data.size() == 0) return;
		fileName.setText(GroupCategoryManager.getCategory(groupID).name().toString());
		super.update();
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new GroupsInfoGUI(data);
	}
	protected void addActions() 
	{
		setNullFlagsByBaseAction();
		exportAsBMosAction();
		addGroupAction();
		addExpandAllAction();
		addCollapseAllAction();
		addDeleteAction();
		//Debuging Stuff
		printGroupConstantDropsAction();
		add(actions);
		addMouseListener();
	}
	protected void addDeleteAction()
	{
		JMenuItem removeElem = new JMenuItem("Delete Group Category");
		removeElem.addActionListener(e -> {
			for(int i = 0; i < subEntries.size();  i++)
			{
				if(subEntries.get(i) instanceof GroupListGUI)
				{
					removeGroup((GroupListGUI) subEntries.get(i));
					i--;
				}
			}
			parent.getSubEntries().remove(this);
			parent.reAddComponents();
			GUI.update();
		});
		actions.add(removeElem);
	}
	public void setNullFlagsByBaseAction() 
	{
		JMenuItem setFlags = new JMenuItem("Set Clear Flags");
		setFlags.addActionListener(e -> {
			new SetPlacementClearFlagsPopupWindow(this);
		});
		actions.add(setFlags);
		
	}
	public void exportAsBMosAction() 
	{
		actions.add(GUIUtils.createExportAction("Export as bMos", "Group " + data.get(0).getGroupCategoryID() + ".bMos", "bMos", this::toBMos));
	}
	private byte[] toBMos()
	{
		String ret = "";
		for(MobGroup g : data)
		{
			ret += g.toString();
		}
		return Utils.encodeStringToBytes(ret);
	}
	protected void addGroupAction()
	{
		JMenuItem removeElem = new JMenuItem("Add Group");
		removeElem.addActionListener(e -> 
		{
			int index = parent.data.getIndexForGroup(groupID);
			MobGroup g = new MobGroup(index, groupID);
			parent.data.getMobGroups().add(g);
			data.add(g);
			subEntries.add(new GroupListGUI(g, padding + Settings.indentSize, this));
			GUI.update();
		});
		actions.add(removeElem);
	}
	public void removeGroup(GroupListGUI object)
	{
		removeGroupFromCategory(object);
		parent.parent.data.removeGroup(object.data);
	}
	public void removeGroupFromCategory(GroupListGUI object)
	{
		data.remove(object.data);
		subEntries.remove(object);
		reAddComponents();
	}
	public int getGroupCategoryID()
	{
		if(data.size() == 0) return -1;
		return data.get(0).getGroupCategoryID();
	}
	public void setPlacementClearFlags(int flagInt, boolean nullFlag, boolean setFlag, boolean generateName)
	{
		int flagCounter = flagInt;
		for(MobGroup group : data)
		{
			if(group.getPlacement() != null)
			{
				MobConstantPlace placement = group.getPlacement();
				int clearFlag = placement.getClearFlag();
				if(clearFlag == -1 && nullFlag)
				{
					placement.setClearFlag(flagCounter);
					if(generateName)
					{
						FlagManager.getBitFlag(flagCounter).setName(GroupCategoryManager.getCategory(group.getGroupCategoryID()).name().toString() + "_" + (flagCounter - flagInt));
					}
					flagCounter++;
				}
				if(clearFlag != -1 && setFlag)
				{
					placement.setClearFlag(flagCounter);
					flagCounter++;
					if(generateName)
					{
						FlagManager.getBitFlag(flagCounter).setName(GroupCategoryManager.getCategory(group.getGroupCategoryID()).name().toString() + "_" + (flagCounter - flagInt));
					}
					flagCounter++;
				}
			}
		}
		update();
	}
	public void addGroup(GroupListGUI object)
	{
		subEntries.remove(object);//to be safe
		data.add(object.data);
		subEntries.add(object);
		object.parent = this;
		reAddComponents();
	}
	private void printGroupConstantDropsAction() 
	{
		JMenuItem printStuff = new JMenuItem("Print Group Category Item Drops");
		printStuff.addActionListener(e ->
		{
			for(MobGroup g : data)
			{
				System.out.println(String.format("Group %d:", g.getGroupIndex()));
				if(g.getPlacement().getItemCode() > 0) // If not Random or Nothing
				{
					System.out.println(String.format("Group Placement: Item Code %d", g.getPlacement().getItemCode()));
				}
				for(MobObject o : g.getObjects())
				{
					if(o.getItemDrop() > 0) // If not Random or Nothing
					{
						System.out.println(String.format("Object %d: Item Code %d", o.getModCode(), o.getItemDrop()));
					}
				}
			}
		});
		actions.add(printStuff);
	}
}