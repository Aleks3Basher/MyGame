package ru.basher.mygame;

import org.jetbrains.annotations.NotNull;
import org.lwjgl.system.MemoryUtil;
import ru.basher.mygame.game.Camera;
import ru.basher.mygame.util.position.Matrix4f;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.FloatBuffer;

import static org.lwjgl.opengl.GL30.*;

public class Shaders {

    private static int worldProgram;

    private static int worldProjectionLoc;
    private static int worldViewLoc;
    private static int worldModelLoc;

    public static void init() {
        String vertexShaderSource = loadShaderSource("shaders/vertex.glsl");
        String fragmentShaderSource = loadShaderSource("shaders/fragment.glsl");

        int vertexShader = glCreateShader(GL_VERTEX_SHADER);
        glShaderSource(vertexShader, vertexShaderSource);
        glCompileShader(vertexShader);

        int fragmentShader = glCreateShader(GL_FRAGMENT_SHADER);
        glShaderSource(fragmentShader, fragmentShaderSource);
        glCompileShader(fragmentShader);

        worldProgram = glCreateProgram();
        glAttachShader(worldProgram, vertexShader);
        glAttachShader(worldProgram, fragmentShader);
        glLinkProgram(worldProgram);

        glDeleteShader(vertexShader);
        glDeleteShader(fragmentShader);

        worldProjectionLoc = glGetUniformLocation(worldProgram, "projection");
        worldViewLoc = glGetUniformLocation(worldProgram, "view");
        worldModelLoc = glGetUniformLocation(worldProgram, "model");
    }

    private static @NotNull String loadShaderSource(@NotNull String path) {
        try (InputStream in = Shaders.class.getClassLoader().getResourceAsStream(path)) {
            if (in == null) throw new IOException("input stream for " + path + " can't opening");

            BufferedReader reader = new BufferedReader(new InputStreamReader(in));

            StringBuilder source = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                source.append(line).append("\n");
            }
            return source.toString();

        } catch (Exception e) {
            throw new RuntimeException("Failed to load shader file: " + path, e);
        }
    }

    public static void useWorldShader() {
        glUseProgram(worldProgram);
    }

    public static void setWorldCamera(@NotNull Camera camera) {
        FloatBuffer projectionBuffer = MemoryUtil.memAllocFloat(16);
        FloatBuffer viewBuffer = MemoryUtil.memAllocFloat(16);
        FloatBuffer modelBuffer = MemoryUtil.memAllocFloat(16);

        camera.getProjectionMatrix().write(projectionBuffer);
        camera.getViewMatrix().write(viewBuffer);
        Matrix4f modelMatrix = new Matrix4f().identity();
        modelMatrix.write(modelBuffer);

        glUniformMatrix4fv(worldProjectionLoc, false, projectionBuffer);
        glUniformMatrix4fv(worldViewLoc, false, viewBuffer);
        glUniformMatrix4fv(worldModelLoc, false, modelBuffer);

        MemoryUtil.memFree(projectionBuffer);
        MemoryUtil.memFree(viewBuffer);
        MemoryUtil.memFree(modelBuffer);
    }

    public static void disableShaders() {
        glUseProgram(0);
    }

    public static void cleanup() {
        glDeleteProgram(worldProgram);
    }

}
