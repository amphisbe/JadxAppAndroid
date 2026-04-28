package r1;

import L0.K;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.ttm.player.MediaPlayer;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import pa.C4227c;
import y0.H;

/* JADX INFO: renamed from: r1.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4311C implements R0.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f36609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A0.u f36610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseIntArray f36611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4227c f36612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray f36613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseBooleanArray f36614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f36615i;
    public final C4337w j;
    public T0.a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public R0.p f36616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f36617m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f36618n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f36619o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f36620p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public InterfaceC4314F f36621q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f36622r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f36623s;

    public C4311C() {
        A0.y yVar = new A0.y(0L);
        this.f36612f = new C4227c(2);
        this.f36608b = 112800;
        this.f36607a = 1;
        this.f36609c = Collections.singletonList(yVar);
        this.f36610d = new A0.u(new byte[AVMDLDataLoader.KeyIsIgnorePlayInfo], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f36614h = sparseBooleanArray;
        this.f36615i = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f36613g = sparseArray;
        this.f36611e = new SparseIntArray();
        this.j = new C4337w(1);
        this.f36616l = R0.p.Z7;
        this.f36623s = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i7 = 0; i7 < size; i7++) {
            sparseArray.put(sparseArray2.keyAt(i7), (InterfaceC4314F) sparseArray2.valueAt(i7));
        }
        sparseArray.put(0, new C4309A(new androidx.viewpager.widget.b(this)));
        this.f36621q = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [r1.F] */
    /* JADX WARN: Type inference failed for: r8v21 */
    @Override // R0.n
    public final int b(R0.o oVar, R0.q qVar) throws H, EOFException, InterruptedIOException {
        ?? r32;
        int i7;
        ?? r22;
        long j;
        int i9;
        boolean z3;
        long j9;
        long j10;
        long j11 = ((R0.k) oVar).f6868c;
        boolean z7 = this.f36618n;
        int i10 = this.f36607a;
        if (z7) {
            C4337w c4337w = this.j;
            if (j11 != -1 && i10 != 2 && !c4337w.f36851d) {
                int i11 = this.f36623s;
                if (i11 <= 0) {
                    c4337w.a((R0.k) oVar);
                    return 0;
                }
                boolean z10 = c4337w.f36853f;
                A0.u uVar = c4337w.f36850c;
                if (!z10) {
                    R0.k kVar = (R0.k) oVar;
                    long j12 = kVar.f6868c;
                    int iMin = (int) Math.min(112800, j12);
                    long j13 = j12 - ((long) iMin);
                    if (kVar.f6869d == j13) {
                        uVar.v(iMin);
                        kVar.f6871f = 0;
                        kVar.peekFully(uVar.f70c, 0, iMin, false);
                        int i12 = uVar.f68a;
                        int i13 = uVar.f69b;
                        int i14 = i13 - 188;
                        while (true) {
                            if (i14 < i12) {
                                j10 = -9223372036854775807L;
                                break;
                            }
                            byte[] bArr = uVar.f70c;
                            int i15 = -4;
                            int i16 = 0;
                            while (true) {
                                if (i15 > 4) {
                                    break;
                                }
                                int i17 = (i15 * MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION) + i14;
                                if (i17 < i12 || i17 >= i13 || bArr[i17] != 71) {
                                    i16 = 0;
                                } else {
                                    i16++;
                                    if (i16 == 5) {
                                        long jI = S3.b.I(uVar, i14, i11);
                                        if (jI != -9223372036854775807L) {
                                            j10 = jI;
                                            break;
                                        }
                                    }
                                }
                                i15++;
                            }
                            i14--;
                        }
                        c4337w.f36855h = j10;
                        c4337w.f36853f = true;
                        return 0;
                    }
                    qVar.f6876a = j13;
                } else {
                    if (c4337w.f36855h == -9223372036854775807L) {
                        c4337w.a((R0.k) oVar);
                        return 0;
                    }
                    if (c4337w.f36852e) {
                        long j14 = c4337w.f36854g;
                        if (j14 == -9223372036854775807L) {
                            c4337w.a((R0.k) oVar);
                            return 0;
                        }
                        A0.y yVar = c4337w.f36849b;
                        long jB = yVar.b(c4337w.f36855h) - yVar.b(j14);
                        c4337w.f36856i = jB;
                        if (jB < 0) {
                            StringBuilder sb2 = new StringBuilder(65);
                            sb2.append("Invalid duration: ");
                            sb2.append(jB);
                            sb2.append(". Using TIME_UNSET instead.");
                            Log.w("TsDurationReader", sb2.toString());
                            c4337w.f36856i = -9223372036854775807L;
                        }
                        c4337w.a((R0.k) oVar);
                        return 0;
                    }
                    R0.k kVar2 = (R0.k) oVar;
                    int iMin2 = (int) Math.min(112800, kVar2.f6868c);
                    long j15 = 0;
                    if (kVar2.f6869d == j15) {
                        uVar.v(iMin2);
                        kVar2.f6871f = 0;
                        kVar2.peekFully(uVar.f70c, 0, iMin2, false);
                        int i18 = uVar.f68a;
                        int i19 = uVar.f69b;
                        while (true) {
                            if (i18 >= i19) {
                                j9 = -9223372036854775807L;
                                break;
                            }
                            if (uVar.f70c[i18] == 71) {
                                long jI2 = S3.b.I(uVar, i18, i11);
                                if (jI2 != -9223372036854775807L) {
                                    j9 = jI2;
                                    break;
                                }
                            }
                            i18++;
                        }
                        c4337w.f36854g = j9;
                        c4337w.f36852e = true;
                        return 0;
                    }
                    qVar.f6876a = j15;
                }
                return 1;
            }
            if (this.f36619o) {
                i7 = i10;
                j = j11;
            } else {
                this.f36619o = true;
                long j16 = c4337w.f36856i;
                if (j16 != -9223372036854775807L) {
                    int i20 = this.f36623s;
                    Rb.c cVar = new Rb.c(13);
                    int i21 = this.f36608b;
                    A0.y yVar2 = c4337w.f36849b;
                    A0.x xVar = new A0.x();
                    xVar.f74a = i20;
                    xVar.f76c = yVar2;
                    xVar.f75b = i21;
                    xVar.f77d = new A0.u();
                    i7 = i10;
                    j = j11;
                    T0.a aVar = new T0.a(cVar, xVar, j16, j16 + 1, 0L, j11, 188L, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PARAMS);
                    this.k = aVar;
                    this.f36616l.h(aVar.f7409a);
                } else {
                    i7 = i10;
                    j = j11;
                    this.f36616l.h(new R0.r(j16));
                }
            }
            if (this.f36620p) {
                z3 = false;
                this.f36620p = false;
                seek(0L, 0L);
                if (((R0.k) oVar).f6869d != 0) {
                    qVar.f6876a = 0L;
                    return 1;
                }
            } else {
                z3 = false;
            }
            r32 = 1;
            r32 = 1;
            T0.a aVar2 = this.k;
            r22 = z3;
            if (aVar2 != null) {
                r22 = z3;
                if (aVar2.f7411c != null) {
                    return aVar2.b((R0.k) oVar, qVar);
                }
            }
        } else {
            r32 = 1;
            i7 = i10;
            r22 = 0;
            j = j11;
        }
        A0.u uVar2 = this.f36610d;
        byte[] bArr2 = uVar2.f70c;
        if (9400 - uVar2.f68a < 188) {
            int iA = uVar2.a();
            if (iA > 0) {
                System.arraycopy(bArr2, uVar2.f68a, bArr2, r22, iA);
            }
            uVar2.w(bArr2, iA);
        }
        while (uVar2.a() < 188) {
            int i22 = uVar2.f69b;
            int i23 = ((R0.k) oVar).read(bArr2, i22, 9400 - i22);
            if (i23 == -1) {
                return -1;
            }
            uVar2.x(i22 + i23);
        }
        int i24 = uVar2.f68a;
        int i25 = uVar2.f69b;
        byte[] bArr3 = uVar2.f70c;
        int i26 = i24;
        while (i26 < i25 && bArr3[i26] != 71) {
            i26++;
        }
        uVar2.y(i26);
        int i27 = i26 + MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION;
        if (i27 > i25) {
            int i28 = (i26 - i24) + this.f36622r;
            this.f36622r = i28;
            i9 = i7;
            if (i9 == 2 && i28 > 376) {
                throw H.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            i9 = i7;
            this.f36622r = r22;
        }
        int i29 = uVar2.f69b;
        if (i27 > i29) {
            return r22;
        }
        int iD = uVar2.d();
        if ((8388608 & iD) != 0) {
            uVar2.y(i27);
            return r22;
        }
        ?? r13 = (4194304 & iD) != 0 ? r32 : r22;
        int i30 = (2096896 & iD) >> 8;
        ?? r10 = (iD & 32) != 0 ? r32 : r22;
        ?? r82 = (iD & 16) != 0 ? (InterfaceC4314F) this.f36613g.get(i30) : 0;
        if (r82 == 0) {
            uVar2.y(i27);
            return r22;
        }
        if (i9 != 2) {
            int i31 = iD & 15;
            SparseIntArray sparseIntArray = this.f36611e;
            int i32 = sparseIntArray.get(i30, i31 - 1);
            sparseIntArray.put(i30, i31);
            if (i32 == i31) {
                uVar2.y(i27);
                return r22;
            }
            if (i31 != ((i32 + r32) & 15)) {
                r82.seek();
            }
        }
        if (r10 != 0) {
            int iO = uVar2.o();
            r13 = (r13 == true ? 1 : 0) | ((uVar2.o() & 64) != 0 ? 2 : r22);
            uVar2.z(iO - r32);
        }
        boolean z11 = this.f36618n;
        if (i9 == 2 || z11 || !this.f36615i.get(i30, r22)) {
            uVar2.x(i27);
            r82.a(r13, uVar2);
            uVar2.x(i29);
        }
        if (i9 != 2 && !z11 && this.f36618n && j != -1) {
            this.f36620p = r32;
        }
        uVar2.y(i27);
        return r22;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r2 = r2 + 1;
     */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(R0.o r7) throws java.io.EOFException, java.io.InterruptedIOException {
        /*
            r6 = this;
            A0.u r0 = r6.f36610d
            byte[] r0 = r0.f70c
            R0.k r7 = (R0.k) r7
            r1 = 0
            r2 = 940(0x3ac, float:1.317E-42)
            r7.peekFully(r0, r1, r2, r1)
            r2 = r1
        Ld:
            r3 = 188(0xbc, float:2.63E-43)
            if (r2 >= r3) goto L29
            r3 = r1
        L12:
            r4 = 5
            if (r3 >= r4) goto L24
            int r4 = r3 * 188
            int r4 = r4 + r2
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L21
            int r2 = r2 + 1
            goto Ld
        L21:
            int r3 = r3 + 1
            goto L12
        L24:
            r7.skipFully(r2)
            r7 = 1
            return r7
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C4311C.c(R0.o):boolean");
    }

    @Override // R0.n
    public final void d(K k) {
        this.f36616l = k;
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        T0.a aVar;
        long j10;
        A0.b.g(this.f36607a != 2);
        List list = this.f36609c;
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            A0.y yVar = (A0.y) list.get(i7);
            synchronized (yVar) {
                j10 = yVar.f79b;
            }
            boolean z3 = j10 == -9223372036854775807L;
            if (!z3) {
                long jC = yVar.c();
                z3 = (jC == -9223372036854775807L || jC == 0 || jC == j9) ? false : true;
            }
            if (z3) {
                yVar.d(j9);
            }
        }
        if (j9 != 0 && (aVar = this.k) != null) {
            aVar.d(j9);
        }
        this.f36610d.v(0);
        this.f36611e.clear();
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f36613g;
            if (i9 >= sparseArray.size()) {
                this.f36622r = 0;
                return;
            } else {
                ((InterfaceC4314F) sparseArray.valueAt(i9)).seek();
                i9++;
            }
        }
    }
}
