package ResourceManagers.MSDBManager.Definition.Attack;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

import bFM.Data;
import bFM.Utils;

public class MobAttackElem implements Data
{
	public enum AttackElementalEffect
	{
		NO_ELEMENT("No Effect", 0),
		POSION("Poison", 1),
		PARALYSIS("Paralysis", 2),
		SLOWNESS("Slowness", 3),
		SLEEP("Drowsiness", 4),
		CONFUSION("Confusion", 5),
		DESPAIR("Despair", 6),
		BURN("Burn", 7),
		FREEZE("Freeze", 8),
		RAGE("Rage", 9),
		PETRIFICATION("Petrification", 10);
		
		final String text;
		public final int id;
		AttackElementalEffect(String text, int id)
		{
			this.text = text;
			this.id = id;
		}
		public String toString()
		{
			return text;
		}
		public static AttackElementalEffect getAttackElementalEffect(int id)
		{
			switch(id) {
			case 0:
				return NO_ELEMENT;
			case 1:
				return POSION;
			case 2:
				return PARALYSIS;
			case 3:
				return SLOWNESS;
			case 4:
				return SLEEP;
			case 5:
				return CONFUSION;
			case 6:
				return DESPAIR;
			case 7:
				return BURN;
			case 8:
				return FREEZE;
			case 9:
				return RAGE;
			case 10:
				return PETRIFICATION;
			}
			return NO_ELEMENT;
		}
	}
	//Hit Effects
	final static int NO_EFFECT = 0;
	final static int NO_EFFECT_2 = 1;
	final static int ROLL_OVER = 2;
	final static int ROLL_OVER_2 = 3;
	final static int ROLL_OVER_3 = 4;
	final static int aaaaa = 5;
	final static int wef = 6;
	final static int wegw = 7;
	final static int TP_TO_KING = 8;
	final static int wgewg = 9;
	final static int wr = 10;
	final static int BLOW_AWAY = 11;
	final static int RUN_TO_KING = 16;
	
	
	int ElementID;//2
	int Damage;//2
	int atkNum2;//2
	int HitTypes;//2
	int ElementalType;//2
	int atkNum5;//2
	String SoundEffect;//16 bytes
	float atkNum6;
	byte atkNum7;
	byte atkNum8;
	byte HitEffect; //IE roll or blow away
	byte atkNum10;
	public MobAttackElem(byte[] data)
	{
		ElementID = bFM.Utils.getShort(data, 0);
		Damage = bFM.Utils.getShort(data, 2);
		atkNum2 = bFM.Utils.getShort(data, 4);
		HitTypes = bFM.Utils.getShort(data, 6);
		ElementalType = bFM.Utils.getShort(data, 8);
		atkNum5 = bFM.Utils.getShort(data, 10);
		SoundEffect = Utils.decodeBytesToString(bFM.Utils.removeEmptySpace(Arrays.copyOfRange(data, 12, 28)));
		atkNum6 = ByteBuffer.wrap(data).order(ByteOrder.BIG_ENDIAN).getFloat(28);
		atkNum7 = data[32];
		atkNum8 = data[33];
		HitEffect = data[34];
		atkNum10 = data[35];
	}
	public MobAttackElem()
	{
		ElementID = -1;
		Damage = 1;
		atkNum2 = 0;
		HitTypes = 0;
		ElementalType = 0;
		atkNum5 = 0;
		SoundEffect = "";
		atkNum6 = 0;
		atkNum7 = 0;
		atkNum8 = 0;
		HitEffect = NO_EFFECT;
		atkNum10 = 0;
	}
	public MobAttackElem(String line)
	{
		// Parse from CSV
		String[] data = Utils.toStrArr(line);
		ElementID = Utils.strToInt(data[0]);
		Damage = Utils.strToInt(data[1]);
		atkNum2 = Utils.strToInt(data[2]);
		HitTypes = Utils.strToInt(data[3]);
		ElementalType = Utils.strToInt(data[4]);
		atkNum5 = Utils.strToInt(data[5]);
		SoundEffect = Utils.formatString(data[6]);
		atkNum6 = Utils.strToFloat(data[7]);
		atkNum7 = (byte) Utils.strToInt(data[8]);
		atkNum8 = (byte) Utils.strToInt(data[9]);
		HitEffect = (byte) Utils.strToInt(data[10]);
		atkNum10 = (byte) Utils.strToInt(data[11]);
	}
	public String toString()
	{
		return "Attack Element " + ElementID + ", " + Damage + ", " + atkNum2 + ", " + HitTypes + 
				", " + ElementalType + ", " + atkNum5 + ", \"" + SoundEffect + "\", " + atkNum6 + ", " + atkNum7 + ", " + atkNum8 + ", " + HitEffect + ", " + atkNum10+"\n";
	}
	public byte[] toBytes() 
	{
		byte[] ret = Utils.toByteArr(ElementID, 2);
		ret = Utils.mergeArrays(ret, Utils.toByteArr(Damage, 2));
		ret = Utils.mergeArrays(ret, Utils.toByteArr(atkNum2, 2));
		ret = Utils.mergeArrays(ret, Utils.toByteArr(HitTypes, 2));
		ret = Utils.mergeArrays(ret, Utils.toByteArr(ElementalType, 2));
		ret = Utils.mergeArrays(ret, Utils.toByteArr(atkNum5, 2));
		ret = Utils.mergeArrays(ret, Utils.encodeStringToBytes(SoundEffect));
		byte[] finalRet = new byte[28];
		for(int i = 0; i < finalRet.length && i < ret.length; i++)
		{
			finalRet[i] = ret[i];
		}
		finalRet = Utils.mergeArrays(finalRet, ByteBuffer.allocate(4).putFloat(atkNum6).array());
		finalRet = Utils.mergeArrays(finalRet, atkNum7);
		finalRet = Utils.mergeArrays(finalRet, atkNum8);
		finalRet = Utils.mergeArrays(finalRet, HitEffect);
		finalRet = Utils.mergeArrays(finalRet, atkNum10);
		return finalRet;
	}
	public void setData(byte[] data)
	{
		ElementID = bFM.Utils.getShort(data, 0);
		Damage = bFM.Utils.getShort(data, 2);
		atkNum2 = bFM.Utils.getShort(data, 4);
		HitTypes = bFM.Utils.getShort(data, 6);
		ElementalType = bFM.Utils.getShort(data, 8);
		atkNum5 = bFM.Utils.getShort(data, 10);
		SoundEffect = Utils.decodeBytesToString(bFM.Utils.removeEmptySpace(Arrays.copyOfRange(data, 12, 28)));
		atkNum6 = ByteBuffer.wrap(data).order(ByteOrder.BIG_ENDIAN).getFloat(28);
		atkNum7 = data[32];
		atkNum8 = data[33];
		HitEffect = data[34];
		atkNum10 = data[35];
	}
	public int getSize()
	{
		return 36;
	}
	public int getElementID()
	{
		return ElementID;
	}
	public void setElementID(int ElementID)
{
		this.ElementID = ElementID;
	}
	public int getDamage() {
		return Damage;
	}
	public void setDamage(int damage) {
		Damage = damage;
	}
	public int getAtkNum2() {
		return atkNum2;
	}
	public void setAtkNum2(int atkNum2) {
		this.atkNum2 = atkNum2;
	}
	public boolean getHitType1() 
	{
		return (HitTypes & 1) != 0;
	}
	public void setHitType1(boolean isTrue) 
	{
		if (isTrue)
			HitTypes |= 1;
		else
			HitTypes &= ~1;
	}
	public boolean getHitType2() 
	{
		return (HitTypes & 2) != 0;
	}
	public void setHitType2(boolean isTrue) 
	{
		if (isTrue)
			HitTypes |= 2;
		else
			HitTypes &= ~2;
	}
	public boolean getHitType4() 
	{
		return (HitTypes & 4) != 0;
	}
	public void setHitType4(boolean isTrue) 
	{
		if (isTrue)
			HitTypes |= 4;
		else
			HitTypes &= ~4;
	}
	public boolean getHitType8() 
	{
		return (HitTypes & 8) != 0;
	}
	public void setHitType8(boolean isTrue) 
	{
		if (isTrue)
			HitTypes |= 8;
		else
			HitTypes &= ~8;
	}
	public boolean getHitType10() 
	{
		return (HitTypes & 16) != 0;
	}
	public void setHitType10(boolean isTrue) 
	{
		if (isTrue)
			HitTypes |= 16;
		else
			HitTypes &= ~16;
	}
	public boolean getHitType20() 
	{
		return (HitTypes & 32) != 0;
	}
	public void setHitType20(boolean isTrue) 
	{
		if (isTrue)
			HitTypes |= 32;
		else
			HitTypes &= ~32;
	}
	public boolean getHitType40() 
	{
		return (HitTypes & 64) != 0;
	}
	public void setHitType40(boolean isTrue) 
	{
		if (isTrue)
			HitTypes |= 64;
		else
			HitTypes &= ~64;
	}
	public boolean getHitType80() 
	{
		return (HitTypes & 128) != 0;
	}
	public void setHitType80(boolean isTrue) 
	{
		if (isTrue)
			HitTypes |= 128;
		else
			HitTypes &= ~128;
	}
	public int getElementalType() {
		return ElementalType;
	}
	public void setElementalType(int elementalType) {
		ElementalType = elementalType;
	}
	public int getAtkNum5() {
		return atkNum5;
	}
	public void setAtkNum5(int atkNum5) {
		this.atkNum5 = atkNum5;
	}
	public String getSoundEffect()
	{
		return SoundEffect;
	}
	public void setSoundEffect(String SoundEffect)
	{
		this.SoundEffect = SoundEffect;
	}
	public float getAtkNum6() {
		return atkNum6;
	}
	public void setAtkNum6(float atkNum6) {
		this.atkNum6 = atkNum6;
	}
	public int getAtkNum7() {
		return atkNum7;
	}
	public void setAtkNum7(int atkNum7) {
		this.atkNum7 = (byte) atkNum7;
	}
	public int getAtkNum8() {
		return atkNum8;
	}
	public void setAtkNum8(int atkNum8) {
		this.atkNum8 = (byte) atkNum8;
	}
	public boolean getHitEffect1() 
	{
		return (HitEffect & 1) != 0;
	}
	public void setHitEffect1(boolean isTrue) 
	{
		if (isTrue)
			HitEffect |= 1;
		else
			HitEffect &= ~1;
	}
	public boolean getHitEffect2() 
	{
		return (HitEffect & 2) != 0;
	}
	public void setHitEffect2(boolean isTrue) 
	{
		if (isTrue)
			HitEffect |= 2;
		else
			HitEffect &= ~2;
	}
	public boolean getHitEffect4() 
	{
		return (HitEffect & 4) != 0;
	}
	public void setHitEffect4(boolean isTrue) 
	{
		if (isTrue)
			HitEffect |= 4;
		else
			HitEffect &= ~4;
	}
	public boolean getHitEffect8() 
	{
		return (HitEffect & 8) != 0;
	}
	public void setHitEffect8(boolean isTrue) 
	{
		if (isTrue)
			HitEffect |= 8;
		else
			HitEffect &= ~8;
	}
	public boolean getHitEffect10() 
	{
		return (HitEffect & 16) != 0;
	}
	public void setHitEffect10(boolean isTrue) 
	{
		if (isTrue)
			HitEffect |= 16;
		else
			HitEffect &= ~16;
	}
	public boolean getHitEffect20() 
	{
		return (HitEffect & 32) != 0;
	}
	public void setHitEffect20(boolean isTrue) 
	{
		if (isTrue)
			HitEffect |= 32;
		else
			HitEffect &= ~32;
	}
	public boolean getHitEffect40() 
	{
		return (HitEffect & 64) != 0;
	}
	public void setHitEffect40(boolean isTrue) 
	{
		if (isTrue)
			HitEffect |= 64;
		else
			HitEffect &= ~64;
	}
	public boolean getHitEffect80() 
	{
		return (HitEffect & 128) != 0;
	}
	public void setHitEffect80(boolean isTrue) 
	{
		if (isTrue)
			HitEffect |= 128;
		else
			HitEffect &= ~128;
	}
	public int getAtkNum10() {
		return atkNum10;
	}
	public void setAtkNum10(int atkNum10) {
		this.atkNum10 = (byte) atkNum10;
	}
	public String toCSV()
	{
		return ElementID + ", " + Damage + ", " + SoundEffect + ", " + atkNum2 + ", " + HitTypes + ", " + ElementalType + ", " + atkNum5 + ", " + atkNum6 + ", " + atkNum7 + ", " + atkNum8 + ", " + HitEffect + ", " + atkNum10 + "\n";
	}
}
