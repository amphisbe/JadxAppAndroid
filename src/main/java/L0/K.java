package L0;

import a1.C0694b;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import y0.AbstractC4645g;
import y0.C4654p;
import y0.C4655q;
import y0.Y;
import y0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class K implements InterfaceC0548u, R0.p, O0.f {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Map f5043L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final C4655q f5044M;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f5046B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f5047C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f5048D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f5050F;
    public boolean H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f5052I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f5053J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f5054K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f5055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0.j f5056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I0.h f5057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z5.e f5058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I0.d f5059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final I0.d f5060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N f5061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O0.c f5062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f5063i;
    public final com.facebook.applinks.a k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final G f5065m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final G f5066n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public InterfaceC0547t f5068p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0694b f5069q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5072t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5073u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5074v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Y1.h f5075w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public R0.B f5076x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5078z;
    public final O0.j j = new O0.j("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final A0.e f5064l = new A0.e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Handler f5067o = A0.A.l(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public J[] f5071s = new J[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public S[] f5070r = new S[0];

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f5051G = -9223372036854775807L;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f5049E = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f5077y = -9223372036854775807L;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f5045A = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        f5043L = Collections.unmodifiableMap(map);
        C4654p c4654p = new C4654p();
        c4654p.f39138a = "icy";
        c4654p.k = "application/x-icy";
        f5044M = new C4655q(c4654p);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [L0.G] */
    /* JADX WARN: Type inference failed for: r1v5, types: [L0.G] */
    public K(Uri uri, C0.j jVar, com.facebook.applinks.a aVar, I0.h hVar, I0.d dVar, Z5.e eVar, I0.d dVar2, N n10, O0.c cVar, int i7) {
        this.f5055a = uri;
        this.f5056b = jVar;
        this.f5057c = hVar;
        this.f5060f = dVar;
        this.f5058d = eVar;
        this.f5059e = dVar2;
        this.f5061g = n10;
        this.f5062h = cVar;
        this.f5063i = i7;
        this.k = aVar;
        final int i9 = 0;
        this.f5065m = new Runnable(this) { // from class: L0.G

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ K f5026b;

            {
                this.f5026b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i9) {
                    case 0:
                        this.f5026b.k();
                        break;
                    default:
                        K k = this.f5026b;
                        if (!k.f5054K) {
                            InterfaceC0547t interfaceC0547t = k.f5068p;
                            interfaceC0547t.getClass();
                            interfaceC0547t.a(k);
                        }
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f5066n = new Runnable(this) { // from class: L0.G

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ K f5026b;

            {
                this.f5026b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        this.f5026b.k();
                        break;
                    default:
                        K k = this.f5026b;
                        if (!k.f5054K) {
                            InterfaceC0547t interfaceC0547t = k.f5068p;
                            interfaceC0547t.getClass();
                            interfaceC0547t.a(k);
                        }
                        break;
                }
            }
        };
    }

    @Override // O0.f
    public final O0.g a(H h9, IOException iOException, int i7) {
        long jMin;
        O0.g gVar;
        R0.B b8;
        if (this.f5049E == -1) {
            this.f5049E = h9.k;
        }
        Uri uri = h9.f5028b.f646c;
        C0542n c0542n = new C0542n();
        AbstractC4645g.c(h9.f5035i);
        AbstractC4645g.c(this.f5077y);
        this.f5058d.getClass();
        if ((iOException instanceof y0.H) || (iOException instanceof FileNotFoundException) || (iOException instanceof C0.w) || (iOException instanceof O0.i)) {
            jMin = -9223372036854775807L;
            break;
        }
        int i9 = C0.k.f676b;
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof C0.k) && ((C0.k) cause).f677a == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
        }
        jMin = Math.min((i7 - 1) * 1000, 5000);
        if (jMin == -9223372036854775807L) {
            gVar = O0.j.f6040e;
        } else {
            int iG = g();
            int i10 = iG > this.f5052I ? 1 : 0;
            if (this.f5049E != -1 || ((b8 = this.f5076x) != null && b8.getDurationUs() != -9223372036854775807L)) {
                this.f5052I = iG;
            } else if (!this.f5073u || r()) {
                this.f5047C = this.f5073u;
                this.f5050F = 0L;
                this.f5052I = 0;
                for (S s3 : this.f5070r) {
                    s3.l(false);
                }
                h9.f5032f.f6876a = 0L;
                h9.f5035i = 0L;
                h9.f5034h = true;
                h9.f5037m = false;
            } else {
                this.H = true;
                gVar = O0.j.f6039d;
            }
            gVar = new O0.g(i10, jMin);
        }
        int i11 = gVar.f6028a;
        boolean z3 = i11 == 0 || i11 == 1;
        long j = h9.f5035i;
        long j9 = this.f5077y;
        I0.d dVar = this.f5059e;
        dVar.e(c0542n, new C0546s(1, -1, null, dVar.a(j), dVar.a(j9)), iOException, true ^ z3);
        return gVar;
    }

    @Override // L0.InterfaceC0548u
    public final void b(InterfaceC0547t interfaceC0547t, long j) {
        this.f5068p = interfaceC0547t;
        this.f5064l.c();
        q();
    }

    @Override // O0.f
    public final void c(H h9) {
        R0.B b8;
        if (this.f5077y == -9223372036854775807L && (b8 = this.f5076x) != null) {
            boolean zIsSeekable = b8.isSeekable();
            long jI = i();
            long j = jI == Long.MIN_VALUE ? 0L : jI + 10000;
            this.f5077y = j;
            this.f5061g.q(j, zIsSeekable, this.f5078z);
        }
        Uri uri = h9.f5028b.f646c;
        C0542n c0542n = new C0542n();
        this.f5058d.getClass();
        long j9 = h9.f5035i;
        long j10 = this.f5077y;
        I0.d dVar = this.f5059e;
        dVar.d(c0542n, new C0546s(1, -1, null, dVar.a(j9), dVar.a(j10)));
        if (this.f5049E == -1) {
            this.f5049E = h9.k;
        }
        this.f5053J = true;
        InterfaceC0547t interfaceC0547t = this.f5068p;
        interfaceC0547t.getClass();
        interfaceC0547t.a(this);
    }

    @Override // L0.U
    public final boolean continueLoading(long j) {
        if (this.f5053J) {
            return false;
        }
        O0.j jVar = this.j;
        if (jVar.f6043c != null || this.H) {
            return false;
        }
        if (this.f5073u && this.f5048D == 0) {
            return false;
        }
        boolean zC = this.f5064l.c();
        if (jVar.a()) {
            return zC;
        }
        q();
        return true;
    }

    @Override // L0.InterfaceC0548u
    public final long d(long j, F0.S s3) {
        f();
        if (!this.f5076x.isSeekable()) {
            return 0L;
        }
        R0.A seekPoints = this.f5076x.getSeekPoints(j);
        long j9 = seekPoints.f6786a.f6789a;
        long j10 = seekPoints.f6787b.f6789a;
        long j11 = s3.f2704a;
        long j12 = s3.f2705b;
        if (j11 == 0 && j12 == 0) {
            return j;
        }
        int i7 = A0.A.f7a;
        long j13 = j - j11;
        if (((j11 ^ j) & (j ^ j13)) < 0) {
            j13 = Long.MIN_VALUE;
        }
        long j14 = j + j12;
        if (((j12 ^ j14) & (j ^ j14)) < 0) {
            j14 = Long.MAX_VALUE;
        }
        boolean z3 = false;
        boolean z7 = j13 <= j9 && j9 <= j14;
        if (j13 <= j10 && j10 <= j14) {
            z3 = true;
        }
        if (z7 && z3) {
            if (Math.abs(j9 - j) <= Math.abs(j10 - j)) {
                return j9;
            }
        } else {
            if (z7) {
                return j9;
            }
            if (!z3) {
                return j13;
            }
        }
        return j10;
    }

    @Override // O0.f
    public final void e(H h9, boolean z3) {
        Uri uri = h9.f5028b.f646c;
        C0542n c0542n = new C0542n();
        this.f5058d.getClass();
        long j = h9.f5035i;
        long j9 = this.f5077y;
        I0.d dVar = this.f5059e;
        dVar.c(c0542n, new C0546s(1, -1, null, dVar.a(j), dVar.a(j9)));
        if (z3) {
            return;
        }
        if (this.f5049E == -1) {
            this.f5049E = h9.k;
        }
        for (S s3 : this.f5070r) {
            s3.l(false);
        }
        if (this.f5048D > 0) {
            InterfaceC0547t interfaceC0547t = this.f5068p;
            interfaceC0547t.getClass();
            interfaceC0547t.a(this);
        }
    }

    @Override // R0.p
    public final void endTracks() {
        this.f5072t = true;
        this.f5067o.post(this.f5065m);
    }

    public final void f() {
        A0.b.g(this.f5073u);
        this.f5075w.getClass();
        this.f5076x.getClass();
    }

    public final int g() {
        int i7 = 0;
        for (S s3 : this.f5070r) {
            i7 += s3.f5124r + s3.f5123q;
        }
        return i7;
    }

    @Override // L0.U
    public final long getBufferedPositionUs() {
        long jI;
        boolean z3;
        long j;
        f();
        boolean[] zArr = (boolean[]) this.f5075w.f8619c;
        if (this.f5053J) {
            return Long.MIN_VALUE;
        }
        if (j()) {
            return this.f5051G;
        }
        if (this.f5074v) {
            int length = this.f5070r.length;
            jI = Long.MAX_VALUE;
            for (int i7 = 0; i7 < length; i7++) {
                if (zArr[i7]) {
                    S s3 = this.f5070r[i7];
                    synchronized (s3) {
                        z3 = s3.f5130x;
                    }
                    if (z3) {
                        continue;
                    } else {
                        S s5 = this.f5070r[i7];
                        synchronized (s5) {
                            j = s5.f5129w;
                        }
                        jI = Math.min(jI, j);
                    }
                }
            }
        } else {
            jI = Long.MAX_VALUE;
        }
        if (jI == Long.MAX_VALUE) {
            jI = i();
        }
        return jI == Long.MIN_VALUE ? this.f5050F : jI;
    }

    @Override // L0.U
    public final long getNextLoadPositionUs() {
        if (this.f5048D == 0) {
            return Long.MIN_VALUE;
        }
        return getBufferedPositionUs();
    }

    @Override // L0.InterfaceC0548u
    public final Z getTrackGroups() {
        f();
        return (Z) this.f5075w.f8618b;
    }

    @Override // R0.p
    public final void h(R0.B b8) {
        this.f5067o.post(new A0.p(13, this, b8));
    }

    public final long i() {
        long j;
        long jMax = Long.MIN_VALUE;
        for (S s3 : this.f5070r) {
            synchronized (s3) {
                j = s3.f5129w;
            }
            jMax = Math.max(jMax, j);
        }
        return jMax;
    }

    @Override // L0.U
    public final boolean isLoading() {
        boolean z3;
        if (this.j.a()) {
            A0.e eVar = this.f5064l;
            synchronized (eVar) {
                z3 = eVar.f27a;
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        return this.f5051G != -9223372036854775807L;
    }

    public final void k() {
        C4655q c4655q;
        int i7;
        if (this.f5054K || this.f5073u || !this.f5072t || this.f5076x == null) {
            return;
        }
        S[] sArr = this.f5070r;
        int length = sArr.length;
        int i9 = 0;
        while (true) {
            C4655q c4655q2 = null;
            if (i9 >= length) {
                A0.e eVar = this.f5064l;
                synchronized (eVar) {
                    eVar.f27a = false;
                }
                int length2 = this.f5070r.length;
                Y[] yArr = new Y[length2];
                boolean[] zArr = new boolean[length2];
                for (int i10 = 0; i10 < length2; i10++) {
                    S s3 = this.f5070r[i10];
                    synchronized (s3) {
                        c4655q = s3.f5132z ? null : s3.f5106A;
                    }
                    c4655q.getClass();
                    String str = c4655q.f39178l;
                    boolean zEquals = "audio".equals(y0.G.d(str));
                    boolean z3 = zEquals || "video".equals(y0.G.d(str));
                    zArr[i10] = z3;
                    this.f5074v = z3 | this.f5074v;
                    C0694b c0694b = this.f5069q;
                    if (c0694b != null) {
                        if (zEquals || this.f5071s[i10].f5042b) {
                            y0.F f5 = c4655q.j;
                            y0.F f10 = f5 == null ? new y0.F(c0694b) : f5.a(c0694b);
                            C4654p c4654pA = c4655q.a();
                            c4654pA.f39146i = f10;
                            c4655q = new C4655q(c4654pA);
                        }
                        if (zEquals && c4655q.f39174f == -1 && c4655q.f39175g == -1 && (i7 = c0694b.f9057a) != -1) {
                            C4654p c4654pA2 = c4655q.a();
                            c4654pA2.f39143f = i7;
                            c4655q = new C4655q(c4654pA2);
                        }
                    }
                    int iA = this.f5057c.a(c4655q);
                    C4654p c4654pA3 = c4655q.a();
                    c4654pA3.f39137D = iA;
                    yArr[i10] = new Y(new C4655q(c4654pA3));
                }
                this.f5075w = new Y1.h(new Z(yArr), zArr);
                this.f5073u = true;
                InterfaceC0547t interfaceC0547t = this.f5068p;
                interfaceC0547t.getClass();
                interfaceC0547t.c(this);
                return;
            }
            S s5 = sArr[i9];
            synchronized (s5) {
                if (!s5.f5132z) {
                    c4655q2 = s5.f5106A;
                }
            }
            if (c4655q2 == null) {
                return;
            } else {
                i9++;
            }
        }
    }

    public final void l(int i7) {
        f();
        Y1.h hVar = this.f5075w;
        boolean[] zArr = (boolean[]) hVar.f8621e;
        if (zArr[i7]) {
            return;
        }
        C4655q c4655q = ((Z) hVar.f8618b).f39032b[i7].f39028b[0];
        int iE = y0.G.e(c4655q.f39178l);
        long j = this.f5050F;
        I0.d dVar = this.f5059e;
        dVar.b(new C0546s(1, iE, c4655q, dVar.a(j), -9223372036854775807L));
        zArr[i7] = true;
    }

    public final void m(int i7) {
        f();
        boolean[] zArr = (boolean[]) this.f5075w.f8619c;
        if (this.H && zArr[i7] && !this.f5070r[i7].i(false)) {
            this.f5051G = 0L;
            this.H = false;
            this.f5047C = true;
            this.f5050F = 0L;
            this.f5052I = 0;
            for (S s3 : this.f5070r) {
                s3.l(false);
            }
            InterfaceC0547t interfaceC0547t = this.f5068p;
            interfaceC0547t.getClass();
            interfaceC0547t.a(this);
        }
    }

    @Override // L0.InterfaceC0548u
    public final void maybeThrowPrepareError() throws IOException {
        int iX = this.f5058d.x(this.f5045A);
        O0.j jVar = this.j;
        IOException iOException = jVar.f6043c;
        if (iOException != null) {
            throw iOException;
        }
        O0.h hVar = jVar.f6042b;
        if (hVar != null) {
            if (iX == Integer.MIN_VALUE) {
                iX = hVar.f6030a;
            }
            IOException iOException2 = hVar.f6033d;
            if (iOException2 != null && hVar.f6034e > iX) {
                throw iOException2;
            }
        }
        if (this.f5053J && !this.f5073u) {
            throw y0.H.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // L0.InterfaceC0548u
    public final void n(long j) {
        long jE;
        int i7;
        f();
        if (j()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.f5075w.f8620d;
        int length = this.f5070r.length;
        for (int i9 = 0; i9 < length; i9++) {
            S s3 = this.f5070r[i9];
            boolean z3 = zArr[i9];
            O o9 = s3.f5109a;
            synchronized (s3) {
                try {
                    int i10 = s3.f5123q;
                    jE = -1;
                    if (i10 != 0) {
                        long[] jArr = s3.f5121o;
                        int i11 = s3.f5125s;
                        if (j >= jArr[i11]) {
                            int iG = s3.g(i11, (!z3 || (i7 = s3.f5126t) == i10) ? i10 : i7 + 1, j, false);
                            if (iG != -1) {
                                jE = s3.e(iG);
                            }
                        }
                    }
                } finally {
                }
            }
            o9.a(jE);
        }
    }

    public final S o(J j) {
        int length = this.f5070r.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (j.equals(this.f5071s[i7])) {
                return this.f5070r[i7];
            }
        }
        Looper looper = this.f5067o.getLooper();
        looper.getClass();
        I0.h hVar = this.f5057c;
        hVar.getClass();
        S s3 = new S(this.f5062h, looper, hVar, this.f5060f);
        s3.f5115g = this;
        int i9 = length + 1;
        J[] jArr = (J[]) Arrays.copyOf(this.f5071s, i9);
        jArr[length] = j;
        int i10 = A0.A.f7a;
        this.f5071s = jArr;
        S[] sArr = (S[]) Arrays.copyOf(this.f5070r, i9);
        sArr[length] = s3;
        this.f5070r = sArr;
        return s3;
    }

    @Override // L0.InterfaceC0548u
    public final long p(N0.b[] bVarArr, boolean[] zArr, T[] tArr, boolean[] zArr2, long j) {
        N0.b bVar;
        f();
        Y1.h hVar = this.f5075w;
        Z z3 = (Z) hVar.f8618b;
        boolean[] zArr3 = (boolean[]) hVar.f8620d;
        int i7 = this.f5048D;
        for (int i9 = 0; i9 < bVarArr.length; i9++) {
            T t10 = tArr[i9];
            if (t10 != null && (bVarArr[i9] == null || !zArr[i9])) {
                int i10 = ((I) t10).f5039a;
                A0.b.g(zArr3[i10]);
                this.f5048D--;
                zArr3[i10] = false;
                tArr[i9] = null;
            }
        }
        boolean z7 = !this.f5046B ? j == 0 : i7 != 0;
        for (int i11 = 0; i11 < bVarArr.length; i11++) {
            if (tArr[i11] == null && (bVar = bVarArr[i11]) != null) {
                int[] iArr = bVar.f5851c;
                A0.b.g(iArr.length == 1);
                A0.b.g(iArr[0] == 0);
                int iA = z3.a(bVar.f5849a);
                A0.b.g(!zArr3[iA]);
                this.f5048D++;
                zArr3[iA] = true;
                tArr[i11] = new I(this, iA);
                zArr2[i11] = true;
                if (!z7) {
                    S s3 = this.f5070r[iA];
                    z7 = (s3.m(j, true) || s3.f5124r + s3.f5126t == 0) ? false : true;
                }
            }
        }
        if (this.f5048D == 0) {
            this.H = false;
            this.f5047C = false;
            O0.j jVar = this.j;
            if (jVar.a()) {
                for (S s5 : this.f5070r) {
                    s5.f();
                }
                O0.h hVar2 = jVar.f6042b;
                A0.b.h(hVar2);
                hVar2.b(false);
            } else {
                for (S s10 : this.f5070r) {
                    s10.l(false);
                }
            }
        } else if (z7) {
            j = seekToUs(j);
            for (int i12 = 0; i12 < tArr.length; i12++) {
                if (tArr[i12] != null) {
                    zArr2[i12] = true;
                }
            }
        }
        this.f5046B = true;
        return j;
    }

    public final void q() {
        H h9 = new H(this, this.f5055a, this.f5056b, this.k, this, this.f5064l);
        if (this.f5073u) {
            A0.b.g(j());
            long j = this.f5077y;
            if (j != -9223372036854775807L && this.f5051G > j) {
                this.f5053J = true;
                this.f5051G = -9223372036854775807L;
                return;
            }
            R0.B b8 = this.f5076x;
            b8.getClass();
            long j9 = b8.getSeekPoints(this.f5051G).f6786a.f6790b;
            long j10 = this.f5051G;
            h9.f5032f.f6876a = j9;
            h9.f5035i = j10;
            h9.f5034h = true;
            h9.f5037m = false;
            for (S s3 : this.f5070r) {
                s3.f5127u = this.f5051G;
            }
            this.f5051G = -9223372036854775807L;
        }
        this.f5052I = g();
        int iX = this.f5058d.x(this.f5045A);
        O0.j jVar = this.j;
        jVar.getClass();
        Looper looperMyLooper = Looper.myLooper();
        A0.b.h(looperMyLooper);
        jVar.f6043c = null;
        O0.h hVar = new O0.h(jVar, looperMyLooper, h9, this, iX, SystemClock.elapsedRealtime());
        A0.b.g(jVar.f6042b == null);
        jVar.f6042b = hVar;
        hVar.f6033d = null;
        jVar.f6041a.execute(hVar);
        Uri uri = h9.j.f687a;
        Collections.emptyMap();
        C0542n c0542n = new C0542n();
        long j11 = h9.f5035i;
        long j12 = this.f5077y;
        I0.d dVar = this.f5059e;
        dVar.f(c0542n, new C0546s(1, -1, null, dVar.a(j11), dVar.a(j12)));
    }

    public final boolean r() {
        return this.f5047C || j();
    }

    @Override // L0.InterfaceC0548u
    public final long readDiscontinuity() {
        if (!this.f5047C) {
            return -9223372036854775807L;
        }
        if (!this.f5053J && g() <= this.f5052I) {
            return -9223372036854775807L;
        }
        this.f5047C = false;
        return this.f5050F;
    }

    @Override // L0.U
    public final void reevaluateBuffer(long j) {
    }

    @Override // L0.InterfaceC0548u
    public final long seekToUs(long j) {
        f();
        boolean[] zArr = (boolean[]) this.f5075w.f8619c;
        if (!this.f5076x.isSeekable()) {
            j = 0;
        }
        this.f5047C = false;
        this.f5050F = j;
        if (j()) {
            this.f5051G = j;
            return j;
        }
        if (this.f5045A != 7) {
            int length = this.f5070r.length;
            for (int i7 = 0; i7 < length; i7++) {
                if (this.f5070r[i7].m(j, false) || (!zArr[i7] && this.f5074v)) {
                }
            }
            return j;
        }
        this.H = false;
        this.f5051G = j;
        this.f5053J = false;
        O0.j jVar = this.j;
        if (jVar.a()) {
            for (S s3 : this.f5070r) {
                s3.f();
            }
            O0.h hVar = jVar.f6042b;
            A0.b.h(hVar);
            hVar.b(false);
        } else {
            jVar.f6043c = null;
            for (S s5 : this.f5070r) {
                s5.l(false);
            }
        }
        return j;
    }

    @Override // R0.p
    public final R0.E track(int i7, int i9) {
        return o(new J(i7, false));
    }
}
