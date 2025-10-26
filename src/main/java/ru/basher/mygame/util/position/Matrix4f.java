package ru.basher.mygame.util.position;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.FloatBuffer;
import java.util.Objects;

public class Matrix4f {
    
    public float m00, m01, m02, m03;
    public float m10, m11, m12, m13;
    public float m20, m21, m22, m23;
    public float m30, m31, m32, m33;
    
    public Matrix4f() {
        identity();
    }
    
    public Matrix4f(@NotNull Matrix4f other) {
        set(other);
    }
    
    public Matrix4f(
            float m00, float m01, float m02, float m03,
            float m10, float m11, float m12, float m13,
            float m20, float m21, float m22, float m23,
            float m30, float m31, float m32, float m33) {
        set(
            m00, m01, m02, m03,
            m10, m11, m12, m13,
            m20, m21, m22, m23,
            m30, m31, m32, m33
        );
    }
    
    public @NotNull Matrix4f identity() {
        m00 = 1.0f; m01 = 0.0f; m02 = 0.0f; m03 = 0.0f;
        m10 = 0.0f; m11 = 1.0f; m12 = 0.0f; m13 = 0.0f;
        m20 = 0.0f; m21 = 0.0f; m22 = 1.0f; m23 = 0.0f;
        m30 = 0.0f; m31 = 0.0f; m32 = 0.0f; m33 = 1.0f;
        return this;
    }
    
    public @NotNull Matrix4f set(@NotNull Matrix4f other) {
        m00 = other.m00; m01 = other.m01; m02 = other.m02; m03 = other.m03;
        m10 = other.m10; m11 = other.m11; m12 = other.m12; m13 = other.m13;
        m20 = other.m20; m21 = other.m21; m22 = other.m22; m23 = other.m23;
        m30 = other.m30; m31 = other.m31; m32 = other.m32; m33 = other.m33;
        return this;
    }
    
    public @NotNull Matrix4f set(
            float m00, float m01, float m02, float m03,
            float m10, float m11, float m12, float m13,
            float m20, float m21, float m22, float m23,
            float m30, float m31, float m32, float m33) {
        this.m00 = m00; this.m01 = m01; this.m02 = m02; this.m03 = m03;
        this.m10 = m10; this.m11 = m11; this.m12 = m12; this.m13 = m13;
        this.m20 = m20; this.m21 = m21; this.m22 = m22; this.m23 = m23;
        this.m30 = m30; this.m31 = m31; this.m32 = m32; this.m33 = m33;
        return this;
    }
    
    public @NotNull Matrix4f multiply(@NotNull Matrix4f right) {
        return multiply(right, this);
    }
    
    public @NotNull Matrix4f multiply(@NotNull Matrix4f right, @NotNull Matrix4f dest) {
        float nm00 = m00 * right.m00 + m10 * right.m01 + m20 * right.m02 + m30 * right.m03;
        float nm01 = m01 * right.m00 + m11 * right.m01 + m21 * right.m02 + m31 * right.m03;
        float nm02 = m02 * right.m00 + m12 * right.m01 + m22 * right.m02 + m32 * right.m03;
        float nm03 = m03 * right.m00 + m13 * right.m01 + m23 * right.m02 + m33 * right.m03;
        
        float nm10 = m00 * right.m10 + m10 * right.m11 + m20 * right.m12 + m30 * right.m13;
        float nm11 = m01 * right.m10 + m11 * right.m11 + m21 * right.m12 + m31 * right.m13;
        float nm12 = m02 * right.m10 + m12 * right.m11 + m22 * right.m12 + m32 * right.m13;
        float nm13 = m03 * right.m10 + m13 * right.m11 + m23 * right.m12 + m33 * right.m13;
        
        float nm20 = m00 * right.m20 + m10 * right.m21 + m20 * right.m22 + m30 * right.m23;
        float nm21 = m01 * right.m20 + m11 * right.m21 + m21 * right.m22 + m31 * right.m23;
        float nm22 = m02 * right.m20 + m12 * right.m21 + m22 * right.m22 + m32 * right.m23;
        float nm23 = m03 * right.m20 + m13 * right.m21 + m23 * right.m22 + m33 * right.m23;
        
        float nm30 = m00 * right.m30 + m10 * right.m31 + m20 * right.m32 + m30 * right.m33;
        float nm31 = m01 * right.m30 + m11 * right.m31 + m21 * right.m32 + m31 * right.m33;
        float nm32 = m02 * right.m30 + m12 * right.m31 + m22 * right.m32 + m32 * right.m33;
        float nm33 = m03 * right.m30 + m13 * right.m31 + m23 * right.m32 + m33 * right.m33;
        
        return dest.set(
            nm00, nm01, nm02, nm03,
            nm10, nm11, nm12, nm13,
            nm20, nm21, nm22, nm23,
            nm30, nm31, nm32, nm33
        );
    }
    
