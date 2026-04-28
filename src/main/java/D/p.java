package D;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static final p k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f1140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f1141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f1142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f1143i;
    public final float j;

    static {
        float[] fArr = b.f1107c;
        float fL = (float) ((((double) b.l()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = b.f1105a;
        float f5 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f10 = fArr3[0] * f5;
        float f11 = fArr[1];
        float f12 = (fArr3[1] * f11) + f10;
        float f13 = fArr[2];
        float f14 = (fArr3[2] * f13) + f12;
        float[] fArr4 = fArr2[1];
        float f15 = (fArr4[2] * f13) + (fArr4[1] * f11) + (fArr4[0] * f5);
        float[] fArr5 = fArr2[2];
        float f16 = (f13 * fArr5[2]) + (f11 * fArr5[1]) + (f5 * fArr5[0]);
        float f17 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float fExp = (1.0f - (((float) Math.exp(((-fL) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d9 = fExp;
        if (d9 > 1.0d) {
            fExp = 1.0f;
        } else if (d9 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f14) * fExp) + 1.0f) - fExp, (((100.0f / f15) * fExp) + 1.0f) - fExp, (((100.0f / f16) * fExp) + 1.0f) - fExp};
        float f18 = 1.0f / ((5.0f * fL) + 1.0f);
        float f19 = f18 * f18 * f18 * f18;
        float f20 = 1.0f - f19;
        float fCbrt = (0.1f * f20 * f20 * ((float) Math.cbrt(((double) fL) * 5.0d))) + (f19 * fL);
        float fL2 = b.l() / fArr[1];
        double d10 = fL2;
        float fSqrt = ((float) Math.sqrt(d10)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d10, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f14)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f15)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f16)) / 100.0d, 0.42d)};
        float f21 = fArr7[0];
        float f22 = (f21 * 400.0f) / (f21 + 27.13f);
        float f23 = fArr7[1];
        float f24 = (f23 * 400.0f) / (f23 + 27.13f);
        float f25 = fArr7[2];
        float[] fArr8 = {f22, f24, (400.0f * f25) / (f25 + 27.13f)};
        k = new p(fL2, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * fPow, fPow, fPow, f17, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public p(float f5, float f10, float f11, float f12, float f13, float f14, float[] fArr, float f15, float f16, float f17) {
        this.f1140f = f5;
        this.f1135a = f10;
        this.f1136b = f11;
        this.f1137c = f12;
        this.f1138d = f13;
        this.f1139e = f14;
        this.f1141g = fArr;
        this.f1142h = f15;
        this.f1143i = f16;
        this.j = f17;
    }
}
