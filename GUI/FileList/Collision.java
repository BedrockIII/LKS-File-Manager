package GUI.FileList;

import java.util.ArrayList;

import javax.swing.JMenuItem;
import javax.swing.filechooser.FileNameExtensionFilter;

import CommonFiles.Collision.ColReader;
import CommonFiles.Collision.CollisionObject;
import GUI.GUI;
import GUI.FileInfo.CollisionInfoGUI;
import GUI.FileInfo.CollisionObjectInfoGUI;
import bFM.GUIUtils;
import bFM.Nameable;
import bFM.OpenedFile;
import bFM.Settings;

@SuppressWarnings("serial")
public class Collision extends CollapseableFileList
{
	CollapseableFileList parent = null;
	ArrayList<CollisionObject> objects = new ArrayList<CollisionObject>();
	public Collision(OpenedFile file, int padding, CollapseableFileList parent) 
	{
		this.parent = parent;
		this.file = file;
		this.padding = padding;
		initializeAll();
	}
	protected void initializeAll()
	{
		fileTypes = new FileNameExtensionFilter("LKS Collision File", "col");
		initializeListGUI(padding);
		initializeSubGUI();
		addActions();
		reAddComponents();
	}
	private void addExportOBJAction() 
 	{
		actions.add(GUIUtils.createExportAction("Export as OBJ", ((Nameable) file).getName().substring(0, ((Nameable) file).getName().lastIndexOf('.')) + ".obj", "Collison File as OBJ", ((ColReader)file)::toOBJ));
	}
	protected void addActions()
	{
		addReplaceButton();
		replaceAsOBJAction();
		addExportAction();
		addExportOBJAction();
		addDeleteAction();
		addMouseListener();
		add(actions);
	}
	protected void addDeleteAction()
	{
		if(parent==null || padding == 0) return;
		JMenuItem replace = new JMenuItem("Delete File");
		replace.addActionListener(e -> 
		{
			parent.removeFile(this);
			GUI.update();
		});
		actions.add(replace);
	}
	protected void addReplaceButton()
	{
		actions.add(GUIUtils.createReplaceAction("Replace With Raw Data", ((Nameable) file).getName(), "col",this::replace, ((Nameable)file)::setName, parent));
	}
	private void replace(byte[] data)
	{
		subEntries.removeAll(subEntries);
		file.setData(data);
		initializeSubGUI();
	}
	private void replaceObj(byte[] data)
	{
		subEntries.removeAll(subEntries);
		((ColReader) file).replaceFromOBJ(data);
		initializeSubGUI();
	}
	public void initializeSubGUI() 
	{
		objects = ((ColReader)file).getObjects();
		for(CollisionObject object : objects)
		{
			if(object != null && object.isParentNode()) subEntries.add(new CollisionObjectListGUI(object, padding + Settings.indentSize));
		}
	}
	protected void replaceAsOBJAction()
	{
		actions.add(GUIUtils.createImportAction("Replace File (From .obj)", "Wavefront OBJ File", "obj", this::replaceObj, this));
	}
	public static class CollisionObjectListGUI extends CollapseableFileList
	{
		CollisionObject object;
		ArrayList<CollisionObject> children;
		public CollisionObjectListGUI(CollisionObject object, int padding) 
		{
			this.object = object;
			this.padding = padding;
			children = object.getChildren();
			initializeAll();
		}
		protected void initializeAll()
		{
			initializeListGUI(object.getName());
			initializeSubGUI();
			addActions();
			reAddComponents();
		}
		protected void addActions()
		{
			addExpandAllAction();
			addMouseListener();
			add(actions);
		}
		protected void initializeInfoGUI() 
		{
			this.infoGUI = new CollisionObjectInfoGUI(object);
		}
		public void update()
		{
			fileName.setText(object.getName());
			super.update();
		}
		public void initializeSubGUI()
		{
			subEntries.removeAll(subEntries);
			for(CollisionObject child : children)
			{
				subEntries.add(new CollisionObjectListGUI(child, padding + Settings.indentSize));
			}
		}
	}
	protected void initializeInfoGUI() 
	{
		infoGUI = new CollisionInfoGUI((ColReader)file);
	}
	public void update()
	{
		fileName.setText(((Nameable) file).getName());
		super.update();
	}
}
