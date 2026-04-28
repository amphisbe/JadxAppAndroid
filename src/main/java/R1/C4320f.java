package r1;

import y0.C4655q;

/* JADX INFO: renamed from: r1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4320f implements InterfaceC4322h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f36680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public R0.E f36681d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C4655q f36686i;
    public int j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A0.u f36678a = new A0.u(new byte[18]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36682e = 0;
    public long k = -9223372036854775807L;

    public C4320f(String str) {
        this.f36679b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x024d  */
    @Override // r1.InterfaceC4322h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(A0.u r23) {
        /*
            Method dump skipped, instruction units count: 718
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C4320f.a(A0.u):void");
    }

    @Override // r1.InterfaceC4322h
    public final void b(R0.p pVar, C4313E c4313e) {
        c4313e.a();
        c4313e.b();
        this.f36680c = c4313e.f36630e;
        c4313e.b();
        this.f36681d = pVar.track(c4313e.f36629d, 1);
    }

    @Override // r1.InterfaceC4322h
    public final void c(int i7, long j) {
        if (j != -9223372036854775807L) {
            this.k = j;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void packetFinished() {
    }

    @Override // r1.InterfaceC4322h
    public final void seek() {
        this.f36682e = 0;
        this.f36683f = 0;
        this.f36684g = 0;
        this.k = -9223372036854775807L;
    }
}
