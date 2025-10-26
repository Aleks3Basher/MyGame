package ru.basher.mygame.util.nbt;

import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.UUID;

@Getter
@Setter
public class NBTUuid implements NBTBase {

    private final NBTType type = NBTType.UUID;
    private UUID value;

    public NBTUuid(UUID value) {
        this.value = value;
    }

    public NBTUuid(DataInputStream in) throws Exception {
        this.read(in);
    }

    @Override
    public void write(@NotNull DataOutputStream out) throws Exception {
        out.writeByte(this.type.getId());
        out.writeLong(this.value.getMostSignificantBits());
        out.writeLong(this.value.getLeastSignificantBits());
    }

    @Override
    public void read(@NotNull DataInputStream in) throws Exception {
        this.value = new UUID(in.readLong(), in.readLong());
    }

    @Override
    public @NotNull String toString() {
        return String.valueOf(this.value);
    }
}
