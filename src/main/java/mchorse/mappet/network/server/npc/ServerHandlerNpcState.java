package mchorse.mappet.network.server.npc;

import mchorse.mappet.api.npcs.NpcState;
import mchorse.mappet.entities.EntityNpc;
import mchorse.mappet.network.common.npc.PacketNpcState;
import mchorse.mclib.network.ServerMessageHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;

public class ServerHandlerNpcState extends ServerMessageHandler<PacketNpcState>
{
    @Override
    public void run(EntityPlayerMP player, PacketNpcState message)
    {
        if (!player.isEntityAlive()
            || (mchorse.mappet.Mappet.npcsToolOnlyOP.get() && !mchorse.mclib.utils.OpHelper.isPlayerOp(player))
            || (mchorse.mappet.Mappet.npcsToolOnlyCreative.get() && !player.capabilities.isCreativeMode)
            || (player.getHeldItemMainhand().getItem() != mchorse.mappet.Mappet.npcTool
                && player.getHeldItemOffhand().getItem() != mchorse.mappet.Mappet.npcTool))
        {
            return;
        }
        Entity npc = player.world.getEntityByID(message.entityId);

        if (npc instanceof EntityNpc && npc.isEntityAlive())
        {
            NpcState state = new NpcState();

            state.deserializeNBT(message.state);
            ((EntityNpc) npc).setState(state, true);
        }
    }
}