    public @NotNull Matrix4f translate(@NotNull Vec3 translation) {
        return translate(translation, this);
    }
    
    public @NotNull Matrix4f translate(@NotNull Vec3 translation, @NotNull Matrix4f dest) {
        return translate((float) translation.getX(), (float) translation.getY(), (float) translation.getZ(), dest);
    }
    
    public @NotNull Matrix4f translate(float x, float y, float z) {
        return translate(x, y, z, this);
    }
    
    public @NotNull Matrix4f translate(float x, float y, float z, @NotNull Matrix4f dest) {
        dest.m30 = m00 * x + m10 * y + m20 * z + m30;
        dest.m31 = m01 * x + m11 * y + m21 * z + m31;
        dest.m32 = m02 * x + m12 * y + m22 * z + m32;
        dest.m33 = m03 * x + m13 * y + m23 * z + m33;
        
        dest.m00 = m00; dest.m01 = m01; dest.m02 = m02; dest.m03 = m03;
        dest.m10 = m10; dest.m11 = m11; dest.m12 = m12; dest.m13 = m13;
        dest.m20 = m20; dest.m21 = m21; dest.m22 = m22; dest.m23 = m23;
        
        return dest;
    }
    
    public @NotNull Matrix4f scale(@NotNull Vec3 scaling) {
        return scale(scaling, this);
    }
    
    public @NotNull Matrix4f scale(@NotNull Vec3 scaling, @NotNull Matrix4f dest) {
        return scale((float) scaling.getX(), (float) scaling.getY(), (float) scaling.getZ(), dest);
    }
    
    public @NotNull Matrix4f scale(float x, float y, float z) {
        return scale(x, y, z, this);
    }
    
    public @NotNull Matrix4f scale(float x, float y, float z, @NotNull Matrix4f dest) {
        dest.m00 = m00 * x;
        dest.m01 = m01 * x;
        dest.m02 = m02 * x;
        dest.m03 = m03 * x;
        
        dest.m10 = m10 * y;
        dest.m11 = m11 * y;
        dest.m12 = m12 * y;
        dest.m13 = m13 * y;
        
        dest.m20 = m20 * z;
        dest.m21 = m21 * z;
        dest.m22 = m22 * z;
        dest.m23 = m23 * z;
        
        dest.m30 = m30;
        dest.m31 = m31;
        dest.m32 = m32;
        dest.m33 = m33;
        
        return dest;
    }
    
    public @NotNull Matrix4f rotate(float angle, @NotNull Vec3 axis) {
        return rotate(angle, axis, this);
    }
    
    public @NotNull Matrix4f rotate(float angle, @NotNull Vec3 axis, @NotNull Matrix4f dest) {
        return rotate(angle, (float) axis.getX(), (float) axis.getY(), (float) axis.getZ(), dest);
    }
    
