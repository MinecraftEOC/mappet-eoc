package mchorse.mappet.client.gui.npc;

import mchorse.mappet.api.npcs.NpcState;
import mchorse.mclib.client.gui.framework.elements.buttons.GuiToggleElement;
import mchorse.mclib.client.gui.framework.elements.input.GuiTrackpadElement;
import mchorse.mclib.client.gui.utils.Elements;
import net.minecraft.client.Minecraft;

public class GuiNpcDamagePanel extends GuiNpcPanel
{
    public GuiTrackpadElement damage;
    public GuiTrackpadElement damageDelay;
    public GuiToggleElement canFallDamage;
    public GuiToggleElement canGetBurned;
    public GuiToggleElement invincible;
    public GuiToggleElement killable;

    public GuiNpcDamagePanel(Minecraft mc)
    {
        super(mc);

        this.damage = new GuiTrackpadElement(mc, (v) -> this.state.damage.set(v.floatValue()));
        this.damage.limit(0);
        this.damageDelay = new GuiTrackpadElement(mc, (v) -> this.state.damageDelay.set(v.intValue()));
        this.damageDelay.limit(0, 200);
        this.canFallDamage = this.settingToggle("mappet.gui.npcs.damage.fall", (b) -> this.state.canFallDamage.set(b.isToggled()));
        this.canGetBurned = this.settingToggle("mappet.gui.npcs.damage.fire", (b) -> this.state.canGetBurned.set(b.isToggled()));
        this.invincible = this.settingToggle("mappet.gui.npcs.damage.invincible", (b) -> this.state.invincible.set(b.isToggled()));
        this.killable = this.settingToggle("mappet.gui.npcs.damage.killable", (b) -> this.state.killable.set(b.isToggled()));

        this.add(Elements.row(mc, 5,
            this.labeledNumber("mappet.gui.npcs.damage.damage", this.damage),
            this.labeledNumber("mappet.gui.npcs.damage.damage_delay", this.damageDelay)));
        this.add(Elements.row(mc, TOGGLE_ROW_GAP, this.canFallDamage, this.canGetBurned).marginTop(6));
        this.add(Elements.row(mc, TOGGLE_ROW_GAP, this.invincible, this.killable));
    }

    @Override
    public void set(NpcState state)
    {
        super.set(state);

        this.damageDelay.setValue(state.damageDelay.get());
        this.damage.setValue(state.damage.get());
        this.canFallDamage.toggled(state.canFallDamage.get());
        this.canGetBurned.toggled(state.canGetBurned.get());
        this.invincible.toggled(state.invincible.get());
        this.killable.toggled(state.killable.get());
    }
}
