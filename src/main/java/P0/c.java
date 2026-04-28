package P0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f6193g = new boolean[15];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6194h;

    public final boolean a() {
        return this.f6190d > 15 && this.f6194h == 0;
    }

    public final void b(long j) {
        long j9 = this.f6190d;
        if (j9 == 0) {
            this.f6187a = j;
        } else if (j9 == 1) {
            long j10 = j - this.f6187a;
            this.f6188b = j10;
            this.f6192f = j10;
            this.f6191e = 1L;
        } else {
            long j11 = j - this.f6189c;
            int i7 = (int) (j9 % 15);
            long jAbs = Math.abs(j11 - this.f6188b);
            boolean[] zArr = this.f6193g;
            if (jAbs <= 1000000) {
                this.f6191e++;
                this.f6192f += j11;
                if (zArr[i7]) {
                    zArr[i7] = false;
                    this.f6194h--;
                }
            } else if (!zArr[i7]) {
                zArr[i7] = true;
                this.f6194h++;
            }
        }
        this.f6190d++;
        this.f6189c = j;
    }

    public final void c() {
        this.f6190d = 0L;
        this.f6191e = 0L;
        this.f6192f = 0L;
        this.f6194h = 0;
        Arrays.fill(this.f6193g, false);
    }
}
