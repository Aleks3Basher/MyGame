package ru.basher.mygame;

import lombok.Getter;
import org.lwjgl.opengl.GL;
import ru.basher.mygame.game.Game;

import static org.lwjgl.glfw.Callbacks.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.*;

@Getter
public class Window {

    private long windowId;

    private int width;
    private int height;
    private final String title;

    private Game game;

    public Window(int width, int height, String title) {
        this.width = width;
        this.height = height;
        this.title = title;
    }

    public void init() {
        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 3);
        glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);

        windowId = glfwCreateWindow(width, height, title, NULL, NULL);
        if (windowId == NULL) {
            throw new RuntimeException("Failed to create GLFW window");
        }

        setupCallbacks();
        glfwMakeContextCurrent(windowId);

        glfwSwapInterval(0);

        glfwShowWindow(windowId);

        GL.createCapabilities();

        glEnable(GL_DEPTH_TEST);

        glEnable(GL_CULL_FACE);
        glCullFace(GL_BACK);

        game = new Game(this);

        Input.init(windowId);
        Shaders.init();
    }

    private void setupCallbacks() {
        glfwSetKeyCallback(windowId, (window, key, scancode, action, mods) -> {
            if (key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE) {
                glfwSetWindowShouldClose(window, true);
            }
        });

        glfwSetFramebufferSizeCallback(windowId, (window, width, height) -> {
            this.width = width;
            this.height = height;
            glViewport(0, 0, width, height);
            if (game != null && game.getCamera() != null) {
                game.getCamera().updateProjectionMatrix(width, height);
            }
        });
    }

    public void run() {
        init();

        game.run();

        cleanup();
    }

    public void cleanup() {
        Shaders.cleanup();
        game.cleanup();
        glfwFreeCallbacks(windowId);
        glfwDestroyWindow(windowId);
        glfwTerminate();
    }

}