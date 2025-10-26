package ru.basher.mygame.util.nbt;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

@Getter
@RequiredArgsConstructor
public enum NBTType {

    EMPTY(0),
    BOOLEAN(1),
    BYTE(2),
    CHAR(3),
    SHORT(4),
    INT(5),
    LONG(6),
    FLOAT(7),
    DOUBLE(8),
    STRING(9),
    COMPOUND(10),
    UUID(11),
    STRING_LIST(12);

    private final int id;

    private static final NBTType[] types = values();

    public byte getId() {
        return (byte)this.id;
    }

    @NotNull
    public static NBTType getById(int id) {
        if (id >= 0 && types.length > id) {
            return types[id];
        } else {
            throw new RuntimeException("NBTType id is incorrect");
        }
    }

}
