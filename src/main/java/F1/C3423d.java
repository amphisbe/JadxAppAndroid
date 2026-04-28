package f1;

import A0.A;
import A0.u;
import A4.i;
import L0.K;
import R0.AbstractC0619b;
import R0.E;
import R0.k;
import R0.m;
import R0.n;
import R0.t;
import R0.w;
import b1.o;
import com.facebook.appevents.l;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.UUID;
import y0.AbstractC4645g;
import y0.F;
import y0.H;

/* JADX INFO: renamed from: f1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3423d implements n {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final l f31709t = new l(12);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f31715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public K f31716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public E f31717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public E f31718i;
    public int j;
    public F k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f31720m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f31721n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f31722o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public InterfaceC3425f f31723p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f31724q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f31725r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f31726s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31710a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f31711b = new u(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f31712c = new w();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f31713d = new t();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f31719l = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f31714e = new i(23);

    public C3423d() {
        m mVar = new m();
        this.f31715f = mVar;
        this.f31718i = mVar;
    }

    public static long e(F f5) {
        if (f5 == null) {
            return -9223372036854775807L;
        }
        for (y0.E e2 : f5.f38973a) {
            if (e2 instanceof o) {
                o oVar = (o) e2;
                if (oVar.f10473a.equals("TLEN")) {
                    long j = Long.parseLong(oVar.f10485c);
                    UUID uuid = AbstractC4645g.f39107a;
                    return A.v(j);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final C3420a a(k kVar, boolean z3) {
        u uVar = this.f31711b;
        kVar.peekFully(uVar.f70c, 0, 4, false);
        uVar.y(0);
        int iD = uVar.d();
        w wVar = this.f31712c;
        wVar.a(iD);
        return new C3420a(kVar.f6868c, kVar.f6869d, wVar.f6905e, wVar.f6902b, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02cd A[PHI: r3
  0x02cd: PHI (r3v26 R0.t) = (r3v25 R0.t), (r3v40 R0.t) binds: [B:107:0x0262, B:200:0x02cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r42, R0.q r43) throws y0.H, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 1171
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.C3423d.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(R0.o oVar) {
        return g((k) oVar, true);
    }

    @Override // R0.n
    public final void d(K k) {
        this.f31716g = k;
        E eTrack = k.track(0, 1);
        this.f31717h = eTrack;
        this.f31718i = eTrack;
        this.f31716g.endTracks();
    }

    public final boolean f(k kVar) {
        InterfaceC3425f interfaceC3425f = this.f31723p;
        if (interfaceC3425f != null) {
            long jA = interfaceC3425f.a();
            if (jA != -1 && kVar.getPeekPosition() > jA - 4) {
                return true;
            }
        }
        try {
            return !kVar.peekFully(this.f31711b.f70c, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean g(k kVar, boolean z3) throws H, EOFException, InterruptedIOException {
        int peekPosition;
        int i7;
        int iJ;
        int i9 = z3 ? 32768 : 131072;
        kVar.f6871f = 0;
        if (kVar.f6869d == 0) {
            F fV = this.f31714e.v(kVar, (this.f31710a & 8) == 0 ? null : f31709t);
            this.k = fV;
            if (fV != null) {
                this.f31713d.b(fV);
            }
            peekPosition = (int) kVar.getPeekPosition();
            if (!z3) {
                kVar.skipFully(peekPosition);
            }
            i7 = 0;
        } else {
            peekPosition = 0;
            i7 = 0;
        }
        int i10 = i7;
        int i11 = i10;
        while (true) {
            if (!f(kVar)) {
                u uVar = this.f31711b;
                uVar.y(0);
                int iD = uVar.d();
                if ((i7 == 0 || ((-128000) & iD) == (((long) i7) & (-128000))) && (iJ = AbstractC0619b.j(iD)) != -1) {
                    i10++;
                    if (i10 != 1) {
                        if (i10 == 4) {
                            break;
                        }
                    } else {
                        this.f31712c.a(iD);
                        i7 = iD;
                    }
                    kVar.c(iJ - 4, false);
                } else {
                    int i12 = i11 + 1;
                    if (i11 == i9) {
                        if (z3) {
                            return false;
                        }
                        throw H.a("Searched too many bytes.", null);
                    }
                    if (z3) {
                        kVar.f6871f = 0;
                        kVar.c(peekPosition + i12, false);
                    } else {
                        kVar.skipFully(1);
                    }
                    i10 = 0;
                    i11 = i12;
                    i7 = 0;
                }
            } else if (i10 <= 0) {
                throw new EOFException();
            }
        }
        if (z3) {
            kVar.skipFully(peekPosition + i11);
        } else {
            kVar.f6871f = 0;
        }
        this.j = i7;
        return true;
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        this.j = 0;
        this.f31719l = -9223372036854775807L;
        this.f31720m = 0L;
        this.f31722o = 0;
        this.f31726s = j9;
        InterfaceC3425f interfaceC3425f = this.f31723p;
        if (!(interfaceC3425f instanceof C3421b) || ((C3421b) interfaceC3425f).b(j9)) {
            return;
        }
        this.f31725r = true;
        this.f31718i = this.f31715f;
    }
}
