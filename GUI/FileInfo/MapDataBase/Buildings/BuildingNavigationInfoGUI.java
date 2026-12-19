package GUI.FileInfo.MapDataBase.Buildings;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;

import javax.swing.Icon;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.Building.Navigation.BuildingNavigation;
import bFM.Settings;

@SuppressWarnings("serial")
public class BuildingNavigationInfoGUI extends GenericFileInfoGUI
{
	BuildingNavigation file;
	JPanel GridSelect = new JPanel();
	public BuildingNavigationInfoGUI(BuildingNavigation file) 
	{
		GridSelect = new JPanel();
		this.file = file;
		makeGUI();
		addGUI();
	}

	private void addGUI() 
	{
		GridBagConstraints layout = Settings.getDefaultConstraints();
		removeAll();
		layout.weighty = 1.0;
		add(GridSelect, layout);
		SwingUtilities.invokeLater(() -> 
		{
			int size = Math.max(getSize().height, getSize().width);
			GridSelect.setPreferredSize(new Dimension(size, size));
		});
	}
	private void makeGUI()
	{
		//Make Grid
		int rows = file.getHeight();
		int cols = file.getWidth();
		GridSelect.setLayout(new GridLayout(rows, cols));
		for(int i = 0; i < rows; i++)
		{
			
			for(int j = 0; j < cols; j++)
			{
				GridSelect.add(new Button(i, j));
			}
		}
	}
	private class Button extends JCheckBox
	{
		private Button(int row, int col)
		{
			this.setOpaque(false);
			this.setSelected(file.getValue(row, col));
			this.setSelectedIcon(new Icon()
			{
				public void paintIcon(Component c, Graphics g, int x, int y) 
				{
					return;
				}
				public int getIconWidth()
				{
					return 0;
				}
				public int getIconHeight()
				{
					return 0;
				}
			});
			this.setIcon(this.getSelectedIcon());
			this.addActionListener(e ->
			{
				file.setValue(row, col, this.isSelected());
			});
		}
		public void paint(Graphics g)
		{
			if(isSelected())
			{
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setColor(Color.WHITE);
				g2.fillRect(0, 0, getWidth() - 1, getHeight() - 1);
				g2.dispose();
			}
			else
			{
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setColor(Color.GRAY);
				g2.fillRect(0, 0, getWidth() - 1, getHeight() - 1);
				g2.dispose();
			}
		}
	}
}
