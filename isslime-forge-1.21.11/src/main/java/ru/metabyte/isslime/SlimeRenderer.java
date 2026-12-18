package ru.metabyte.isslime;

import net.minecraft.world.level.ChunkPos;
import java.util.Collections;
import java.util.List;

/**
 * Rendering is temporarily disabled while the 1.21.11 rendering API is ported.
 * Chunk detection and the /isslime commands remain available.
 */
public final class SlimeRenderer {
    private static volatile List<ChunkPos> highlightedChunks = Collections.emptyList();
    private SlimeRenderer() {}
    public static void setHighlightedChunks(List<ChunkPos> chunks) {
        highlightedChunks = List.copyOf(chunks);
    }
    public static void clear() {
        highlightedChunks = Collections.emptyList();
    }
}
