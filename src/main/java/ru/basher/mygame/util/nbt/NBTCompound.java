package ru.basher.mygame.util.nbt;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.*;
import java.util.Map.Entry;

@Getter
public class NBTCompound implements NBTBase {

    private final NBTType type = NBTType.COMPOUND;
    private final Map<String, NBTBase> tags = new HashMap<>();

    public NBTCompound() {
    }

    public NBTCompound(DataInputStream in) throws Exception {
        read(in);
    }

    @Override
    public void write(@NotNull DataOutputStream out) throws Exception {
        out.writeByte(type.getId());
        out.writeInt(tags.size());

        for (Entry<String, NBTBase> entry : tags.entrySet()) {
            out.writeUTF(entry.getKey());
            entry.getValue().write(out);
        }
    }

    @Override
    public void read(@NotNull DataInputStream in) throws Exception {
        int size = in.readInt();

        for (int i = 0; i < size; ++i) {
            String key = in.readUTF();
            byte typeId = in.readByte();
            NBTType type = NBTType.getById(typeId);
            NBTBase value = NBTFactory.createNBT(type, in);
            tags.put(key, value);
        }
    }

    public boolean contains(@NotNull String key) {
        return tags.containsKey(key);
    }

    public void set(@NotNull String key, @NotNull NBTBase base) {
        tags.put(key, base);
    }

    @NotNull
    public NBTBase get(@NotNull String key) {
        NBTBase base = tags.get(key);
        return base == null ? new NBTEmpty() : base;
    }

    public void remove(@NotNull String key) {
        tags.remove(key);
    }

    public void setEmpty(@NotNull String key) {
        tags.put(key, new NBTEmpty());
    }

    @NotNull
    public NBTEmpty getEmpty(@NotNull String key) {
        NBTEmpty nbt = getEmpty(key, null);
        return nbt == null ? new NBTEmpty() : nbt;
    }

    public NBTEmpty getEmpty(@NotNull String key, NBTEmpty def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTEmpty ? (NBTEmpty) base : def;
    }

    public void setBoolean(@NotNull String key, boolean value) {
        tags.put(key, new NBTBoolean(value));
    }

    public boolean getBoolean(@NotNull String key) {
        return this.getBoolean(key, false);
    }

    public boolean getBoolean(@NotNull String key, boolean def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTBoolean ? ((NBTBoolean) base).getValue() : def;
    }

    public void setByte(@NotNull String key, byte value) {
        tags.put(key, new NBTByte(value));
    }

    public byte getByte(@NotNull String key) {
        return getByte(key, (byte) 0);
    }

    public byte getByte(@NotNull String key, byte def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTByte ? ((NBTByte) base).getValue() : def;
    }

    public void setChar(@NotNull String key, char value) {
        tags.put(key, new NBTChar(value));
    }

    public char getChar(@NotNull String key) {
        return getChar(key, '\u0000'); //пробел
    }

    public char getChar(@NotNull String key, char def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTChar ? ((NBTChar) base).getValue() : def;
    }

    public void setShort(@NotNull String key, short value) {
        tags.put(key, new NBTShort(value));
    }

    public short getShort(@NotNull String key) {
        return getShort(key, (short) 0);
    }

    public short getShort(@NotNull String key, short def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTShort ? ((NBTShort) base).getValue() : def;
    }

    public void setInt(@NotNull String key, int value) {
        tags.put(key, new NBTInt(value));
    }

    public int getInt(@NotNull String key) {
        return getInt(key, 0);
    }

    public int getInt(@NotNull String key, int def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTInt ? ((NBTInt) base).getValue() : def;
    }

    public void setLong(@NotNull String key, long value) {
        tags.put(key, new NBTLong(value));
    }

    public long getLong(@NotNull String key) {
        return getLong(key, 0L);
    }

    public long getLong(@NotNull String key, long def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTLong ? ((NBTLong) base).getValue() : def;
    }

    public void setFloat(@NotNull String key, float value) {
        tags.put(key, new NBTFloat(value));
    }

    public float getFloat(@NotNull String key) {
        return getFloat(key, 0.0F);
    }

    public float getFloat(@NotNull String key, float def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTFloat ? ((NBTFloat) base).getValue() : def;
    }

    public void setDouble(@NotNull String key, double value) {
        tags.put(key, new NBTDouble(value));
    }

    public double getDouble(@NotNull String key) {
        return getDouble(key, 0.0);
    }

    public double getDouble(@NotNull String key, double def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTDouble ? ((NBTDouble) base).getValue() : def;
    }

    public void setString(@NotNull String key, @NotNull String value) {
        tags.put(key, new NBTString(value));
    }

    @NotNull
    public String getString(@NotNull String key) {
        return getString(key, "");
    }

    public String getString(@NotNull String key, String def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTString ? ((NBTString) base).getValue() : def;
    }

    public void setCompound(@NotNull String key, @NotNull NBTCompound value) {
        tags.put(key, value);
    }

    @NotNull
    public NBTCompound getCompound(@NotNull String key) {
        NBTBase base = tags.get(key);
        return base instanceof NBTCompound ? ((NBTCompound) base) : new NBTCompound();
    }

    public void setUuid(@NotNull String key, @NotNull UUID value) {
        tags.put(key, new NBTUuid(value));
    }

    @NotNull
    public UUID getUuid(@NotNull String key) {
        UUID uuid = getUuid(key, null);
        return uuid == null ? UUID.randomUUID() : uuid;
    }

    public UUID getUuid(@NotNull String key, UUID uuid) {
        NBTBase base = tags.get(key);
        return base instanceof NBTUuid ? ((NBTUuid) base).getValue() : uuid;
    }

    public void setStringList(@NotNull String key, @NotNull List<String> list) {
        tags.put(key, new NBTStringList(list));
    }

    @NotNull
    public List<String> getStringList(@NotNull String key) {
        List<String> list = getStringList(key, null);
        return list == null ? new ArrayList<>() : list;
    }

    public List<String> getStringList(@NotNull String key, List<String> def) {
        NBTBase base = tags.get(key);
        return base instanceof NBTStringList ? ((NBTStringList) base).getValue() : def;
    }

    @Override
    public @NotNull String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("NBTCompound{");

        boolean first = true;
        for (Map.Entry<String, NBTBase> entry : tags.entrySet()) {
            if (first) {
                builder.append(entry.getKey()).append("=").append(entry.getValue());
                first = false;
            } else {
                builder.append(",").append(entry.getKey()).append("=").append(entry.getValue());
            }
        }
        return builder.append('}').toString();
    }

    @NotNull
    public String serialize() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        DataOutputStream dataOut = new DataOutputStream(out);

        try {
            write(dataOut);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return Base64.getEncoder().encodeToString(out.toByteArray());
    }

    @NotNull
    public static NBTCompound deserialize(@Nullable String value) {
        if (value == null || value.isEmpty()) return new NBTCompound();

        byte[] bytes = Base64.getDecoder().decode(value);

        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(bytes))) {
            int id = in.readByte();
            NBTType type = NBTType.getById(id);
            if (type != NBTType.COMPOUND) throw new RuntimeException();
            return new NBTCompound(in);
        } catch (Exception e) {
            throw new RuntimeException("Error to deserialize NBTCompound with value: " + value, e);
        }
    }
}
