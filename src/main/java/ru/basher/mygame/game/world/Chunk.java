package ru.basher.mygame.game.world;

import lombok.Getter;
import org.lwjgl.system.MemoryUtil;
import ru.basher.mygame.game.Camera;
import ru.basher.mygame.util.Color;
import ru.basher.mygame.util.position.Vec3;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.opengl.GL30.*;

@Getter
public class Chunk {

    public static final int CHUNK_SIZE = 16;
    public static final int CHUNK_HEIGHT = 256;

    private static final float[][] CUBE_VERTICES = {
            {0, 1, 0}, {0, 1, 1}, {1, 1, 1}, {1, 1, 0}, // Верхняя грань
            {0, 0, 1}, {0, 0, 0}, {1, 0, 0}, {1, 0, 1}, // Нижняя грань
            {1, 0, 1}, {1, 1, 1}, {0, 1, 1}, {0, 0, 1}, // Z+ грань
            {0, 0, 0}, {0, 1, 0}, {1, 1, 0}, {1, 0, 0}, // Z- грань
            {1, 0, 0}, {1, 1, 0}, {1, 1, 1}, {1, 0, 1}, // X+ грань
            {0, 0, 1}, {0, 1, 1}, {0, 1, 0}, {0, 0, 0}  // X- грань
    };
    private static final int[][] FACE_INDICES = {
            {0, 1, 2, 0, 2, 3}, // (0, -1, 0)
            {4, 5, 6, 4, 6, 7}, // (0, 1, 0)
            {8, 9, 10, 8, 10, 11}, // (0, 0, -1)
            {12, 13, 14, 12, 14, 15}, // (0, 0, 1)
            {16, 17, 18, 16, 18, 19}, // (-1, 0, 0)
            {20, 21, 22, 20, 22, 23}  // (1, 0, 0)
    };

    private final Vec3 location;

    private final Block[][][] blocks;
    private int vao;
    private int vbo;
    private int vertexCount;
    
    public Chunk(int chunkX, int chunkZ) {
        location = new Vec3(chunkX, 0, chunkZ);
        this.blocks = new Block[CHUNK_SIZE][CHUNK_HEIGHT][CHUNK_SIZE];
    }
    
    public void generateChunk() {
//        int chunkX = location.getIntX();
//        int chunkZ = location.getIntZ();
        for (int x = 0; x < CHUNK_SIZE; x++) {
            for (int z = 0; z < CHUNK_SIZE; z++) {
//                int worldX = chunkX << 4 | x;
//                int worldZ = chunkZ << 4 | z;

                int height = 20;
//                int height = (int) ((Math.sin(worldX * 0.1) * Math.cos(worldZ * 0.1) * 10) + 30);
                
                for (int y = 0; y < CHUNK_HEIGHT; y++) {
                    if (y < height - 3) {
                        blocks[x][y][z] = BlockType.STONE;
                    } else if (y < height) {
                        blocks[x][y][z] = BlockType.DIRT;
                    } else if (y == height) {
                        blocks[x][y][z] = BlockType.GRASS;
                    } else {
                        blocks[x][y][z] = BlockType.AIR;
                    }
                }
            }
        }
    }
    public void generateMesh() {
        List<Float> vertices = new ArrayList<>();
        List<Float> colors = new ArrayList<>();
        
        for (int x = 0; x < CHUNK_SIZE; x++) {
            for (int y = 0; y < CHUNK_HEIGHT; y++) {
                for (int z = 0; z < CHUNK_SIZE; z++) {
                    Block block = blocks[x][y][z];
                    if (block.isSolid()) {
                        addBlockToMesh(x, y, z, block, vertices, colors);
                    }
                }
            }
        }
        
        uploadMeshToGPU(vertices, colors);
    }

