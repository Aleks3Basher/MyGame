package ru.basher.mygame.util.position;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.basher.mygame.util.NumberUtil;
import ru.basher.mygame.util.nbt.NBTCompound;

import java.util.Objects;

@Getter
@AllArgsConstructor
public class Location {

    private @Nullable String world;
    private double x;
    private double y;
    private double z;
    private float yaw;
    private float pitch;

    public Location() {
        this(null, 0, 0, 0, 0f, 0f);
    }
    public Location(@NotNull Vec3 vector) {
        this(null, vector.getX(), vector.getY(), vector.getZ());
    }
    public Location(@Nullable String world, double x, double y, double z) {
        this(world, x, y, z, 0f, 0f);
    }

    public void set(@NotNull Location donor) {
        world = donor.getWorld();
        x = donor.getX();
        y = donor.getY();
        z = donor.getZ();
        yaw = donor.getYaw();
        pitch = donor.getPitch();
    }

    public @NotNull Location setDirection(@NotNull Vec3 vector) {
        double x = vector.getX();
        double z = vector.getZ();
        if (x == 0 && z == 0) {
            yaw = 0f;
            pitch = vector.getY() > 0.0f ? -90.0f : 90.0f;
        } else {
            double theta = Math.atan2(-x, z);
            yaw = (float)Math.toDegrees((theta + (Math.PI * 2.0)) % (Math.PI * 2.0));
            double xz = Math.sqrt(x * x + z * z);
            pitch = (float)Math.toDegrees(Math.atan(-vector.getY() / xz));
        }
        return this;
    }
    public @NotNull Vec3 getDirection() {
        Vec3 vector = new Vec3();
        double rotX = getYaw();
        double rotY = getPitch();
        vector.setY(-Math.sin(Math.toRadians(rotY)));
        double xz = Math.cos(Math.toRadians(rotY));
        vector.setX(-xz * Math.sin(Math.toRadians(rotX)));
        vector.setZ(xz * Math.cos(Math.toRadians(rotX)));
        return vector;
    }

    public @NotNull Location setWorld(@Nullable String world) {
        this.world = world;
        return this;
    }
    public @NotNull Location setX(double x) {
        this.x = x;
        return this;
    }
    public @NotNull Location setY(double y) {
        this.y = y;
        return this;
    }
    public @NotNull Location setZ(double z) {
        this.z = z;
        return this;
    }
    public @NotNull Location setYaw(float yaw) {
        this.yaw = yaw;
        return this;
    }
    public @NotNull Location setPitch(float pitch) {
        this.pitch = pitch;
        return this;
    }

    public int getIntX() {
        return (int) x;
    }
    public int getIntY() {
        return (int) y;
    }
    public int getIntZ() {
        return (int) z;
    }
    public @NotNull Vec3 getVector() {
        return new Vec3(x, y, z);
    }

    public @NotNull Location add(@NotNull Vec3 vec3) {
        return add(vec3.getX(), vec3.getY(), vec3.getZ());
    }
    public @NotNull Location add(double value) {
        return add(value, value, value);
    }
    public @NotNull Location add(double x, double y, double z) {
        this.x += x;
        this.y += y;
        this.z += z;
        return this;
    }

    public @NotNull Location subtract(@NotNull Vec3 vec3) {
        return subtract(vec3.getX(), vec3.getY(), vec3.getZ());
    }
    public @NotNull Location subtract(double value) {
        return subtract(value, value, value);
    }
    public @NotNull Location subtract(double x, double y, double z) {
        this.x -= x;
        this.y -= y;
        this.z -= z;
        return this;
    }

    public @NotNull Location multiply(double value) {
        x *= value;
        y *= value;
        z *= value;
        return this;
    }

    public @NotNull Location divide(double value) {
        this.x /= value;
        this.y /= value;
        this.z /= value;
        return this;
    }

    public double distance(@NotNull Location target) {
        return Math.sqrt(distanceSquared(target));
    }

    public double distanceSquared(@NotNull Location target) {
        return NumberUtil.square(x - target.getX()) + NumberUtil.square(y - target.getY()) + NumberUtil.square(z - target.getZ());
    }

    public boolean intersection(@NotNull Location min, @NotNull Location max) {
        if((min.getWorld() == null) != (max.getWorld() == null)) return false;
        if(min.getWorld() != null && !min.getWorld().equals(max.getWorld())) return false;
        if (min.getX() > x) {
            return false;
        } else if (min.getY() > y) {
            return false;
        } else if (min.getZ() > z) {
            return false;
        } else if (max.getX() < x) {
            return false;
        } else if (max.getY() < y) {
            return false;
        } else {
            return max.getZ() >= z;
        }
    }

    public @NotNull Location copy() {
        return new Location(world, x, y, z, yaw, pitch);
    }

    public @NotNull String toString() {
        return "Location{world=" + (world == null ? "" : world) + ",x=" + x + ",y=" + y + ",z=" + z + ",yaw=" + yaw + ",pitch=" + pitch + '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(world, x, y, z, yaw, pitch);
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (this == o) {
            return true;
        } else if (o != null && getClass() == o.getClass()) {
            Location obj = (Location) o;
            if((obj.getWorld() == null) != (world == null)) return false;
            if(obj.getWorld() != null && !obj.getWorld().equals(world)) return false;
            return x == obj.x && y == obj.y && z == obj.z && yaw == obj.yaw && pitch == obj.pitch;
        } else {
            return false;
        }
    }

    public @NotNull String serialize() {
        NBTCompound compound = new NBTCompound();
        compound.setString("world", world == null ? "" : world);
        compound.setDouble("x", x);
        compound.setDouble("y", y);
        compound.setDouble("z", z);
        compound.setFloat("yaw", yaw);
        compound.setFloat("pitch", pitch);
        return compound.serialize();
    }

    public static @NotNull Location deserialize(@NotNull String data) {
        NBTCompound compound = NBTCompound.deserialize(data);
        String world = compound.getString("world", "");
        return new Location(
                world.isEmpty() ? null : world,
                compound.getDouble("x", 0),
                compound.getDouble("y", 0),
                compound.getDouble("z", 0),
                compound.getFloat("yaw", 0f),
                compound.getFloat("pitch", 0f)
        );
    }

}
