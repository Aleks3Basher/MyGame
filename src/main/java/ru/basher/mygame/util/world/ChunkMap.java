package ru.basher.mygame.util.world;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.basher.mygame.util.position.Location;
import ru.basher.mygame.game.world.Chunk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class ChunkMap {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;
    private static final int MAX_CAPACITY = 1 << 30;

    @Getter @Setter @AllArgsConstructor
    private static class Node {
        private final long key;
        private Chunk value;
        private Node next;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Node node = (Node) o;
            return key == node.key && Objects.equals(value, node.value);
        }
        @Override
        public int hashCode() {
            return Objects.hash(key, value);
        }
    }

    private Node[] table = new Node[DEFAULT_CAPACITY];
    private int size = 0;
    private int limit = (int) (DEFAULT_CAPACITY * LOAD_FACTOR);

    public @NotNull List<Chunk> getChunks(@NotNull Location location, int radius) {
        List<Chunk> chunks = new ArrayList<>(table.length);
        for (Node node : table) {
            while (node != null) {
                Node next = node.next;
                if(node.getValue() != null) chunks.add(node.getValue());
                node = next;
            }
        }
        return chunks;
    }

    public @NotNull List<Chunk> getAllChunks() {
        List<Chunk> chunks = new ArrayList<>(table.length);
        for (Node node : table) {
            while (node != null) {
                Node next = node.next;
                if(node.getValue() != null) chunks.add(node.getValue());
                node = next;
            }
        }
        return chunks;
    }

    public boolean contains(int x, int z) {
        return get(x, z) != null;
    }

    public @Nullable Chunk get(int x, int z) {
        long key = toKey(x, z);
        int index = toIndex(key) & (table.length - 1);
        Node node = table[index];

        while (node != null) {
            if (node.key == key) {
                return node.value;
            }
            node = node.next;
        }
        return null;
    }

    public void set(@NotNull Chunk chunk) {
        set(chunk.getLocation().getIntX(), chunk.getLocation().getIntZ(), chunk);
    }
    public void set(int x, int z, @Nullable Chunk chunk) {
        long key = toKey(x, z);
        if (chunk == null) remove(key);
        else put(key, chunk);
    }

    private void put(long key, @NotNull Chunk value) {
        int index = toIndex(key) & (table.length - 1);
        Node node = table[index];

        while (node != null) {
            if (node.key == key) {
                node.value = value;
            }
            node = node.next;
        }

        addNode(key, value, index);
    }

    private void remove(long key) {
        int index = toIndex(key) & (table.length - 1);
        Node node = table[index];
        Node prev = null;

        while (node != null) {
            if (node.key == key) {
                if (prev == null) {
                    table[index] = node.next;
                } else {
                    prev.next = node.next;
                }
                size--;
                return;
            }
            prev = node;
            node = node.next;
        }
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        Arrays.fill(table, null);
        size = 0;
    }

    private void addNode(long key, Chunk value, int index) {
        Node newNode = new Node(key, value, table[index]);
        table[index] = newNode;

        if (++size > limit) {
            resize();
        }
    }

    private void resize() {
        Node[] oldTable = table;
        int oldCapacity = oldTable.length;
        int newCapacity = oldCapacity << 1;

        if (newCapacity > MAX_CAPACITY) {
            limit = Integer.MAX_VALUE;
            return;
        }

        Node[] newTable = new Node[newCapacity];
        table = newTable;
        limit = (int) (newCapacity * LOAD_FACTOR);

        for (Node node : oldTable) {
            while (node != null) {
                Node next = node.next;
                int newIndex = toIndex(node.key) & (newCapacity - 1);
                node.next = newTable[newIndex];
                newTable[newIndex] = node;
                node = next;
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("{");
        boolean first = true;
        for (Node node : table) {
            while (node != null) {
                if (!first) {
                    builder.append(",");
                }
                builder.append("(")
                        .append(getXFromKey(node.key))
                        .append(",")
                        .append(getZFromKey(node.key))
                        .append(")=")
                        .append(node.value);
                first = false;
                node = node.next;
            }
        }
        builder.append("}");
        return builder.toString();
    }

    private static int toIndex(long key) {
        return Long.hashCode(key);
    }

    private static long toKey(int x, int z) {
        return ((long) x << 32) | (z & 0xFFFFFFFFL);
    }

    private static int getXFromKey(long key) {
        return (int) (key >>> 32);
    }
    public static int getZFromKey(long key) {
        return (int) key;
    }

}
