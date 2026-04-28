package com.ss.texturerender.math;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class Vector3d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public double f30750x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public double f30751y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public double f30752z;

    public Vector3d() {
    }

    public static void add(Vector3d vector3d, Vector3d vector3d2, Vector3d vector3d3) {
        vector3d3.set(vector3d.f30750x + vector3d2.f30750x, vector3d.f30751y + vector3d2.f30751y, vector3d.f30752z + vector3d2.f30752z);
    }

    public static Vector3d cross(Vector3d vector3d, Vector3d vector3d2) {
        double d9 = vector3d.f30751y;
        double d10 = vector3d2.f30752z;
        double d11 = vector3d.f30752z;
        double d12 = vector3d2.f30751y;
        double d13 = (d9 * d10) - (d11 * d12);
        double d14 = vector3d2.f30750x;
        double d15 = vector3d.f30750x;
        return new Vector3d(d13, (d11 * d14) - (d10 * d15), (d15 * d12) - (d9 * d14));
    }

    public static double dot(Vector3d vector3d, Vector3d vector3d2) {
        return (vector3d.f30752z * vector3d2.f30752z) + (vector3d.f30751y * vector3d2.f30751y) + (vector3d.f30750x * vector3d2.f30750x);
    }

    public static int largestAbsComponent(Vector3d vector3d) {
        double dAbs = Math.abs(vector3d.f30750x);
        double dAbs2 = Math.abs(vector3d.f30751y);
        double dAbs3 = Math.abs(vector3d.f30752z);
        return dAbs > dAbs2 ? dAbs > dAbs3 ? 0 : 2 : dAbs2 > dAbs3 ? 1 : 2;
    }

    public static void ortho(Vector3d vector3d, Vector3d vector3d2) {
        int iLargestAbsComponent = largestAbsComponent(vector3d) - 1;
        if (iLargestAbsComponent < 0) {
            iLargestAbsComponent = 2;
        }
        vector3d2.setZero();
        vector3d2.setComponent(iLargestAbsComponent, 1.0d);
        cross(vector3d, vector3d2, vector3d2);
        vector3d2.normalize();
    }

    public Vector3d devide(double d9) {
        this.f30750x /= d9;
        this.f30751y /= d9;
        this.f30752z /= d9;
        return this;
    }

    public double length() {
        double d9 = this.f30750x;
        double d10 = this.f30751y;
        double d11 = (d10 * d10) + (d9 * d9);
        double d12 = this.f30752z;
        return Math.sqrt((d12 * d12) + d11);
    }

    public boolean normalize() {
        double length = length();
        if (length == 0.0d) {
            return false;
        }
        scale(1.0d / length);
        return true;
    }

    public boolean sameValues(Vector3d vector3d) {
        return this.f30750x == vector3d.f30750x && this.f30751y == vector3d.f30751y && this.f30752z == vector3d.f30752z;
    }

    public Vector3d scale(double d9) {
        this.f30750x *= d9;
        this.f30751y *= d9;
        this.f30752z *= d9;
        return this;
    }

    public void set(double d9, double d10, double d11) {
        this.f30750x = d9;
        this.f30751y = d10;
        this.f30752z = d11;
    }

    public void setComponent(int i7, double d9) {
        if (i7 == 0) {
            this.f30750x = d9;
        } else if (i7 == 1) {
            this.f30751y = d9;
        } else {
            this.f30752z = d9;
        }
    }

    public void setZero() {
        this.f30752z = 0.0d;
        this.f30751y = 0.0d;
        this.f30750x = 0.0d;
    }

    public Vector3d sub(Vector3d vector3d) {
        return new Vector3d(this.f30750x - vector3d.f30750x, this.f30751y - vector3d.f30751y, this.f30752z - vector3d.f30752z);
    }

    public String toString() {
        return String.format(Locale.getDefault(), "%+5f %+05f %+05f", Double.valueOf(this.f30750x), Double.valueOf(this.f30751y), Double.valueOf(this.f30752z));
    }

    public Vector3d(double d9, double d10, double d11) {
        set(d9, d10, d11);
    }

    public static Vector3d add(Vector3d vector3d, Vector3d vector3d2) {
        return new Vector3d(vector3d.f30750x + vector3d2.f30750x, vector3d.f30751y + vector3d2.f30751y, vector3d.f30752z + vector3d2.f30752z);
    }

    public static void cross(Vector3d vector3d, Vector3d vector3d2, Vector3d vector3d3) {
        double d9 = vector3d.f30751y;
        double d10 = vector3d2.f30752z;
        double d11 = vector3d.f30752z;
        double d12 = vector3d2.f30751y;
        double d13 = vector3d2.f30750x;
        double d14 = vector3d.f30750x;
        vector3d3.set((d9 * d10) - (d11 * d12), (d11 * d13) - (d10 * d14), (d14 * d12) - (d9 * d13));
    }

    public static void sub(Vector3d vector3d, Vector3d vector3d2, Vector3d vector3d3) {
        vector3d3.set(vector3d.f30750x - vector3d2.f30750x, vector3d.f30751y - vector3d2.f30751y, vector3d.f30752z - vector3d2.f30752z);
    }

    public Vector3d(Vector3d vector3d) {
        this.f30750x = vector3d.f30750x;
        this.f30751y = vector3d.f30751y;
        this.f30752z = vector3d.f30752z;
    }

    public static Vector3d scale(Vector3d vector3d, double d9) {
        return new Vector3d(vector3d.f30750x * d9, vector3d.f30751y * d9, vector3d.f30752z * d9);
    }

    public void set(Vector3d vector3d) {
        this.f30750x = vector3d.f30750x;
        this.f30751y = vector3d.f30751y;
        this.f30752z = vector3d.f30752z;
    }

    public Vector3d(float[] fArr) {
        double d9 = fArr[0];
        float f5 = fArr[4];
        float f10 = fArr[8];
        double d10 = fArr[1];
        double d11 = fArr[5];
        double d12 = fArr[9];
        double d13 = fArr[2];
        double d14 = fArr[6];
        double d15 = fArr[10];
        double dSqrt = Math.sqrt((d10 * d10) + (d9 * d9));
        if (dSqrt < 1.0E-6d) {
            this.f30750x = Math.atan2(-d12, d11);
            this.f30751y = Math.atan2(-d13, dSqrt);
            this.f30752z = 0.0d;
        } else {
            this.f30750x = Math.atan2(d14, d15);
            this.f30751y = Math.atan2(-d13, dSqrt);
            this.f30752z = Math.atan2(d10, d9);
        }
        this.f30750x = (this.f30750x * 180.0d) / 3.141592653589793d;
        this.f30751y = (this.f30751y * 180.0d) / 3.141592653589793d;
        this.f30752z = (this.f30752z * 180.0d) / 3.141592653589793d;
    }
}
