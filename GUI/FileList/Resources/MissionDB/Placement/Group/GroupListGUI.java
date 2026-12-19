package GUI.FileList.Resources.MissionDB.Placement.Group;

import javax.swing.JMenuItem;

import GUI.GUI;
import GUI.FileInfo.MissionDataBase.GroupInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.PopupWindows.ChangeCategoryWindow;
import GUI.PopupWindows.NewMobObjectWindow;
import ResourceManagers.MSDBManager.Placement.MobConstantPlace;
import ResourceManagers.MSDBManager.Placement.MobGroup;
import ResourceManagers.MSDBManager.Placement.MobObject;
import ResourceManagers.MSDBManager.Placement.MobObject.ObjectDefault;

public class GroupListGUI extends CollapseableFileList
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -4961524578199683223L;
	public MobGroup data;
	public GroupCategoryListGUI parent;
	public GroupListGUI(MobGroup file, int padding, GroupCategoryListGUI parent) 
	{
		this.parent = parent;
		data = file;
		this.file = file;
		this.padding = padding;
		initializeAll();
	}
	public void initializeSubGUI() 
	{
		for(MobObject Object : data.getObjects())
		{
			subEntries.add(new ObjectListGUI(Object, this));
		}
	}
	protected void initializeAll() 
	{
		initializeListGUI("Group " + data.getGroupIndex());
		initializeSubGUI();
		//initializeInfoGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new GroupInfoGUI(data, this);
	}
	protected void addActions() 
	{
		if(data.getPlacement() == null) addConstantPlaceAction();
		else removeConstantPlaceAction();
		addChangeCategoryAction();
		addObjectAction();
		addDeleteAction("Delete Group", parent, parent.data);
		addMoveDownAction(parent, parent.data);
		addMoveUpAction(parent, parent.data);
		add(actions);
		addMouseListener();
	}
	private void addChangeCategoryAction()
	{
		JMenuItem removeElem = new JMenuItem("Change Group Category");
		removeElem.addActionListener(e -> {
			new ChangeCategoryWindow(this);
			GUI.update();
		});
		actions.add(removeElem);
	}
	protected void addObjectAction()
	{
		JMenuItem removeElem = new JMenuItem("Add Object");
		removeElem.addActionListener(e -> {
			new NewMobObjectWindow(this);
			GUI.update();
		});
		actions.add(removeElem);
	}
	JMenuItem addPlacement = null;
	JMenuItem removePlacement = null;
	private void addConstantPlaceAction()
	{
		if(addPlacement==null)
		{
			addPlacement = new JMenuItem("Add Placement");
			addPlacement.addActionListener(e -> 
			{
				if(infoGUI == null) initializeInfoGUI();
				actions.remove(addPlacement);
				MobConstantPlace c = new MobConstantPlace();
				c.addGroup(data);
				parent.parent.data.getMobPlacements().add(c);
				((GroupInfoGUI) infoGUI).addPlace(c);
				removeConstantPlaceAction();
				infoGUI.update();
			});
		}
		actions.add(addPlacement, 0);
	}
	private void removeConstantPlaceAction()
	{
		if(removePlacement==null)
		{
			removePlacement = new JMenuItem("Remove Placement");
			removePlacement.addActionListener(e -> 
			{
				if(infoGUI == null) initializeInfoGUI();
				actions.remove(removePlacement);
				parent.parent.data.getMobPlacements().remove(data.getPlacement());
				data.unregisterPlacement();
				((GroupInfoGUI) infoGUI).removePlace();
				addConstantPlaceAction();
				infoGUI.update();
			});
		}
		actions.add(removePlacement, 0);
	}
	public void update()
	{
		fileName.setText("Group " + data.getGroupIndex());
		super.update();
	}
	public void newObject(ObjectDefault objectType, int id) 
	{
		MobObject o = data.addObject(id, objectType);
		subEntries.add(new ObjectListGUI(o, this));
		reAddComponents();
	}
}