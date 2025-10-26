package ru.basher.mygame.util;

import java.util.Random;

public class NumberUtil {

    private static final Random random = new Random();

    public static int getRandomInt(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    public static double getRandomDouble(double min, double max) {
        return min + (max - min) * random.nextDouble();
    }

    public static int square(int number) {
        return number * number;
    }

    public static long square(long number) {
        return number * number;
    }

    public static double square(double number) {
        return number * number;
    }

    public static float square(float number) {
        return number * number;
    }

}