    public @NotNull Matrix4f rotate(float angle, float x, float y, float z) {
        return rotate(angle, x, y, z, this);
    }
    
    public @NotNull Matrix4f rotate(float angle, float x, float y, float z, @NotNull Matrix4f dest) {
        float s = (float) Math.sin(angle);
        float c = (float) Math.cos(angle);
        float C = 1.0f - c;
        
        float xx = x * x, xy = x * y, xz = x * z;
        float yy = y * y, yz = y * z;
        float zz = z * z;
        
        float rm00 = xx * C + c;
        float rm01 = xy * C + z * s;
        float rm02 = xz * C - y * s;
        float rm10 = xy * C - z * s;
        float rm11 = yy * C + c;
        float rm12 = yz * C + x * s;
        float rm20 = xz * C + y * s;
        float rm21 = yz * C - x * s;
        float rm22 = zz * C + c;
        
        float nm00 = m00 * rm00 + m10 * rm01 + m20 * rm02;
        float nm01 = m01 * rm00 + m11 * rm01 + m21 * rm02;
        float nm02 = m02 * rm00 + m12 * rm01 + m22 * rm02;
        float nm03 = m03 * rm00 + m13 * rm01 + m23 * rm02;
        
        float nm10 = m00 * rm10 + m10 * rm11 + m20 * rm12;
        float nm11 = m01 * rm10 + m11 * rm11 + m21 * rm12;
        float nm12 = m02 * rm10 + m12 * rm11 + m22 * rm12;
        float nm13 = m03 * rm10 + m13 * rm11 + m23 * rm12;
        
        float nm20 = m00 * rm20 + m10 * rm21 + m20 * rm22;
        float nm21 = m01 * rm20 + m11 * rm21 + m21 * rm22;
        float nm22 = m02 * rm20 + m12 * rm21 + m22 * rm22;
        float nm23 = m03 * rm20 + m13 * rm21 + m23 * rm22;
        
        dest.m00 = nm00; dest.m01 = nm01; dest.m02 = nm02; dest.m03 = nm03;
        dest.m10 = nm10; dest.m11 = nm11; dest.m12 = nm12; dest.m13 = nm13;
        dest.m20 = nm20; dest.m21 = nm21; dest.m22 = nm22; dest.m23 = nm23;
        dest.m30 = m30; dest.m31 = m31; dest.m32 = m32; dest.m33 = m33;
        
        return dest;
    }
    
    public @NotNull Vec3 transformPosition(@NotNull Vec3 position) {
        return transformPosition(position, new Vec3());
    }
    
    public @NotNull Vec3 transformPosition(@NotNull Vec3 position, @NotNull Vec3 dest) {
        float x = (float) position.getX();
        float y = (float) position.getY();
        float z = (float) position.getZ();
        
        float destX = m00 * x + m10 * y + m20 * z + m30;
        float destY = m01 * x + m11 * y + m21 * z + m31;
        float destZ = m02 * x + m12 * y + m22 * z + m32;
        
        return dest.setX(destX).setY(destY).setZ(destZ);
    }
    
    public @NotNull Vec3 transformDirection(@NotNull Vec3 direction) {
        return transformDirection(direction, new Vec3());
    }
    
    public @NotNull Vec3 transformDirection(@NotNull Vec3 direction, @NotNull Vec3 dest) {
        float x = (float) direction.getX();
        float y = (float) direction.getY();
        float z = (float) direction.getZ();
        
        float destX = m00 * x + m10 * y + m20 * z;
        float destY = m01 * x + m11 * y + m21 * z;
        float destZ = m02 * x + m12 * y + m22 * z;
        
        return dest.setX(destX).setY(destY).setZ(destZ);
    }
    
    public @NotNull Matrix4f invert() {
        return invert(this);
    }
    
