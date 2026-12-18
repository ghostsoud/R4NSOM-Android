package ru.metabyte.isslime;

import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.LegacyRandomSource;

public final class SlimeChunkChecker {
    private static final long SALT = 987234911L;
    private SlimeChunkChecker() {}
    public static boolean isSlimeChunk(ChunkPos pos, long worldSeed) {
        long x = pos.x, z = pos.z;
        long seed = worldSeed + x*x*4987142L + x*5947611L + z*z*4392871L + z*389711L;
        RandomSource random = new LegacyRandomSource(seed ^ SALT);
        return random.nextInt(10) == 0;
    }
}
