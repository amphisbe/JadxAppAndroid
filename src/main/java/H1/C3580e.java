package h1;

import A0.A;
import A0.u;
import L0.K;
import R0.AbstractC0619b;
import R0.n;
import R0.o;
import java.util.Arrays;
import y0.H;

/* JADX INFO: renamed from: h1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3580e implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f32549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC3585j f32550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32551c;

    public final boolean a(R0.k kVar) {
        boolean zV;
        boolean zEquals;
        C3582g c3582g = new C3582g();
        if (c3582g.a(kVar, true) && (c3582g.f32557a & 2) == 2) {
            int iMin = Math.min(c3582g.f32561e, 8);
            u uVar = new u(iMin);
            kVar.peekFully(uVar.f70c, 0, iMin, false);
            uVar.y(0);
            if (uVar.a() >= 5 && uVar.o() == 127 && uVar.p() == 1179402563) {
                this.f32550b = new C3579d();
            } else {
                uVar.y(0);
                try {
                    zV = AbstractC0619b.v(1, uVar, true);
                } catch (H unused) {
                    zV = false;
                }
                if (zV) {
                    this.f32550b = new C3586k();
                } else {
                    uVar.y(0);
                    if (uVar.a() < 8) {
                        zEquals = false;
                    } else {
                        byte[] bArr = new byte[8];
                        uVar.c(bArr, 0, 8);
                        zEquals = Arrays.equals(bArr, C3584i.f32564o);
                    }
                    if (zEquals) {
                        this.f32550b = new C3584i();
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0180  */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r21, R0.q r22) throws y0.H, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.C3580e.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(o oVar) {
        try {
            return a((R0.k) oVar);
        } catch (H unused) {
            return false;
        }
    }

    @Override // R0.n
    public final void d(K k) {
        this.f32549a = k;
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        AbstractC3585j abstractC3585j = this.f32550b;
        if (abstractC3585j != null) {
            C3581f c3581f = abstractC3585j.f32566a;
            C3582g c3582g = c3581f.f32552a;
            c3582g.f32557a = 0;
            c3582g.f32558b = 0L;
            c3582g.f32559c = 0;
            c3582g.f32560d = 0;
            c3582g.f32561e = 0;
            c3581f.f32553b.v(0);
            c3581f.f32554c = -1;
            c3581f.f32556e = false;
            if (j == 0) {
                abstractC3585j.d(!abstractC3585j.f32575l);
                return;
            }
            if (abstractC3585j.f32573h != 0) {
                long j10 = (((long) abstractC3585j.f32574i) * j9) / 1000000;
                abstractC3585j.f32570e = j10;
                InterfaceC3583h interfaceC3583h = abstractC3585j.f32569d;
                int i7 = A.f7a;
                interfaceC3583h.startSeek(j10);
                abstractC3585j.f32573h = 2;
            }
        }
    }
}
