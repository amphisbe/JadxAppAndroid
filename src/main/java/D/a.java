package D;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f1104f;

    public a(float f5, float f10, float f11, float f12, float f13, float f14) {
        this.f1099a = f5;
        this.f1100b = f10;
        this.f1101c = f11;
        this.f1102d = f12;
        this.f1103e = f13;
        this.f1104f = f14;
    }

    public static a a(int i7) {
        p pVar = p.k;
        float fE = b.e(Color.red(i7));
        float fE2 = b.e(Color.green(i7));
        float fE3 = b.e(Color.blue(i7));
        float[][] fArr = b.f1108d;
        float[] fArr2 = fArr[0];
        float f5 = (fArr2[2] * fE3) + (fArr2[1] * fE2) + (fArr2[0] * fE);
        float[] fArr3 = fArr[1];
        float f10 = (fArr3[2] * fE3) + (fArr3[1] * fE2) + (fArr3[0] * fE);
        float[] fArr4 = fArr[2];
        float f11 = (fE3 * fArr4[2]) + (fE2 * fArr4[1]) + (fE * fArr4[0]);
        float[][] fArr5 = b.f1105a;
        float[] fArr6 = fArr5[0];
        float f12 = (fArr6[2] * f11) + (fArr6[1] * f10) + (fArr6[0] * f5);
        float[] fArr7 = fArr5[1];
        float f13 = (fArr7[2] * f11) + (fArr7[1] * f10) + (fArr7[0] * f5);
        float[] fArr8 = fArr5[2];
        float f14 = (f11 * fArr8[2]) + (f10 * fArr8[1]) + (f5 * fArr8[0]);
        float[] fArr9 = pVar.f1141g;
        float f15 = fArr9[0] * f12;
        float f16 = fArr9[1] * f13;
        float f17 = fArr9[2] * f14;
        float fAbs = Math.abs(f15);
        float f18 = pVar.f1142h;
        float fPow = (float) Math.pow(((double) (fAbs * f18)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f16) * f18)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f17) * f18)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f15) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f16) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f17) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d9 = fSignum3;
        float f19 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d9)) / 11.0f;
        float f20 = ((float) (((double) (fSignum + fSignum2)) - (d9 * 2.0d))) / 9.0f;
        float f21 = fSignum2 * 20.0f;
        float f22 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f21)) / 20.0f;
        float f23 = (((fSignum * 40.0f) + f21) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f20, f19)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f24 = fAtan2;
        float f25 = (3.1415927f * f24) / 180.0f;
        float f26 = f23 * pVar.f1136b;
        float f27 = pVar.f1135a;
        float f28 = pVar.f1138d;
        float fPow4 = ((float) Math.pow(f26 / f27, pVar.j * f28)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f29 = f27 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, pVar.f1140f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) f24) < 20.14d ? 360.0f + f24 : f24)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * pVar.f1139e) * pVar.f1137c) * ((float) Math.sqrt((f20 * f20) + (f19 * f19)))) / (f22 + 0.305f), 0.9d)) * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f30 = pVar.f1143i * fPow5;
        Math.sqrt((r3 * f28) / f29);
        float f31 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f30 * 0.0228f) + 1.0f)) * 43.85965f;
        double d10 = f25;
        return new a(f24, fPow5, fPow4, f31, fLog * ((float) Math.cos(d10)), fLog * ((float) Math.sin(d10)));
    }

    public static a b(float f5, float f10, float f11) {
        p pVar = p.k;
        float f12 = pVar.f1138d;
        Math.sqrt(((double) f5) / 100.0d);
        float f13 = pVar.f1135a + 4.0f;
        float f14 = pVar.f1143i * f10;
        Math.sqrt(((f10 / ((float) Math.sqrt(r1))) * pVar.f1138d) / f13);
        float f15 = (1.7f * f5) / ((0.007f * f5) + 1.0f);
        float fLog = ((float) Math.log((((double) f14) * 0.0228d) + 1.0d)) * 43.85965f;
        double d9 = (3.1415927f * f11) / 180.0f;
        return new a(f11, f10, f5, f15, fLog * ((float) Math.cos(d9)), fLog * ((float) Math.sin(d9)));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(D.p r17) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: D.a.c(D.p):int");
    }
}
