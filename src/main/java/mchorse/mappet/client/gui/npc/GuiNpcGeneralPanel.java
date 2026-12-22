package mchorse.mappet.client.gui.npc;

import mchorse.mappet.api.npcs.NpcState;
import mchorse.mappet.api.utils.ContentType;
import mchorse.mappet.client.gui.GuiMappetDashboard;
import mchorse.mappet.client.gui.npc.utils.GuiNpcDrops;
import mchorse.mappet.client.gui.utils.GuiMappetUtils;
import mchorse.mclib.client.gui.framework.elements.GuiElement;
import mchorse.mclib.client.gui.framework.elements.buttons.GuiButtonElement;
import mchorse.mclib.client.gui.framework.elements.buttons.GuiToggleElement;
import mchorse.mclib.client.gui.framework.elements.input.GuiTrackpadElement;
import mchorse.mclib.client.gui.utils.keys.IKey;
import mchorse.metamorph.api.MorphUtils;
import mchorse.metamorph.api.morphs.AbstractMorph;
import mchorse.metamorph.client.gui.creative.GuiNestedEdit;
import net.minecraft.client.Minecraft;

public class GuiNpcGeneralPanel extends GuiNpcPanel
{
    public final GuiElement additional;
    public Runnable morphChanged = () -> {};
    public GuiButtonElement faction;
    public GuiNestedEdit morph;
    public GuiNpcDrops drops;
    public GuiTrackpadElement xp;
    public GuiToggleElement hasNoGravity;
    public GuiTrackpadElement shadowSize;

    public GuiNpcGeneralPanel(Minecraft mc)
    {
        super(mc);

        this.faction = new GuiButtonElement(mc, IKey.lang("mappet.gui.overlays.faction"), (t) -> this.openFactions());
        this.morph = new GuiNestedEdit(mc, this::openMorphMenu);
        this.drops = new GuiNpcDrops(mc);
        this.xp = new GuiTrackpadElement(mc, (v) -> this.state.xp.set(v.intValue()));
        this.hasNoGravity = this.settingToggle("mappet.gui.npcs.general.has_no_gravity", (b) -> this.state.hasNoGravity.set(b.isToggled()));
        this.shadowSize = new GuiTrackpadElement(mc, (v) -> this.state.shadowSize.set(v.floatValue()));

        this.xp.limit(0).integer();
        this.add(this.settingLabel("mappet.gui.npcs.general.morph"), this.morph);
        this.additional = new GuiElement(mc);
        this.additional.flex().column(ROW_GAP).vertical().stretch();
        this.additional.add(this.settingLabel("mappet.gui.npcs.general.faction"), this.faction);
        this.additional.add(this.drops.marginTop(BLOCK_GAP));
        this.additional.add(this.labeledNumber("mappet.gui.npcs.general.xp", this.xp));
        this.additional.add(this.hasNoGravity.marginTop(BLOCK_GAP));
        this.additional.add(this.labeledNumber("mappet.gui.npcs.general.shadow_size", this.shadowSize));
    }

    private void openFactions()
    {
        GuiMappetUtils.openPicker(ContentType.FACTION, this.state.faction.get(), (name) -> this.state.faction.set(name));
    }

    private void openMorphMenu(boolean editing)
    {
        GuiMappetDashboard.get(this.mc).openMorphMenu(this.morph.getParentContainer(), editing, this.state.morph, this::setMorph);
    }

    private void setMorph(AbstractMorph morph)
    {
        this.state.morph = MorphUtils.copy(morph);
        this.morph.setMorph(morph);
        this.morphChanged.run();
    }

    @Override
    public void set(NpcState state)
    {
        super.set(state);

        this.morph.setMorph(state.morph);
        this.drops.set(state.drops);
        this.xp.setValue(state.xp.get());
        this.hasNoGravity.toggled(state.hasNoGravity.get());
        this.shadowSize.setValue(state.shadowSize.get());
    }
}
