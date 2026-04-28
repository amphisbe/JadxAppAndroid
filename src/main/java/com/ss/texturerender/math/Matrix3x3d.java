package com.ss.texturerender.math;

/* JADX INFO: loaded from: classes3.dex */
public class Matrix3x3d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double[] f30746m;

    public Matrix3x3d() {
        this.f30746m = new double[9];
    }

    public static void add(Matrix3x3d matrix3x3d, Matrix3x3d matrix3x3d2, Matrix3x3d matrix3x3d3) {
        double[] dArr = matrix3x3d3.f30746m;
        double[] dArr2 = matrix3x3d.f30746m;
        double d9 = dArr2[0];
        double[] dArr3 = matrix3x3d2.f30746m;
        dArr[0] = d9 + dArr3[0];
        dArr[1] = dArr2[1] + dArr3[1];
        dArr[2] = dArr2[2] + dArr3[2];
        dArr[3] = dArr2[3] + dArr3[3];
        dArr[4] = dArr2[4] + dArr3[4];
        dArr[5] = dArr2[5] + dArr3[5];
        dArr[6] = dArr2[6] + dArr3[6];
        dArr[7] = dArr2[7] + dArr3[7];
        dArr[8] = dArr2[8] + dArr3[8];
    }

    public static void matrixToColumnArray(Matrix3x3d matrix3x3d, float[] fArr) {
        fArr[0] = (float) matrix3x3d.get(0, 0);
        fArr[4] = (float) matrix3x3d.get(0, 1);
        fArr[8] = (float) matrix3x3d.get(0, 2);
        fArr[1] = (float) matrix3x3d.get(1, 0);
        fArr[5] = (float) matrix3x3d.get(1, 1);
        fArr[9] = (float) matrix3x3d.get(1, 2);
        fArr[2] = (float) matrix3x3d.get(2, 0);
        fArr[6] = (float) matrix3x3d.get(2, 1);
        fArr[10] = (float) matrix3x3d.get(2, 2);
        fArr[11] = 0.0f;
        fArr[7] = 0.0f;
        fArr[3] = 0.0f;
        fArr[14] = 0.0f;
        fArr[13] = 0.0f;
        fArr[12] = 0.0f;
        fArr[15] = 1.0f;
    }

    public static Matrix3x3d rotationMatrix3x3(Quaternion quaternion) {
        double x02 = quaternion.getX0() * quaternion.getX0();
        double x12 = quaternion.getX1() * quaternion.getX1();
        double x22 = quaternion.getX2() * quaternion.getX2();
        double x3 = quaternion.getX3() * quaternion.getX3();
        double x13 = quaternion.getX1() * quaternion.getX0();
        double x23 = quaternion.getX2() * quaternion.getX0();
        double x24 = quaternion.getX2() * quaternion.getX1();
        double x32 = quaternion.getX3() * quaternion.getX0();
        double x33 = quaternion.getX3() * quaternion.getX1();
        double d9 = x13 * 2.0d;
        double x34 = quaternion.getX3() * quaternion.getX2() * 2.0d;
        double d10 = x23 * 2.0d;
        double d11 = x33 * 2.0d;
        double d12 = -x02;
        double d13 = x24 * 2.0d;
        double d14 = x32 * 2.0d;
        return new Matrix3x3d(((x02 - x12) - x22) + x3, d9 - x34, d10 + d11, d9 + x34, ((d12 + x12) - x22) + x3, d13 - d14, d10 - d11, d13 + d14, (d12 - x12) + x22 + x3);
    }

    public double determinant() {
        return (((get(2, 1) * get(1, 0)) - (get(2, 0) * get(1, 1))) * get(0, 2)) + ((((get(2, 2) * get(1, 1)) - (get(1, 2) * get(2, 1))) * get(0, 0)) - (((get(2, 2) * get(1, 0)) - (get(2, 0) * get(1, 2))) * get(0, 1)));
    }

    public double get(int i7, int i9) {
        return this.f30746m[(i7 * 3) + i9];
    }

    public void getColumn(int i7, Vector3d vector3d) {
        double[] dArr = this.f30746m;
        vector3d.f30750x = dArr[i7];
        vector3d.f30751y = dArr[i7 + 3];
        vector3d.f30752z = dArr[i7 + 6];
    }

    public boolean invert(Matrix3x3d matrix3x3d) {
        double dDeterminant = determinant();
        if (dDeterminant == 0.0d) {
            return false;
        }
        double d9 = 1.0d / dDeterminant;
        double[] dArr = this.f30746m;
        double d10 = dArr[4];
        double d11 = dArr[8];
        double d12 = dArr[7];
        double d13 = dArr[5];
        double d14 = dArr[1];
        double d15 = dArr[2];
        double d16 = dArr[3];
        double d17 = dArr[6];
        double d18 = dArr[0];
        matrix3x3d.set(((d10 * d11) - (d12 * d13)) * d9, (-((d14 * d11) - (d15 * d12))) * d9, ((d14 * d13) - (d15 * d10)) * d9, (-((d16 * d11) - (d13 * d17))) * d9, ((d11 * d18) - (d15 * d17)) * d9, (-((d13 * d18) - (d15 * d16))) * d9, ((d16 * d12) - (d17 * d10)) * d9, (-((d12 * d18) - (d17 * d14))) * d9, ((d18 * d10) - (d16 * d14)) * d9);
        return true;
    }

    public double maxNorm() {
        double dAbs = Math.abs(this.f30746m[0]);
        int i7 = 1;
        while (true) {
            double[] dArr = this.f30746m;
            if (i7 >= dArr.length) {
                return dAbs;
            }
            dAbs = Math.max(dAbs, Math.abs(dArr[i7]));
            i7++;
        }
    }

    public void minusEquals(Matrix3x3d matrix3x3d) {
        double[] dArr = this.f30746m;
        double d9 = dArr[0];
        double[] dArr2 = matrix3x3d.f30746m;
        dArr[0] = d9 - dArr2[0];
        dArr[1] = dArr[1] - dArr2[1];
        dArr[2] = dArr[2] - dArr2[2];
        dArr[3] = dArr[3] - dArr2[3];
        dArr[4] = dArr[4] - dArr2[4];
        dArr[5] = dArr[5] - dArr2[5];
        dArr[6] = dArr[6] - dArr2[6];
        dArr[7] = dArr[7] - dArr2[7];
        dArr[8] = dArr[8] - dArr2[8];
    }

    public Matrix3x3d mult(double d9) {
        Matrix3x3d matrix3x3d = new Matrix3x3d();
        for (int i7 = 0; i7 < 9; i7++) {
            matrix3x3d.f30746m[i7] = this.f30746m[i7] * d9;
        }
        return matrix3x3d;
    }

    public void plusEquals(Matrix3x3d matrix3x3d) {
        double[] dArr = this.f30746m;
        double d9 = dArr[0];
        double[] dArr2 = matrix3x3d.f30746m;
        dArr[0] = d9 + dArr2[0];
        dArr[1] = dArr[1] + dArr2[1];
        dArr[2] = dArr[2] + dArr2[2];
        dArr[3] = dArr[3] + dArr2[3];
        dArr[4] = dArr[4] + dArr2[4];
        dArr[5] = dArr[5] + dArr2[5];
        dArr[6] = dArr[6] + dArr2[6];
        dArr[7] = dArr[7] + dArr2[7];
        dArr[8] = dArr[8] + dArr2[8];
    }

    public void scale(double d9) {
        double[] dArr = this.f30746m;
        dArr[0] = dArr[0] * d9;
        dArr[1] = dArr[1] * d9;
        dArr[2] = dArr[2] * d9;
        dArr[3] = dArr[3] * d9;
        dArr[4] = dArr[4] * d9;
        dArr[5] = dArr[5] * d9;
        dArr[6] = dArr[6] * d9;
        dArr[7] = dArr[7] * d9;
        dArr[8] = dArr[8] * d9;
    }

    public void set(double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        double[] dArr = this.f30746m;
        dArr[0] = d9;
        dArr[1] = d10;
        dArr[2] = d11;
        dArr[3] = d12;
        dArr[4] = d13;
        dArr[5] = d14;
        dArr[6] = d15;
        dArr[7] = d16;
        dArr[8] = d17;
    }

    public void setColumn(int i7, Vector3d vector3d) {
        double[] dArr = this.f30746m;
        dArr[i7] = vector3d.f30750x;
        dArr[i7 + 3] = vector3d.f30751y;
        dArr[i7 + 6] = vector3d.f30752z;
    }

    public Matrix3x3d setIdentity() {
        double[] dArr = this.f30746m;
        dArr[7] = 0.0d;
        dArr[6] = 0.0d;
        dArr[5] = 0.0d;
        dArr[3] = 0.0d;
        dArr[2] = 0.0d;
        dArr[1] = 0.0d;
        dArr[8] = 1.0d;
        dArr[4] = 1.0d;
        dArr[0] = 1.0d;
        return this;
    }

    public void setSameDiagonal(double d9) {
        double[] dArr = this.f30746m;
        dArr[8] = d9;
        dArr[4] = d9;
        dArr[0] = d9;
    }

    public void setZero() {
        double[] dArr = this.f30746m;
        dArr[8] = 0.0d;
        dArr[7] = 0.0d;
        dArr[6] = 0.0d;
        dArr[5] = 0.0d;
        dArr[4] = 0.0d;
        dArr[3] = 0.0d;
        dArr[2] = 0.0d;
        dArr[1] = 0.0d;
        dArr[0] = 0.0d;
    }

    public double toEulerPitch() {
        return Math.asin(-this.f30746m[5]);
    }

    public double toEulerRoll() {
        double[] dArr = this.f30746m;
        return Math.atan2(dArr[3], dArr[4]);
    }

    public double toEulerYaw() {
        double[] dArr = this.f30746m;
        return Math.atan2(dArr[2], dArr[8]);
    }

    public Matrix3x3d transpose() {
        Matrix3x3d matrix3x3d = new Matrix3x3d();
        double[] dArr = this.f30746m;
        double d9 = dArr[1];
        double d10 = dArr[2];
        double d11 = dArr[5];
        double[] dArr2 = matrix3x3d.f30746m;
        dArr2[0] = dArr[0];
        dArr2[1] = dArr[3];
        dArr2[2] = dArr[6];
        dArr2[3] = d9;
        dArr2[4] = dArr[4];
        dArr2[5] = dArr[7];
        dArr2[6] = d10;
        dArr2[7] = d11;
        dArr2[8] = dArr[8];
        return matrix3x3d;
    }

    public Matrix3x3d(double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        this.f30746m = new double[]{d9, d10, d11, d12, d13, d14, d15, d16, d17};
    }

    public static void mult(Matrix3x3d matrix3x3d, Matrix3x3d matrix3x3d2, Matrix3x3d matrix3x3d3) {
        double[] dArr = matrix3x3d.f30746m;
        double d9 = dArr[0];
        double[] dArr2 = matrix3x3d2.f30746m;
        double d10 = dArr2[0];
        double d11 = dArr[1];
        double d12 = dArr2[3];
        double d13 = dArr[2];
        double d14 = dArr2[6];
        double d15 = (d13 * d14) + (d11 * d12) + (d9 * d10);
        double d16 = dArr2[1];
        double d17 = dArr2[4];
        double d18 = dArr2[7];
        double d19 = (d13 * d18) + (d11 * d17) + (d9 * d16);
        double d20 = dArr2[2];
        double d21 = dArr2[5];
        double d22 = dArr2[8];
        double d23 = d13 * d22;
        double d24 = d23 + (d11 * d21) + (d9 * d20);
        double d25 = dArr[3];
        double d26 = dArr[4];
        double d27 = dArr[5];
        double d28 = (d27 * d14) + (d26 * d12) + (d25 * d10);
        double d29 = (d27 * d18) + (d26 * d17) + (d25 * d16);
        double d30 = d27 * d22;
        double d31 = d30 + (d26 * d21) + (d25 * d20);
        double d32 = dArr[6];
        double d33 = dArr[7];
        double d34 = dArr[8];
        double d35 = d14 * d34;
        double d36 = d18 * d34;
        double d37 = d34 * d22;
        matrix3x3d3.set(d15, d19, d24, d28, d29, d31, d35 + (d12 * d33) + (d10 * d32), d36 + (d17 * d33) + (d16 * d32), d37 + (d33 * d21) + (d32 * d20));
    }

    public static Matrix3x3d mult(Matrix3x3d matrix3x3d, Matrix3x3d matrix3x3d2) {
        double[] dArr = matrix3x3d.f30746m;
        double d9 = dArr[0];
        double[] dArr2 = matrix3x3d2.f30746m;
        double d10 = dArr2[0];
        double d11 = dArr[1];
        double d12 = dArr2[3];
        double d13 = dArr[2];
        double d14 = dArr2[6];
        double d15 = (d13 * d14) + (d11 * d12) + (d9 * d10);
        double d16 = dArr2[1];
        double d17 = dArr2[4];
        double d18 = dArr2[7];
        double d19 = (d13 * d18) + (d11 * d17) + (d9 * d16);
        double d20 = dArr2[2];
        double d21 = dArr2[5];
        double d22 = dArr2[8];
        double d23 = d13 * d22;
        double d24 = d23 + (d11 * d21) + (d9 * d20);
        double d25 = dArr[3];
        double d26 = dArr[4];
        double d27 = dArr[5];
        double d28 = (d27 * d14) + (d26 * d12) + (d25 * d10);
        double d29 = (d27 * d18) + (d26 * d17) + (d25 * d16);
        double d30 = d27 * d22;
        double d31 = d30 + (d26 * d21) + (d25 * d20);
        double d32 = dArr[6];
        double d33 = dArr[7];
        double d34 = d12 * d33;
        double d35 = dArr[8];
        return new Matrix3x3d(d15, d19, d24, d28, d29, d31, (d14 * d35) + d34 + (d10 * d32), (d18 * d35) + (d17 * d33) + (d16 * d32), (d35 * d22) + (d33 * d21) + (d32 * d20));
    }

    public static void mult(Matrix3x3d matrix3x3d, Vector3d vector3d, Vector3d vector3d2) {
        double[] dArr = matrix3x3d.f30746m;
        double d9 = dArr[0];
        double d10 = vector3d.f30750x;
        double d11 = dArr[1];
        double d12 = vector3d.f30751y;
        double d13 = (d11 * d12) + (d9 * d10);
        double d14 = dArr[2];
        double d15 = vector3d.f30752z;
        double d16 = (d14 * d15) + d13;
        double d17 = (dArr[5] * d15) + (dArr[4] * d12) + (dArr[3] * d10);
        double d18 = (dArr[8] * d15) + (dArr[7] * d12) + (dArr[6] * d10);
        vector3d2.f30750x = d16;
        vector3d2.f30751y = d17;
        vector3d2.f30752z = d18;
    }

    public void set(Matrix3x3d matrix3x3d) {
        double[] dArr = this.f30746m;
        double[] dArr2 = matrix3x3d.f30746m;
        dArr[0] = dArr2[0];
        dArr[1] = dArr2[1];
        dArr[2] = dArr2[2];
        dArr[3] = dArr2[3];
        dArr[4] = dArr2[4];
        dArr[5] = dArr2[5];
        dArr[6] = dArr2[6];
        dArr[7] = dArr2[7];
        dArr[8] = dArr2[8];
    }

    public Matrix3x3d(Matrix3x3d matrix3x3d) {
        this.f30746m = new double[]{dArr[0], dArr[1], dArr[2], dArr[3], dArr[4], dArr[5], dArr[6], dArr[7], dArr[8]};
        double[] dArr = matrix3x3d.f30746m;
    }

    public void set(int i7, int i9, double d9) {
        this.f30746m[(i7 * 3) + i9] = d9;
    }
}
