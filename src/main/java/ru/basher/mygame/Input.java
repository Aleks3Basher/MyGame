package ru.basher.mygame;

import lombok.Getter;

import static org.lwjgl.glfw.GLFW.*;

public class Input {

    private static long windowId;

    private static final boolean[] KEYS = new boolean[GLFW_KEY_LAST + 1];
    private static final boolean[] MOUSE_BUTTONS = new boolean[GLFW_MOUSE_BUTTON_LAST + 1];

    private static final boolean[] PREV_KEYS = new boolean[GLFW_KEY_LAST + 1];
    private static final boolean[] PREV_MOUSE_BUTTONS = new boolean[GLFW_MOUSE_BUTTON_LAST + 1];

    @Getter
    private static double mouseX, mouseY;
    @Getter
    private static double scrollX, scrollY;

    private static boolean cursorCaptured = false;

    public static void init(long windowId) {
        Input.windowId = windowId;

        glfwSetKeyCallback(windowId, (window, key, scancode, action, mods) -> {
            if (key >= 0 && key < KEYS.length) {
                KEYS[key] = action != GLFW_RELEASE;
            }
            if (key == GLFW_KEY_ESCAPE && action == GLFW_PRESS) {
                if (cursorCaptured) {
                    captureCursor(false);
                } else {
                    glfwSetWindowShouldClose(window, true);
                }
            }
        });

        // Mouse button callback
        glfwSetMouseButtonCallback(windowId, (window, button, action, mods) -> {
            if (button >= 0 && button < MOUSE_BUTTONS.length) {
                MOUSE_BUTTONS[button] = action != GLFW_RELEASE;

                if (button == GLFW_MOUSE_BUTTON_1 && action == GLFW_PRESS && !cursorCaptured) {
                    captureCursor(true);
                }
            }
        });

        // Mouse position callback
        glfwSetCursorPosCallback(windowId, (window, xpos, ypos) -> {
            mouseX = xpos;
            mouseY = ypos;
        });

        // Scroll callback
        glfwSetScrollCallback(windowId, (window, xoffset, yoffset) -> {
            scrollX = xoffset;
            scrollY = yoffset;
        });
    }

    public static void update() {
        System.arraycopy(KEYS, 0, PREV_KEYS, 0, KEYS.length);
        System.arraycopy(MOUSE_BUTTONS, 0, PREV_MOUSE_BUTTONS, 0, MOUSE_BUTTONS.length);
        scrollX = 0;
        scrollY = 0;
    }

    public static boolean isKeyJustPressed(int keyCode) {
        return keyCode >= 0 && keyCode < KEYS.length && KEYS[keyCode] && !PREV_KEYS[keyCode];
    }
    public static boolean isKeyPressed(int keyCode) {
        return keyCode >= 0 && keyCode < KEYS.length && KEYS[keyCode];
    }
    public static boolean isKeyJustReleased(int keyCode) {
        return keyCode >= 0 && keyCode < KEYS.length && !KEYS[keyCode] && PREV_KEYS[keyCode];
    }

    public static boolean isMouseJustPressed(int button) {
        return button >= 0 && button < MOUSE_BUTTONS.length && MOUSE_BUTTONS[button] && !PREV_MOUSE_BUTTONS[button];
    }
    public static boolean isMouseButtonPressed(int button) {
        return button >= 0 && button < MOUSE_BUTTONS.length && MOUSE_BUTTONS[button];
    }
    public static boolean isMouseJustReleased(int button) {
        return button >= 0 && button < MOUSE_BUTTONS.length && !MOUSE_BUTTONS[button] && PREV_MOUSE_BUTTONS[button];
    }

    private static void captureCursor(boolean capture) {
        cursorCaptured = capture;
        if (capture) {
            glfwSetInputMode(windowId, GLFW_CURSOR, GLFW_CURSOR_DISABLED);
            if (glfwRawMouseMotionSupported()) {
                glfwSetInputMode(windowId, GLFW_RAW_MOUSE_MOTION, GLFW_TRUE);
            }
        } else {
            glfwSetInputMode(windowId, GLFW_CURSOR, GLFW_CURSOR_NORMAL);
        }
    }

}
