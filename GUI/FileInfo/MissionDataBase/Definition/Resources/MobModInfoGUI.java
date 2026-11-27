package GUI.FileInfo.MissionDataBase.Definition.Attacks;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JLabel;
import javax.swing.JTextField;

import GUI.CollapseablePanel;
import GUI.LabeledInputBox;
import GUI.FileInfo.ButtonedInfoBox;
import GUI.FileInfo.GenericFileInfoGUI;
import GUI.FileList.Resources.Definitions.Attacks.MobAttackColListGUI;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackCol;
import ResourceManagers.MSDBManager.Definition.Resource.MobMod;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class MobModInfoGUI extends GenericFileInfoGUI 
{
	MobMod object = null;
	CollapseablePanel PlacementInfo;
	JTextField name;
	JTextField modID;
	JTextField SummonID;
	JTextField num3;
	JTextField LootTableID;
	JTextField SaveDataArray;
	JTextField num6;
	JTextField num7;
	JTextField num8;
	JTextField MissionTypeFlags1;
	JTextField StackLimit;
	JTextField EffectVulnerabilityFlags;
	JTextField BasicAttackID;
	JTextField num15a;
	JTextField MissionTypeFlags2;
	JTextField MissionType;
	JTextField EntranceFlags;
	JTextField DisapearanceFlags;
	JTextField num17b;
	JTextField MapIconType;
	JTextField LightType;
	JTextField HPDisplayType;
	JTextField NPCReactionLimit;
	JTextField IdleMovementSpeedTableIndex;
	JTextField IdleRotationSpeedTableIndex;
	JTextField AttackMovementSpeedTableIndex;
	JTextField AttackRotationSpeedTableIndex;
	JTextField num22a;
	JTextField HPDisplayDuringStat;
	JTextField StateMapIconType;
	JTextField DiscoveryLogType;
	JTextField num24a;
	JTextField num24b;
	JTextField num25a;
	JTextField num25b;
	JTextField num26;
	public MobModInfoGUI(MobMod data) 
	{
		object = data;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		name = GUIUtils.createNameTextField(object.getName(), object::setName);
		ElementID = GUIUtils.createIntTextField(object.getAttackElementID(), object::setAttackElementID);
		ElementLabel = new ButtonedInfoBox(this::selectAttackElementButton, new JLabel("Element ID: "), ElementID);
		num1 = GUIUtils.createIntTextField(object.getNum1(), object::setNum1);
		num2 = GUIUtils.createFloatTextField(object.getNum2(), object::setNum2);
		num3 = GUIUtils.createFloatTextField(object.getNum3(), object::setNum3);
		num4 = GUIUtils.createFloatTextField(object.getNum4(), object::setNum4);
		num5 = GUIUtils.createFloatTextField(object.getNum5(), object::setNum5);
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(ElementLabel, layout);
		add(new LabeledInputBox("Reference Bone: ",  name), layout);
		add(new LabeledInputBox("Number 1: ",  num1), layout);
		add(new LabeledInputBox("Number 2: ",  num2), layout);
		add(new LabeledInputBox("Number 3: ",  num3), layout);
		add(new LabeledInputBox("Duration: ",  num4), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Collision Sphere Radius: ",  num5), layout);
	}
	private void selectAttackElementButton()
	{
		parent.setInfoGUIToAttackElementByID();
	}
}