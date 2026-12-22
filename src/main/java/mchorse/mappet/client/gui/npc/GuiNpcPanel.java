package mchorse.mappet.client.gui.npc;

import mchorse.mappet.api.npcs.NpcState;
import mchorse.mappet.client.gui.triggers.GuiTriggerElement;
import mchorse.mclib.client.gui.framework.elements.GuiElement;
import mchorse.mclib.client.gui.framework.elements.buttons.GuiToggleElement;
import mchorse.mclib.client.gui.framework.elements.input.GuiTrackpadElement;
import mchorse.mclib.client.gui.framework.elements.utils.GuiLabel;
import mchorse.mclib.client.gui.utils.Elements;
import mchorse.mclib.client.gui.utils.keys.IKey;
import net.minecraft.client.Minecraft;

import java.util.function.Consumer;

public abstract class GuiNpcPanel extends GuiElement
{
    protected static final int ROW_GAP = 3;
    protected static final int BLOCK_GAP = 10;
    protected static final int TOGGLE_ROW_GAP = 8;

    protected NpcState state;

    public GuiNpcPanel(Minecraft mc)
    {
        super(mc);

        this.flex().column(ROW_GAP).vertical().stretch();
    }

    public void set(NpcState state)
    {
        this.state = state;
    }

    protected GuiElement labeledNumber(String key, GuiTrackpadElement input)
    {
        return Elements.column(this.mc, ROW_GAP, this.settingLabel(key), input);
    }

    protected GuiElement labeledTrigger(String key, GuiTriggerElement trigger)
    {
        return Elements.column(this.mc, ROW_GAP, this.settingLabel(key).background(), trigger);
    }

    protected GuiLabel settingLabel(String key)
    {
        GuiLabel label = Elements.label(IKey.lang(key));
        label.tooltip(IKey.lang(key + ".tooltip"));
        return label;
    }

    protected GuiToggleElement settingToggle(String key, Consumer<GuiToggleElement> callback)
    {
        GuiToggleElement toggle = new GuiToggleElement(this.mc, IKey.lang(key), callback);
        toggle.tooltip(IKey.lang(key + ".tooltip"));
        return toggle;
    }
}
