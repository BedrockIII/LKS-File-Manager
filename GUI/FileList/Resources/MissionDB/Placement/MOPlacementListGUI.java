package GUI.FileList.Resources.MissionDB.Placement;

import GUI.FileInfo.MissionDataBase.PlacementInfoGUI;
import GUI.FileList.CollapseableFileList;
import GUI.FileList.Resources.MissionObjectDatabase;
import GUI.FileList.Resources.MissionDB.Placement.Area.RandomAreasListGUI;
import GUI.FileList.Resources.MissionDB.Placement.Group.GroupCategoriesListGUI;
import ResourceManagers.MSDBManager.Placement.MissionObjectPlacementManager;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class MOPlacementListGUI extends CollapseableFileList
{
	public MissionObjectPlacementManager data;
	public MissionObjectDatabase parent;
	
	//Things
	RandomAreasListGUI RandomPlaces;
	GroupCategoriesListGUI Groups;
	public MOPlacementListGUI(MissionObjectPlacementManager file, int padding, MissionObjectDatabase parent) 
	{
		this.parent = parent;
		this.file = file;
		data = file;
		this.padding = padding;
		initializeAll();
	}
	public void initializeSubGUI() 
	{
		subEntries.removeAll(subEntries);
		Groups = new GroupCategoriesListGUI(data, padding + Settings.indentSize, this);
		subEntries.add(Groups);
		RandomPlaces = new RandomAreasListGUI(data.getAreaList(), padding + Settings.indentSize, this);
		subEntries.add(RandomPlaces);
	}
	protected void initializeAll() 
	{
		initializeListGUI("Mission Object Placements");
		initializeSubGUI();
		initializeInfoGUI();
		addActions();
		reAddComponents();
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new PlacementInfoGUI(data);
	}
	protected void addActions() 
	{
		addExpandAllAction();
		addCollapseAllAction();
		addImportBMosAction();
		addReplaceBMosAction();
		exportAsBMosAction();
		add(actions);
		addMouseListener();
	}
	private void addImportBMosAction()
	{
		actions.add(GUIUtils.createImportAction("Import from bMos", "Bedrock's Intermediate Mission Object Format", 
				"bMos", this::importBMos, this));
	}
	private void addReplaceBMosAction()
	{
		actions.add(GUIUtils.createImportAction("Replace from bMos", "Bedrock's Intermediate Mission Object Format", 
				"bMos", this::replaceBMos, this));
	}
	private void replaceBMos(byte[] data)
	{
		subEntries.removeAll(subEntries);
		this.data.replaceBMos(data);
		initializeSubGUI();
		reAddComponents();
	}
	private void importBMos(byte[] data)
	{
		subEntries.removeAll(subEntries);
		this.data.importBMos(data);
		initializeSubGUI();
		reAddComponents();
	}
	public void exportAsBMosAction() 
	{
		actions.add(GUIUtils.createExportAction("Export as bMos", "Enemies.bMos", "bMos", data::toBMos));
	}
	public void reOrganizeByCategory()
	{
		Groups.reOrganizeByCategory();
	}
}
