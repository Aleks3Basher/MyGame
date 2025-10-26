package ru.basher.mygame.game;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import ru.basher.mygame.Input;
import ru.basher.mygame.util.position.Location;
import ru.basher.mygame.util.position.Matrix4f;
import ru.basher.mygame.util.position.Vec3;
import ru.basher.mygame.game.world.World;

import java.lang.Math;

import static org.lwjgl.glfw.GLFW.*;

@Getter
public class Camera {

    private final World world;
    private final Location location;

    private final Matrix4f projectionMatrix = new Matrix4f(); // Матрица размера экрана
    private final Matrix4f viewMatrix = new Matrix4f(); // Матрица зрения

    private float moveSpeed = 10.0f;
    private float mouseSensitivity = 0.1f;

    private double lastMouseX = 0;
    private double lastMouseY = 0;
    private boolean firstMouse = true;

    public Camera(World world, Location spawnLocation) {
        this.world = world;
        this.location = spawnLocation;
        updateViewMatrix();
    }

    public void update(double deltaTime) {
        handleInput(deltaTime);
        handleMouseInput();
        updateViewMatrix();
    }

    private void handleInput(double deltaTime) {
        float speed = (float) (moveSpeed * deltaTime);

        Vec3 vector = new Vec3();
        if (Input.isKeyPressed(GLFW_KEY_W)) {
            vector.add(getForward().multiply(speed));
        }
        if (Input.isKeyPressed(GLFW_KEY_S)) {
            vector.subtract(getForward().multiply(speed));
        }
        if (Input.isKeyPressed(GLFW_KEY_A)) {
            vector.subtract(getRight().multiply(speed));
        }
        if (Input.isKeyPressed(GLFW_KEY_D)) {
            vector.add(getRight().multiply(speed));
        }
        if (Input.isKeyPressed(GLFW_KEY_SPACE)) {
            vector.setY(vector.getY() + speed);
        }
        if (Input.isKeyPressed(GLFW_KEY_LEFT_SHIFT)) {
            vector.setY(vector.getY() - speed);
        }
        //location.add(vector);

        tryMove(vector.getX(), 0, 0);
        tryMove(0, vector.getY(), 0);
        tryMove(0, 0, vector.getZ());

        // Speed control
        if (Input.isKeyPressed(GLFW_KEY_LEFT_CONTROL)) {
            moveSpeed = 50.0f;
        } else {
            moveSpeed = 10.0f;
        }
    }

    private void tryMove(double dx, double dy, double dz) {
        double newX = location.getX() + dx;
        double newY = location.getY() + dy;
        double newZ = location.getZ() + dz;

        // Проверка коллизии
        if (!world.getBlockAt((int)Math.floor(newX), (int)Math.floor(newY), (int)Math.floor(newZ)).isSolid()) {
            location.add(dx, dy, dz);
        }
    }

    private void handleMouseInput() {
        double mouseX = Input.getMouseX();
        double mouseY = Input.getMouseY();

        if (firstMouse) {
            lastMouseX = mouseX;
            lastMouseY = mouseY;
            firstMouse = false;
        }

        float xOffset = (float) (mouseX - lastMouseX);
        float yOffset = (float) (lastMouseY - mouseY); // Reversed for natural feeling
        lastMouseX = mouseX;
        lastMouseY = mouseY;

        xOffset *= mouseSensitivity;
        yOffset *= mouseSensitivity;

        float yaw = location.getYaw() + xOffset;
        float pitch = location.getPitch() + yOffset;

        // Constrain pitch to avoid flipping
        if (pitch > 89.0f) {
            pitch = 89.0f;
        }
        if (pitch < -89.0f) {
            pitch = -89.0f;
        }
        location.setYaw(yaw).setPitch(pitch);
    }

    private void updateViewMatrix() {
        viewMatrix.identity();

        double cosYaw = Math.cos(Math.toRadians(location.getYaw()));
        double cosPitch = Math.cos(Math.toRadians(location.getPitch()));
        double sinPitch = Math.sin(Math.toRadians(location.getPitch()));
        double sinYaw = Math.sin(Math.toRadians(location.getYaw()));

        Vec3 direction = new Vec3(cosYaw * cosPitch, sinPitch, sinYaw * cosPitch).normalize();

        Vec3 position = location.getVector().setY(location.getY() + 1.6);
        viewMatrix.lookAt(position, position.copy().add(direction), new Vec3(0, 1, 0));
    }

    public void updateProjectionMatrix(int width, int height) {
        projectionMatrix.perspective(
                (float) Math.toRadians(70.0f), // FOV
                (float) width / height, // Aspect ratio
                0.1f, // Near plane
                1000.0f // Far plane
        );
    }

    private @NotNull Vec3 getForward() {
        Vec3 forward = new Vec3();
        double sinYaw = Math.sin(Math.toRadians(location.getYaw()));
        double sinPitch = Math.sin(Math.toRadians(location.getPitch()));
        double cosYaw = Math.cos(Math.toRadians(location.getYaw()));
        double cosPitch = Math.cos(Math.toRadians(location.getPitch()));
        return forward.setX(cosYaw * cosPitch)
                .setY(sinPitch)
                .setZ(sinYaw * cosPitch)
                .normalize().setY(0).normalize();
    }

    private @NotNull Vec3 getRight() {
        return getForward().crossProduct(0, 1, 0).normalize();
    }

    public @NotNull Matrix4f getProjectionMatrix() {
        return new Matrix4f(projectionMatrix);
    }

    public @NotNull Matrix4f getViewMatrix() {
        return new Matrix4f(viewMatrix);
    }

}