package ru.metabyte.isslime;

import net.minecraft.world.level.ChunkPos;
import java.util.Collections;
import java.util.List;

/*
 * Minecraft 1.21.11 removed Forge's RenderLevelStageEvent and replaced the
 * legacy immediate-mode RenderType path. Keep the chunk selection API here;
 * rendering will be reintroduced using the 1.21.11 render pipeline.
 */
public final class SlimeRenderer {
    private static volatile List<ChunkPos> highlightedChunks=Collections.emptyList();
    private SlimeRenderer() {}
    public static void setHighlightedChunks(List<ChunkPos> chunks){highlightedChunks=List.copyOf(chunks);}
    public static void clear(){highlightedChunks=Collections.emptyList();}
    public static List<ChunkPos> getHighlightedChunks(){return highlightedChunks;}
}
