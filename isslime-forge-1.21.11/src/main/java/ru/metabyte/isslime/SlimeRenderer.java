package ru.metabyte.isslime;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.ChunkPos;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;
import java.util.Collections;
import java.util.List;

@Mod.EventBusSubscriber(modid=SlimeChunkTracker.MOD_ID,value=Dist.CLIENT,bus=Mod.EventBusSubscriber.Bus.FORGE)
public final class SlimeRenderer {
    private static volatile List<ChunkPos> highlightedChunks=Collections.emptyList();
    private SlimeRenderer() {}
    public static void setHighlightedChunks(List<ChunkPos> chunks){highlightedChunks=List.copyOf(chunks);}
    public static void clear(){highlightedChunks=Collections.emptyList();}
    @SubscribeEvent public static void onRenderLevel(RenderLevelStageEvent event) {
        if(event.getStage()!=RenderLevelStageEvent.Stage.AFTER_ENTITIES||!ModCommands.isRenderEnabled()||highlightedChunks.isEmpty())return;
        Minecraft mc=Minecraft.getInstance();if(mc.level==null||mc.player==null)return;
        PoseStack pose=event.getPoseStack();var cam=event.getCamera().getPosition();
        int minY=mc.level.getMinY(),maxY=mc.level.getMaxY();
        pose.pushPose();pose.translate(-cam.x,-cam.y,-cam.z);Matrix4f matrix=pose.last().pose();
        VertexConsumer lines=mc.renderBuffers().bufferSource().getBuffer(RenderType.lines());RenderSystem.lineWidth(1.5F);
        for(ChunkPos c:highlightedChunks){
            float x0=c.getMinBlockX(),x1=c.getMaxBlockX()+1.0F,z0=c.getMinBlockZ(),z1=c.getMaxBlockZ()+1.0F;
            addLine(lines,matrix,x0,minY,z0,x1,minY,z0);addLine(lines,matrix,x1,minY,z0,x1,minY,z1);
            addLine(lines,matrix,x1,minY,z1,x0,minY,z1);addLine(lines,matrix,x0,minY,z1,x0,minY,z0);
            addLine(lines,matrix,x0,maxY,z0,x1,maxY,z0);addLine(lines,matrix,x1,maxY,z0,x1,maxY,z1);
            addLine(lines,matrix,x1,maxY,z1,x0,maxY,z1);addLine(lines,matrix,x0,maxY,z1,x0,maxY,z0);
            addLine(lines,matrix,x0,minY,z0,x0,maxY,z0);addLine(lines,matrix,x1,minY,z0,x1,maxY,z0);
            addLine(lines,matrix,x1,minY,z1,x1,maxY,z1);addLine(lines,matrix,x0,minY,z1,x0,maxY,z1);
        }
        mc.renderBuffers().bufferSource().endBatch(RenderType.lines());pose.popPose();
    }
    private static void addLine(VertexConsumer c,Matrix4f m,float x0,float y0,float z0,float x1,float y1,float z1){
        c.addVertex(m,x0,y0,z0).setColor(0,255,0,255).setNormal(0,1,0);
        c.addVertex(m,x1,y1,z1).setColor(0,255,0,255).setNormal(0,1,0);
    }
}
