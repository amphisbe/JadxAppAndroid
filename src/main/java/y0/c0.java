package y0;

import h6.q0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements InterfaceC4644f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f39061b = new c0(q0.f32749g);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h6.Q f39062a;

    public c0(h6.Q q10) {
        this.f39062a = h6.Q.b(q10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c0.class != obj.getClass()) {
            return false;
        }
        return this.f39062a.equals(((c0) obj).f39062a);
    }

    public final int hashCode() {
        return this.f39062a.hashCode();
    }
}
