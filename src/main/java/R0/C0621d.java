package R0;

/* JADX INFO: renamed from: R0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0621d implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0623f f6835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6840f;

    public C0621d(InterfaceC0623f interfaceC0623f, long j, long j9, long j10, long j11, long j12) {
        this.f6835a = interfaceC0623f;
        this.f6836b = j;
        this.f6837c = j9;
        this.f6838d = j10;
        this.f6839e = j11;
        this.f6840f = j12;
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f6836b;
    }

    @Override // R0.B
    public final A getSeekPoints(long j) {
        C c5 = new C(j, C0622e.a(this.f6835a.d(j), 0L, this.f6837c, this.f6838d, this.f6839e, this.f6840f));
        return new A(c5, c5);
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return true;
    }
}
