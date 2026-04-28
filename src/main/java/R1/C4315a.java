package r1;

import L0.K;
import R0.AbstractC0619b;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: r1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4315a implements R0.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4316b f36631a = new C4316b(null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.u f36632b = new A0.u(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36633c;

    @Override // R0.n
    public final int b(R0.o oVar, R0.q qVar) throws EOFException, InterruptedIOException {
        A0.u uVar = this.f36632b;
        int i7 = ((R0.k) oVar).read(uVar.f70c, 0, 2786);
        if (i7 == -1) {
            return -1;
        }
        uVar.y(0);
        uVar.x(i7);
        boolean z3 = this.f36633c;
        C4316b c4316b = this.f36631a;
        if (!z3) {
            c4316b.c(4, 0L);
            this.f36633c = true;
        }
        c4316b.a(uVar);
        return 0;
    }

    @Override // R0.n
    public final boolean c(R0.o oVar) {
        R0.k kVar;
        int iH;
        A0.u uVar = new A0.u(10);
        int i7 = 0;
        while (true) {
            kVar = (R0.k) oVar;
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
        int i9 = 0;
        int i10 = i7;
        while (true) {
            kVar.peekFully(uVar.f70c, 0, 6, false);
            uVar.y(0);
            if (uVar.t() != 2935) {
                kVar.f6871f = 0;
                i10++;
                if (i10 - i7 >= 8192) {
                    return false;
                }
                kVar.c(i10, false);
                i9 = 0;
            } else {
                i9++;
                if (i9 >= 4) {
                    return true;
                }
                byte[] bArr = uVar.f70c;
                if (bArr.length < 6) {
                    iH = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iH = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b8 = bArr[4];
                    iH = AbstractC0619b.h((b8 & 192) >> 6, b8 & 63);
                }
                if (iH == -1) {
                    return false;
                }
                kVar.c(iH - 6, false);
            }
        }
    }

    @Override // R0.n
    public final void d(K k) {
        this.f36631a.b(k, new C4313E(0, 1));
        k.endTracks();
        k.h(new R0.r(-9223372036854775807L));
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        this.f36633c = false;
        this.f36631a.seek();
    }
}
