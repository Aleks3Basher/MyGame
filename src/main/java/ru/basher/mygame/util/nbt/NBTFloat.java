package ru.basher.mygame.util.nbt;

import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

import java.io.DataInputStream;
import java.io.DataOutputStream;

@Getter
@Setter
public class NBTFloat implements NBTBase {

    private final NBTType type = NBTType.FLOAT;
    private float value;

    public NBTFloat(float value) {
        this.value = value;
    }

    public NBTFloat(DataInputStream in) throws Exception {
        this.read(in);
    }

    @Override
    public void write(@NotNull DataOutputStream out) throws Exception {
        out.writeByte(this.type.getId());
        out.writeFloat(this.value);
    }

    @Override
    public void read(@NotNull DataInputStream in) throws Exception {
        this.value = in.readFloat();
    }

    @Override
    public @NotNull String toString() {
        return String.valueOf(this.value);
    }
}
