package GUI.FileList;

import GUI.FileInfo.EventInfoGUI;
import VMC.VMCConverter;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class EventListGUI extends FileList
{
	CollapseableFileList parent;
	VMCConverter vmc;
	public EventListGUI(VMCConverter file, CollapseableFileList parent)
	{
		vmc = file;
		this.file = file;
		this.padding = parent.getPadding() + Settings.indentSize;
		this.parent = parent;
		initializeAll();
	}
	protected void initializeAll()
	{
		initializeListGUI(vmc.getName());
		addActions();
	}
	protected void initializeInfoGUI()
	{
		infoGUI = new EventInfoGUI(vmc);
	}
	protected void addActions()
	{
		addExportAction();
		addReplaceButton();
		addMouseListener();
		add(actions);
	}
	protected void addReplaceButton()
	{
		actions.add(GUIUtils.createReplaceAction("Replace With Raw Data", "VMC File", null, vmc::setData, vmc::setName, parent));
	}
	public void update()
	{
		fileName.setText(vmc.getName());
		super.update();
	}
}
