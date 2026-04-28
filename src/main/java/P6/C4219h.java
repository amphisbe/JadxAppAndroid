package p6;

/* JADX INFO: renamed from: p6.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4219h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f36063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36064b;

    public C4219h(q qVar, boolean z3) {
        this.f36063a = qVar;
        this.f36064b = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4219h)) {
            return false;
        }
        C4219h c4219h = (C4219h) obj;
        return c4219h.f36063a.equals(this.f36063a) && c4219h.f36064b == this.f36064b;
    }

    public final int hashCode() {
        return ((this.f36063a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f36064b).hashCode();
    }
}
