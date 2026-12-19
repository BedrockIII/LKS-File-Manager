package ResourceManagers.MapDatabaseManager.Building.BuildingResource;

import bFM.Data;
import bFM.Utils;

public class MapJump implements Data
{
	int buildingCode1 = -1;
	int buildingPoint1 = 0;
	int buildingCode2 = -1;
	int buildingPoint2 = 0;
	int num5;
	public MapJump()
	{
		
	}
	MapJump(String line)
	{
		initializeFromLine(line);
	}
	private void initializeFromLine(String line)
	{
		String[] data = line.split(",");
		if(data.length != 5)
		{
			throw new UnsupportedOperationException(String.format("Line has wrong amount of entries. Expected 5, Had: %d \n%s\n", data.length, line));
		}
		buildingCode1 = Utils.formatInt(data[0]);
		buildingPoint1 = Utils.formatInt(data[1]);
		buildingCode2 = Utils.formatInt(data[2]);
		buildingPoint2 = Utils.formatInt(data[3]);
		num5 = Utils.formatInt(data[4]);
	}
	public String toString()
	{
		return String.format("MPJP %d,%d,%d,%d,%d;\r\n", buildingCode1, buildingPoint1, buildingCode2, buildingPoint2, num5);
	}
	public void setData(byte[] data) 
	{
		initializeFromLine(Utils.decodeBytesToString(data));
	}
	public byte[] toBytes() 
	{
		throw new UnsupportedOperationException("toBytes() should not be called on type " + this.getClass());
	}
	public int getSize() 
	{
		return toBytes().length;
	}
	public int getBuildingCode1() {
		return buildingCode1;
	}
	public void setBuildingCode1(int buildingCode1) {
		this.buildingCode1 = buildingCode1;
	}
	public int getBuildingPoint1() {
		return buildingPoint1;
	}
	public void setBuildingPoint1(int buildingPoint1) {
		this.buildingPoint1 = buildingPoint1;
	}
	public int getBuildingCode2() {
		return buildingCode2;
	}
	public void setBuildingCode2(int buildingCode2) {
		this.buildingCode2 = buildingCode2;
	}
	public int getBuildingPoint2() {
		return buildingPoint2;
	}
	public void setBuildingPoint2(int buildingPoint2) {
		this.buildingPoint2 = buildingPoint2;
	}
	public int getNum5() {
		return num5;
	}
	public void setNum5(int num5) {
		this.num5 = num5;
	}
}
