package mchorse.mappet.client.gui.npc;

import mchorse.mappet.api.npcs.NpcState;
import mchorse.mclib.client.gui.framework.elements.GuiScrollElement;
import mchorse.mclib.client.gui.utils.ScrollDirection;
import net.minecraft.client.Minecraft;

public class GuiNpcEditor extends GuiScrollElement
{
    private static final int MAIN_ZONE_WIDTH = 312;
    private static final int ZONE_WIDTH = 260;
    private static final int ZONE_GAP = 10;

    private final GuiScrollElement triggers;
    private NpcState state;
    private GuiNpcEquipmentPanel equipment;

    private GuiNpcMetaPanel meta;
    private GuiNpcGeneralPanel general;
    private GuiNpcHealthPanel health;
    private GuiNpcDamagePanel damage;
    private GuiNpcMovementPanel movement;
    private GuiNpcBehaviorPanel behavior;

    private GuiNpcRespawnPanel respawn;

    public GuiNpcEditor(Minecraft mc, boolean id)
    {
        super(mc, ScrollDirection.HORIZONTAL);

        this.scroll.scrollSpeed *= 2;

        this.meta = new GuiNpcMetaPanel(mc, id);
        this.general = new GuiNpcGeneralPanel(mc);
        this.health = new GuiNpcHealthPanel(mc);
        this.damage = new GuiNpcDamagePanel(mc);
        this.movement = new GuiNpcMovementPanel(mc);
        this.behavior = new GuiNpcBehaviorPanel(mc);
        this.respawn = new GuiNpcRespawnPanel(mc);

        this.equipment = new GuiNpcEquipmentPanel(mc);
        this.general.morphChanged = () -> this.equipment.set(this.state);
        int additionalOffset = MAIN_ZONE_WIDTH + ZONE_GAP;
        GuiScrollElement main = this.zone(0, MAIN_ZONE_WIDTH);
        GuiScrollElement additional = this.zone(additionalOffset, ZONE_WIDTH);
        this.triggers = this.zone(additionalOffset + ZONE_WIDTH + ZONE_GAP, ZONE_WIDTH);

        main.add(this.meta, this.general, this.health, this.damage, this.behavior, this.respawn, this.equipment);
        additional.add(this.general.additional, this.movement);
        this.triggers.add(this.behavior.triggers, this.respawn.triggers);
        this.add(main, additional, this.triggers);
    }

    private GuiScrollElement zone(int offset, int width)
    {
        GuiScrollElement zone = new GuiScrollElement(this.mc);
        zone.flex().relative(this).x(offset)
            .w(width).h(1F, -this.scroll.getScrollbarWidth())
            .column(GuiNpcPanel.BLOCK_GAP).vertical().stretch().scroll().padding(10);
        return zone;
    }

    @Override
    public void resize()
    {
        super.resize();
        this.scroll.scrollSize = this.triggers.area.ex() - this.area.x;
        this.scroll.clamp();
    }

    public void set(NpcState state)
    {
        this.state = state;

        this.meta.set(state);
        this.general.set(state);
        this.health.set(state);
        this.damage.set(state);
        this.movement.set(state);
        this.behavior.set(state);
        this.respawn.set(state);
        this.equipment.set(state);

        this.resize();
    }

    public NpcState get()
    {
        return this.state;
    }
}
