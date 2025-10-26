package ru.basher.mygame.game;

import lombok.Getter;
import ru.basher.mygame.Window;
import ru.basher.mygame.game.world.World;
import ru.basher.mygame.util.position.Location;

@Getter
public class Game {

    private final Window window;
    private final Camera camera;

    private final World world = new World();
    private final GameLoop loop;

    public Game(Window window) {
        this.window = window;

        camera = new Camera(world, new Location(null, 0, 50, 0));
        camera.updateProjectionMatrix(window.getWidth(), window.getHeight());

        loop = new GameLoop(this);
    }

    public void run() {
        world.generateTerrain();
        loop.run();
    }

    public void cleanup() {
        world.cleanup();
    }

}
