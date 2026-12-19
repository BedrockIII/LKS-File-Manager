package ResourceManagers.MapDatabaseManager.Building.BuildingResource;

import java.util.ArrayList;

import bFM.Data;

public class Animation implements Data
{
	String name;
	float num1;
	float num2;
	float num3;
	public Animation(String Line)
	{
		String[] line = bFM.Utils.toStrArr(Line);
		if(line.length!=4)return;
		name = line[0];
		name = name.replaceAll("^[\"']|[\"']$", "");
		num1 = bFM.Utils.strToFloat(line[1]);
		num2 = bFM.Utils.strToFloat(line[2]);
		num3 = bFM.Utils.strToFloat(line[3]);
	}
	public Animation()
	{
		name = "New Animation";
	}
	public String toString()
	{
		//"ANMPRM \"" + name + "\"," + num1 + "," + num2 + "," + num3 + ";\r\n";
		return String.format("ANMPRM \"%s\",%.1f,%.3f,%.1f", name, num1, num2, num3);
		
	}
	public void setData(byte[] data) 
	{
		throw new UnsupportedOperationException("setData(byte[] data) should not be called on type " + this.getClass());
	}
	public byte[] toBytes() 
	{
		throw new UnsupportedOperationException("toBytes() should not be called on type " + this.getClass());
	}
	public int getSize() 
	{
		throw new UnsupportedOperationException("getSize() should not be called on type " + this.getClass());
	}
	public String getName()
	{
		return name;
	}
}
