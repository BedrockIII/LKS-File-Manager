package GUI.FileInfo.MissionDataBase.Definition.Resources;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JTextField;

import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MSDBManager.Definition.Resource.MobMod;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class MobModInfoGUI extends GenericFileInfoGUI 
{
	MobMod object = null;
	JTextField name;
	JTextField modID;
	JTextField health;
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
	JTextField HPDisplayDuringState;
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
		modID = GUIUtils.createIntTextField(object.getModCode(), object::setModCode);
		health = GUIUtils.createIntTextField(object.getHealth(), object::setHealth);
		SummonID = GUIUtils.createIntTextField(object.getSummonIDOnDeath(), object::setSummonIDOnDeath);
		num3 = GUIUtils.createIntTextField(object.getNum3(), object::setNum3);
		LootTableID = GUIUtils.createIntTextField(object.getLootTableID(), object::setLootTableID);
		SaveDataArray = GUIUtils.createIntTextField(object.getReferenceSaveDataArrayID(), object::setReferenceSaveDataArrayID);
		num6 = GUIUtils.createIntTextField(object.getNum6(), object::setNum6);
		num7 = GUIUtils.createIntTextField(object.getNum7(), object::setNum7);
		num8 = GUIUtils.createIntTextField(object.getNum8(), object::setNum8);
		MissionTypeFlags1 = GUIUtils.createIntTextField(object.getMissionTypeFlags1(), object::setMissionTypeFlags1);
		StackLimit = GUIUtils.createIntTextField(object.getStackLimit(), object::setStackLimit);
		EffectVulnerabilityFlags = GUIUtils.createIntTextField(object.getEffectVulnerabilityFlags(), object::setEffectVulnerabilityFlags);
		BasicAttackID = GUIUtils.createIntTextField(object.getBasicAttackID(), object::setBasicAttackID);
		num15a = GUIUtils.createByteTextField(object.getNum15a(), object::setNum15a);
		MissionTypeFlags2 = GUIUtils.createByteTextField(object.getMissionTypeFlags2(), object::setMissionTypeFlags2);
		MissionType = GUIUtils.createByteTextField(object.getMissionType(), object::setMissionType);
		EntranceFlags = GUIUtils.createByteTextField(object.getEntranceFlags(), object::setEntranceFlags);
		DisapearanceFlags = GUIUtils.createByteTextField(object.getDisapearanceFlags(), object::setDisapearanceFlags);
		num17b = GUIUtils.createByteTextField(object.getNum17b(), object::setNum17b);
		MapIconType = GUIUtils.createByteTextField(object.getMapIconType(), object::setMapIconType);
		LightType = GUIUtils.createByteTextField(object.getLightType(), object::setLightType);
		HPDisplayType = GUIUtils.createByteTextField(object.getHPDisplayType(), object::setHPDisplayType);
		NPCReactionLimit = GUIUtils.createByteTextField(object.getNPCReactionLimit(), object::setNPCReactionLimit);
		IdleMovementSpeedTableIndex = GUIUtils.createByteTextField(object.getIdleMovementSpeedTableIndex(), object::setIdleMovementSpeedTableIndex);
		IdleRotationSpeedTableIndex = GUIUtils.createByteTextField(object.getIdleRotationSpeedTableIndex(), object::setIdleRotationSpeedTableIndex);
		AttackMovementSpeedTableIndex = GUIUtils.createByteTextField(object.getAttackMovementSpeedTableIndex(), object::setAttackMovementSpeedTableIndex);
		AttackRotationSpeedTableIndex = GUIUtils.createByteTextField(object.getAttackRotationSpeedTableIndex(), object::setAttackRotationSpeedTableIndex);
		num22a = GUIUtils.createByteTextField(object.getNum22a(), object::setNum22a);
		HPDisplayDuringState = GUIUtils.createByteTextField(object.getHPDisplayDuringState(), object::setHPDisplayDuringState);
		StateMapIconType = GUIUtils.createByteTextField(object.getStateMapIconType(), object::setStateMapIconType);
		DiscoveryLogType = GUIUtils.createByteTextField(object.getDiscoveryLogType(), object::setDiscoveryLogType);
		num24a = GUIUtils.createByteTextField(object.getNum24a(), object::setNum24a);
		num24b = GUIUtils.createByteTextField(object.getNum24b(), object::setNum24b);
		num25a = GUIUtils.createByteTextField(object.getNum25a(), object::setNum25a);
		num25b = GUIUtils.createByteTextField(object.getNum25b(), object::setNum25b);
		num26 = GUIUtils.createFloatTextField(object.getNum26(), object::setNum26);
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		add(new LabeledInputBox("Name: ", name), layout);
		add(new LabeledInputBox("Mod ID: ", modID), layout);
		add(new LabeledInputBox("Health: ", health), layout);
		add(new LabeledInputBox("Summon ID: ", SummonID), layout);
		add(new LabeledInputBox("Number 3: ", num3), layout);
		add(new LabeledInputBox("Loot Table ID: ", LootTableID), layout);
		add(new LabeledInputBox("Save Data Array: ", SaveDataArray), layout);
		add(new LabeledInputBox("Number 6: ", num6), layout);
		add(new LabeledInputBox("Number 7: ", num7), layout);
		add(new LabeledInputBox("Number 8: ", num8), layout);
		add(new LabeledInputBox("Mission Type Flags 1: ", MissionTypeFlags1), layout);
		add(new LabeledInputBox("Stack Limit: ", StackLimit), layout);
		add(new LabeledInputBox("Effect Vulnerability Flags: ", EffectVulnerabilityFlags), layout);
		add(new LabeledInputBox("Basic Attack ID: ", BasicAttackID), layout);
		add(new LabeledInputBox("Number 15a: ", num15a), layout);
		add(new LabeledInputBox("Mission Type Flags 2: ", MissionTypeFlags2), layout);
		add(new LabeledInputBox("Mission Type: ", MissionType), layout);
		add(new LabeledInputBox("Entrance Flags: ", EntranceFlags), layout);
		add(new LabeledInputBox("Disappearance Flags: ", DisapearanceFlags), layout);
		add(new LabeledInputBox("Number 17b: ", num17b), layout);
		add(new LabeledInputBox("Map Icon Type: ", MapIconType), layout);
		add(new LabeledInputBox("Light Type: ", LightType), layout);
		add(new LabeledInputBox("HP Display Type: ", HPDisplayType), layout);
		add(new LabeledInputBox("NPC Reaction Limit: ", NPCReactionLimit), layout);
		add(new LabeledInputBox("Idle Movement Speed Table Index: ", IdleMovementSpeedTableIndex), layout);
		add(new LabeledInputBox("Idle Rotation Speed Table Index: ", IdleRotationSpeedTableIndex), layout);
		add(new LabeledInputBox("Attack Movement Speed Table Index: ", AttackMovementSpeedTableIndex), layout);
		add(new LabeledInputBox("Attack Rotation Speed Table Index: ", AttackRotationSpeedTableIndex), layout);
		add(new LabeledInputBox("Number 22a: ", num22a), layout);
		add(new LabeledInputBox("HP Display During State: ", HPDisplayDuringState), layout);
		add(new LabeledInputBox("State Map Icon Type: ", StateMapIconType), layout);
		add(new LabeledInputBox("Discovery Log Type: ", DiscoveryLogType), layout);
		add(new LabeledInputBox("Number 24a: ", num24a), layout);
		add(new LabeledInputBox("Number 24b: ", num24b), layout);
		add(new LabeledInputBox("Number 25a: ", num25a), layout);
		add(new LabeledInputBox("Number 25b: ", num25b), layout);
		layout.weighty = 1.0;
		add(new LabeledInputBox("Number 26: ", num26), layout);
	}
}