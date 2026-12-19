package GUI.FileList.Resources.MapDB.Building;

import GUI.FileInfo.MapDataBase.Buildings.BuildingNavigationInfoGUI;
import GUI.FileList.FileList;
import ResourceManagers.MapDatabaseManager.Building.Navigation.BuildingNavigation;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class NavigationListGUI extends FileList
{
	BuildingNavigation file;
	BuildingListGUI parent;
	public NavigationListGUI(BuildingNavigation entry, BuildingListGUI parent)
	{
		padding = parent.getPadding() + Settings.indentSize;
		this.file = entry;
		super.file = entry;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll() 
	{
		initializeListGUI("Navigation Data");
		addActions();
	}
	protected void initializeInfoGUI() 
	{
		setInfoGUI(new BuildingNavigationInfoGUI(file));
	}
	protected void addActions() 
	{
		//Add and remove are both to be done by the building.
		addExportAsBMPAction();
		addReplaceBMPAction();
		add(actions);
		addMouseListener();
	}
	private void addExportAsBMPAction()
	{
		actions.add(GUIUtils.createExportAction("Export as Bitmap", String.format("%5d.bmp", file.getBuildingCode()), "bMos", file::toBMP));
	}
	private void addReplaceBMPAction()
	{
		actions.add(GUIUtils.createImportAction("Replace from Bitmap", "Bitmap (.bmp)", 
				"bmp", file::replaceBMP, this));
	}
}