    private void addFaceToMesh(float x, float y, float z, int face, Color color,
                               List<Float> vertices, List<Float> colors) {
        int[] indices = FACE_INDICES[face];

        float red = color.getRed() / 255.0f;
        float green = color.getGreen() / 255.0f;
        float blue = color.getBlue() / 255.0f;

        for (int i = 0; i < 6; i++) {
            int vertexIndex = indices[i];
            float vx = CUBE_VERTICES[vertexIndex][0] + x;
            float vy = CUBE_VERTICES[vertexIndex][1] + y;
            float vz = CUBE_VERTICES[vertexIndex][2] + z;

            vertices.add(vx);
            vertices.add(vy);
            vertices.add(vz);

            colors.add(red);
            colors.add(green);
            colors.add(blue);
        }
    }
    
    private void addBlockToMesh(int x, int y, int z, Block block, List<Float> vertices, List<Float> colors) {
        float worldX = location.getIntX() << 4 | x;
        float worldZ = location.getIntZ() << 4 | z;

        Color blockColor = block.getColor();
        
        // Проверяем соседние блоки для отсечения невидимых граней
        boolean[] visibleFaces = {
            isFaceVisible(x, y, z, 0, 1, 0),  // Верхняя грань
            isFaceVisible(x, y, z, 0, -1, 0), // Нижняя грань
            isFaceVisible(x, y, z, 0, 0, 1),  // Z+ грань
            isFaceVisible(x, y, z, 0, 0, -1), // Z- грань
            isFaceVisible(x, y, z, 1, 0, 0),  // X+ грань
            isFaceVisible(x, y, z, -1, 0, 0)  // X- грань
        };
        
        // Добавляем только видимые грани
        for (int face = 0; face < 6; face++) {
            if (visibleFaces[face]) {
                addFaceToMesh(worldX, (float) y, worldZ, face, blockColor, vertices, colors);
            }
        }
    }
    
    private boolean isFaceVisible(int x, int y, int z, int dx, int dy, int dz) {
        int nx = x + dx;
        int ny = y + dy;
        int nz = z + dz;

        if (nx < 0 || nx >= CHUNK_SIZE || ny < 0 || ny >= CHUNK_HEIGHT || nz < 0 || nz >= CHUNK_SIZE) {
            return true;
        }
        return !blocks[nx][ny][nz].isSolid();
    }
    
    private void uploadMeshToGPU(List<Float> vertices, List<Float> colors) {
        FloatBuffer vertexData = MemoryUtil.memAllocFloat(vertices.size() + colors.size());
        for (int i = 0; i < vertices.size(); i += 3) {
            vertexData.put(vertices.get(i));     // x
            vertexData.put(vertices.get(i + 1)); // y
            vertexData.put(vertices.get(i + 2)); // z
            
            int colorIndex = i;
            if (colorIndex >= colors.size()) colorIndex = colors.size() - 3;
            vertexData.put(colors.get(colorIndex));     // r
            vertexData.put(colors.get(colorIndex + 1)); // g
            vertexData.put(colors.get(colorIndex + 2)); // b
        }
        vertexData.flip();

        vao = glGenVertexArrays();
        vbo = glGenBuffers();

        glBindVertexArray(vao);
        glBindBuffer(GL_ARRAY_BUFFER, vbo);
        glBufferData(GL_ARRAY_BUFFER, vertexData, GL_STATIC_DRAW);
        
        // Устанавливаем атрибуты вершин
        // Позиция
        glVertexAttribPointer(0, 3, GL_FLOAT, false, 6 * Float.BYTES, 0);
        glEnableVertexAttribArray(0);
        
        // Цвет
        glVertexAttribPointer(1, 3, GL_FLOAT, false, 6 * Float.BYTES, 3 * Float.BYTES);
        glEnableVertexAttribArray(1);
        
        glBindVertexArray(0);
        
        vertexCount = vertices.size() / 3;
        MemoryUtil.memFree(vertexData);
    }
    
    public void cleanup() {
        if (vao != 0) {
            glDeleteVertexArrays(vao);
        }
        if (vbo != 0) {
            glDeleteBuffers(vbo);
        }
    }

    public Block getBlock(int localX, int y, int localZ) {
        if (localX >= 0 && localX < CHUNK_SIZE && y >= 0 && y < CHUNK_HEIGHT && localZ >= 0 && localZ < CHUNK_SIZE) {
            return blocks[localX][y][localZ];
        }
        return BlockType.AIR;
    }

}