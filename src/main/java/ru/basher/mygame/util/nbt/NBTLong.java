package ru.basher.mygame.util.nbt;

import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

import java.io.DataInputStream;
import java.io.DataOutputStream;

@Getter
@Setter
public class NBTLong implements NBTBase {

    private final NBTType type = NBTType.LONG;
    private long value;

    public NBTLong(long value) {
        this.value = value;
    }

    public NBTLong(DataInputStream in) throws Exception {
        this.read(in);
    }

    @Override
    public void write(@NotNull DataOutputStream out) throws Exception {
        out.writeByte(this.type.getId());
        out.writeLong(this.value);
    }

    @Override
    public void read(@NotNull DataInputStream in) throws Exception {
        this.value = in.readLong();
    }

    @Override
    public @NotNull String toString() {
        return String.valueOf(this.value);
    }
}
