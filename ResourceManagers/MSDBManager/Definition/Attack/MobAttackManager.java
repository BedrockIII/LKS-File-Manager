package ResourceManagers.MSDBManager.Definition.Attack;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

import bFM.Data;
import bFM.Utils;

public class MobAttackManager implements Data
{
	private ArrayList<MobAttackInfo> Attacks;
	private ArrayList<MobAttackElem> Elements;
	public MobAttackManager(byte[] atkInfo, byte[] atkElem, byte[] atkCol)
	{
		ArrayList<MobAttackCol> AttackCols = initializeFromColBytes(atkCol);
		Attacks = new ArrayList<MobAttackInfo>();
		Elements = new ArrayList<MobAttackElem>();
		initializeFromInfoBytes(atkInfo,AttackCols);
		initializeFromElemBytes(atkElem);
		
	}
	private void initializeFromInfoBytes(byte[] atkInfo, ArrayList<MobAttackCol> AttackCols)
	{
		if(atkInfo.length<4) return;
		for(int i = 4; i<atkInfo.length; i+=92)
		{
			Attacks.add(new MobAttackInfo(Arrays.copyOfRange(atkInfo, i, i+92), AttackCols));
		}
	}
	private void initializeFromElemBytes(byte[] atkElem)
	{
		if(atkElem.length<4) return;
		for(int i = 4; i<atkElem.length; i+=36)
		{
			Elements.add(new MobAttackElem(Arrays.copyOfRange(atkElem, i, i+36)));
		}
	}
	private ArrayList<MobAttackCol> initializeFromColBytes(byte[] atkCol)
	{
		ArrayList<MobAttackCol> AttackCols = new ArrayList<MobAttackCol>();
		if(atkCol.length<4) return AttackCols;
		for(int i = 4; i<atkCol.length; i+=36)
		{
			AttackCols.add(new MobAttackCol(Arrays.copyOfRange(atkCol, i, i+36)));
		}
		return AttackCols;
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
		return toBytes().length;
	}
	public byte[] getAttackElement()
	{
		byte[] ret = new byte[]{0,1};
		ret = Utils.mergeArrays(ret, Utils.toByteArr(Elements.size(), 2));
		for(MobAttackElem element : Elements)
			ret = Utils.mergeArrays(ret, element.toBytes());
		return ret;
	}
	public byte[] getAttackCol()
	{
		ArrayList<MobAttackCol> AttackCol = new ArrayList<MobAttackCol>();
		for(MobAttackInfo atk : Attacks)
			if(atk.Collisions != null)AttackCol.addAll(atk.Collisions);
		
		byte[] ret = new byte[]{0,1};
		ret = Utils.mergeArrays(ret, Utils.toByteArr(AttackCol.size(), 2));
		for(int i = 0; i < AttackCol.size(); i++)
		{
			ret = Utils.mergeArrays(ret, AttackCol.get(i).toBytes());
		}
		return ret;
	}
 	public byte[] getAttackInfo()
	{
		byte[] ret = new byte[]{0,1};
		ret = Utils.mergeArrays(ret, Utils.toByteArr(Attacks.size(), 2));
		int CollisionCount = 0;
		for(MobAttackInfo atk : Attacks)
		{
			ret = Utils.mergeArrays(ret, atk.toBytes(CollisionCount));
			CollisionCount += atk.Collisions.size();
		}
			
		return ret;
	}
	public ArrayList<MobAttackInfo> getAttacks()
	{
		return Attacks;
	}
	public ArrayList<MobAttackElem> getElements()
	{
		return Elements;
	}
	public byte[] toAttackCSV()
	{
		final String CollisionCSV = ", Collison Bone, Element ID, ColNum1, ColNum2, ColNum3, Duration, Radius";
		String ret = "Attack ID, Wind Up Animation, Attack Animation, Num0, Num1, Num2, Num3, Num4, Num5, Num6, Num7, Num8, Num9, Num10, Num11, Num16, Num17, Num18, Num19, Num20, Num21";
		int maxCol = 0;
		for(MobAttackInfo attack : Attacks)
		{
			if(attack.Collisions.size() > maxCol)
			{
				maxCol = attack.Collisions.size();
			}
		}
		for(int i = 0; i < maxCol; i++)
		{
			ret += CollisionCSV;
		}
		ret += "\n";
		for(MobAttackInfo attack : Attacks)
		{
			ret += attack.toCSV();
		}
		try {
			return Utils.encodeStringToBytes(ret, Charset.forName("Shift-JIS"));
		} catch (Exception e)
		{
			return ret.getBytes(Charset.forName("Shift-JIS"));
		}
	}
	public byte[] toElementCSV()
	{
		String ret = "Element ID, Damage, Sound Effect, Num2, Hit Type, Elemental Type, Num5, Num6, Num7, Num8, Hit Effect, Num10\n";
		for(MobAttackElem element : Elements)
		{
			ret += element.toCSV();
		}
		try {
			return Utils.encodeStringToBytes(ret, Charset.forName("Shift-JIS"));
		} catch (Exception e)
		{
			return ret.getBytes(Charset.forName("Shift-JIS"));
		}
	}
}
