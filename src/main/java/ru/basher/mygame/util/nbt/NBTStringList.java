package ru.basher.mygame.util.nbt;

import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class NBTStringList implements NBTBase {

    private final NBTType type = NBTType.STRING_LIST;
    private List<String> value;

    public NBTStringList(@NotNull List<String> value) {
        this.value = value;
    }

    public NBTStringList(DataInputStream in) throws Exception {
        this.read(in);
    }

    @Override
    public void write(@NotNull DataOutputStream out) throws Exception {
        out.writeByte(this.type.getId());
        out.writeInt(this.value.size());

        for(String str : this.value) {
            out.writeUTF(str);
        }
    }

    @Override
    public void read(@NotNull DataInputStream in) throws Exception {
        int size = in.readInt();
        this.value = new ArrayList<>();

        for(int i = 0; i < size; ++i) {
            this.value.add(in.readUTF());
        }
    }

    @Override
    public @NotNull String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("{");
        boolean first = true;
        for(String v : value) {
            if(first) {
                builder.append(v);
                first = false;
            } else {
                builder.append(",").append(v);
            }
        }
        builder.append("}");
        return builder.toString();
    }
}
