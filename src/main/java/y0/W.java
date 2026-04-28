package y0;

import android.net.Uri;
import h6.l0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class W implements InterfaceC4644f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f39008q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object f39009r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C4663z f39010s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f39012b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f39014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f39015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f39016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f39017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f39018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f39019i;
    public C4660w j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f39020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f39021m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f39022n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f39023o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f39024p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f39011a = f39008q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C4663z f39013c = f39010s;

    static {
        C4656s c4656s = new C4656s();
        h6.I i7 = h6.M.f32673b;
        l0 l0Var = l0.f32726e;
        List listEmptyList = Collections.emptyList();
        l0 l0Var2 = l0.f32726e;
        Uri uri = Uri.EMPTY;
        f39010s = new C4663z("androidx.media3.common.Timeline", new C4658u(c4656s), uri != null ? new C4661x(uri, null, listEmptyList, l0Var2) : null, new C4660w(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), C.f38937G);
    }

    public final boolean a() {
        A0.b.g(this.f39019i == (this.j != null));
        return this.j != null;
    }

    public final void b(Object obj, C4663z c4663z, long j, long j9, long j10, boolean z3, boolean z7, C4660w c4660w, long j11, long j12, int i7, int i9, long j13) {
        this.f39011a = obj;
        this.f39013c = c4663z != null ? c4663z : f39010s;
        if (c4663z != null) {
            C4661x c4661x = c4663z.f39223b;
        }
        this.f39014d = j;
        this.f39015e = j9;
        this.f39016f = j10;
        this.f39017g = z3;
        this.f39018h = z7;
        this.f39019i = c4660w != null;
        this.j = c4660w;
        this.f39020l = j11;
        this.f39021m = j12;
        this.f39022n = i7;
        this.f39023o = i9;
        this.f39024p = j13;
        this.k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !W.class.equals(obj.getClass())) {
            return false;
        }
        W w9 = (W) obj;
        return A0.A.a(this.f39011a, w9.f39011a) && A0.A.a(this.f39013c, w9.f39013c) && A0.A.a(null, null) && A0.A.a(this.j, w9.j) && this.f39014d == w9.f39014d && this.f39015e == w9.f39015e && this.f39016f == w9.f39016f && this.f39017g == w9.f39017g && this.f39018h == w9.f39018h && this.k == w9.k && this.f39020l == w9.f39020l && this.f39021m == w9.f39021m && this.f39022n == w9.f39022n && this.f39023o == w9.f39023o && this.f39024p == w9.f39024p;
    }

    public final int hashCode() {
        int iHashCode = (this.f39013c.hashCode() + ((this.f39011a.hashCode() + 217) * 31)) * 961;
        C4660w c4660w = this.j;
        int iHashCode2 = c4660w == null ? 0 : c4660w.hashCode();
        long j = this.f39014d;
        int i7 = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j9 = this.f39015e;
        int i9 = (i7 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f39016f;
        int i10 = (((((((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + (this.f39017g ? 1 : 0)) * 31) + (this.f39018h ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
        long j11 = this.f39020l;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f39021m;
        int i12 = (((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f39022n) * 31) + this.f39023o) * 31;
        long j13 = this.f39024p;
        return i12 + ((int) (j13 ^ (j13 >>> 32)));
    }
}
