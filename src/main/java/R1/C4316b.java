package r1;

import y0.C4655q;

/* JADX INFO: renamed from: r1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4316b implements InterfaceC4322h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.t f36635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0.u f36636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f36638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public R0.E f36639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f36642i;
    public long j;
    public C4655q k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f36643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f36644m;

    public C4316b(String str, int i7) {
        this.f36634a = i7;
        switch (i7) {
            case 1:
                byte[] bArr = new byte[16];
                this.f36635b = new A0.t(bArr, 16);
                this.f36636c = new A0.u(bArr);
                this.f36640g = 0;
                this.f36641h = 0;
                this.f36642i = false;
                this.f36644m = -9223372036854775807L;
                this.f36637d = str;
                break;
            default:
                byte[] bArr2 = new byte[128];
                this.f36635b = new A0.t(bArr2, 128);
                this.f36636c = new A0.u(bArr2);
                this.f36640g = 0;
                this.f36644m = -9223372036854775807L;
                this.f36637d = str;
                break;
        }
    }

    private final void d() {
    }

    private final void e() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03bc  */
    @Override // r1.InterfaceC4322h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(A0.u r21) {
        /*
            Method dump skipped, instruction units count: 1188
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C4316b.a(A0.u):void");
    }

    @Override // r1.InterfaceC4322h
    public final void b(R0.p pVar, C4313E c4313e) {
        switch (this.f36634a) {
            case 0:
                c4313e.a();
                c4313e.b();
                this.f36638e = c4313e.f36630e;
                c4313e.b();
                this.f36639f = pVar.track(c4313e.f36629d, 1);
                break;
            default:
                c4313e.a();
                c4313e.b();
                this.f36638e = c4313e.f36630e;
                c4313e.b();
                this.f36639f = pVar.track(c4313e.f36629d, 1);
                break;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void c(int i7, long j) {
        switch (this.f36634a) {
            case 0:
                if (j != -9223372036854775807L) {
                    this.f36644m = j;
                }
                break;
            default:
                if (j != -9223372036854775807L) {
                    this.f36644m = j;
                }
                break;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void packetFinished() {
        int i7 = this.f36634a;
    }

    @Override // r1.InterfaceC4322h
    public final void seek() {
        switch (this.f36634a) {
            case 0:
                this.f36640g = 0;
                this.f36641h = 0;
                this.f36642i = false;
                this.f36644m = -9223372036854775807L;
                break;
            default:
                this.f36640g = 0;
                this.f36641h = 0;
                this.f36642i = false;
                this.f36644m = -9223372036854775807L;
                break;
        }
    }
}
