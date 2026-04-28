package F0;

import L0.C0549v;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0549v f2624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2632i;

    public E(C0549v c0549v, long j, long j9, long j10, long j11, boolean z3, boolean z7, boolean z10, boolean z11) {
        boolean z12 = true;
        A0.b.e(!z11 || z7);
        A0.b.e(!z10 || z7);
        if (z3 && (z7 || z10 || z11)) {
            z12 = false;
        }
        A0.b.e(z12);
        this.f2624a = c0549v;
        this.f2625b = j;
        this.f2626c = j9;
        this.f2627d = j10;
        this.f2628e = j11;
        this.f2629f = z3;
        this.f2630g = z7;
        this.f2631h = z10;
        this.f2632i = z11;
    }

    public final E a(long j) {
        if (j == this.f2626c) {
            return this;
        }
        return new E(this.f2624a, this.f2625b, j, this.f2627d, this.f2628e, this.f2629f, this.f2630g, this.f2631h, this.f2632i);
    }

    public final E b(long j) {
        if (j == this.f2625b) {
            return this;
        }
        return new E(this.f2624a, j, this.f2626c, this.f2627d, this.f2628e, this.f2629f, this.f2630g, this.f2631h, this.f2632i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || E.class != obj.getClass()) {
            return false;
        }
        E e2 = (E) obj;
        return this.f2625b == e2.f2625b && this.f2626c == e2.f2626c && this.f2627d == e2.f2627d && this.f2628e == e2.f2628e && this.f2629f == e2.f2629f && this.f2630g == e2.f2630g && this.f2631h == e2.f2631h && this.f2632i == e2.f2632i && A0.A.a(this.f2624a, e2.f2624a);
    }

    public final int hashCode() {
        return ((((((((((((((((this.f2624a.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + ((int) this.f2625b)) * 31) + ((int) this.f2626c)) * 31) + ((int) this.f2627d)) * 31) + ((int) this.f2628e)) * 31) + (this.f2629f ? 1 : 0)) * 31) + (this.f2630g ? 1 : 0)) * 31) + (this.f2631h ? 1 : 0)) * 31) + (this.f2632i ? 1 : 0);
    }
}