    public @NotNull Matrix4f invert(@NotNull Matrix4f dest) {
        float a = m00 * m11 - m01 * m10;
        float b = m00 * m12 - m02 * m10;
        float c = m00 * m13 - m03 * m10;
        float d = m01 * m12 - m02 * m11;
        float e = m01 * m13 - m03 * m11;
        float f = m02 * m13 - m03 * m12;
        float g = m20 * m31 - m21 * m30;
        float h = m20 * m32 - m22 * m30;
        float i = m20 * m33 - m23 * m30;
        float j = m21 * m32 - m22 * m31;
        float k = m21 * m33 - m23 * m31;
        float l = m22 * m33 - m23 * m32;
        
        float det = a * l - b * k + c * j + d * i - e * h + f * g;
        
        if (det == 0.0f) {
            return dest.identity();
        }
        
        float invDet = 1.0f / det;
        
        dest.m00 = (m11 * l - m12 * k + m13 * j) * invDet;
        dest.m01 = (-m01 * l + m02 * k - m03 * j) * invDet;
        dest.m02 = (m31 * f - m32 * e + m33 * d) * invDet;
        dest.m03 = (-m21 * f + m22 * e - m23 * d) * invDet;
        
        dest.m10 = (-m10 * l + m12 * i - m13 * h) * invDet;
        dest.m11 = (m00 * l - m02 * i + m03 * h) * invDet;
        dest.m12 = (-m30 * f + m32 * c - m33 * b) * invDet;
        dest.m13 = (m20 * f - m22 * c + m23 * b) * invDet;
        
        dest.m20 = (m10 * k - m11 * i + m13 * g) * invDet;
        dest.m21 = (-m00 * k + m01 * i - m03 * g) * invDet;
        dest.m22 = (m30 * e - m31 * c + m33 * a) * invDet;
        dest.m23 = (-m20 * e + m21 * c - m23 * a) * invDet;
        
        dest.m30 = (-m10 * j + m11 * h - m12 * g) * invDet;
        dest.m31 = (m00 * j - m01 * h + m02 * g) * invDet;
        dest.m32 = (-m30 * d + m31 * b - m32 * a) * invDet;
        dest.m33 = (m20 * d - m21 * b + m22 * a) * invDet;
        
        return dest;
    }
    
    public @NotNull Matrix4f transpose() {
        return transpose(this);
    }
    
    public @NotNull Matrix4f transpose(Matrix4f dest) {
        return dest.set(
            m00, m10, m20, m30,
            m01, m11, m21, m31,
            m02, m12, m22, m32,
            m03, m13, m23, m33
        );
    }
    
    public @NotNull Matrix4f ortho(float left, float right, float bottom, float top, float zNear, float zFar) {
        return ortho(left, right, bottom, top, zNear, zFar, this);
    }
    
    public @NotNull Matrix4f ortho(float left, float right, float bottom, float top, float zNear, float zFar, Matrix4f dest) {
        float rm00 = 2.0f / (right - left);
        float rm11 = 2.0f / (top - bottom);
        float rm22 = -2.0f / (zFar - zNear);
        float rm30 = -(right + left) / (right - left);
        float rm31 = -(top + bottom) / (top - bottom);
        float rm32 = -(zFar + zNear) / (zFar - zNear);
        
        return dest.set(
            rm00, 0.0f, 0.0f, 0.0f,
            0.0f, rm11, 0.0f, 0.0f,
            0.0f, 0.0f, rm22, 0.0f,
            rm30, rm31, rm32, 1.0f
        );
    }
    
    public @NotNull Matrix4f perspective(float fov, float aspect, float zNear, float zFar) {
        return perspective(fov, aspect, zNear, zFar, this);
    }
    
    public @NotNull Matrix4f perspective(float fov, float aspect, float zNear, float zFar, @NotNull Matrix4f dest) {
        float f = (float) (1.0 / Math.tan(fov * 0.5));
        float nf = 1.0f / (zNear - zFar);
        
        return dest.set(
            f / aspect, 0.0f, 0.0f, 0.0f,
            0.0f, f, 0.0f, 0.0f,
            0.0f, 0.0f, (zFar + zNear) * nf, -1.0f,
            0.0f, 0.0f, 2.0f * zFar * zNear * nf, 0.0f
        );
    }
    
