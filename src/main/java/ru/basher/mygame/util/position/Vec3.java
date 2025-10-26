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
public class Vec3 {

    private double x;
    private double y;
    private double z;

    public Vec3() {
        this(0, 0, 0);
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
    public float getXf() {
        return (float) x;
    }
    public float getYf() {
        return (float) y;
    }
    public float getZf() {
        return (float) z;
    }

    public @NotNull Vec3 setX(double x) {
        this.x = x;
        return this;
    }
    public @NotNull Vec3 setY(double y) {
        this.y = y;
        return this;
    }
    public @NotNull Vec3 setZ(double z) {
        this.z = z;
        return this;
    }

    public @NotNull Vec3 add(@NotNull Vec3 vector) {
        return add(vector.getX(), vector.getY(), vector.getZ());
    }
    public @NotNull Vec3 add(double value) {
        return add(value, value, value);
    }
    public @NotNull Vec3 add(double x, double y, double z) {
        this.x += x;
        this.y += y;
        this.z += z;
        return this;
    }

    public @NotNull Vec3 subtract(@NotNull Vec3 vector) {
        return subtract(vector.getX(), vector.getY(), vector.getZ());
    }
    public @NotNull Vec3 subtract(double value) {
        return subtract(value, value, value);
    }
    public @NotNull Vec3 subtract(double x, double y, double z) {
        this.x -= x;
        this.y -= y;
        this.z -= z;
        return this;
    }

    public @NotNull Vec3 multiply(double value) {
        x *= value;
        y *= value;
        z *= value;
        return this;
    }

    public @NotNull Vec3 divide(double value) {
        this.x /= value;
        this.y /= value;
        this.z /= value;
        return this;
    }

    public double length() {
        return Math.sqrt(lengthSquared());
    }

    public double lengthSquared() {
        return NumberUtil.square(x) + NumberUtil.square(y) + NumberUtil.square(z);
    }

    public double distance(@NotNull Vec3 target) {
        return Math.sqrt(distanceSquared(target));
    }

    public double distanceSquared(@NotNull Vec3 target) {
        return NumberUtil.square(x - target.getX()) + NumberUtil.square(y - target.getY()) + NumberUtil.square(z - target.getZ());
    }

    public double manhattanDistance(@NotNull Vec3 target) {
        return Math.abs(x - target.getX()) + Math.abs(y - target.getY()) + Math.abs(z - target.getZ());
    }

    @NotNull
    public Vec3 getVector(@NotNull Vec3 endPoint) {
        return new Vec3(endPoint.getX() - x, endPoint.getY() - y, endPoint.getZ() - z);
    }

    public boolean intersection(@NotNull Vec3 min, @NotNull Vec3 max) {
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

    public @NotNull Vec3 rotateAroundX(int degrees) {
        switch (degrees) {
            case 90: {
                return new Vec3(x, -z, y);
            }
            case 180: {
                return new Vec3(x, -y, -z);
            }
            case 270: {
                return new Vec3(x, z, -y);
            }
            default: {
                return rotateAroundX(Math.toRadians(degrees));
            }
        }
    }
    public @NotNull Vec3 rotateAroundX(double angleRadians) {
        double angleCos = Math.cos(angleRadians);
        double angleSin = Math.sin(angleRadians);
        double y = angleCos * getY() - angleSin * getZ();
        double z = angleSin * getY() + angleCos * getZ();
        return setY(y).setZ(z);
    }

    public @NotNull Vec3 rotateAroundY(int degrees) {
        switch (degrees) {
            case 90: {
                return new Vec3(z, y, -x);
            }
            case 180: {
                return new Vec3(-x, y, -z);
            }
            case 270: {
                return new Vec3(-z, y, x);
            }
            default: {
                return rotateAroundY(Math.toRadians(degrees));
            }
        }
    }
    public @NotNull Vec3 rotateAroundY(double angleRadians) {
        double angleCos = Math.cos(angleRadians);
        double angleSin = Math.sin(angleRadians);
        double x = angleCos * this.getX() + angleSin * this.getZ();
        double z = -angleSin * this.getX() + angleCos * this.getZ();
        return setX(x).setZ(z);
    }

    public @NotNull Vec3 rotateAroundZ(int degrees) {
        switch (degrees) {
            case 90: {
                return new Vec3(-y, x, z);
            }
            case 180: {
                return new Vec3(-x, -y, z);
            }
            case 270: {
                return new Vec3(y, -x, z);
            }
            default: {
                return rotateAroundZ(Math.toRadians(degrees));
            }
        }
    }
    public @NotNull Vec3 rotateAroundZ(double angleRadians) {
        double angleCos = Math.cos(angleRadians);
        double angleSin = Math.sin(angleRadians);
        double x = angleCos * getX() - angleSin * getY();
        double y = angleSin * getX() + angleCos * getY();
        return setX(x).setY(y);
    }

    public @NotNull Vec3 normalize() {
        double length = length();
        if(length == 0) return this;
        this.x /= length;
        this.y /= length;
        this.z /= length;
        return this;
    }

    public @NotNull Vec3 crossProduct(@NotNull Vec3 vector) {
        return crossProduct(vector.getX(), vector.getY(), vector.getZ());
    }
    public @NotNull Vec3 crossProduct(double x, double y, double z) {
        double newX = this.y * z - y * this.z;
        double newY = this.z * x - z * this.x;
        double newZ = this.x * y - x * this.y;
        this.x = newX;
        this.y = newY;
        this.z = newZ;
        return this;
    }

    public double dot(@NotNull Vec3 other) {
        return x * other.x + y * other.y + z * other.z;
    }

    public @NotNull Vec3 copy() {
        return new Vec3(x, y, z);
    }

    public @NotNull String toString() {
        return "Vec3{x=" + x + ",y=" + y + ",z=" + z + '}';
    }

    public int hashCode() {
        return Objects.hash(x, y, z);
    }

    public boolean equals(@Nullable Object o) {
        if (this == o) {
            return true;
        } else if (o != null && getClass() == o.getClass()) {
            Vec3 vec3 = (Vec3) o;
            return x == vec3.x && y == vec3.y && z == vec3.z;
        } else {
            return false;
        }
    }

    public static @NotNull Vec3 min(@NotNull Vec3 one, @NotNull Vec3 two) {
        return new Vec3(Math.min(one.getX(), two.getX()), Math.min(one.getY(), two.getY()), Math.min(one.getZ(), two.getZ()));
    }

    public static @NotNull Vec3 max(@NotNull Vec3 one, @NotNull Vec3 two) {
        return new Vec3(Math.max(one.getX(), two.getX()), Math.max(one.getY(), two.getY()), Math.max(one.getZ(), two.getZ()));
    }

    public static @NotNull Vec3 center(@NotNull Vec3 one, @NotNull Vec3 two) {
        return new Vec3((one.getX() + two.getX()) / 2, (one.getY() + two.getY()) / 2, (one.getZ() + two.getZ()) / 2);
    }

    @NotNull
    public String serialize() {
        NBTCompound compound = new NBTCompound();
        compound.setDouble("x", x);
        compound.setDouble("y", y);
        compound.setDouble("z", z);
        return compound.serialize();
    }

    @NotNull
    public static Vec3 deserialize(@NotNull String data) {
        NBTCompound compound = NBTCompound.deserialize(data);
        return new Vec3(compound.getDouble("x", 0), compound.getDouble("y", 0), compound.getDouble("z", 0));
    }

    public static boolean intersections(@NotNull Vec3 min1, @NotNull Vec3 max1, @NotNull Vec3 min2, @NotNull Vec3 max2) {
        return max1.x >= min2.x && max2.x >= min1.x && max1.y >= min2.y && max2.y >= min1.y && max1.z >= min2.z && max2.z >= min1.z;
    }
}
