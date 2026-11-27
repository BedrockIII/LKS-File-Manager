package GUI.FileInfo.MissionDataBase.Definition.Attacks;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ItemEvent;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JTextField;

import GUI.CollapseablePanel;
import GUI.LabeledInputBox;
import GUI.FileInfo.GenericFileInfoGUI;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackElem;
import ResourceManagers.MSDBManager.Definition.Attack.MobAttackElem.AttackElementalEffect;
import bFM.GUIUtils;
import bFM.Settings;

@SuppressWarnings("serial")
public class MobAttackElementInfoGUI extends GenericFileInfoGUI 
{
	JComboBox<AttackElementalEffect> ElementalType;
	MobAttackElem object = null;
	JTextField ElementID;
	JTextField soundEffect;
	JTextField damage;
	JTextField atknum2;
	JTextField atknum5;
	JTextField atknum6;
	JTextField atknum7;
	JTextField atknum8;
	JCheckBox hitType1;
	JCheckBox hitType2;
	JCheckBox hitType4;
	JCheckBox hitType8;
	JCheckBox hitType10;
	JCheckBox hitType20;
	JCheckBox hitType40;
	JCheckBox hitType80;
	JCheckBox hitEffect1;
	JCheckBox hitEffect2;
	JCheckBox hitEffect4;
	JCheckBox hitEffect8;
	JCheckBox hitEffect10;
	JCheckBox hitEffect20;
	JCheckBox hitEffect40;
	JCheckBox hitEffect80;
	JTextField atknum10;
	public MobAttackElementInfoGUI(MobAttackElem data) 
	{
		object = data;
		makeGUI();
		addGUI();
	}
	private void makeGUI()
	{
		ElementalType = new JComboBox<AttackElementalEffect>();
		ElementalType.addItem(AttackElementalEffect.NO_ELEMENT);
		ElementalType.addItem(AttackElementalEffect.POSION);
		ElementalType.addItem(AttackElementalEffect.PARALYSIS);
		ElementalType.addItem(AttackElementalEffect.SLOWNESS);
		ElementalType.addItem(AttackElementalEffect.SLEEP);
		ElementalType.addItem(AttackElementalEffect.CONFUSION);
		ElementalType.addItem(AttackElementalEffect.DESPAIR);
		ElementalType.addItem(AttackElementalEffect.BURN);
		ElementalType.addItem(AttackElementalEffect.FREEZE);
		ElementalType.addItem(AttackElementalEffect.RAGE);
		ElementalType.addItem(AttackElementalEffect.PETRIFICATION);
		soundEffect = GUIUtils.createStringTextField(object.getSoundEffect(), object::setSoundEffect);
		ElementID = GUIUtils.createIntTextField(object.getElementID(), object::setElementID);
		damage = GUIUtils.createIntTextField(object.getDamage(), object::setDamage);
		atknum2 = GUIUtils.createIntTextField(object.getAtkNum2(), object::setAtkNum2);
		hitType1 = GUIUtils.createCheckBox(object.getHitType1(), object::setHitType1);
		hitType2 = GUIUtils.createCheckBox(object.getHitType2(), object::setHitType2);
		hitType4 = GUIUtils.createCheckBox(object.getHitType4(), object::setHitType4);
		hitType8 = GUIUtils.createCheckBox(object.getHitType8(), object::setHitType8);
		hitType10 = GUIUtils.createCheckBox(object.getHitType10(), object::setHitType10);
		hitType20 = GUIUtils.createCheckBox(object.getHitType20(), object::setHitType20);
		hitType40 = GUIUtils.createCheckBox(object.getHitType40(), object::setHitType40);
		hitType80 = GUIUtils.createCheckBox(object.getHitType80(), object::setHitType80);
		
		ElementalType.setSelectedIndex(object.getElementalType());
		ElementalType.addItemListener(e -> {
			if(e.getStateChange() == ItemEvent.SELECTED)
			{
				object.setElementalType(((AttackElementalEffect)ElementalType.getSelectedItem()).id);
			}
		});
		atknum5 = GUIUtils.createIntTextField(object.getAtkNum5(), object::setAtkNum5);
		atknum6 = GUIUtils.createFloatTextField(object.getAtkNum6(), object::setAtkNum6);
		atknum7 = GUIUtils.createIntTextField(object.getAtkNum7(), object::setAtkNum7);
		atknum8 = GUIUtils.createIntTextField(object.getAtkNum8(), object::setAtkNum8);
		hitEffect1 = GUIUtils.createCheckBox(object.getHitEffect1(), object::setHitEffect1);
		hitEffect2 = GUIUtils.createCheckBox(object.getHitEffect2(), object::setHitEffect2);
		hitEffect4 = GUIUtils.createCheckBox(object.getHitEffect4(), object::setHitEffect4);
		hitEffect8 = GUIUtils.createCheckBox(object.getHitEffect8(), object::setHitEffect8);
		hitEffect10 = GUIUtils.createCheckBox(object.getHitEffect10(), object::setHitEffect10);
		hitEffect20 = GUIUtils.createCheckBox(object.getHitEffect20(), object::setHitEffect20);
		hitEffect40 = GUIUtils.createCheckBox(object.getHitEffect40(), object::setHitEffect40);
		hitEffect80 = GUIUtils.createCheckBox(object.getHitEffect80(), object::setHitEffect80);
		atknum10 = GUIUtils.createIntTextField(object.getAtkNum10(), object::setAtkNum10);
	}
	private void addGUI()
	{
		removeAll();
		setLayout(new GridBagLayout());
		GridBagConstraints layout = Settings.getDefaultConstraints();
		CollapseablePanel HitTypes = new CollapseablePanel("Hit Types");
		CollapseablePanel HitEffects = new CollapseablePanel("Hit Effects");
		add(new LabeledInputBox("Element ID: ",  ElementID), layout);
		add(new LabeledInputBox("Damage: ",  damage), layout);
		add(new LabeledInputBox("Sound Effect: ",  soundEffect), layout);
		add(new LabeledInputBox("Element Number 2: ",  atknum2), layout);
		
		HitTypes.add(new LabeledInputBox("Hit Type Bit 1", hitType1));
		HitTypes.add(new LabeledInputBox("Damage NPC", hitType2));
		HitTypes.add(new LabeledInputBox("Damage Mission Object", hitType4));
		HitTypes.add(new LabeledInputBox("Hit Type Bit 4", hitType8));
		HitTypes.add(new LabeledInputBox("Hit Type Bit 5", hitType10));
		HitTypes.add(new LabeledInputBox("Draw Aggression(?)", hitType20));
		HitTypes.add(new LabeledInputBox("Hit Type Bit 7", hitType40));
		HitTypes.add(new LabeledInputBox("Hit Type Bit 8", hitType80));
		add(HitTypes, layout);
		
		add(new LabeledInputBox("Elemental Type: ",  ElementalType), layout);
		add(new LabeledInputBox("Element Number 5: ",  atknum5), layout);
		add(new LabeledInputBox("Element Number 6: ",  atknum6), layout);
		add(new LabeledInputBox("Element Number 7: ",  atknum7), layout);
		add(new LabeledInputBox("Element Number 8: ",  atknum8), layout);
		
		HitEffects.add(new LabeledInputBox("Hit Effect Bit 1", hitEffect1));
		HitEffects.add(new LabeledInputBox("Hit Effect Bit 2", hitEffect2));
		HitEffects.add(new LabeledInputBox("Hit Effect Bit 3", hitEffect4));
		HitEffects.add(new LabeledInputBox("Hit Effect Bit 4", hitEffect8));
		HitEffects.add(new LabeledInputBox("Hit Effect Bit 5", hitEffect10));
		HitEffects.add(new LabeledInputBox("Hit Effect Bit 6", hitEffect20));
		HitEffects.add(new LabeledInputBox("Hit Effect Bit 7", hitEffect40));
		HitEffects.add(new LabeledInputBox("Hit Effect Bit 8", hitEffect80));
		add(HitEffects, layout);
		
		layout.weighty = 1.0;
		add(new LabeledInputBox("Element Number 10: ",  atknum10), layout);
	}
}