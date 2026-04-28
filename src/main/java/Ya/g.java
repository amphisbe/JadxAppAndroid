package Ya;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.c f8672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.a f8673b;

    public g(Ia.c cVar, W9.a aVar) {
        this.f8672a = cVar;
        this.f8673b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && g.class == obj.getClass() && this.f8672a.equals(((g) obj).f8672a);
    }

    public final int hashCode() {
        return this.f8672a.hashCode();
    }
}
