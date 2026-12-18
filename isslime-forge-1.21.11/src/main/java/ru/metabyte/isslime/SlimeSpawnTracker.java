package ru.metabyte.isslime;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.level.ChunkPos;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid=SlimeChunkTracker.MOD_ID,value=Dist.CLIENT,bus=Mod.EventBusSubscriber.Bus.FORGE)
public final class SlimeSpawnTracker {
    private SlimeSpawnTracker() {}
    @SubscribeEvent public static void onEntityJoin(EntityJoinLevelEvent event) {
        if(event.getLevel().isClientSide()||!(event.getEntity() instanceof Slime slime)||!(event.getLevel() instanceof ServerLevel level)||!ModCommands.isTrackerEnabled())return;
        var pos=slime.blockPosition();ChunkPos chunk=new ChunkPos(pos);
        String msg="Slime spawned at ["+pos.getX()+", "+pos.getY()+", "+pos.getZ()+"] in chunk ["+chunk.x+", "+chunk.z+"]";
        for(var player:level.players())player.displayClientMessage(Component.literal(msg),false);
    }
}
