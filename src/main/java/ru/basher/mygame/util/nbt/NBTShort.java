package ru.basher.mygame.util.nbt;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.io.DataInputStream;
import java.io.DataOutputStream;

@Getter
public class NBTShort implements NBTBase {

    private final NBTType type = NBTType.SHORT;
    private short value;

    public NBTShort(short value) {
        this.value = value;
    }

    public NBTShort(DataInputStream in) throws Exception {
        read(in);
    }

    @Override
    public void write(@NotNull DataOutputStream out) throws Exception {
        out.writeByte(type.getId());
        out.writeShort(value);
    }

    @Override
    public void read(@NotNull DataInputStream in) throws Exception {
        value = in.readShort();
    }

    @Override
    public @NotNull String toString() {
        return String.valueOf(value);
    }
}
