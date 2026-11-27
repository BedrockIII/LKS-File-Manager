package ResourceManagers.MSDBManager.Definition.Attack;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

import bFM.Data;
import bFM.Utils;

public class MobAttackInfo implements Data
{
	String AnimationName;//16
	String WindUpAnimationName;//16
	float num0; //4
	float num1; //4
	float num2; //4
	float num3; //4
	float num4;//4
	float num5; //4
	float num6;//4
	float num7;//4
	float num8;//4
	float num9;//4
	float num10;//4
	float num11;//4
	int attackCode;//2
	ArrayList<MobAttackCol> Collisions = new ArrayList<MobAttackCol>();
	//int num13;//2, collision index
	//int num14;//2 collision amount
	int num16;//
	int num17;//
	int num18;//
	int num19;//
	int num20;//
	int num21;//
	public MobAttackInfo()
	{
		AnimationName = "New Attack Animation";
		WindUpAnimationName = "New Attack";
		num0 = 0;
		num1 = 0;
		num2 = 0;
		num3 = 0;
		num4 = 0;
		num5 = 0;
		num6 = 0;
		num7 = 0;
		num8 = 0;
		num9 = 0;
		num10 = 0;
		num11 = 0;
		attackCode = -1;
		num16 = 0;
		num17 = 1;
		num18 = 0;
		num19 = 1;
		num20 = 0;
		num21 = 1;
	}
	public MobAttackInfo(byte[] data, ArrayList<MobAttackCol> Collisions)
	{
		ByteBuffer data2 = ByteBuffer.wrap(data);
		AnimationName = Utils.decodeBytesToString(bFM.Utils.removeEmptySpace(Arrays.copyOfRange(data, 0, 16)));
		WindUpAnimationName = Utils.decodeBytesToString(bFM.Utils.removeEmptySpace(Arrays.copyOfRange(data, 16, 32)));
		num0 = data2.getFloat(32);
		num1 = data2.getFloat(36);
		num2 = data2.getFloat(40);
		num3 = data2.getFloat(44);
		num4 = data2.getFloat(48);
		num5 = data2.getFloat(52);
		num6 = data2.getFloat(56);
		num7 = data2.getFloat(60);
		num8 = data2.getFloat(64);
		num9 = data2.getFloat(68);
		num10 = data2.getFloat(72);
		num11 = data2.getFloat(76);
		attackCode = Utils.getShort(data, 80);
		int CollisionIndex = Utils.getShort(data, 82);
		int CollisionCount = Utils.getShort(data, 84);
		for(int i = 0; i < CollisionCount; i++)
		{
			this.Collisions.add(Collisions.get(CollisionIndex + i));
		}
		num16 = data[86];
		num17 = data[87];
		num18 = data[88];
		num19 = data[89];
		num20 = data[90];
		num21 = data[91];
	}
	public String toString()
	{
		return "Mob Attack Info " +attackCode+": \"" + AnimationName + "\", \"" + WindUpAnimationName + "\", " + num0 + ", " + num1 + ", " +
				num2 + ", " +num3 + ", " +num4 + ", " +num5 + ", " +num6 + ", " +num7 + ", " +num8 + ", " + 
				num9 + ", " +num10 + ", " +num11 + ", " +
				", " +num16 + ", "  +num18 + ", "  +num20 + ", " + "\n";
	}
	protected byte[] toBytes(int collisionIndex) 
	{
		byte[] ret = null;
		try {
			ret = Utils.encodeStringToBytes(AnimationName, Charset.forName("Shift-JIS"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		byte[] ret2 = new byte[16];
		for(int i = 0; i < ret2.length && i < ret.length; i++)
		{
			ret2[i] = ret[i];
		}
		try {
			ret2 = Utils.mergeArrays(ret2, Utils.encodeStringToBytes(WindUpAnimationName,Charset.forName("Shift-JIS")));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		byte[] finalRet = new byte[32];
		for(int i = 0; i < finalRet.length && i < ret2.length; i++)
		{
			finalRet[i] = ret2[i];
		}
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num0).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num1).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num2).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num3).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num4).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num5).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num6).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num7).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num8).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num9).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num10).array());
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(num11).array());
		finalRet = Utils.mergeArrays(finalRet, Utils.toByteArr(attackCode, 2));
		finalRet = Utils.mergeArrays(finalRet, Utils.toByteArr(collisionIndex, 2));
		finalRet = Utils.mergeArrays(finalRet, Utils.toByteArr(Collisions.size(), 2));
		finalRet = Utils.mergeArrays(finalRet, (byte)num16);
		finalRet = Utils.mergeArrays(finalRet, (byte)num17);
		finalRet = Utils.mergeArrays(finalRet, (byte)num18);
		finalRet = Utils.mergeArrays(finalRet, (byte)num19);
		finalRet = Utils.mergeArrays(finalRet, (byte)num20);
		finalRet = Utils.mergeArrays(finalRet, (byte)num21);
		
		return finalRet;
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
		return 92;
	}
	public ArrayList<MobAttackCol> getCollisions()
	{
		return Collisions;
	}
	public String getAnimationName() {
		return AnimationName;
	}
	public void setAnimationName(String animationName) {
		AnimationName = animationName;
	}
	public String getWindUpAnimationName() {
		return WindUpAnimationName;
	}
	public void setWindUpAnimationName(String displayName) {
		WindUpAnimationName = displayName;
	}
	public float getNum0() {
		return num0;
	}
	public void setNum0(float num0) {
		this.num0 = num0;
	}
	public float getNum1() {
		return num1;
	}
	public void setNum1(float num1) {
		this.num1 = num1;
	}
	public float getNum2() {
		return num2;
	}
	public void setNum2(float num2) {
		this.num2 = num2;
	}
	public float getNum3() {
		return num3;
	}
	public void setNum3(float num3) {
		this.num3 = num3;
	}
	public float getNum4() {
		return num4;
	}
	public void setNum4(float num4) {
		this.num4 = num4;
	}
	public float getNum5() {
		return num5;
	}
	public void setNum5(float num5) {
		this.num5 = num5;
	}
	public float getNum6() {
		return num6;
	}
	public void setNum6(float num6) {
		this.num6 = num6;
	}
	public float getNum7() {
		return num7;
	}
	public void setNum7(float num7) {
		this.num7 = num7;
	}
	public float getNum8() {
		return num8;
	}
	public void setNum8(float num8) {
		this.num8 = num8;
	}
	public float getNum9() {
		return num9;
	}
	public void setNum9(float num9) {
		this.num9 = num9;
	}
	public float getNum10() {
		return num10;
	}
	public void setNum10(float num10) {
		this.num10 = num10;
	}
	public float getNum11() {
		return num11;
	}
	public void setNum11(float num11) {
		this.num11 = num11;
	}
	public int getAttackCode() {
		return attackCode;
	}
	public void setAttackCode(int attackCode) {
		this.attackCode = attackCode;
	}
	public int getNum16() {
		return num16;
	}
	public void setNum16(int num16) {
		this.num16 = num16;
	}
	public int getNum18() {
		return num18;
	}
	public void setNum18(int num18) {
		this.num18 = num18;
	}
	public int getNum20() {
		return num20;
	}
	public void setNum20(int num20) {
		this.num20 = num20;
	}
	public String toCSV()
	{
		String ret = attackCode+", " + WindUpAnimationName + ", " + AnimationName + ", " + num0 + ", " + num1 + ", " +
				num2 + ", " +num3 + ", " +num4 + ", " +num5 + ", " +num6 + ", " +num7 + ", " +num8 + ", " + 
				num9 + ", " +num10 + ", " +num11 +  ", " +num16+ ", " +num17 + ", "  +num18+ ", " +num19 + ", "
				+num20+ ", " +num21;
		for(MobAttackCol c : Collisions)
		{
			ret += c.toCSV();
		}
		
		return ret + "\n";
	}
	public int getNum17() {
		return num17;
	}
	public void setNum17(int num17) {
		this.num17 = num17;
	}
	public int getNum19() {
		return num19;
	}
	public void setNum19(int num19) {
		this.num19 = num19;
	}
	public int getNum21() {
		return num21;
	}
	public void setNum21(int num21) {
		this.num21 = num21;
	}
}
