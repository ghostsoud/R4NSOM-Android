package ru.metabyte.isslime;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid=SlimeChunkTracker.MOD_ID,value=Dist.CLIENT,bus=Mod.EventBusSubscriber.Bus.FORGE)
public final class DebugInfo {
    private DebugInfo() {}
    @SubscribeEvent public static void onDebugText(CustomizeGuiOverlayEvent.DebugText event) {
        Minecraft mc=Minecraft.getInstance();
        if(mc.player==null||mc.level==null)return;
        long seed=SeedManager.getWorldSeed(); if(seed==-1L)return;
        boolean slime=SlimeChunkChecker.isSlimeChunk(mc.player.chunkPosition(),seed);
        if(event.getSide()==CustomizeGuiOverlayEvent.DebugText.Side.Left) event.getText().add(slime?"Slime Chunk: §aYES":"Slime Chunk: §cNO");
    }
}
