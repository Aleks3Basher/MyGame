package ru.basher.mygame.util.nbt;

import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

import java.io.DataInputStream;
import java.io.DataOutputStream;

@Setter
public class NBTBoolean implements NBTBase {

    @Getter
    private final NBTType type = NBTType.BOOLEAN;
    private boolean value;

    public NBTBoolean(boolean value) {
        this.value = value;
    }

    public NBTBoolean(DataInputStream in) throws Exception {
        read(in);
    }

    @Override
    public void write(@NotNull DataOutputStream out) throws Exception {
        out.writeByte(type.getId());
        out.writeBoolean(value);
    }

    @Override
    public void read(@NotNull DataInputStream in) throws Exception {
        value = in.readBoolean();
    }

    @Override
    public @NotNull String toString() {
        return value ? "1" : "0";
    }

    public boolean getValue() {
        return value;
    }

}
