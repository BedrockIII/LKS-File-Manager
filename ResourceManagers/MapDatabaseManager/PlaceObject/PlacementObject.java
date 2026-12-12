package ResourceManagers.MapDatabaseManager.PlaceObject;

import java.nio.ByteBuffer;

import bFM.Data;
import bFM.Utils;

public class PlacementObject implements Data
{
	public final static int PLACEMENT_OBJECT_SIZE = 96;
	String FilePath;//32 Bytes, 0 ofs
	String VFP_Name;//16 Bytes, 32 ofs
	int num1;//4 Bytes, 52 ofs
	int num1b;//4 Bytes, 56 ofs
	int num1c;//4 Bytes, 60 ofs
	int num2;//4 Bytes, 64 ofs
	int num3;//4 Bytes, 80 ofs
	int num4;//4 Bytes, 88 ofs
	int num5;//4 Bytes, 92 ofs
	public PlacementObject(byte[] data)
	{
		initializeFromBytes(data);
	}
	public PlacementObject()
	{
		FilePath = "";
		VFP_Name = "";
		num1 = 0;
		num2 = 0;
		num3 = 0;
		num4 = 0;
		num5 = 0;
	}
	private void initializeFromBytes(byte[] dataArr)
	{
		ByteBuffer data = ByteBuffer.wrap(dataArr);
		byte[] pathBytes = new byte[32];
		data.get(0, pathBytes, 0, 32);
		byte[] nameBytes = new byte[16];
		data.get(32, nameBytes, 0, 16);
		FilePath = Utils.decodeBytesToString(pathBytes);
		VFP_Name = Utils.decodeBytesToString(nameBytes);
		num1 = data.getInt(52);
		num1b = data.getInt(56);
		num1c = data.getInt(60);
		num2 = data.getInt(64);
		num3 = data.getInt(80);
		num4 = data.getInt(88);
		num5 = data.getInt(92);
	}
	public void setData(byte[] data) 
	{
		initializeFromBytes(data);
	}
	public byte[] toBytes() 
	{
		ByteBuffer ret = ByteBuffer.allocate(PLACEMENT_OBJECT_SIZE);
		ret.put(0, Utils.encodeStringToBytes(FilePath), 0, Math.min(FilePath.length(), 31));
		ret.put(32, Utils.encodeStringToBytes(VFP_Name), 0, Math.min(VFP_Name.length(), 15));
		ret.putInt(52, num1);
		ret.putInt(56, num1b);
		ret.putInt(60, num1c);
		ret.putInt(64, num2);
		ret.putInt(80, num3);
		ret.putInt(88, num4);
		ret.putInt(92, num5);
		return ret.array();
	}
	public int getSize() 
	{
		return PLACEMENT_OBJECT_SIZE;
	}
	public String getName()
	{
		return VFP_Name;
	}
	public String getFilePath() {
		return FilePath;
	}
	public void setFilePath(String filePath) {
		FilePath = filePath;
	}
	public void setName(String vFP_Name) {
		VFP_Name = vFP_Name;
	}
	public int getNum1() {
		return num1;
	}
	public void setNum1(int num1) {
		this.num1 = num1;
	}
	public int getNum1b() {
		return num1b;
	}
	public void setNum1b(int num1b) {
		this.num1b = num1b;
	}
	public int getNum1c() {
		return num1c;
	}
	public void setNum1c(int num1c) {
		this.num1c = num1c;
	}
	public int getNum2() {
		return num2;
	}
	public void setNum2(int num2) {
		this.num2 = num2;
	}
	public int getNum3() {
		return num3;
	}
	public void setNum3(int num3) {
		this.num3 = num3;
	}
	public int getNum4() {
		return num4;
	}
	public void setNum4(int num4) {
		this.num4 = num4;
	}
	public int getNum5() {
		return num5;
	}
	public void setNum5(int num5) {
		this.num5 = num5;
	}
}
