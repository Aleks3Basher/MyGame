package ru.basher.mygame.util;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;

public class SerializeUtil {

    private static final Gson gson = new Gson();

    public static @NotNull String serialize(@NotNull Object obj) {
        return gson.toJson(obj);
    }

    public static @NotNull <T> T deserialize(@NotNull String value, @NotNull Class<T> classType) {
        return gson.fromJson(value, classType);
    }

}
