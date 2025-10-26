package ru.basher.mygame.game.world;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import ru.basher.mygame.game.Camera;
import ru.basher.mygame.render.WorldRender;
import ru.basher.mygame.util.world.ChunkMap;

public class World {

    public static final int RENDER_DISTANCE = 4;

    @Getter
    private final ChunkMap chunkMap = new ChunkMap();
    private final WorldRender worldRender;

    public World() {
        worldRender = new WorldRender(this);
    }
    
    public void generateTerrain() {
        chunkMap.clear();
        for (int x = -RENDER_DISTANCE; x <= RENDER_DISTANCE; x++) {
            for (int z = -RENDER_DISTANCE; z <= RENDER_DISTANCE; z++) {
                loadChunk(x, z);
            }
        }
    }

    public void render(@NotNull Camera camera) {
        worldRender.render(camera);
    }

    public @NotNull Block getBlockAt(int x, int y, int z) {
        int chunkX = x >> 4;
        int chunkZ = z >> 4;
        Chunk chunk = chunkMap.get(chunkX, chunkZ);
        if(chunk == null) {
            chunk = loadChunk(chunkX, chunkZ);
        }
        return chunk.getBlock(x & 15, y, z & 15);
    }

    public @NotNull Chunk loadChunk(int chunkX, int chunkZ) {
        Chunk chunk = new Chunk(chunkX, chunkZ);
        chunk.generateChunk();
        chunk.generateMesh();
        chunkMap.set(chunk);
        return chunk;
    }


    public void cleanup() {
        for(Chunk chunk : chunkMap.getAllChunks()) chunk.cleanup();
    }

}