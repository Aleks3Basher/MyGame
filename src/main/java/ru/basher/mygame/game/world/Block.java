package ru.basher.mygame.game.world;

import org.jetbrains.annotations.NotNull;
import ru.basher.mygame.util.Color;

public interface Block {

    @NotNull Color getColor();
    boolean isSolid(); // Твёрдый ли

}