package ru.basher.mygame.render;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import ru.basher.mygame.Shaders;
import ru.basher.mygame.game.Camera;
import ru.basher.mygame.util.NumberUtil;
import ru.basher.mygame.util.position.Location;
import ru.basher.mygame.util.position.Vec3;
import ru.basher.mygame.game.world.Chunk;
import ru.basher.mygame.game.world.World;

import static org.lwjgl.opengl.GL11.GL_TRIANGLES;
import static org.lwjgl.opengl.GL11.glDrawArrays;
import static org.lwjgl.opengl.GL30.glBindVertexArray;

@RequiredArgsConstructor
public class WorldRender {

    private final World world;

    public void render(@NotNull Camera camera) {
        Shaders.useWorldShader();
        Shaders.setWorldCamera(camera);

        Location cameraLocation = camera.getLocation();
        Vec3 cameraChunk = new Vec3(cameraLocation.getIntX() >> 4, 0, cameraLocation.getIntZ() >> 4);

        double maxDistance = NumberUtil.square(World.RENDER_DISTANCE + 1);
        for (Chunk chunk : world.getChunkMap().getChunks(cameraLocation, World.RENDER_DISTANCE)) {
            double distance = chunk.getLocation().distanceSquared(cameraChunk);

            if (distance < maxDistance) {
                if(chunk.getVertexCount() > 0) {
                    glBindVertexArray(chunk.getVao());
                    renderChunk(chunk.getVao(), chunk.getVertexCount());
                    glBindVertexArray(0);
                }
            }

        }

        Shaders.disableShaders();
    }

    private void renderChunk(int vao, int vertexCount) {
        glBindVertexArray(vao);
        glDrawArrays(GL_TRIANGLES, 0, vertexCount);
        glBindVertexArray(0);
    }

}
