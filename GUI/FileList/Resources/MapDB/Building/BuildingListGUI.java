package GUI.FileList.Resources.MapDB.Building;

import javax.swing.JMenuItem;

import GUI.FileInfo.MapDataBase.Buildings.BuildingInfoGUI;
import GUI.FileList.CollapseableFileList;
import ResourceManagers.MapDatabaseManager.Building.Building;
import ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement.ExteriorPlacement;
import bFM.Settings;

@SuppressWarnings("serial")
public class BuildingListGUI extends CollapseableFileList
{
	BuildingManagerFileList parent;
	Building manager;
	JMenuItem addNavigationData;
	JMenuItem removeNavigationData;
	JMenuItem addInteractionPoint;
	JMenuItem removeInteractionPoint;
	public BuildingListGUI(Building file, BuildingManagerFileList parent) 
	{
		this.parent = parent;
		manager = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		this.file = file;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI( manager.resource.getName());
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	public void initializeSubGUI()
	{
		//TODO Animations
		subEntries.removeAll(subEntries);
		if(manager.InteractionPoint != null)
		{
			subEntries.add(new InteractionPointGroupListGUI(manager.InteractionPoint, this));
		}
		if(manager.Navigation != null)
		{
			subEntries.add(new NavigationListGUI(manager.Navigation, this));
		}
		for(ExteriorPlacement object : manager.Placements)
		{
			subEntries.add(new PlacementListGUI(object, this));
		}
		
	}
	protected void initializeInfoGUI()
	{
		setInfoGUI(new BuildingInfoGUI(manager));
	}
	protected void addActions() 
	{
		if(manager.Navigation == null)
		{
			addAddNavigationData();
		}
		else
		{
			addRemoveNavigationData();
		}
		if(manager.InteractionPoint == null)
		{
			addAddInteractionPoint();
		}
		else
		{
			addRemoveInteractionPoint();
		}
		addExportAction();
		addChildAction("Add Placement", manager.Placements, ExteriorPlacement::new, PlacementListGUI::new);
		addDeleteAction("Delete Building", parent, parent.manager.getBuildings());
		add(actions);
		addMouseListener();
	}
	private void addAddNavigationData()
	{
		//Initialize, If Null
		if(addNavigationData==null)
		{
			addNavigationData = new JMenuItem("Add Navigation Data");
			addNavigationData.addActionListener(e -> 
			{
				manager.addNavigationData();
				actions.remove(addNavigationData);
				addRemoveNavigationData();
				initializeSubGUI();
				reAddComponents();
			});
		}
		//Actually Add, Always
		actions.add(addNavigationData, 0);
	}
	private void addRemoveNavigationData()
	{
		//Initialize, If Null
		if(removeNavigationData==null)
		{
			removeNavigationData = new JMenuItem("Remove Navigation Data");
			removeNavigationData.addActionListener(e -> 
			{
				manager.removeNavigationData();
				actions.remove(removeNavigationData);
				addAddNavigationData();
				initializeSubGUI();
				reAddComponents();
			});
		}
		//Actually Add, Always
		actions.add(removeNavigationData, 0);
	}
	private void addAddInteractionPoint()
	{
		//Initialize, If Null
		if(addInteractionPoint==null)
		{
			addInteractionPoint = new JMenuItem("Add Interaction Points");
			addInteractionPoint.addActionListener(e -> 
			{
				manager.addInteractionPoint();
				actions.remove(addInteractionPoint);
				addRemoveInteractionPoint();
				initializeSubGUI();
				reAddComponents();
			});
		}
		//Actually Add, Always
		actions.add(addInteractionPoint, 1);
	}
	private void addRemoveInteractionPoint()
	{
		//Initialize, If Null
		if(removeInteractionPoint==null)
		{
			removeInteractionPoint = new JMenuItem("Remove Interaction Points");
			removeInteractionPoint.addActionListener(e -> 
			{
				manager.removeInteractionPoint();
				actions.remove(removeInteractionPoint);
				addAddInteractionPoint();
				initializeSubGUI();
				reAddComponents();
			});
		}
		//Actually Add, Always
		actions.add(removeInteractionPoint, 1);
	}
	public void update()
	{
		fileName.setText(manager.resource.getName());
		super.update();
	}
}
