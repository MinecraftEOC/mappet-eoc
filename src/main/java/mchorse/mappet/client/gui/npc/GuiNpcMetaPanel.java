package mchorse.mappet.client.gui.npc;

import mchorse.mappet.api.npcs.NpcState;
import mchorse.mappet.client.gui.states.GuiStatesOverlay;
import mchorse.mappet.client.gui.utils.overlays.GuiOverlay;
import mchorse.mclib.client.gui.framework.GuiBase;
import mchorse.mclib.client.gui.framework.elements.buttons.GuiButtonElement;
import mchorse.mclib.client.gui.framework.elements.buttons.GuiToggleElement;
import mchorse.mclib.client.gui.framework.elements.input.GuiTextElement;
import mchorse.mclib.client.gui.utils.Elements;
import mchorse.mclib.client.gui.utils.keys.IKey;
import net.minecraft.client.Minecraft;

public class GuiNpcMetaPanel extends GuiNpcPanel
{
    private static final int EXTRA_ROW_GAP = 3;
    private static final int TEXT_TOGGLE_GAP = 18;

    public GuiTextElement id;
    private GuiTextElement name;
    public GuiButtonElement states;
    public GuiToggleElement unique;

    public GuiNpcMetaPanel(Minecraft mc, boolean id)
    {
        super(mc);

        this.id = new GuiTextElement(mc, 1000, (t) -> this.state.id.set(t));
        this.name = new GuiTextElement(mc, NpcState.MAX_NAME_LENGTH, (t) ->
        {
            this.state.name.set(t);
            this.state.hasName = true;
        });
        this.states = new GuiButtonElement(mc, IKey.lang("mappet.gui.npcs.meta.states.pick"), (b) -> this.openStates());
        this.states.tooltip(IKey.lang("mappet.gui.npcs.meta.states.pick.tooltip"));
        this.unique = this.settingToggle("mappet.gui.npcs.meta.unique", (b) -> this.state.unique.set(b.isToggled()));

        this.add(this.settingLabel("mappet.gui.npcs.meta.name"), this.name.marginBottom(EXTRA_ROW_GAP));

        if (id)
        {
            this.unique.flex().h(this.id.flex().getH());
            this.add(this.settingLabel("mappet.gui.npcs.meta.id"), Elements.row(mc, TEXT_TOGGLE_GAP, this.id, this.unique));
        }
        else
        {
            this.add(this.unique);
        }

        this.add(this.states.marginTop(EXTRA_ROW_GAP));
    }

    private void openStates()
    {
        GuiStatesOverlay overlay = new GuiStatesOverlay(this.mc, IKey.lang("mappet.gui.npcs.meta.states.title"), this.state.states);

        GuiOverlay.addOverlay(GuiBase.getCurrent(), overlay, 0.6F, 0.8F);
    }

    @Override
    public void set(NpcState state)
    {
        super.set(state);

        this.id.setText(state.id.get());
        this.name.setText(state.name.get());
        this.unique.toggled(state.unique.get());
    }
}
