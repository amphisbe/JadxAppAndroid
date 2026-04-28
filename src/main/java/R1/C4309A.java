package r1;

/* JADX INFO: renamed from: r1.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4309A implements InterfaceC4314F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f36598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.u f36599b = new A0.u(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36603f;

    public C4309A(z zVar) {
        this.f36598a = zVar;
    }

    @Override // r1.InterfaceC4314F
    public final void a(int i7, A0.u uVar) {
        boolean z3 = (i7 & 1) != 0;
        int iO = z3 ? uVar.f68a + uVar.o() : -1;
        if (this.f36603f) {
            if (!z3) {
                return;
            }
            this.f36603f = false;
            uVar.y(iO);
            this.f36601d = 0;
        }
        while (uVar.a() > 0) {
            int i9 = this.f36601d;
            A0.u uVar2 = this.f36599b;
            if (i9 < 3) {
                if (i9 == 0) {
                    int iO2 = uVar.o();
                    uVar.y(uVar.f68a - 1);
                    if (iO2 == 255) {
                        this.f36603f = true;
                        return;
                    }
                }
                int iMin = Math.min(uVar.a(), 3 - this.f36601d);
                uVar.c(uVar2.f70c, this.f36601d, iMin);
                int i10 = this.f36601d + iMin;
                this.f36601d = i10;
                if (i10 == 3) {
                    uVar2.y(0);
                    uVar2.x(3);
                    uVar2.z(1);
                    int iO3 = uVar2.o();
                    int iO4 = uVar2.o();
                    this.f36602e = (iO3 & 128) != 0;
                    int i11 = (((iO3 & 15) << 8) | iO4) + 3;
                    this.f36600c = i11;
                    byte[] bArr = uVar2.f70c;
                    if (bArr.length < i11) {
                        uVar2.b(Math.min(4098, Math.max(i11, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(uVar.a(), this.f36600c - this.f36601d);
                uVar.c(uVar2.f70c, this.f36601d, iMin2);
                int i12 = this.f36601d + iMin2;
                this.f36601d = i12;
                int i13 = this.f36600c;
                if (i12 != i13) {
                    continue;
                } else {
                    if (this.f36602e) {
                        byte[] bArr2 = uVar2.f70c;
                        int i14 = A0.A.f7a;
                        int i15 = -1;
                        for (int i16 = 0; i16 < i13; i16++) {
                            i15 = A0.A.f16l[((i15 >>> 24) ^ (bArr2[i16] & 255)) & 255] ^ (i15 << 8);
                        }
                        if (i15 != 0) {
                            this.f36603f = true;
                            return;
                        }
                        uVar2.x(this.f36600c - 4);
                    } else {
                        uVar2.x(i13);
                    }
                    uVar2.y(0);
                    this.f36598a.a(uVar2);
                    this.f36601d = 0;
                }
            }
        }
    }

    @Override // r1.InterfaceC4314F
    public final void b(A0.y yVar, R0.p pVar, C4313E c4313e) {
        this.f36598a.b(yVar, pVar, c4313e);
        this.f36603f = true;
    }

    @Override // r1.InterfaceC4314F
    public final void seek() {
        this.f36603f = true;
    }
}
