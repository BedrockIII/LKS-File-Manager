package ResourceManagers.MapDatabaseManager.Building.BuildingResource;

import java.util.ArrayList;

import bFM.Data;

public class BuildingResource implements Data
{
	//DAT
	int buildingCode = -1;
	int interactionType = 1;
	int num0 = -1;
	int num02 = -1;
	int width = 0;
	int depth = 0;
	int linkCode1 = -1;
	int linkCode2 = -1;
	//DAT2
	int trainCode = -1;
	int num1 = -1;
	int num2 = -1;
	int speakCode = -1;
	//MDL
	int num3 = -1;
	int num4 = -1;
	String filePath = "Null Path";
	String name = "Null Name";
	//Optional ANM
	ArrayList<String> Animations = new ArrayList<String>();
	//MS
	int mobCode = -1;
	int secondMobCode = -1;//Maybe???
	int mobCodeHP = 1;//NEEDS A SPACE, 0x20, AFTER IT WHEN WRITING
	int num5 = -1;
	int num6 = -1;
	public BuildingResource(String DatList)
	{
		String[] datLine = bFM.Utils.toStrArr(DatList);
		//System.out.println(Arrays.toString(datLine));
		if(datLine.length!=8)return;
		
		buildingCode = bFM.Utils.strToInt(datLine[0]);
		
		interactionType = bFM.Utils.strToInt(datLine[1]);
		num0 = bFM.Utils.strToInt(datLine[2]);
		num02 = bFM.Utils.strToInt(datLine[3]);
		width = bFM.Utils.strToInt(datLine[4]);
		depth = bFM.Utils.strToInt(datLine[5]);
		linkCode1 = bFM.Utils.strToInt(datLine[6]);
		linkCode2 = bFM.Utils.strToInt(datLine[7]);
	}
	public BuildingResource()
	{
		name = "New Building";
	}
	public void addLine(String list)
	{
		if(list.indexOf("DAT2 ")!=-1)
		{
			addDAT2(list);
		}
		else if(list.indexOf("MDL ")!=-1)
		{
			addMDL(list);
		}
		else if(list.indexOf("ANM")!=-1)
		{
			addANM(list);
		}
		else if(list.indexOf("MS ")!=-1)
		{
			addMS(list);
		}
		
	}
	private void addDAT2(String list) 
	{
		String[] datLine = bFM.Utils.toStrArr(list);
		trainCode = bFM.Utils.strToInt(datLine[1]);
		num1 = bFM.Utils.strToInt(datLine[2]);
		num2 = bFM.Utils.strToInt(datLine[3]);
		speakCode = bFM.Utils.strToInt(datLine[4]);
		//System.out.println(Arrays.toString(datLine));
	}
	private void addMDL(String list) 
	{
		String[] datLine = bFM.Utils.toStrArr(list);
		num3 = bFM.Utils.strToInt(datLine[0]);
		num4 = bFM.Utils.strToInt(datLine[1]);
		filePath = datLine[2];
		name = datLine[3];
		filePath = filePath.replaceAll("^[\"']|[\"']$", "");
		name = name.replaceAll("^[\"']|[\"']$", "");
		//System.out.println(Arrays.toString(datLine));
	}
	private void addANM(String list) 
	{
		Animations.add(list);
	}
	private void addMS(String list) 
	{
		String[] datLine = bFM.Utils.toStrArr(list);
		mobCode = bFM.Utils.strToInt(datLine[1]);
		secondMobCode = bFM.Utils.strToInt(datLine[2]);
		mobCodeHP = bFM.Utils.strToInt(datLine[3]);
		num5 = bFM.Utils.strToInt(datLine[4]);
		num6 = bFM.Utils.strToInt(datLine[5]);
		//System.out.println(Arrays.toString(datLine));
	}
	public int getCode() 
	{
		return buildingCode;
	}
	public void setTrainingCode(int code) 
	{
		trainCode = code;
	}
	public void setSpeakingCode(int code) 
	{
		speakCode = code;
	}
	public void setInteractionType(int code) 
	{
		interactionType = code;
	}
	public String toString()
	{// + "," + 
		String ret = "DAT " + buildingCode + "," + interactionType + "," + num0 + "," + num02 + "," + width + "," + depth + "," + linkCode1 + "," + linkCode2 + ";\r\n";
		ret+="DAT2 " + buildingCode + "," + trainCode + "," + num1 + "," + num2 + "," + speakCode + ";\r\n";
		ret+="MDL " + num3 + "," + num4;
		if((((num4>1000||num4<100)&& buildingCode!= 10012 && buildingCode!=10034))) ret+=" ";
		ret += ",\"" + filePath + "\",\"" + name + "\";\r\n";
		if(Animations.size()>0)
		{
			ret += "ANMNUM " + Animations.size() + ";\r\n";
		}
		for(String str : Animations)
			ret += str + "\r\n";
		ret+="MS " + buildingCode + "," + mobCode + "," + secondMobCode + "," + mobCodeHP + " ," + num5 + "," + num6 + ";\r\n";
		return ret;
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
	public int getNum0() {
		return num0;
	}
	public void setNum0(int num0) {
		this.num0 = num0;
	}
	public int getNum02() {
		return num02;
	}
	public void setNum02(int num02) {
		this.num02 = num02;
	}
	public int getWidth() {
		return width;
	}
	public void setWidth(int width) {
		this.width = width;
	}
	public int getDepth() {
		return depth;
	}
	public void setDepth(int depth) {
		this.depth = depth;
	}
	public int getLinkCode1() {
		return linkCode1;
	}
	public void setLinkCode1(int linkCode1) {
		this.linkCode1 = linkCode1;
	}
	public int getLinkCode2() {
		return linkCode2;
	}
	public void setLinkCode2(int linkCode2) {
		this.linkCode2 = linkCode2;
	}
	public int getTrainCode() {
		return trainCode;
	}
	public void setTrainCode(int trainCode) {
		this.trainCode = trainCode;
	}
	public int getNum1() {
		return num1;
	}
	public void setNum1(int num1) {
		this.num1 = num1;
	}
	public int getNum2() {
		return num2;
	}
	public void setNum2(int num2) {
		this.num2 = num2;
	}
	public int getSpeakCode() {
		return speakCode;
	}
	public void setSpeakCode(int speakCode) {
		this.speakCode = speakCode;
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
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public ArrayList<String> getAnimations() {
		return Animations;
	}
	public void setAnimations(ArrayList<String> animations) {
		Animations = animations;
	}
	public int getMobCode() {
		return mobCode;
	}
	public void setMobCode(int mobCode) {
		this.mobCode = mobCode;
	}
	public int getSecondMobCode() {
		return secondMobCode;
	}
	public void setSecondMobCode(int secondMobCode) {
		this.secondMobCode = secondMobCode;
	}
	public int getMobCodeHP() {
		return mobCodeHP;
	}
	public void setMobCodeHP(int mobCodeHP) {
		this.mobCodeHP = mobCodeHP;
	}
	public int getNum5() {
		return num5;
	}
	public void setNum5(int num5) {
		this.num5 = num5;
	}
	public int getNum6() {
		return num6;
	}
	public void setNum6(int num6) {
		this.num6 = num6;
	}
	public int getInteractionType() {
		return interactionType;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setCode(int buildingCode)
	{
		this.buildingCode = buildingCode;
	}
}
