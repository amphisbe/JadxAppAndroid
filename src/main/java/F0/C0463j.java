package F0;

/* JADX INFO: renamed from: F0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0463j implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f2797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f2798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractC0458e f2799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C f2800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2802f;

    public C0463j(B b8, B8.c cVar) {
        this.f2798b = b8;
        W w9 = new W();
        w9.f2735d = cVar;
        w9.f2736e = y0.K.f38981d;
        this.f2797a = w9;
        this.f2801e = true;
    }

    @Override // F0.C
    public final void a(y0.K k) {
        C c5 = this.f2800d;
        if (c5 != null) {
            c5.a(k);
            k = this.f2800d.getPlaybackParameters();
        }
        this.f2797a.a(k);
    }

    @Override // F0.C
    public final y0.K getPlaybackParameters() {
        C c5 = this.f2800d;
        return c5 != null ? c5.getPlaybackParameters() : (y0.K) this.f2797a.f2736e;
    }

    @Override // F0.C
    public final long getPositionUs() {
        if (this.f2801e) {
            return this.f2797a.getPositionUs();
        }
        C c5 = this.f2800d;
        c5.getClass();
        return c5.getPositionUs();
    }
}
