package ru.metabyte.isslime;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.level.ChunkPos;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.LinkedHashSet;
import java.util.Set;

/** Learns slime locations from entities actually sent to this client. No world seed required. */
@Mod.EventBusSubscriber(modid=SlimeChunkTracker.MOD_ID, value=net.minecraftforge.api.distmarker.Dist.CLIENT, bus=Mod.EventBusSubscriber.Bus.FORGE)
public final class SlimeSpawnTracker {
    private static final Set<Long> FOUND = new LinkedHashSet<>();
    private SlimeSpawnTracker() {}

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinLevelEvent event) {
        if (!(event.getLevel() instanceof ClientLevel) ||
            !(event.getEntity() instanceof Slime slime) ||
            !ModCommands.isTrackerEnabled()) return;

        ChunkPos chunk = new ChunkPos(slime.blockPosition());
        boolean fresh;
        synchronized (FOUND) { fresh = FOUND.add(chunk.toLong()); }
        if (!fresh) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            mc.player.displayClientMessage(Component.literal(
                "§a[isslime] Обнаружен слизень! Чанк X=" + chunk.x + " Z=" + chunk.z +
                " (координаты блока " + slime.getBlockX() + ", " + slime.getBlockZ() + ")"
            ), false);
        }
    }

    public static Set<Long> getFoundChunks() {
        synchronized (FOUND) { return new LinkedHashSet<>(FOUND); }
    }

    public static void clearFoundChunks() {
        synchronized (FOUND) { FOUND.clear(); }
    }
}
