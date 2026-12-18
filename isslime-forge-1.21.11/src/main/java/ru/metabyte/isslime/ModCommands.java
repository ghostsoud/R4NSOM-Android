package ru.metabyte.isslime;

import com.mojang.brigadier.Command;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.ChunkPos;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid=SlimeChunkTracker.MOD_ID, value=Dist.CLIENT, bus=Mod.EventBusSubscriber.Bus.FORGE)
public final class ModCommands {
    private static boolean trackerEnabled, renderEnabled;
    private ModCommands() {}
    public static boolean isTrackerEnabled() { return trackerEnabled; }
    public static boolean isRenderEnabled() { return renderEnabled; }
    @SubscribeEvent public static void registerCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("isslime")
            .executes(ctx -> checkCurrentChunk())
            .then(Commands.literal("help").executes(ctx -> showHelp()))
            .then(Commands.literal("tracker").executes(ctx -> toggleTracker()))
            .then(Commands.literal("show").executes(ctx -> toggleRender()))
            .then(Commands.literal("found").executes(ctx -> showFound()))
            .then(Commands.literal("clear").executes(ctx -> clearFound())));
    }
    private static int showFound() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return 0;
        var found = SlimeSpawnTracker.getFoundChunks();
        mc.player.displayClientMessage(Component.literal("§e[isslime] Подтверждённых чанков: " + found.size()), false);
        for (long packed : found) {
            ChunkPos pos = new ChunkPos(packed);
            mc.player.displayClientMessage(Component.literal("§aЧанк X=" + pos.x + " Z=" + pos.z), false);
        }
        if (found.isEmpty()) mc.player.displayClientMessage(Component.literal("§7Пока слизни не встречались при включённом трекере."), false);
        return Command.SINGLE_SUCCESS;
    }
    private static int clearFound() {
        SlimeSpawnTracker.clearFoundChunks();
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) mc.player.displayClientMessage(Component.literal("§e[isslime] Список очищен."), false);
        return Command.SINGLE_SUCCESS;
    }
    private static int checkCurrentChunk() {
        Minecraft mc=Minecraft.getInstance();
        if(mc.player==null||mc.level==null)return 0;
        long seed=SeedManager.getWorldSeed();
        if(seed==-1L){mc.player.displayClientMessage(Component.translatable("message.isslime.unable_to_seed"),false);return Command.SINGLE_SUCCESS;}
        ChunkPos pos=mc.player.chunkPosition();
        mc.player.displayClientMessage(Component.translatable("message.isslime.chunk_info",pos.x,pos.z),false);
        mc.player.displayClientMessage(Component.translatable(SlimeChunkChecker.isSlimeChunk(pos,seed)?"message.isslime.is_slime_chunk":"message.isslime.not_slime_chunk"),false);
        return Command.SINGLE_SUCCESS;
    }
    private static int showHelp() {
        Minecraft mc=Minecraft.getInstance();
        if(mc.player!=null) for(String key:new String[]{"header","height","light","torch","chance","summary"}) mc.player.displayClientMessage(Component.translatable("message.isslime.help."+key),false);
        return Command.SINGLE_SUCCESS;
    }
    private static int toggleTracker() {
        trackerEnabled=!trackerEnabled; Minecraft mc=Minecraft.getInstance();
        if(mc.player!=null) mc.player.displayClientMessage(Component.translatable(trackerEnabled?"message.isslime.tracker.enabled":"message.isslime.tracker.disabled"),false);
        return Command.SINGLE_SUCCESS;
    }
    private static int toggleRender() {
        renderEnabled=!renderEnabled; ModTickHandler.reset(); Minecraft mc=Minecraft.getInstance();
        if(mc.player!=null) mc.player.displayClientMessage(Component.translatable(renderEnabled?"message.isslime.render.enabled":"message.isslime.render.disabled"),false);
        if(!renderEnabled) SlimeRenderer.clear();
        return Command.SINGLE_SUCCESS;
    }
}
