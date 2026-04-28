package G0;

import L0.C0549v;
import java.util.Arrays;
import y0.X;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f3216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0549v f3218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X f3220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0549v f3222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3223i;
    public final long j;

    public x(long j, X x3, int i7, C0549v c0549v, long j9, X x7, int i9, C0549v c0549v2, long j10, long j11) {
        this.f3215a = j;
        this.f3216b = x3;
        this.f3217c = i7;
        this.f3218d = c0549v;
        this.f3219e = j9;
        this.f3220f = x7;
        this.f3221g = i9;
        this.f3222h = c0549v2;
        this.f3223i = j10;
        this.j = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x.class != obj.getClass()) {
            return false;
        }
        x xVar = (x) obj;
        return this.f3215a == xVar.f3215a && this.f3217c == xVar.f3217c && this.f3219e == xVar.f3219e && this.f3221g == xVar.f3221g && this.f3223i == xVar.f3223i && this.j == xVar.j && T8.a.i(this.f3216b, xVar.f3216b) && T8.a.i(this.f3218d, xVar.f3218d) && T8.a.i(this.f3220f, xVar.f3220f) && T8.a.i(this.f3222h, xVar.f3222h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3215a), this.f3216b, Integer.valueOf(this.f3217c), this.f3218d, Long.valueOf(this.f3219e), this.f3220f, Integer.valueOf(this.f3221g), this.f3222h, Long.valueOf(this.f3223i), Long.valueOf(this.j)});
    }
}
