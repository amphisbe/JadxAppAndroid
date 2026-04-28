package r1;

import L0.K;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: r1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4317c implements R0.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4316b f36645a = new C4316b(null, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.u f36646b = new A0.u(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36647c;

    @Override // R0.n
    public final int b(R0.o oVar, R0.q qVar) throws EOFException, InterruptedIOException {
        A0.u uVar = this.f36646b;
        int i7 = ((R0.k) oVar).read(uVar.f70c, 0, 16384);
        if (i7 == -1) {
            return -1;
        }
        uVar.y(0);
        uVar.x(i7);
        boolean z3 = this.f36647c;
        C4316b c4316b = this.f36645a;
        if (!z3) {
            c4316b.c(4, 0L);
            this.f36647c = true;
        }
        c4316b.a(uVar);
        return 0;
    }

    @Override // R0.n
    public final boolean c(R0.o oVar) {
        R0.k kVar;
        int i7;
        A0.u uVar = new A0.u(10);
        int i9 = 0;
        while (true) {
            kVar = (R0.k) oVar;
            kVar.peekFully(uVar.f70c, 0, 10, false);
            uVar.y(0);
            if (uVar.q() != 4801587) {
                break;
            }
            uVar.z(3);
            int iN = uVar.n();
            i9 += iN + 10;
            kVar.c(iN, false);
        }
        kVar.f6871f = 0;
        kVar.c(i9, false);
        int i10 = 0;
        int i11 = i9;
        while (true) {
            int i12 = 7;
            kVar.peekFully(uVar.f70c, 0, 7, false);
            uVar.y(0);
            int iT = uVar.t();
            if (iT == 44096 || iT == 44097) {
                i10++;
                if (i10 >= 4) {
                    return true;
                }
                byte[] bArr = uVar.f70c;
                if (bArr.length < 7) {
                    i7 = -1;
                } else {
                    int i13 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i13 == 65535) {
                        i13 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i12 = 4;
                    }
                    if (iT == 44097) {
                        i12 += 2;
                    }
                    i7 = i13 + i12;
                }
                if (i7 == -1) {
                    return false;
                }
                kVar.c(i7 - 7, false);
            } else {
                kVar.f6871f = 0;
                i11++;
                if (i11 - i9 >= 8192) {
                    return false;
                }
                kVar.c(i11, false);
                i10 = 0;
            }
        }
    }

    @Override // R0.n
    public final void d(K k) {
        this.f36645a.b(k, new C4313E(0, 1));
        k.endTracks();
        k.h(new R0.r(-9223372036854775807L));
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        this.f36647c = false;
        this.f36645a.seek();
    }
}
