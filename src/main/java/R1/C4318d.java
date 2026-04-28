package r1;

import L0.K;

/* JADX INFO: renamed from: r1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4318d implements R0.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A0.u f36651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A0.t f36652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K f36653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f36654g;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f36657l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36648a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4319e f36649b = new C4319e(true, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0.u f36650c = new A0.u(2048);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36656i = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36655h = -1;

    public C4318d() {
        A0.u uVar = new A0.u(10);
        this.f36651d = uVar;
        byte[] bArr = uVar.f70c;
        this.f36652e = new A0.t(bArr, bArr.length);
    }

    public final int a(R0.k kVar) {
        int i7 = 0;
        while (true) {
            A0.u uVar = this.f36651d;
            kVar.peekFully(uVar.f70c, 0, 10, false);
            uVar.y(0);
            if (uVar.q() != 4801587) {
                break;
            }
            uVar.z(3);
            int iN = uVar.n();
            i7 += iN + 10;
            kVar.c(iN, false);
        }
        kVar.f6871f = 0;
        kVar.c(i7, false);
        if (this.f36655h == -1) {
            this.f36655h = i7;
        }
        return i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r19, R0.q r20) throws y0.H, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C4318d.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(R0.o oVar) {
        R0.k kVar = (R0.k) oVar;
        int iA = a(kVar);
        int i7 = iA;
        int i9 = 0;
        int i10 = 0;
        do {
            A0.u uVar = this.f36651d;
            kVar.peekFully(uVar.f70c, 0, 2, false);
            uVar.y(0);
            if ((uVar.t() & 65526) == 65520) {
                i9++;
                if (i9 >= 4 && i10 > 188) {
                    return true;
                }
                kVar.peekFully(uVar.f70c, 0, 4, false);
                A0.t tVar = this.f36652e;
                tVar.n(14);
                int iH = tVar.h(13);
                if (iH <= 6) {
                    i7++;
                    kVar.f6871f = 0;
                    kVar.c(i7, false);
                } else {
                    kVar.c(iH - 6, false);
                    i10 += iH;
                }
            } else {
                i7++;
                kVar.f6871f = 0;
                kVar.c(i7, false);
            }
            i9 = 0;
            i10 = 0;
        } while (i7 - iA < 8192);
        return false;
    }

    @Override // R0.n
    public final void d(K k) {
        this.f36653f = k;
        this.f36649b.b(k, new C4313E(0, 1));
        k.endTracks();
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        this.k = false;
        this.f36649b.seek();
        this.f36654g = j9;
    }
}
