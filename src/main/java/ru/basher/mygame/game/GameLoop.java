package ru.basher.mygame.game;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import ru.basher.mygame.Input;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL11.glClearColor;

@RequiredArgsConstructor
@Getter
public class GameLoop {

    private final Game game;

    private int fps = 0;

    public void run() {
        double lastTime = glfwGetTime();
        double fpsTimer = lastTime;

        while (!glfwWindowShouldClose(game.getWindow().getWindowId())) {
            double currentTime = glfwGetTime();
            double deltaTime = currentTime - lastTime;
            lastTime = currentTime;

            fps++;
            if (currentTime - fpsTimer >= 1.0) {
                glfwSetWindowTitle(game.getWindow().getWindowId(), game.getWindow().getTitle() + " | FPS: " + fps);
                fps = 0;
                fpsTimer = currentTime;
            }

            glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
            glClearColor(0.53f, 0.81f, 0.92f, 1.0f); // Sky blue

            Input.update();

            game.getCamera().update(deltaTime);

            game.getWorld().render(game.getCamera());

            glfwSwapBuffers(game.getWindow().getWindowId());
            glfwPollEvents();
        }
    }



}
