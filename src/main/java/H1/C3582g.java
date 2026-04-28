package h1;

import A0.u;
import java.io.EOFException;
import y0.H;

/* JADX INFO: renamed from: h1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3582g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f32558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f32562f = new int[255];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f32563g = new u(255);

    public final boolean a(R0.k kVar, boolean z3) throws H, EOFException {
        boolean zPeekFully;
        boolean zPeekFully2;
        this.f32557a = 0;
        this.f32558b = 0L;
        this.f32559c = 0;
        this.f32560d = 0;
        this.f32561e = 0;
        u uVar = this.f32563g;
        uVar.v(27);
        try {
            zPeekFully = kVar.peekFully(uVar.f70c, 0, 27, z3);
        } catch (EOFException e2) {
            if (!z3) {
                throw e2;
            }
            zPeekFully = false;
        }
        if (!zPeekFully || uVar.p() != 1332176723) {
            return false;
        }
        if (uVar.o() != 0) {
            if (z3) {
                return false;
            }
            throw H.b("unsupported bit stream revision");
        }
        this.f32557a = uVar.o();
        byte[] bArr = uVar.f70c;
        int i7 = uVar.f68a;
        int i9 = i7 + 1;
        uVar.f68a = i9;
        long j = ((long) bArr[i7]) & 255;
        int i10 = i7 + 2;
        uVar.f68a = i10;
        long j9 = j | ((((long) bArr[i9]) & 255) << 8);
        int i11 = i7 + 3;
        uVar.f68a = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 16);
        int i12 = i7 + 4;
        uVar.f68a = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 24);
        int i13 = i7 + 5;
        uVar.f68a = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 32);
        int i14 = i7 + 6;
        uVar.f68a = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 40);
        int i15 = i7 + 7;
        uVar.f68a = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 48);
        uVar.f68a = i7 + 8;
        this.f32558b = ((((long) bArr[i15]) & 255) << 56) | j14;
        uVar.g();
        uVar.g();
        uVar.g();
        int iO = uVar.o();
        this.f32559c = iO;
        this.f32560d = iO + 27;
        uVar.v(iO);
        try {
            zPeekFully2 = kVar.peekFully(uVar.f70c, 0, this.f32559c, z3);
        } catch (EOFException e10) {
            if (!z3) {
                throw e10;
            }
            zPeekFully2 = false;
        }
        if (!zPeekFully2) {
            return false;
        }
        for (int i16 = 0; i16 < this.f32559c; i16++) {
            int iO2 = uVar.o();
            this.f32562f[i16] = iO2;
            this.f32561e += iO2;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (r13 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        if (r12.f6869d >= r13) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        r0 = java.lang.Math.min(r12.f6872g, 1);
        r12.g(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r0 != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        r6 = r12.f6866a;
        r0 = r12.f(r6, 0, java.lang.Math.min(1, r6.length), 0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        if (r0 == (-1)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        r12.f6869d += (long) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        if (r0 == (-1)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0075, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(R0.k r12, long r13) throws java.io.EOFException, java.io.InterruptedIOException {
        /*
            r11 = this;
            long r0 = r12.f6869d
            long r2 = r12.getPeekPosition()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r1
        Lf:
            A0.b.e(r0)
            A0.u r0 = r11.f32563g
            r3 = 4
            r0.v(r3)
        L18:
            r4 = -1
            int r4 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r4 == 0) goto L27
            long r5 = r12.f6869d
            r7 = 4
            long r5 = r5 + r7
            int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r5 >= 0) goto L46
        L27:
            byte[] r5 = r0.f70c
            boolean r5 = r12.peekFully(r5, r1, r3, r2)     // Catch: java.io.EOFException -> L2e
            goto L2f
        L2e:
            r5 = r1
        L2f:
            if (r5 == 0) goto L46
            r0.y(r1)
            long r4 = r0.p()
            r6 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L42
            r12.f6871f = r1
            return r2
        L42:
            r12.skipFully(r2)
            goto L18
        L46:
            if (r4 == 0) goto L4e
            long r5 = r12.f6869d
            int r0 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r0 >= 0) goto L75
        L4e:
            int r0 = r12.f6872g
            int r0 = java.lang.Math.min(r0, r2)
            r12.g(r0)
            if (r0 != 0) goto L68
            byte[] r6 = r12.f6866a
            int r0 = r6.length
            int r8 = java.lang.Math.min(r2, r0)
            r10 = 1
            r7 = 0
            r9 = 0
            r5 = r12
            int r0 = r5.f(r6, r7, r8, r9, r10)
        L68:
            r3 = -1
            if (r0 == r3) goto L71
            long r5 = r12.f6869d
            long r7 = (long) r0
            long r5 = r5 + r7
            r12.f6869d = r5
        L71:
            r3 = -1
            if (r0 == r3) goto L75
            goto L46
        L75:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.C3582g.b(R0.k, long):boolean");
    }
}
