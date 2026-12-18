package ru.metabyte.isslime;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ChunkPos;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Mod.EventBusSubscriber(modid=SlimeChunkTracker.MOD_ID,value=Dist.CLIENT,bus=Mod.EventBusSubscriber.Bus.FORGE)
public final class ModTickHandler {
    private static int lastChunkX=Integer.MIN_VALUE,lastChunkZ=Integer.MIN_VALUE;
    private ModTickHandler() {}
    public static void reset(){lastChunkX=Integer.MIN_VALUE;lastChunkZ=Integer.MIN_VALUE;}
    @SubscribeEvent public static void onClientTick(TickEvent.ClientTickEvent.Post event) {
        if(!ModCommands.isRenderEnabled()){reset();return;}
        Minecraft mc=Minecraft.getInstance(); if(mc.player==null||mc.level==null)return;
        long seed=SeedManager.getWorldSeed();
        if(seed==-1L){SlimeRenderer.setHighlightedChunks(Collections.emptyList());return;}
        ChunkPos center=mc.player.chunkPosition();
        if(center.x==lastChunkX&&center.z==lastChunkZ)return;
        lastChunkX=center.x;lastChunkZ=center.z;
        List<ChunkPos> found=new ArrayList<>();
        for(int dx=-5;dx<=5;dx++)for(int dz=-5;dz<=5;dz++){ChunkPos p=new ChunkPos(center.x+dx,center.z+dz);if(SlimeChunkChecker.isSlimeChunk(p,seed))found.add(p);}
        SlimeRenderer.setHighlightedChunks(found);
    }
}
