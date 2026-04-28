package E;

import a5.AbstractC0702b;
import android.graphics.Path;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f2035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f2036b;

    public g(char c5, float[] fArr) {
        this.f2035a = c5;
        this.f2036b = fArr;
    }

    public static void a(Path path, float f5, float f10, float f11, float f12, float f13, float f14, float f15, boolean z3, boolean z7) {
        double d9;
        double d10;
        double radians = Math.toRadians(f15);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d11 = f5;
        double d12 = f10;
        double d13 = (d12 * dSin) + (d11 * dCos);
        double d14 = d11;
        double d15 = f13;
        double d16 = d13 / d15;
        double d17 = f14;
        double d18 = ((d12 * dCos) + (((double) (-f5)) * dSin)) / d17;
        double d19 = d12;
        double d20 = f12;
        double d21 = ((d20 * dSin) + (((double) f11) * dCos)) / d15;
        double d22 = ((d20 * dCos) + (((double) (-f11)) * dSin)) / d17;
        double d23 = d16 - d21;
        double d24 = d18 - d22;
        double d25 = (d16 + d21) / 2.0d;
        double d26 = (d18 + d22) / 2.0d;
        double d27 = (d24 * d24) + (d23 * d23);
        if (d27 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d28 = (1.0d / d27) - 0.25d;
        if (d28 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d27);
            float fSqrt = (float) (Math.sqrt(d27) / 1.99999d);
            a(path, f5, f10, f11, f12, f13 * fSqrt, f14 * fSqrt, f15, z3, z7);
            return;
        }
        double dSqrt = Math.sqrt(d28);
        double d29 = d23 * dSqrt;
        double d30 = dSqrt * d24;
        if (z3 == z7) {
            d9 = d25 - d30;
            d10 = d26 + d29;
        } else {
            d9 = d25 + d30;
            d10 = d26 - d29;
        }
        double dAtan2 = Math.atan2(d18 - d10, d16 - d9);
        double dAtan22 = Math.atan2(d22 - d10, d21 - d9) - dAtan2;
        if (z7 != (dAtan22 >= 0.0d)) {
            dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d31 = d9 * d15;
        double d32 = d10 * d17;
        double d33 = (d31 * dCos) - (d32 * dSin);
        double d34 = (d32 * dCos) + (d31 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan22 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d35 = -d15;
        double d36 = d35 * dCos2;
        double d37 = d17 * dSin2;
        double d38 = (d36 * dSin3) - (d37 * dCos3);
        double d39 = d35 * dSin2;
        double d40 = d17 * dCos2;
        double d41 = (dCos3 * d40) + (dSin3 * d39);
        double d42 = d40;
        double d43 = dAtan22 / ((double) iCeil);
        int i7 = 0;
        while (i7 < iCeil) {
            double d44 = dAtan2 + d43;
            double dSin4 = Math.sin(d44);
            double dCos4 = Math.cos(d44);
            double d45 = d43;
            double d46 = (((d15 * dCos2) * dCos4) + d33) - (d37 * dSin4);
            double d47 = d42;
            double d48 = d33;
            double d49 = (d47 * dSin4) + (d15 * dSin2 * dCos4) + d34;
            double d50 = (d36 * dSin4) - (d37 * dCos4);
            double d51 = (dCos4 * d47) + (dSin4 * d39);
            double d52 = d44 - dAtan2;
            double dTan = Math.tan(d52 / 2.0d);
            double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d52)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d38 * dSqrt2) + d14), (float) ((d41 * dSqrt2) + d19), (float) (d46 - (dSqrt2 * d50)), (float) (d49 - (dSqrt2 * d51)), (float) d46, (float) d49);
            i7++;
            dAtan2 = d44;
            d39 = d39;
            dCos2 = dCos2;
            iCeil = iCeil;
            d41 = d51;
            d15 = d15;
            d38 = d50;
            d14 = d46;
            d19 = d49;
            d33 = d48;
            d43 = d45;
            d42 = d47;
        }
    }

    public static void b(g[] gVarArr, Path path) {
        int i7;
        int i9;
        char c5;
        int i10;
        int i11;
        g gVar;
        float f5;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        g[] gVarArr2 = gVarArr;
        int i12 = 6;
        float[] fArr = new float[6];
        int length = gVarArr2.length;
        int i13 = 0;
        char c8 = 'm';
        while (i13 < length) {
            g gVar2 = gVarArr2[i13];
            char c10 = gVar2.f2035a;
            float f21 = fArr[0];
            float f22 = fArr[1];
            float f23 = fArr[2];
            float f24 = fArr[3];
            float f25 = fArr[4];
            float f26 = fArr[5];
            switch (c10) {
                case 'A':
                case 'a':
                    i7 = 7;
                    break;
                case 'C':
                case 'c':
                    i7 = i12;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i7 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i7 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f25, f26);
                    f21 = f25;
                    f23 = f21;
                    f22 = f26;
                    f24 = f22;
                default:
                    i7 = 2;
                    break;
            }
            float f27 = f25;
            float f28 = f26;
            float f29 = f21;
            float f30 = f22;
            int i14 = 0;
            while (true) {
                float[] fArr2 = gVar2.f2036b;
                if (i14 < fArr2.length) {
                    if (c10 != 'A') {
                        if (c10 != 'C') {
                            if (c10 == 'H') {
                                i9 = i14;
                                c5 = c10;
                                i10 = i13;
                                i11 = length;
                                gVar = gVar2;
                                path.lineTo(fArr2[i9], f30);
                                f29 = fArr2[i9];
                            } else if (c10 == 'Q') {
                                i9 = i14;
                                c5 = c10;
                                i10 = i13;
                                i11 = length;
                                gVar = gVar2;
                                float f31 = fArr2[i9];
                                int i15 = i9 + 1;
                                float f32 = fArr2[i15];
                                int i16 = i9 + 2;
                                int i17 = i9 + 3;
                                path.quadTo(f31, f32, fArr2[i16], fArr2[i17]);
                                f5 = fArr2[i9];
                                f10 = fArr2[i15];
                                f29 = fArr2[i16];
                                f30 = fArr2[i17];
                            } else if (c10 == 'V') {
                                i9 = i14;
                                c5 = c10;
                                i10 = i13;
                                i11 = length;
                                gVar = gVar2;
                                path.lineTo(f29, fArr2[i9]);
                                f30 = fArr2[i9];
                            } else if (c10 != 'a') {
                                if (c10 != 'c') {
                                    if (c10 != 'h') {
                                        if (c10 == 'q') {
                                            i9 = i14;
                                            float f33 = f30;
                                            float f34 = f29;
                                            int i18 = i9 + 1;
                                            int i19 = i9 + 2;
                                            int i20 = i9 + 3;
                                            path.rQuadTo(fArr2[i9], fArr2[i18], fArr2[i19], fArr2[i20]);
                                            float f35 = f34 + fArr2[i9];
                                            float f36 = fArr2[i18] + f33;
                                            float f37 = f34 + fArr2[i19];
                                            f30 = f33 + fArr2[i20];
                                            f24 = f36;
                                            f23 = f35;
                                            c5 = c10;
                                            i10 = i13;
                                            i11 = length;
                                            f29 = f37;
                                        } else if (c10 == 'v') {
                                            i9 = i14;
                                            path.rLineTo(0.0f, fArr2[i9]);
                                            f30 += fArr2[i9];
                                        } else if (c10 == 'L') {
                                            i9 = i14;
                                            int i21 = i9 + 1;
                                            path.lineTo(fArr2[i9], fArr2[i21]);
                                            f29 = fArr2[i9];
                                            f30 = fArr2[i21];
                                        } else if (c10 == 'M') {
                                            i9 = i14;
                                            f29 = fArr2[i9];
                                            f30 = fArr2[i9 + 1];
                                            if (i9 > 0) {
                                                path.lineTo(f29, f30);
                                            } else {
                                                path.moveTo(f29, f30);
                                                f28 = f30;
                                                f27 = f29;
                                            }
                                        } else if (c10 == 'S') {
                                            i9 = i14;
                                            float f38 = f30;
                                            float f39 = f29;
                                            if (c8 == 'c' || c8 == 's' || c8 == 'C' || c8 == 'S') {
                                                f15 = (f38 * 2.0f) - f24;
                                                f16 = (f39 * 2.0f) - f23;
                                            } else {
                                                f16 = f39;
                                                f15 = f38;
                                            }
                                            int i22 = i9 + 1;
                                            int i23 = i9 + 2;
                                            int i24 = i9 + 3;
                                            path.cubicTo(f16, f15, fArr2[i9], fArr2[i22], fArr2[i23], fArr2[i24]);
                                            float f40 = fArr2[i9];
                                            float f41 = fArr2[i22];
                                            f29 = fArr2[i23];
                                            f30 = fArr2[i24];
                                            f24 = f41;
                                            f23 = f40;
                                        } else if (c10 == 'T') {
                                            i9 = i14;
                                            float f42 = f30;
                                            float f43 = f29;
                                            if (c8 == 'q' || c8 == 't' || c8 == 'Q' || c8 == 'T') {
                                                f11 = (f43 * 2.0f) - f23;
                                                f12 = (f42 * 2.0f) - f24;
                                            } else {
                                                f11 = f43;
                                                f12 = f42;
                                            }
                                            int i25 = i9 + 1;
                                            path.quadTo(f11, f12, fArr2[i9], fArr2[i25]);
                                            f13 = fArr2[i9];
                                            f14 = fArr2[i25];
                                        } else if (c10 == 'l') {
                                            i9 = i14;
                                            int i26 = i9 + 1;
                                            path.rLineTo(fArr2[i9], fArr2[i26]);
                                            f29 += fArr2[i9];
                                            f30 += fArr2[i26];
                                        } else if (c10 == 'm') {
                                            i9 = i14;
                                            float f44 = fArr2[i9];
                                            f29 += f44;
                                            float f45 = fArr2[i9 + 1];
                                            f30 += f45;
                                            if (i9 > 0) {
                                                path.rLineTo(f44, f45);
                                            } else {
                                                path.rMoveTo(f44, f45);
                                                f28 = f30;
                                                f27 = f29;
                                            }
                                        } else if (c10 == 's') {
                                            if (c8 == 'c' || c8 == 's' || c8 == 'C' || c8 == 'S') {
                                                float f46 = f29 - f23;
                                                f17 = f30 - f24;
                                                f18 = f46;
                                            } else {
                                                f17 = 0.0f;
                                                f18 = 0.0f;
                                            }
                                            int i27 = i14 + 1;
                                            int i28 = i14 + 2;
                                            int i29 = i14 + 3;
                                            i9 = i14;
                                            float f47 = f30;
                                            float f48 = f29;
                                            path.rCubicTo(f18, f17, fArr2[i14], fArr2[i27], fArr2[i28], fArr2[i29]);
                                            f11 = f48 + fArr2[i9];
                                            f12 = f47 + fArr2[i27];
                                            f13 = f48 + fArr2[i28];
                                            f14 = fArr2[i29] + f47;
                                        } else if (c10 != 't') {
                                            i9 = i14;
                                        } else {
                                            if (c8 == 'q' || c8 == 't' || c8 == 'Q' || c8 == 'T') {
                                                f19 = f29 - f23;
                                                f20 = f30 - f24;
                                            } else {
                                                f20 = 0.0f;
                                                f19 = 0.0f;
                                            }
                                            int i30 = i14 + 1;
                                            path.rQuadTo(f19, f20, fArr2[i14], fArr2[i30]);
                                            float f49 = f19 + f29;
                                            float f50 = f20 + f30;
                                            f29 += fArr2[i14];
                                            f30 += fArr2[i30];
                                            f24 = f50;
                                            i9 = i14;
                                            c5 = c10;
                                            i10 = i13;
                                            i11 = length;
                                            f23 = f49;
                                        }
                                        gVar = gVar2;
                                    } else {
                                        i9 = i14;
                                        path.rLineTo(fArr2[i9], 0.0f);
                                        f29 += fArr2[i9];
                                    }
                                    c5 = c10;
                                    i10 = i13;
                                    i11 = length;
                                    gVar = gVar2;
                                } else {
                                    i9 = i14;
                                    float f51 = f30;
                                    float f52 = f29;
                                    int i31 = i9 + 2;
                                    int i32 = i9 + 3;
                                    int i33 = i9 + 4;
                                    int i34 = i9 + 5;
                                    path.rCubicTo(fArr2[i9], fArr2[i9 + 1], fArr2[i31], fArr2[i32], fArr2[i33], fArr2[i34]);
                                    f11 = f52 + fArr2[i31];
                                    f12 = f51 + fArr2[i32];
                                    f13 = f52 + fArr2[i33];
                                    f14 = fArr2[i34] + f51;
                                }
                                f24 = f12;
                                f23 = f11;
                                c5 = c10;
                                i10 = i13;
                                i11 = length;
                                f29 = f13;
                                f30 = f14;
                                gVar = gVar2;
                            } else {
                                i9 = i14;
                                float f53 = f30;
                                float f54 = f29;
                                int i35 = i9 + 5;
                                int i36 = i9 + 6;
                                c5 = c10;
                                i11 = length;
                                gVar = gVar2;
                                i10 = i13;
                                a(path, f54, f53, fArr2[i35] + f54, fArr2[i36] + f53, fArr2[i9], fArr2[i9 + 1], fArr2[i9 + 2], fArr2[i9 + 3] != 0.0f, fArr2[i9 + 4] != 0.0f);
                                f29 = f54 + fArr2[i35];
                                f30 = f53 + fArr2[i36];
                            }
                            i14 = i9 + i7;
                            gVar2 = gVar;
                            length = i11;
                            c8 = c5;
                            c10 = c8;
                            i13 = i10;
                        } else {
                            i9 = i14;
                            c5 = c10;
                            i10 = i13;
                            i11 = length;
                            gVar = gVar2;
                            int i37 = i9 + 2;
                            int i38 = i9 + 3;
                            int i39 = i9 + 4;
                            int i40 = i9 + 5;
                            path.cubicTo(fArr2[i9], fArr2[i9 + 1], fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                            f29 = fArr2[i39];
                            f30 = fArr2[i40];
                            f5 = fArr2[i37];
                            f10 = fArr2[i38];
                        }
                        f23 = f5;
                        f24 = f10;
                        i14 = i9 + i7;
                        gVar2 = gVar;
                        length = i11;
                        c8 = c5;
                        c10 = c8;
                        i13 = i10;
                    } else {
                        i9 = i14;
                        c5 = c10;
                        i10 = i13;
                        i11 = length;
                        gVar = gVar2;
                        int i41 = i9 + 5;
                        int i42 = i9 + 6;
                        a(path, f29, f30, fArr2[i41], fArr2[i42], fArr2[i9], fArr2[i9 + 1], fArr2[i9 + 2], fArr2[i9 + 3] != 0.0f, fArr2[i9 + 4] != 0.0f);
                        f29 = fArr2[i41];
                        f30 = fArr2[i42];
                    }
                    f24 = f30;
                    f23 = f29;
                    i14 = i9 + i7;
                    gVar2 = gVar;
                    length = i11;
                    c8 = c5;
                    c10 = c8;
                    i13 = i10;
                }
            }
            fArr[0] = f29;
            fArr[1] = f30;
            fArr[2] = f23;
            fArr[3] = f24;
            fArr[4] = f27;
            fArr[5] = f28;
            c8 = gVar2.f2035a;
            i13++;
            gVarArr2 = gVarArr;
            length = length;
            i12 = 6;
        }
    }

    public g(g gVar) {
        this.f2035a = gVar.f2035a;
        float[] fArr = gVar.f2036b;
        this.f2036b = AbstractC0702b.k(fArr.length, fArr);
    }
}
