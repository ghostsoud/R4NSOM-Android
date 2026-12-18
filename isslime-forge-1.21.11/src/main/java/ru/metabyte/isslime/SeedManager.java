package ru.metabyte.isslime;

import net.minecraft.client.Minecraft;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;

public final class SeedManager {
    private SeedManager() {}
    public static long getWorldSeed() {
        Minecraft minecraft = Minecraft.getInstance();
        if (!minecraft.hasSingleplayerServer()) return -1L;
        MinecraftServer server = minecraft.getSingleplayerServer();
        if (server == null || minecraft.level == null) return -1L;
        ServerLevel level = server.getLevel(minecraft.level.dimension());
        return level == null ? -1L : level.getSeed();
    }
}
