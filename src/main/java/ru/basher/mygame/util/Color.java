package ru.basher.mygame.util;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.basher.mygame.util.nbt.NBTCompound;

import java.util.Objects;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class Color {

    public static final Color BLACK = fromRGB(0, 0, 0);
    public static final Color GRAY = fromRGB(128, 128, 128);
    public static final Color SILVER = fromRGB(192, 192, 192);
    public static final Color WHITE = fromRGB(255, 255, 255);
    public static final Color PINK = fromRGB(255, 0, 255);
    public static final Color PURPLE = fromRGB(128, 0, 128);
    public static final Color RED = fromRGB(255, 0, 0);
    public static final Color DARK_RED = fromRGB(128, 0, 0);
    public static final Color YELLOW = fromRGB(255, 255, 0);
    public static final Color LIME = fromRGB(0, 255, 0);
    public static final Color GREEN = fromRGB(0, 128, 0);
    public static final Color AQUA = fromRGB(0, 255, 255);
    public static final Color SEA = fromRGB(0, 128, 128);
    public static final Color BLUE = fromRGB(0, 0, 255);
    public static final Color DARK_BLUE = fromRGB(0, 0, 128);

    public static final Color BROWN = fromRGB(139, 69, 19);
    public static final Color GOLD = fromRGB(255, 215, 0);

    private int red;
    private int green;
    private int blue;

    public static @NotNull Color fromRGB(int red, int green, int blue) {
        return new Color(red, green, blue);
    }

    public static @NotNull Color fromBGR(int blue, int green, int red) {
        return new Color(red, green, blue);
    }

    public static @NotNull Color fromRGB(int rgb) {
        return fromRGB(rgb >> 16 & 255, rgb >> 8 & 255, rgb & 255);
    }

    public static @NotNull Color fromBGR(int bgr) {
        return fromBGR(bgr >> 16 & 255, bgr >> 8 & 255, bgr & 255);
    }

    public int asRGB() {
        return red << 16 | green << 8 | blue;
    }

    public int asBGR() {
        return blue << 16 | green << 8 | red;
    }

    public @NotNull Color mixColors(@NotNull Color... colors) {
        if(colors.length == 0) return this;

        int totalRed = this.getRed();
        int totalGreen = this.getGreen();
        int totalBlue = this.getBlue();
        int totalMax = Math.max(Math.max(totalRed, totalGreen), totalBlue);

        for(Color color : colors) {
            totalRed += color.getRed();
            totalGreen += color.getGreen();
            totalBlue += color.getBlue();
            totalMax += Math.max(Math.max(color.getRed(), color.getGreen()), color.getBlue());
        }

        float averageRed = (float)(totalRed / (colors.length + 1));
        float averageGreen = (float)(totalGreen / (colors.length + 1));
        float averageBlue = (float)(totalBlue / (colors.length + 1));
        float averageMax = (float)(totalMax / (colors.length + 1));
        float maximumOfAverages = Math.max(Math.max(averageRed, averageGreen), averageBlue);
        float gainFactor = averageMax / maximumOfAverages;
        return fromRGB((int)(averageRed * gainFactor), (int)(averageGreen * gainFactor), (int)(averageBlue * gainFactor));
    }

    public @NotNull Color copy() {
        return new Color(red, green, blue);
    }

    public @NotNull String toString() {
        return "Color{red=" + red + ",green=" + green + ",blue=" + blue + '}';
    }

    public int hashCode() {
        return Objects.hash(red, green, blue);
    }


    public boolean equals(@Nullable Object o) {
        if (this == o) {
            return true;
        } else if (o != null && getClass() == o.getClass()) {
            Color obj = (Color) o;
            return red == obj.red && green == obj.green && blue == obj.blue;
        } else {
            return false;
        }
    }

    public @NotNull String serialize() {
        NBTCompound compound = new NBTCompound();
        compound.setInt("red", red);
        compound.setInt("green", green);
        compound.setInt("blue", blue);
        return compound.serialize();
    }

    public static @NotNull Color deserialize(@NotNull String data) {
        NBTCompound compound = NBTCompound.deserialize(data);
        return new Color(
                compound.getInt("red", 0),
                compound.getInt("green", 0),
                compound.getInt("blue", 0)
        );
    }

}
