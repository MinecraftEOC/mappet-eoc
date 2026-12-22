package mchorse.mappet.client.gui.npc;

import mchorse.mappet.api.npcs.NpcState;
import mchorse.mclib.client.gui.framework.elements.GuiElement;
import mchorse.mclib.client.gui.framework.elements.buttons.GuiSlotElement;
import mchorse.mclib.client.gui.framework.elements.utils.GuiLabel;
import mchorse.mclib.client.gui.utils.Elements;
import mchorse.mclib.client.gui.utils.keys.IKey;
import mchorse.metamorph.api.morphs.EntityMorph;
import mchorse.blockbuster_pack.morphs.CustomMorph;
import mchorse.blockbuster.api.ModelLimb;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import java.util.EnumMap;
import java.util.Map;

public class GuiNpcEquipmentPanel extends GuiNpcPanel
{
    private static final int SLOT_HEIGHT = 24;

    private final Map<EntityEquipmentSlot, GuiSlotElement> slots = new EnumMap<>(EntityEquipmentSlot.class);

    public GuiNpcEquipmentPanel(Minecraft mc)
    {
        super(mc);

        this.add(Elements.row(mc, 5, this.createSlot(EntityEquipmentSlot.MAINHAND), this.createSlot(EntityEquipmentSlot.OFFHAND)));
        this.add(Elements.row(mc, 5, this.createSlot(EntityEquipmentSlot.HEAD), this.createSlot(EntityEquipmentSlot.CHEST)));
        this.add(Elements.row(mc, 5, this.createSlot(EntityEquipmentSlot.LEGS), this.createSlot(EntityEquipmentSlot.FEET)));
    }

    private GuiElement createSlot(EntityEquipmentSlot slot)
    {
        GuiSlotElement input = new GuiSlotElement(this.mc, 0, (stack) ->
        {
            this.state.equipment.setTag(slot.getName(), stack.copy().writeToNBT(new NBTTagCompound()));
            this.state.hasEquipment = true;
        });
        this.slots.put(slot, input);

        GuiLabel label = Elements.label(IKey.lang("mappet.gui.npcs.equipment." + slot.getName()));
        label.tooltip(IKey.lang("mappet.gui.npcs.equipment.slot.tooltip"));
        return Elements.row(this.mc, 5, 0, SLOT_HEIGHT, input, label);
    }

    @Override
    public void set(NpcState state)
    {
        super.set(state);
        boolean biped = false;
        if (state.morph instanceof EntityMorph)
        {
            EntityLivingBase entity = ((EntityMorph) state.morph).getEntity(this.mc.world);
            if (entity != null)
            {
                Render<?> renderer = this.mc.getRenderManager().getEntityRenderObject(entity);
                biped = renderer instanceof RenderLivingBase && ((RenderLivingBase<?>) renderer).getMainModel() instanceof ModelBiped;
            }
        }
        CustomMorph custom = state.morph instanceof CustomMorph ? (CustomMorph) state.morph : null;
        if (custom != null) { custom.updateModel(); }
        for (Map.Entry<EntityEquipmentSlot, GuiSlotElement> entry : this.slots.entrySet())
        {
            EntityEquipmentSlot slot = entry.getKey();
            boolean supported = biped;
            if (custom != null && custom.model != null)
            {
                for (ModelLimb limb : custom.model.limbs.values())
                {
                    supported |= limb.slot.slot == slot;
                    supported |= slot == EntityEquipmentSlot.MAINHAND && limb.holding == ModelLimb.Holding.RIGHT;
                    supported |= slot == EntityEquipmentSlot.OFFHAND && limb.holding == ModelLimb.Holding.LEFT;
                }
            }
            entry.getValue().setStack(new ItemStack(state.equipment.getCompoundTag(slot.getName())));
            entry.getValue().setEnabled(supported);
        }
    }
}
