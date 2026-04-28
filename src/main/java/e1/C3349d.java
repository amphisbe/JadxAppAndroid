package e1;

import A0.A;
import A0.o;
import A0.u;
import L0.K;
import R0.AbstractC0619b;
import R0.E;
import R0.F;
import R0.k;
import R0.n;
import android.util.SparseArray;
import com.ss.ttm.player.C;
import d4.C3303a;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.ByteCompanionObject;
import w1.AbstractC4549a;
import y0.H;

/* JADX INFO: renamed from: e1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3349d implements n {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final byte[] f31346b0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final byte[] f31347c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final byte[] f31348d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final UUID f31349e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Map f31350f0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f31351A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f31352B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public o f31353C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public o f31354D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f31355E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f31356F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f31357G;
    public long H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f31358I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f31359J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f31360K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int[] f31361L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f31362M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f31363N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f31364O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f31365P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f31366Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f31367R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f31368S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f31369T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f31370U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f31371V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f31372W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f31373X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public byte f31374Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f31375Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3347b f31376a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public K f31377a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3350e f31378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray f31379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f31381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f31382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f31383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f31384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f31385i;
    public final u j;
    public final u k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u f31386l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u f31387m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final u f31388n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ByteBuffer f31389o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f31390p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f31391q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f31392r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f31393s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f31394t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C3348c f31395u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f31396v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f31397w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f31398x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f31399y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f31400z;

    static {
        int i7 = A.f7a;
        f31347c0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(g6.d.f32332c);
        f31348d0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f31349e0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        AbstractC4549a.n(0, 90, "htc_video_rotA-000", "htc_video_rotA-090", map);
        AbstractC4549a.n(180, 270, "htc_video_rotA-180", "htc_video_rotA-270", map);
        f31350f0 = Collections.unmodifiableMap(map);
    }

    public C3349d() {
        C3347b c3347b = new C3347b();
        this.f31391q = -1L;
        this.f31392r = -9223372036854775807L;
        this.f31393s = -9223372036854775807L;
        this.f31394t = -9223372036854775807L;
        this.f31400z = -1L;
        this.f31351A = -1L;
        this.f31352B = -9223372036854775807L;
        this.f31376a = c3347b;
        c3347b.f31294d = new C3303a(this, 1);
        this.f31380d = true;
        this.f31378b = new C3350e();
        this.f31379c = new SparseArray();
        this.f31383g = new u(4);
        this.f31384h = new u(ByteBuffer.allocate(4).putInt(-1).array());
        this.f31385i = new u(4);
        this.f31381e = new u(AbstractC0619b.f6825t);
        this.f31382f = new u(4);
        this.j = new u();
        this.k = new u();
        this.f31386l = new u(8);
        this.f31387m = new u();
        this.f31388n = new u();
        this.f31361L = new int[1];
    }

    public static byte[] g(long j, long j9, String str) {
        A0.b.e(j != -9223372036854775807L);
        int i7 = (int) (j / 3600000000L);
        long j10 = j - (((long) (i7 * 3600)) * 1000000);
        int i9 = (int) (j10 / 60000000);
        long j11 = j10 - (((long) (i9 * 60)) * 1000000);
        int i10 = (int) (j11 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf((int) ((j11 - (((long) i10) * 1000000)) / j9)));
        int i11 = A.f7a;
        return str2.getBytes(g6.d.f32332c);
    }

    public final void a(int i7) {
        if (this.f31353C == null || this.f31354D == null) {
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Element ");
            sb2.append(i7);
            sb2.append(" must be in a Cues");
            throw H.a(sb2.toString(), null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:637:0x0d00, code lost:
    
        r19 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:768:0x1001, code lost:
    
        if (r19 == false) goto L779;
     */
    /* JADX WARN: Code restructure failed: missing block: B:769:0x1003, code lost:
    
        r1 = ((R0.k) r39).f6869d;
        r3 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:770:0x100d, code lost:
    
        if (r3.f31399y == false) goto L773;
     */
    /* JADX WARN: Code restructure failed: missing block: B:771:0x100f, code lost:
    
        r3.f31351A = r1;
        r40.f6876a = r3.f31400z;
        r3.f31399y = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:772:0x101a, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:773:0x101c, code lost:
    
        r2 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:774:0x1020, code lost:
    
        if (r3.f31396v == false) goto L830;
     */
    /* JADX WARN: Code restructure failed: missing block: B:775:0x1022, code lost:
    
        r4 = r3.f31351A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:776:0x1028, code lost:
    
        if (r4 == (-1)) goto L831;
     */
    /* JADX WARN: Code restructure failed: missing block: B:777:0x102a, code lost:
    
        r2.f6876a = r4;
        r3.f31351A = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:779:0x1030, code lost:
    
        r3 = r38;
        r2 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:780:0x1034, code lost:
    
        r0 = r3;
        r2 = r17;
        r3 = r34;
        r4 = r35;
        r5 = r36;
        r6 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:830:0x1034, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:856:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0497 A[PHI: r31
  0x0497: PHI (r31v35 java.lang.String) = 
  (r31v2 java.lang.String)
  (r31v3 java.lang.String)
  (r31v4 java.lang.String)
  (r31v5 java.lang.String)
  (r31v6 java.lang.String)
  (r31v7 java.lang.String)
  (r31v8 java.lang.String)
  (r31v9 java.lang.String)
  (r31v10 java.lang.String)
  (r31v11 java.lang.String)
  (r31v12 java.lang.String)
  (r31v13 java.lang.String)
  (r31v14 java.lang.String)
  (r31v15 java.lang.String)
  (r31v16 java.lang.String)
  (r31v17 java.lang.String)
  (r31v18 java.lang.String)
  (r31v19 java.lang.String)
  (r31v20 java.lang.String)
  (r31v21 java.lang.String)
  (r31v22 java.lang.String)
  (r31v23 java.lang.String)
  (r31v24 java.lang.String)
  (r31v25 java.lang.String)
  (r31v26 java.lang.String)
  (r31v27 java.lang.String)
  (r31v28 java.lang.String)
  (r31v29 java.lang.String)
  (r31v30 java.lang.String)
  (r31v31 java.lang.String)
  (r31v32 java.lang.String)
  (r31v33 java.lang.String)
  (r31v36 java.lang.String)
 binds: [B:359:0x066f, B:355:0x0664, B:351:0x0659, B:347:0x064e, B:343:0x0643, B:339:0x0638, B:335:0x062d, B:331:0x0622, B:327:0x0612, B:323:0x0602, B:319:0x05f2, B:315:0x05e2, B:311:0x05d2, B:307:0x05c2, B:303:0x05b2, B:299:0x05a2, B:295:0x0592, B:291:0x0582, B:287:0x0572, B:283:0x0562, B:279:0x0552, B:275:0x0542, B:271:0x0532, B:267:0x0522, B:263:0x0512, B:259:0x0502, B:255:0x04f2, B:251:0x04e2, B:247:0x04d2, B:243:0x04c2, B:239:0x04b2, B:235:0x04a2, B:232:0x0495] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0a3a  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0a4f  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0a51  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0a7b  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0c4f  */
    /* JADX WARN: Type inference failed for: r0v41, types: [e1.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v71, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v73 */
    /* JADX WARN: Type inference failed for: r4v17, types: [R0.k] */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r39, R0.q r40) throws y0.H, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 5036
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.C3349d.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(R0.o oVar) {
        o oVar2 = new o(11);
        k kVar = (k) oVar;
        long j = kVar.f6868c;
        long j9 = 1024;
        if (j != -1 && j <= 1024) {
            j9 = j;
        }
        int i7 = (int) j9;
        u uVar = (u) oVar2.f53c;
        kVar.peekFully(uVar.f70c, 0, 4, false);
        oVar2.f52b = 4;
        for (long jP = uVar.p(); jP != 440786851; jP = ((jP << 8) & (-256)) | ((long) (uVar.f70c[0] & 255))) {
            int i9 = oVar2.f52b + 1;
            oVar2.f52b = i9;
            if (i9 == i7) {
                return false;
            }
            kVar.peekFully(uVar.f70c, 0, 1, false);
        }
        long jN = oVar2.n(kVar);
        long j10 = oVar2.f52b;
        if (jN == Long.MIN_VALUE) {
            return false;
        }
        if (j != -1 && j10 + jN >= j) {
            return false;
        }
        while (true) {
            long j11 = oVar2.f52b;
            long j12 = j10 + jN;
            if (j11 >= j12) {
                return j11 == j12;
            }
            if (oVar2.n(kVar) == Long.MIN_VALUE) {
                return false;
            }
            long jN2 = oVar2.n(kVar);
            if (jN2 < 0 || jN2 > 2147483647L) {
                return false;
            }
            if (jN2 != 0) {
                int i10 = (int) jN2;
                kVar.c(i10, false);
                oVar2.f52b += i10;
            }
        }
    }

    @Override // R0.n
    public final void d(K k) {
        this.f31377a0 = k;
    }

    public final void e(int i7) {
        if (this.f31395u != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(43);
        sb2.append("Element ");
        sb2.append(i7);
        sb2.append(" must be in a TrackEntry");
        throw H.a(sb2.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc A[PHI: r2
  0x00bc: PHI (r2v17 int) = (r2v16 int), (r2v18 int) binds: [B:33:0x00a4, B:37:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(e1.C3348c r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.C3349d.f(e1.c, long, int, int, int):void");
    }

    public final void h(k kVar, int i7) {
        u uVar = this.f31383g;
        if (uVar.f69b >= i7) {
            return;
        }
        byte[] bArr = uVar.f70c;
        if (bArr.length < i7) {
            uVar.b(Math.max(bArr.length * 2, i7));
        }
        byte[] bArr2 = uVar.f70c;
        int i9 = uVar.f69b;
        kVar.readFully(bArr2, i9, i7 - i9, false);
        uVar.x(i7);
    }

    public final void i() {
        this.f31367R = 0;
        this.f31368S = 0;
        this.f31369T = 0;
        this.f31370U = false;
        this.f31371V = false;
        this.f31372W = false;
        this.f31373X = 0;
        this.f31374Y = (byte) 0;
        this.f31375Z = false;
        this.j.v(0);
    }

    public final long j(long j) throws H {
        long j9 = this.f31392r;
        if (j9 != -9223372036854775807L) {
            return A.z(j, j9, 1000L);
        }
        throw H.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public final int k(k kVar, C3348c c3348c, int i7) throws H, EOFException, InterruptedIOException {
        int iB;
        int iB2;
        int i9;
        if ("S_TEXT/UTF8".equals(c3348c.f31323b)) {
            l(kVar, f31346b0, i7);
            int i10 = this.f31368S;
            i();
            return i10;
        }
        if ("S_TEXT/ASS".equals(c3348c.f31323b)) {
            l(kVar, f31348d0, i7);
            int i11 = this.f31368S;
            i();
            return i11;
        }
        E e2 = c3348c.f31320X;
        boolean z3 = this.f31370U;
        u uVar = this.j;
        if (!z3) {
            boolean z7 = c3348c.f31329h;
            u uVar2 = this.f31383g;
            if (z7) {
                this.f31364O &= -1073741825;
                if (!this.f31371V) {
                    kVar.readFully(uVar2.f70c, 0, 1, false);
                    this.f31367R++;
                    byte b8 = uVar2.f70c[0];
                    if ((b8 & ByteCompanionObject.MIN_VALUE) == 128) {
                        throw H.a("Extension bit is set in signal byte", null);
                    }
                    this.f31374Y = b8;
                    this.f31371V = true;
                }
                byte b10 = this.f31374Y;
                if ((b10 & 1) == 1) {
                    boolean z10 = (b10 & 2) == 2;
                    this.f31364O |= 1073741824;
                    if (!this.f31375Z) {
                        u uVar3 = this.f31386l;
                        kVar.readFully(uVar3.f70c, 0, 8, false);
                        this.f31367R += 8;
                        this.f31375Z = true;
                        uVar2.f70c[0] = (byte) ((z10 ? 128 : 0) | 8);
                        uVar2.y(0);
                        e2.c(1, uVar2);
                        this.f31368S++;
                        uVar3.y(0);
                        e2.c(8, uVar3);
                        this.f31368S += 8;
                    }
                    if (z10) {
                        if (!this.f31372W) {
                            kVar.readFully(uVar2.f70c, 0, 1, false);
                            this.f31367R++;
                            uVar2.y(0);
                            this.f31373X = uVar2.o();
                            this.f31372W = true;
                        }
                        int i12 = this.f31373X * 4;
                        uVar2.v(i12);
                        kVar.readFully(uVar2.f70c, 0, i12, false);
                        this.f31367R += i12;
                        short s3 = (short) ((this.f31373X / 2) + 1);
                        int i13 = (s3 * 6) + 2;
                        ByteBuffer byteBuffer = this.f31389o;
                        if (byteBuffer == null || byteBuffer.capacity() < i13) {
                            this.f31389o = ByteBuffer.allocate(i13);
                        }
                        this.f31389o.position(0);
                        this.f31389o.putShort(s3);
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i9 = this.f31373X;
                            if (i14 >= i9) {
                                break;
                            }
                            int iR = uVar2.r();
                            if (i14 % 2 == 0) {
                                this.f31389o.putShort((short) (iR - i15));
                            } else {
                                this.f31389o.putInt(iR - i15);
                            }
                            i14++;
                            i15 = iR;
                        }
                        int i16 = (i7 - this.f31367R) - i15;
                        if (i9 % 2 == 1) {
                            this.f31389o.putInt(i16);
                        } else {
                            this.f31389o.putShort((short) i16);
                            this.f31389o.putInt(0);
                        }
                        byte[] bArrArray = this.f31389o.array();
                        u uVar4 = this.f31387m;
                        uVar4.w(bArrArray, i13);
                        e2.c(i13, uVar4);
                        this.f31368S += i13;
                    }
                }
            } else {
                byte[] bArr = c3348c.f31330i;
                if (bArr != null) {
                    uVar.w(bArr, bArr.length);
                }
            }
            if (c3348c.f31327f > 0) {
                this.f31364O |= C.ENCODING_PCM_MU_LAW;
                this.f31388n.v(0);
                uVar2.v(4);
                byte[] bArr2 = uVar2.f70c;
                bArr2[0] = (byte) ((i7 >> 24) & 255);
                bArr2[1] = (byte) ((i7 >> 16) & 255);
                bArr2[2] = (byte) ((i7 >> 8) & 255);
                bArr2[3] = (byte) (i7 & 255);
                e2.c(4, uVar2);
                this.f31368S += 4;
            }
            this.f31370U = true;
        }
        int i17 = i7 + uVar.f69b;
        if (!"V_MPEG4/ISO/AVC".equals(c3348c.f31323b) && !"V_MPEGH/ISO/HEVC".equals(c3348c.f31323b)) {
            if (c3348c.f31316T != null) {
                A0.b.g(uVar.f69b == 0);
                c3348c.f31316T.c(kVar);
            }
            while (true) {
                int i18 = this.f31367R;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int iA = uVar.a();
                if (iA > 0) {
                    iB2 = Math.min(i19, iA);
                    e2.c(iB2, uVar);
                } else {
                    iB2 = e2.b(kVar, i19, false);
                }
                this.f31367R += iB2;
                this.f31368S += iB2;
            }
        } else {
            u uVar5 = this.f31382f;
            byte[] bArr3 = uVar5.f70c;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = c3348c.f31321Y;
            int i21 = 4 - i20;
            while (this.f31367R < i17) {
                int i22 = this.f31369T;
                if (i22 == 0) {
                    int iMin = Math.min(i20, uVar.a());
                    kVar.readFully(bArr3, i21 + iMin, i20 - iMin, false);
                    if (iMin > 0) {
                        uVar.c(bArr3, i21, iMin);
                    }
                    this.f31367R += i20;
                    uVar5.y(0);
                    this.f31369T = uVar5.r();
                    u uVar6 = this.f31381e;
                    uVar6.y(0);
                    e2.c(4, uVar6);
                    this.f31368S += 4;
                } else {
                    int iA2 = uVar.a();
                    if (iA2 > 0) {
                        iB = Math.min(i22, iA2);
                        e2.c(iB, uVar);
                    } else {
                        iB = e2.b(kVar, i22, false);
                    }
                    this.f31367R += iB;
                    this.f31368S += iB;
                    this.f31369T -= iB;
                }
            }
        }
        if ("A_VORBIS".equals(c3348c.f31323b)) {
            u uVar7 = this.f31384h;
            uVar7.y(0);
            e2.c(4, uVar7);
            this.f31368S += 4;
        }
        int i23 = this.f31368S;
        i();
        return i23;
    }

    public final void l(k kVar, byte[] bArr, int i7) throws EOFException, InterruptedIOException {
        int length = bArr.length + i7;
        u uVar = this.k;
        byte[] bArr2 = uVar.f70c;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i7);
            uVar.w(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        kVar.readFully(uVar.f70c, bArr.length, i7, false);
        uVar.y(0);
        uVar.x(length);
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        this.f31352B = -9223372036854775807L;
        this.f31357G = 0;
        C3347b c3347b = this.f31376a;
        c3347b.f31295e = 0;
        c3347b.f31292b.clear();
        C3350e c3350e = c3347b.f31293c;
        c3350e.f31403b = 0;
        c3350e.f31404c = 0;
        C3350e c3350e2 = this.f31378b;
        c3350e2.f31403b = 0;
        c3350e2.f31404c = 0;
        i();
        int i7 = 0;
        while (true) {
            SparseArray sparseArray = this.f31379c;
            if (i7 >= sparseArray.size()) {
                return;
            }
            F f5 = ((C3348c) sparseArray.valueAt(i7)).f31316T;
            if (f5 != null) {
                f5.f6796b = false;
                f5.f6797c = 0;
            }
            i7++;
        }
    }
}
