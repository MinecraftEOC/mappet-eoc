package mchorse.mappet.client.gui.npc;

import mchorse.mappet.api.npcs.NpcState;
import mchorse.mappet.client.gui.triggers.GuiTriggerElement;
import mchorse.mclib.client.gui.framework.elements.buttons.GuiToggleElement;
import mchorse.mclib.client.gui.utils.Elements;
import net.minecraft.client.Minecraft;

public class GuiNpcBehaviorPanel extends GuiNpcPanel
{
    public final mchorse.mclib.client.gui.framework.elements.GuiElement triggers = new mchorse.mclib.client.gui.framework.elements.GuiElement(this.mc);
    public GuiToggleElement lookAtPlayer;
    public GuiToggleElement lookAround;
    public GuiToggleElement wander;
    public GuiToggleElement alwaysWander;
    public GuiToggleElement customFlee;
    public GuiToggleElement noAttack;
    public GuiToggleElement canFly;
    public GuiToggleElement canPickUpLoot;
    public GuiToggleElement canBeSteered;
    private GuiToggleElement canSwim;
    private GuiToggleElement immovable;

    public GuiTriggerElement triggerDied;
    public GuiTriggerElement triggerDamaged;
    public GuiTriggerElement triggerInteract;
    public GuiTriggerElement triggerTick;
    public GuiTriggerElement triggerTarget;
    public GuiTriggerElement triggerInitialize;
    public GuiTriggerElement triggerEntityCollision;

    public GuiNpcBehaviorPanel(Minecraft mc)
    {
        super(mc);
        this.triggers.flex().column(BLOCK_GAP).vertical().stretch();

        this.lookAtPlayer = this.settingToggle("mappet.gui.npcs.behavior.look_at_player", (b) -> this.state.lookAtPlayer.set(b.isToggled()));
        this.lookAround = this.settingToggle("mappet.gui.npcs.behavior.look_around", (b) -> this.state.lookAround.set(b.isToggled()));
        this.wander = this.settingToggle("mappet.gui.npcs.behavior.wander", (b) -> this.state.wander.set(b.isToggled()));
        this.alwaysWander = this.settingToggle("mappet.gui.npcs.behavior.always_wander", (b) -> this.state.alwaysWander.set(b.isToggled()));
        this.customFlee = this.settingToggle("mappet.gui.npcs.behavior.custom_flee", (b) -> this.state.customFlee.set(b.isToggled()));
        this.noAttack = this.settingToggle("mappet.gui.npcs.behavior.no_attack", (b) -> this.state.noAttack.set(b.isToggled()));
        this.canFly = this.settingToggle("mappet.gui.npcs.behavior.flight", (b) -> this.state.canFly.set(b.isToggled()));
        this.canPickUpLoot = this.settingToggle("mappet.gui.npcs.behavior.can_pick_up_loot", (b) -> this.state.canPickUpLoot.set(b.isToggled()));
        this.canBeSteered = this.settingToggle("mappet.gui.npcs.behavior.can_be_steered", (b) -> this.state.canBeSteered.set(b.isToggled()));
        this.canSwim = this.settingToggle("mappet.gui.npcs.movement.can_swim", (b) -> this.state.canSwim.set(b.isToggled()));
        this.immovable = this.settingToggle("mappet.gui.npcs.movement.immovable", (b) -> this.state.immovable.set(b.isToggled()));

        this.triggerDied = new GuiTriggerElement(mc);
        this.triggerDamaged = new GuiTriggerElement(mc);
        this.triggerInteract = new GuiTriggerElement(mc);
        this.triggerTick = new GuiTriggerElement(mc);
        this.triggerTarget = new GuiTriggerElement(mc);
        this.triggerEntityCollision = new GuiTriggerElement(mc);
        this.triggerInitialize = new GuiTriggerElement(mc);

        this.add(Elements.row(mc, TOGGLE_ROW_GAP, this.lookAtPlayer, this.lookAround));
        this.add(Elements.row(mc, TOGGLE_ROW_GAP, this.wander, this.alwaysWander));
        this.add(Elements.row(mc, TOGGLE_ROW_GAP, this.customFlee, this.noAttack));
        this.add(Elements.row(mc, TOGGLE_ROW_GAP, this.canFly, this.canSwim));
        this.add(Elements.row(mc, TOGGLE_ROW_GAP, this.canPickUpLoot, this.canBeSteered));
        this.add(this.immovable);
        this.triggers.add(
            this.labeledTrigger("mappet.gui.npcs.behavior.initialize", this.triggerInitialize),
            this.labeledTrigger("mappet.gui.npcs.behavior.interact", this.triggerInteract),
            this.labeledTrigger("mappet.gui.npcs.behavior.damaged", this.triggerDamaged),
            this.labeledTrigger("mappet.gui.npcs.behavior.died", this.triggerDied),
            this.labeledTrigger("mappet.gui.npcs.behavior.tick", this.triggerTick),
            this.labeledTrigger("mappet.gui.npcs.behavior.target", this.triggerTarget),
            this.labeledTrigger("mappet.gui.npcs.behavior.collision", this.triggerEntityCollision));
    }

    @Override
    public void set(NpcState state)
    {
        super.set(state);

        this.lookAtPlayer.toggled(state.lookAtPlayer.get());
        this.lookAround.toggled(state.lookAround.get());
        this.wander.toggled(state.wander.get());
        this.alwaysWander.toggled(state.alwaysWander.get());
        this.customFlee.toggled(state.customFlee.get());
        this.noAttack.toggled(state.noAttack.get());
        this.canFly.toggled(state.canFly.get());
        this.canPickUpLoot.toggled(state.canPickUpLoot.get());
        this.canBeSteered.toggled(state.canBeSteered.get());
        this.canSwim.toggled(state.canSwim.get());
        this.immovable.toggled(state.immovable.get());

        this.triggerDied.set(state.triggerDied);
        this.triggerDamaged.set(state.triggerDamaged);
        this.triggerInteract.set(state.triggerInteract);
        this.triggerTick.set(state.triggerTick);
        this.triggerTarget.set(state.triggerTarget);
        this.triggerEntityCollision.set(state.triggerEntityCollision);
        this.triggerInitialize.set(state.triggerInitialize);
    }
}
