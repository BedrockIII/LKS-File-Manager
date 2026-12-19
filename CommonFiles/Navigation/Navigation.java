package CommonFiles.Navigation;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

import javax.imageio.ImageIO;

import bFM.Data;

public class Navigation implements Data
{
	protected boolean[][] coordinates;
	protected Navigation() {};
	public Navigation(byte[] data)
	{
		initializeFromBytes(data);
	}
	public static Navigation fromBMP(byte[] data)
	{
		Navigation ret = new Navigation();
		ret.initializeFromBMP(data);
		return ret;
	}
	private void initializeFromBytes(byte[] data)
	{
		int collumns = 128;
		int rows = data.length/collumns;
		if(rows*collumns != data.length)
		{
			throw new IllegalArgumentException("You were wrong bedrock, this isnt always divisible by 128. Investigate.");
		}
		ByteBuffer file = ByteBuffer.wrap(data);
		coordinates = new boolean[rows][collumns];
		for(int i = 0; i < rows*collumns; i++)
		{
			boolean state;
			byte datum = file.get(i + 8);
			if(datum == 0x01)
			{
				state = false;
			}
			else if(datum ==0x10)
			{
				state = true;
			}
			else
			{
				throw new IllegalArgumentException("You were wrong bedrock, this isnt always 0x01 or 0x10. Investigate.");
			}
			
			coordinates[i/collumns][i%collumns] = state;
		}
	}
	public void replaceBMP(byte[] data)
	{
		initializeFromBMP(data);
	}
	protected void initializeFromBMP(byte[] data)
	{
		
		try
		{
			BufferedImage image = ImageIO.read(new ByteArrayInputStream(data));
			int width = image.getWidth();
			int height = image.getHeight();
			coordinates = new boolean[width][height];
			
			for (int col = 0; col < height; col++)
			{
				for (int row = 0; row < width; row++)
				{
					int rgb = image.getRGB(row, col) & 0xFFFFFF;
					coordinates[row][col] = (rgb == 0x0);//false for anything non-black, incase it isnt a monochrome image
				}
			}
		} catch (IOException e) {}//Impossible
	}
	public byte[] toBMP()
	{
		int width = coordinates[0].length;
		int height = coordinates.length;
		
		BufferedImage image = new BufferedImage(height, width, BufferedImage.TYPE_BYTE_BINARY);//Monocrhome
		
		WritableRaster raster = image.getRaster();
		
		for (int col = 0; col < height; col++)
		{
			for (int row = 0; row < width; row++)
			{
				if(coordinates[col][row] == true)
				{
					raster.setSample(col, row, 0, 0);
				}
				else
				{
					raster.setSample(col, row, 0, 1);
				}
			}
		}
		for (int y = 0; y < height; y++)
		{
			for (int x = 0; x < width; x++)
			{
				// Set sample to 1 for white (true) or 0 for black (false)
				
			 }
		}
		ByteArrayOutputStream ret = new ByteArrayOutputStream();
		try
		{
			ImageIO.write(image, "BMP", ret);
		} catch (IOException e) {} // Impossible
		return ret.toByteArray();
	}
	public void setData(byte[] data) 
	{
		initializeFromBytes(data);
	}
	public byte[] toBytes() 
	{
		ByteBuffer ret = ByteBuffer.allocate(getSize());
		short rows = (short) coordinates.length;
		short collumns = (short) coordinates[0].length;
		for(int i = 0; i < rows * collumns; i++)
		{
			boolean state = coordinates[i/collumns][i%collumns];
			if(state)
			{
				//0x10
				ret.put(i+8, (byte) 0x10);
			}
			else
			{
				//0x01
				ret.put(i+8, (byte) 0x01);
			}
		}
		return ret.array();
	}
	public int getSize() 
	{
		return coordinates.length * coordinates[0].length;
	}
	public int getWidth()
	{
		return coordinates.length;
	}
	public int getHeight()
	{
		return coordinates[0].length;
	}
	public void setValue(int row, int col, boolean selected)
	{
		coordinates[col][row] = selected;
	}
	public boolean getValue(int row, int col)
	{
		return coordinates[col][row];
	}
}
