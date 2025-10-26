package ru.basher.mygame.game.world;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ru.basher.mygame.util.Color;

@AllArgsConstructor
@Getter
public enum BlockType implements Block {

    AIR(Color.fromRGB(0, 0, 0), false),
    GRASS(Color.GREEN, true),
    DIRT(Color.BROWN, true),
    STONE(Color.GRAY, true),
    WATER(Color.AQUA, false),
    SAND(Color.YELLOW, true),

    RED1(Color.fromRGB(255, 102, 102), true),
    RED2(Color.fromRGB(255, 51, 51), true),
    RED3(Color.fromRGB(255, 0, 0), true);

    private final Color color;
    private final boolean solid;

}