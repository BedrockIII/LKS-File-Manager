package ResourceManagers.MSDBManager.Definition.AI;

import java.nio.charset.Charset;
import java.util.Arrays;

import bFM.Data;
import bFM.Utils;

public class MobAi implements Data
{
	int num0; //First 2 Bytes
	int num1; //Next 2 Bytes
	int num2a; //Next Byte
	int num2b; //Next Byte
	int num3a; //Next 2 Bytes
	int num3b; //Next Byte
	int num4a; //Next Byte
	int num4b; //Next 2 Bytes
	int num5a; //Next Byte
	int num5b; //Next 2 Bytes
	int num6; //Next 2 Bytes
	int num7; //Next 2 Bytes
	int num8; //Next 2 Bytes
	int aiId; //Next 2 Bytes
	String AiType; //Next 32 Bytes
	public MobAi(byte[] data)
	{
		num0 = Utils.getShort(data, 0);
		num1 = Utils.getShort(data, 2);
		num2a = data[4];
		num2b = data[5];
		num3a = data[6];
		num3b = data[7];
		num4a = data[8];
		num4b = data[9];
		num5a = data[10];
		num5b = data[11];
		num6 = Utils.getShort(data, 12);
		num7 = Utils.getShort(data, 14);
		num8 = Utils.getShort(data, 16);
		aiId = Utils.getShort(data, 18);
		AiType = Utils.decodeBytesToString(bFM.Utils.removeEmptySpace(Arrays.copyOfRange(data, 20, 52)));
	}
	public MobAi()
	{
		AiType = "New AI Type";
		num0 = -1;
		num1 = -1;
		num2a = -1;
		num2b = -1;
		num3a = -1;
		num3b = -1;
		num4a = -1;
		num4b = -1;
		num5a = -1;
		num5b = -1;
		num6 = -1;
		num7 = -1;
		num8 = -1;
		aiId = -1;
	}
	public byte[] toBytes() 
	{
		byte[] ret = Utils.toByteArr(num0, 2);
		ret = Utils.mergeArrays(ret, Utils.toByteArr(num1, 2));
		ret = Utils.mergeArrays(ret, (byte)num2a);
		ret = Utils.mergeArrays(ret, (byte)num2b);
		ret = Utils.mergeArrays(ret, (byte)num3a);
		ret = Utils.mergeArrays(ret, (byte)num3b);
		ret = Utils.mergeArrays(ret, (byte)num4a);
		ret = Utils.mergeArrays(ret, (byte)num4b);
		ret = Utils.mergeArrays(ret, (byte)num5a);
		ret = Utils.mergeArrays(ret, (byte)num5b);
		ret = Utils.mergeArrays(ret, Utils.toByteArr(num6, 2));
		ret = Utils.mergeArrays(ret, Utils.toByteArr(num7, 2));
		ret = Utils.mergeArrays(ret, Utils.toByteArr(num8, 2));
		ret = Utils.mergeArrays(ret, Utils.toByteArr(aiId, 2));
		try {
			ret = Utils.mergeArrays(ret, Utils.encodeStringToBytes(AiType, Charset.forName("Shift-JIS")));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		byte[] finalRet = new byte[52];
		for(int i = 0; i < finalRet.length && i < ret.length; i++)
		{
			finalRet[i] = ret[i];
		}
		return finalRet;
	}
	public void setData(byte[] data)
	{
		num0 = Utils.getShort(data, 0);
		num1 = Utils.getShort(data, 2);
		num2a = data[4];
		num2b = data[5];
		num3a = data[6];
		num3b = data[7];
		num4a = data[8];
		num4b = data[9];
		num5a = data[10];
		num5b = data[11];
		num6 = Utils.getShort(data, 12);
		num7 = Utils.getShort(data, 14);
		num8 = Utils.getShort(data, 16);
		aiId = Utils.getShort(data, 18);
		AiType = Utils.decodeBytesToString(bFM.Utils.removeEmptySpace(Arrays.copyOfRange(data, 20, 52)));
	}
	public int getSize()
	{
		return 52;
	}
	public String getName()
	{
		return AiType;
	}
	public void setName(String name)
	{
		AiType = name;
	}
	public int getNum0() {
		return num0;
	}
	public void setNum0(int num0) {
		this.num0 = num0;
	}
	public int getNum1() {
		return num1;
	}
	public void setNum1(int num1) {
		this.num1 = num1;
	}
	public int getNum2a() {
		return num2a;
	}
	public void setNum2a(int num2a) {
		this.num2a = num2a;
	}
	public int getNum2b() {
		return num2b;
	}
	public void setNum2b(int num2b) {
		this.num2b = num2b;
	}
	public int getNum3a() {
		return num3a;
	}
	public void setNum3a(int num3a) {
		this.num3a = num3a;
	}
	public int getNum3b() {
		return num3b;
	}
	public void setNum3b(int num3b) {
		this.num3b = num3b;
	}
	public int getNum4a() {
		return num4a;
	}
	public void setNum4a(int num4a) {
		this.num4a = num4a;
	}
	public int getNum4b() {
		return num4b;
	}
	public void setNum4b(int num4b) {
		this.num4b = num4b;
	}
	public int getNum5a() {
		return num5a;
	}
	public void setNum5a(int num5a) {
		this.num5a = num5a;
	}
	public int getNum5b() {
		return num5b;
	}
	public void setNum5b(int num5b) {
		this.num5b = num5b;
	}
	public int getNum6() {
		return num6;
	}
	public void setNum6(int num6) {
		this.num6 = num6;
	}
	public int getNum7() {
		return num7;
	}
	public void setNum7(int num7) {
		this.num7 = num7;
	}
	public int getNum8() {
		return num8;
	}
	public void setNum8(int num8) {
		this.num8 = num8;
	}
	public int getAiId() {
		return aiId;
	}
	public void setAiId(int aiId) {
		this.aiId = aiId;
	}
	public String toCSV()
	{
		return String.format("%d,%s,%d,%d,%d,%d,%d,%d,%d,%d,%d,%d,%d,%d,%d\n", aiId, AiType, num0, num1, num2a, num2b, 
				num3a, num3b, num4a, num4b, num5a, num5b, num6, num7, num8);
	}
}

