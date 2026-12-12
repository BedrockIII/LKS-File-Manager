package GUI.FileInfo;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.JPanel;
import bFM.Settings;

public class MapPanel extends JPanel
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		Image backgroundImage = Settings.getMapImage();
		if (backgroundImage != null)
		{
			g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
		}
	}
}
