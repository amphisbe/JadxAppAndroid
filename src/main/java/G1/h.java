package g1;

import A0.A;
import A0.u;
import R0.E;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f32048a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f32051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3504f f32052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32056i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f32057l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f32049b = new q();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f32050c = new u();
    public final u j = new u(1);
    public final u k = new u();

    public h(E e2, r rVar, C3504f c3504f) {
        this.f32048a = e2;
        this.f32051d = rVar;
        this.f32052e = c3504f;
        this.f32051d = rVar;
        this.f32052e = c3504f;
        e2.a(rVar.f32152a.f32127f);
        d();
    }

    public final p a() {
        if (!this.f32057l) {
            return null;
        }
        q qVar = this.f32049b;
        C3504f c3504f = qVar.f32136a;
        int i7 = A.f7a;
        int i9 = c3504f.f32042a;
        p pVar = qVar.f32147n;
        if (pVar == null) {
            pVar = this.f32051d.f32152a.k[i9];
        }
        if (pVar == null || !pVar.f32131a) {
            return null;
        }
        return pVar;
    }

    public final boolean b() {
        this.f32053f++;
        if (!this.f32057l) {
            return false;
        }
        int i7 = this.f32054g + 1;
        this.f32054g = i7;
        int[] iArr = this.f32049b.f32142g;
        int i9 = this.f32055h;
        if (i7 != iArr[i9]) {
            return true;
        }
        this.f32055h = i9 + 1;
        this.f32054g = 0;
        return false;
    }

    public final int c(int i7, int i9) {
        u uVar;
        p pVarA = a();
        if (pVarA == null) {
            return 0;
        }
        q qVar = this.f32049b;
        int length = pVarA.f32134d;
        if (length != 0) {
            uVar = qVar.f32148o;
        } else {
            int i10 = A.f7a;
            byte[] bArr = pVarA.f32135e;
            int length2 = bArr.length;
            u uVar2 = this.k;
            uVar2.w(bArr, length2);
            length = bArr.length;
            uVar = uVar2;
        }
        boolean z3 = qVar.f32145l && qVar.f32146m[this.f32053f];
        boolean z7 = z3 || i9 != 0;
        u uVar3 = this.j;
        uVar3.f70c[0] = (byte) ((z7 ? 128 : 0) | length);
        uVar3.y(0);
        E e2 = this.f32048a;
        e2.c(1, uVar3);
        e2.c(length, uVar);
        if (!z7) {
            return length + 1;
        }
        u uVar4 = this.f32050c;
        if (!z3) {
            uVar4.v(8);
            byte[] bArr2 = uVar4.f70c;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i9 & 255);
            bArr2[4] = (byte) ((i7 >> 24) & 255);
            bArr2[5] = (byte) ((i7 >> 16) & 255);
            bArr2[6] = (byte) ((i7 >> 8) & 255);
            bArr2[7] = (byte) (i7 & 255);
            e2.c(8, uVar4);
            return length + 9;
        }
        u uVar5 = qVar.f32148o;
        int iT = uVar5.t();
        uVar5.z(-2);
        int i11 = (iT * 6) + 2;
        if (i9 != 0) {
            uVar4.v(i11);
            byte[] bArr3 = uVar4.f70c;
            uVar5.c(bArr3, 0, i11);
            int i12 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i9;
            bArr3[2] = (byte) ((i12 >> 8) & 255);
            bArr3[3] = (byte) (i12 & 255);
        } else {
            uVar4 = uVar5;
        }
        e2.c(i11, uVar4);
        return length + 1 + i11;
    }

    public final void d() {
        q qVar = this.f32049b;
        qVar.f32139d = 0;
        qVar.f32150q = 0L;
        qVar.f32151r = false;
        qVar.f32145l = false;
        qVar.f32149p = false;
        qVar.f32147n = null;
        this.f32053f = 0;
        this.f32055h = 0;
        this.f32054g = 0;
        this.f32056i = 0;
        this.f32057l = false;
    }
}
