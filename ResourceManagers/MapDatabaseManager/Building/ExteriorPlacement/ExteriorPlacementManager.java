package ResourceManagers.MapDatabaseManager.Building.ExteriorPlacement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import bFM.Data;
import bFM.Utils;

public class ExteriorPlacementManager implements Data
{
	private static boolean filter = false;
	private static int xMin = 0;
	private static int zMin = 0;
	private static int xMax = 9999;
	private static int zMax = 9999;
	private static boolean AllOutside = false;
	ArrayList<ExteriorPlacement> places = new ArrayList<ExteriorPlacement>();
	public ExteriorPlacementManager(List<String> Lines)
	{
		initializeFromLines(Lines);
	}
	public ExteriorPlacementManager()
	{
	}
	private void initializeFromLines(List<String> Lines)
	{
		for(int i = 0; i<Lines.size(); i++)
		{
			String[] Line = splitList(Lines.get(i));
			if(Line.length==13)
			{
				ExteriorPlacement place = new ExteriorPlacement(Line);
				if(!filter||place.fitsFilter(xMin, xMax, zMin, zMax, AllOutside))
				{
					places.add(place);
				}
				
			}
			else if(Line.length==4)
			{
				SubDManager sdata = new SubDManager(Line);
				for(ExteriorPlacement place : places)
				{
					if(place.placeCode == sdata.code)
					{
						place.addSubData(sdata);
						break;
					}
				}
			}
		}
	}
	public static void filter(int xMin1, int xMax1, int zMin1, int zMax1, boolean AllOutside1)
	{
		xMin = xMin1;
		zMin = zMin1;
		xMax = xMax1;
		zMax = zMax1;
		AllOutside = AllOutside1;
		filter = true;
	}
	private static String[] splitList(String listStr)
	{//Split List into String Array
		final String validChars = "1234567890.-";
		ArrayList<String> list = new ArrayList<String>();
		String word = "";
		for(int i = 0; i < listStr.length(); i++)
		{
			if(validChars.indexOf(listStr.charAt(i))!=-1)
			{
				word+=listStr.charAt(i);
			}
			else if(listStr.charAt(i)==','||listStr.charAt(i)==';')
			{
				if(word.length()>0)
				{
					list.add(word);
					word = "";
				}
			}
		}
		if(word.length()>0)
		{
			list.add(word);
		}
		String[] ret = new String[list.size()];
		for(int i = 0; i < ret.length; i++)
		{
			ret[i]=list.get(i);
		}
		System.out.println(Arrays.toString(ret));
		return ret;
	}
	public String toString()
	{
		String ret = "NUM " + places.size() + ";\r\n";
		ArrayList<SubDManager> sdata = new ArrayList<SubDManager>();
		for(int i = 0; i<places.size(); i++)
		{
			ret +=places.get(i).toString();
			if(places.get(i).SubData != null)
			{
				sdata.add(places.get(i).SubData);
			}
		}
		
		for(int i = 0; i<sdata.size(); i++)
		{
			ret +=sdata.get(i).toString();
		}
		return ret;
	}
	public byte[] toBytes() 
	{
		return Utils.encodeStringToBytes(toString());
	}
	public ArrayList<ExteriorPlacement> getPlacements() {
		return places;
	}
	public void setData(byte[] data) 
	{
		places.removeAll(places);
		initializeFromLines(Utils.bytesToStrs(data));
	}
	public int getSize() 
	{
		return toBytes().length;
	}
}
