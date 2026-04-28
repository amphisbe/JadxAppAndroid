package i;

/* JADX INFO: renamed from: i.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3642D {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C3642D f32964d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f32965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f32966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32967c;

    public final void a(double d9, double d10, long j) {
        double d11 = (0.01720197f * ((j - 946728000000L) / 8.64E7f)) + 6.24006f;
        double dSin = (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + (Math.sin(d11) * 0.03341960161924362d) + d11 + 1.796593063d + 3.141592653589793d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + (Math.sin(d11) * 0.0053d) + ((double) (Math.round(((double) (r3 - 9.0E-4f)) - r7) + 9.0E-4f)) + ((-d10) / 360.0d);
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin));
        double d12 = 0.01745329238474369d * d9;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d12))) / (Math.cos(dAsin) * Math.cos(d12));
        if (dSin3 >= 1.0d) {
            this.f32967c = 1;
            this.f32965a = -1L;
            this.f32966b = -1L;
        } else {
            if (dSin3 <= -1.0d) {
                this.f32967c = 0;
                this.f32965a = -1L;
                this.f32966b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
            this.f32965a = Math.round((dSin2 + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dSin2 - dAcos) * 8.64E7d) + 946728000000L;
            this.f32966b = jRound;
            if (jRound >= j || this.f32965a <= j) {
                this.f32967c = 1;
            } else {
                this.f32967c = 0;
            }
        }
    }
}
