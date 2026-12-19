package GUI.FileInfo.MapDataBase;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MapDatabaseManager.GroundConfiguration.GroundMemoryAssignment;
import ResourceManagers.MapDatabaseManager.GroundConfiguration.GroundMemoryAssignmentManager;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class GroundMemoryAssignmentInfoGUI extends GenericFileInfoGUI
{
	GroundMemoryAssignmentManager file;
	JPanel GridSelect = new JPanel();
	LabeledInputBox Selected = new LabeledInputBox("Selected Grid", new JPanel());
	LabeledInputBox Memory = new LabeledInputBox("Assigned Memory Blocks", new JPanel());
	LabeledInputBox HasSea = new LabeledInputBox("Has Water", new JPanel());
	Image backgroundImage;
	public GroundMemoryAssignmentInfoGUI(GroundMemoryAssignmentManager file) 
	{
		GridSelect = new JPanel()
		{
			protected void paintComponent(Graphics g)
			{
				super.paintComponent(g);
				Image backgroundImage = Settings.getMapImage();
				if (backgroundImage != null)
				{
					g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
				}
			}
		};
		this.file = file;
		makeGUI();
		addGUI();
	}

	private void addGUI() 
	{
		GridBagConstraints layout = Settings.getDefaultConstraints();
		removeAll();
		add(Selected, layout);
		add(Memory, layout);
		add(HasSea, layout);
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
		GridSelect.setLayout(new GridLayout(18, 18));
		for(int i = 0; i < 18; i++)
		{
			
			for(int j = 0; j < 18; j++)
			{
				GridSelect.add(new Button(i * 100 + j));
			}
		}
		selectGrid(811);
	}
	private void selectGrid(int Grid)
	{
		int row = Grid/100;
		int col = Grid%100;
		GroundMemoryAssignment grid = file.getChunk(row, col);
		Selected.setRightComponent(new JLabel("" + Grid));
		Memory.setRightComponent(GUIUtils.createUpdatingIntTextField(grid.getMemory(), grid::setMemory));
		HasSea.setRightComponent(GUIUtils.createCheckBox(grid.getSea(), grid::setSea));
	}
	public void update()
	{
		for(Component c : GridSelect.getComponents())
		{
			if(c instanceof Button)
			{
				((Button) c).update();
			}
		}
		super.update();
	}
	private class Button extends JButton
	{
		int Grid;
		private Button(int Grid)
		{
			super(String.format("<html><font color='while'>%04d<br>(%d)</html>", Grid, file.getChunk(Grid/100, Grid%18).getMemory()));
			this.setOpaque(false);
			this.Grid = Grid;
			this.addActionListener(e -> {
				selectGrid(Grid);
			});
		}
		private void update()
		{
			this.setText(String.format("<html><font color='while'>%04d<br>(%d)</html>", Grid, file.getChunk(Grid/100, Grid%100).getMemory()));
			
			int memory = file.getChunk(Grid/100, Grid%100).getMemory();
			double quality = (memory-150) / 750.0;
			int color = Math.min(Math.max((int)(quality*255), 0), 255);
			this.setBackground(new Color(255, 0 ,0, color));
			repaint();
		}
		protected void paintComponent(Graphics g)
		{
			Graphics2D g2 = (Graphics2D) g.create();
			g2.setColor(this.getBackground());
			g2.fillRect(0, 0, getWidth(), getHeight());
			g2.dispose();
			super.paintComponent(g);
		}
	}
}
