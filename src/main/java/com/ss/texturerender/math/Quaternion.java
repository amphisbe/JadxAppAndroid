package com.ss.texturerender.math;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class Quaternion {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private double f30747x0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private double f30748x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private double f30749x2;
    private double x3;

    public Quaternion() {
        this.f30749x2 = 0.0d;
        this.f30748x1 = 0.0d;
        this.f30747x0 = 0.0d;
        this.x3 = 1.0d;
    }

    public static Vector3d applyToVector(Vector3d vector3d, Quaternion quaternion) {
        Vector3d vector3d2 = new Vector3d(quaternion.getX0(), quaternion.getX1(), quaternion.getX2());
        Vector3d vector3dScale = Vector3d.cross(vector3d2, vector3d).scale(2.0d);
        return Vector3d.add(Vector3d.add(vector3d, Vector3d.scale(vector3dScale, quaternion.getX3())), Vector3d.cross(vector3d2, vector3dScale));
    }

    public static Quaternion fromAxisAndAngle(Vector3d vector3d, double d9) {
        if (!vector3d.normalize()) {
            return new Quaternion();
        }
        double d10 = d9 / 2.0d;
        double dSin = Math.sin(d10);
        return new Quaternion(vector3d.f30750x * dSin, vector3d.f30751y * dSin, vector3d.f30752z * dSin, Math.cos(d10));
    }

    public static Quaternion rotateInto(Vector3d vector3d, Vector3d vector3d2) {
        Vector3d vector3dCross;
        double dSqrt = Math.sqrt(Vector3d.dot(vector3d2, vector3d2) * Vector3d.dot(vector3d, vector3d));
        double dDot = Vector3d.dot(vector3d, vector3d2) + dSqrt;
        if (dDot < dSqrt * 9.9999998245167E-14d) {
            vector3dCross = Math.abs(vector3d.f30750x) > Math.abs(vector3d.f30752z) ? new Vector3d(-vector3d.f30751y, vector3d.f30750x, 0.0d) : new Vector3d(0.0d, -vector3d.f30752z, vector3d.f30751y);
            dDot = 0.0d;
        } else {
            vector3dCross = Vector3d.cross(vector3d, vector3d2);
        }
        return new Quaternion(vector3dCross.f30750x, vector3dCross.f30751y, vector3dCross.f30752z, dDot);
    }

    public Quaternion conjugate() {
        return new Quaternion(-this.f30747x0, -this.f30748x1, -this.f30749x2, this.x3);
    }

    public Quaternion divides(Quaternion quaternion) {
        return times(quaternion.inverse());
    }

    public double getAngle() {
        if (new Vector3d(this.f30747x0, this.f30748x1, this.f30749x2).length() != 0.0d) {
            return Math.acos(this.x3) * 2.0d;
        }
        return 0.0d;
    }

    public Vector3d getAxis() {
        Vector3d vector3d = new Vector3d(this.f30747x0, this.f30748x1, this.f30749x2);
        if (!vector3d.normalize()) {
            vector3d.set(1.0d, 0.0d, 0.0d);
        }
        return vector3d;
    }

    public double getX0() {
        return this.f30747x0;
    }

    public double getX1() {
        return this.f30748x1;
    }

    public double getX2() {
        return this.f30749x2;
    }

    public double getX3() {
        return this.x3;
    }

    public Quaternion inverse() {
        double d9 = this.f30747x0;
        double d10 = this.f30748x1;
        double d11 = this.f30749x2;
        double d12 = (d11 * d11) + (d10 * d10) + (d9 * d9);
        double d13 = this.x3;
        double d14 = (d13 * d13) + d12;
        return new Quaternion((-d9) / d14, (-d10) / d14, (-d11) / d14, d13 / d14);
    }

    public double norm() {
        double d9 = this.f30747x0;
        double d10 = this.f30748x1;
        double d11 = (d10 * d10) + (d9 * d9);
        double d12 = this.f30749x2;
        double d13 = (d12 * d12) + d11;
        double d14 = this.x3;
        return Math.sqrt((d14 * d14) + d13);
    }

    public boolean normalize() {
        double dNorm = norm();
        if (dNorm == 0.0d) {
            return false;
        }
        this.f30747x0 /= dNorm;
        this.f30748x1 /= dNorm;
        this.f30749x2 /= dNorm;
        this.x3 /= dNorm;
        return true;
    }

    public Quaternion times(Quaternion quaternion) {
        double d9 = quaternion.x3;
        double d10 = this.f30747x0;
        double d11 = quaternion.f30747x0;
        double d12 = this.x3;
        double d13 = quaternion.f30749x2;
        double d14 = this.f30748x1;
        double d15 = (d13 * d14) + (d11 * d12) + (d9 * d10);
        double d16 = quaternion.f30748x1;
        double d17 = this.f30749x2;
        return new Quaternion(d15 - (d16 * d17), ((d11 * d17) + ((d16 * d12) + (d9 * d14))) - (d13 * d10), ((d16 * d10) + ((d13 * d12) + (d9 * d17))) - (d11 * d14), (((d9 * d12) - (d11 * d10)) - (d16 * d14)) - (d13 * d17));
    }

    public String toString() {
        return String.format(Locale.getDefault(), "%.5f i + %.5f j + %.5f k + %.5f", Double.valueOf(this.f30747x0), Double.valueOf(this.f30748x1), Double.valueOf(this.f30749x2), Double.valueOf(this.x3));
    }

    public Quaternion(double d9, double d10, double d11, double d12) {
        this.f30747x0 = d9;
        this.f30748x1 = d10;
        this.f30749x2 = d11;
        this.x3 = d12;
        normalize();
    }

    public Quaternion(float[] fArr) {
        double d9;
        double d10;
        double d11;
        double d12;
        double d13 = fArr[0];
        double d14 = fArr[4];
        double d15 = fArr[8];
        double d16 = fArr[1];
        double d17 = fArr[5];
        double d18 = fArr[9];
        double d19 = fArr[2];
        double d20 = fArr[6];
        double d21 = fArr[10];
        double d22 = d13 + d17 + d21;
        if (d22 > 0.0d) {
            double dSqrt = Math.sqrt(d22 + 1.0d) * 2.0d;
            d11 = (d20 - d18) / dSqrt;
            d12 = (d15 - d19) / dSqrt;
            d10 = (d16 - d14) / dSqrt;
            d9 = 0.25d * dSqrt;
        } else {
            if ((d13 > d17) && (d13 > d21)) {
                double dSqrt2 = Math.sqrt(((d13 + 1.0d) - d17) - d21) * 2.0d;
                double d23 = (d20 - d18) / dSqrt2;
                double d24 = dSqrt2 * 0.25d;
                double d25 = (d14 + d16) / dSqrt2;
                double d26 = (d15 + d19) / dSqrt2;
                d12 = d25;
                d11 = d24;
                d10 = d26;
                d9 = d23;
            } else if (d17 > d21) {
                double dSqrt3 = Math.sqrt(((d17 + 1.0d) - d13) - d21) * 2.0d;
                double d27 = (d14 + d16) / dSqrt3;
                double d28 = dSqrt3 * 0.25d;
                double d29 = (d18 + d20) / dSqrt3;
                d9 = (d15 - d19) / dSqrt3;
                d12 = d28;
                d10 = d29;
                d11 = d27;
            } else {
                double dSqrt4 = Math.sqrt(((d21 + 1.0d) - d13) - d17) * 2.0d;
                double d30 = (d16 - d14) / dSqrt4;
                double d31 = (d15 + d19) / dSqrt4;
                double d32 = (d18 + d20) / dSqrt4;
                double d33 = dSqrt4 * 0.25d;
                d9 = d30;
                d10 = d33;
                d11 = d31;
                d12 = d32;
            }
        }
        this.f30747x0 = d11;
        this.f30748x1 = d12;
        this.f30749x2 = d10;
        this.x3 = d9;
        normalize();
    }
}
