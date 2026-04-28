package S0;

import A0.A;
import L0.K;
import R0.B;
import R0.E;
import R0.j;
import R0.k;
import R0.n;
import R0.o;
import g6.d;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import y0.H;

/* JADX INFO: loaded from: classes.dex */
public final class a implements n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f7163p = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f7164q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f7165r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f7166s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f7167t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7175h;
    public int j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public K f7177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public E f7178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public B f7179n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7180o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7169b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f7168a = new byte[1];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7176i = -1;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f7164q = iArr;
        int i7 = A.f7a;
        Charset charset = d.f32332c;
        f7165r = "#!AMR\n".getBytes(charset);
        f7166s = "#!AMR-WB\n".getBytes(charset);
        f7167t = iArr[8];
    }

    public final int a(k kVar) throws H {
        boolean z3;
        kVar.f6871f = 0;
        byte[] bArr = this.f7168a;
        kVar.peekFully(bArr, 0, 1, false);
        byte b8 = bArr[0];
        if ((b8 & 131) > 0) {
            StringBuilder sb2 = new StringBuilder(42);
            sb2.append("Invalid padding bits for frame header ");
            sb2.append((int) b8);
            throw H.a(sb2.toString(), null);
        }
        int i7 = (b8 >> 3) & 15;
        if (i7 >= 0 && i7 <= 15 && (((z3 = this.f7170c) && (i7 < 10 || i7 > 13)) || (!z3 && (i7 < 12 || i7 > 14)))) {
            return z3 ? f7164q[i7] : f7163p[i7];
        }
        String str = this.f7170c ? "WB" : "NB";
        StringBuilder sb3 = new StringBuilder(str.length() + 35);
        sb3.append("Illegal AMR ");
        sb3.append(str);
        sb3.append(" frame type ");
        sb3.append(i7);
        throw H.a(sb3.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r20, R0.q r21) throws y0.H {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.a.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(o oVar) {
        return e((k) oVar);
    }

    @Override // R0.n
    public final void d(K k) {
        this.f7177l = k;
        this.f7178m = k.track(0, 1);
        k.endTracks();
    }

    public final boolean e(k kVar) throws EOFException, InterruptedIOException {
        kVar.f6871f = 0;
        byte[] bArr = f7165r;
        byte[] bArr2 = new byte[bArr.length];
        kVar.peekFully(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.f7170c = false;
            kVar.skipFully(bArr.length);
            return true;
        }
        kVar.f6871f = 0;
        byte[] bArr3 = f7166s;
        byte[] bArr4 = new byte[bArr3.length];
        kVar.peekFully(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f7170c = true;
        kVar.skipFully(bArr3.length);
        return true;
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        this.f7171d = 0L;
        this.f7172e = 0;
        this.f7173f = 0;
        if (j != 0) {
            B b8 = this.f7179n;
            if (b8 instanceof j) {
                j jVar = (j) b8;
                this.k = (Math.max(0L, j - jVar.f6860b) * 8000000) / ((long) jVar.f6863e);
                return;
            }
        }
        this.k = 0L;
    }
}
