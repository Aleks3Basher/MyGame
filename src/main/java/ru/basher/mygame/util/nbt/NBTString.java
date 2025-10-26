package ru.basher.mygame.util.nbt;

import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

import java.io.DataInputStream;
import java.io.DataOutputStream;

@Getter
@Setter
public class NBTString implements NBTBase {
    private final NBTType type = NBTType.STRING;
    private String value;

    public NBTString(@NotNull String value) {
        this.value = value;
    }

    public NBTString(DataInputStream in) throws Exception {
        this.read(in);
    }

    @Override
    public void write(@NotNull DataOutputStream out) throws Exception {
        out.writeByte(this.type.getId());
        out.writeUTF(this.value);
    }

    @Override
    public void read(@NotNull DataInputStream in) throws Exception {
        this.value = in.readUTF();
    }

    @Override
    public @NotNull String toString() {
        return this.value;
    }

}