    public @NotNull Matrix4f lookAt(@NotNull Vec3 eye, @NotNull Vec3 center, @NotNull Vec3 up) {
        return lookAt(eye, center, up, this);
    }
    
    public Matrix4f lookAt(@NotNull Vec3 eye, @NotNull Vec3 center, @NotNull Vec3 up, @NotNull Matrix4f dest) {
        Vec3 f = center.copy().subtract(eye).normalize();
        Vec3 u = up.copy().normalize();
        Vec3 s = f.copy().crossProduct(u).normalize();
        u = s.copy().crossProduct(f);
        
        return dest.set(
            (float) s.getX(), (float) u.getX(), (float) -f.getX(), 0.0f,
            (float) s.getY(), (float) u.getY(), (float) -f.getY(), 0.0f,
            (float) s.getZ(), (float) u.getZ(), (float) -f.getZ(), 0.0f,
            (float) -s.dot(eye), (float) -u.dot(eye), (float) f.dot(eye), 1.0f
        );
    }

    
    public @NotNull FloatBuffer write(@NotNull FloatBuffer buffer) {
        buffer.put(0, m00).put(1, m01).put(2, m02).put(3, m03)
              .put(4, m10).put(5, m11).put(6, m12).put(7, m13)
              .put(8, m20).put(9, m21).put(10, m22).put(11, m23)
              .put(12, m30).put(13, m31).put(14, m32).put(15, m33);
        return buffer;
    }
    
    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Matrix4f other = (Matrix4f) obj;
        return Float.floatToIntBits(m00) == Float.floatToIntBits(other.m00) &&
               Float.floatToIntBits(m01) == Float.floatToIntBits(other.m01) &&
               Float.floatToIntBits(m02) == Float.floatToIntBits(other.m02) &&
               Float.floatToIntBits(m03) == Float.floatToIntBits(other.m03) &&
               Float.floatToIntBits(m10) == Float.floatToIntBits(other.m10) &&
               Float.floatToIntBits(m11) == Float.floatToIntBits(other.m11) &&
               Float.floatToIntBits(m12) == Float.floatToIntBits(other.m12) &&
               Float.floatToIntBits(m13) == Float.floatToIntBits(other.m13) &&
               Float.floatToIntBits(m20) == Float.floatToIntBits(other.m20) &&
               Float.floatToIntBits(m21) == Float.floatToIntBits(other.m21) &&
               Float.floatToIntBits(m22) == Float.floatToIntBits(other.m22) &&
               Float.floatToIntBits(m23) == Float.floatToIntBits(other.m23) &&
               Float.floatToIntBits(m30) == Float.floatToIntBits(other.m30) &&
               Float.floatToIntBits(m31) == Float.floatToIntBits(other.m31) &&
               Float.floatToIntBits(m32) == Float.floatToIntBits(other.m32) &&
               Float.floatToIntBits(m33) == Float.floatToIntBits(other.m33);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(
            m00, m01, m02, m03,
            m10, m11, m12, m13,
            m20, m21, m22, m23,
            m30, m31, m32, m33
        );
    }
    
    @Override
    public @NotNull String toString() {
        return String.format(
            "Matrix4f:\n" +
            "[%.2f, %.2f, %.2f, %.2f]\n" +
            "[%.2f, %.2f, %.2f, %.2f]\n" +
            "[%.2f, %.2f, %.2f, %.2f]\n" +
            "[%.2f, %.2f, %.2f, %.2f]",
            m00, m01, m02, m03,
            m10, m11, m12, m13,
            m20, m21, m22, m23,
            m30, m31, m32, m33
        );
    }
}