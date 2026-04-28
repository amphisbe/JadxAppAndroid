package com.mbridge.msdk.thrid.okio;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class q extends f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient byte[][] f28772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final transient int[] f28773g;

    public q(c cVar, int i7) {
        super(null);
        u.a(cVar.f28732b, 0L, i7);
        o oVar = cVar.f28731a;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i7) {
            int i12 = oVar.f28765c;
            int i13 = oVar.f28764b;
            if (i12 == i13) {
                throw new AssertionError("s.limit == s.pos");
            }
            i10 += i12 - i13;
            i11++;
            oVar = oVar.f28768f;
        }
        this.f28772f = new byte[i11][];
        this.f28773g = new int[i11 * 2];
        o oVar2 = cVar.f28731a;
        int i14 = 0;
        while (i9 < i7) {
            byte[][] bArr = this.f28772f;
            bArr[i14] = oVar2.f28763a;
            int i15 = oVar2.f28765c;
            int i16 = oVar2.f28764b;
            int i17 = (i15 - i16) + i9;
            i9 = i17 > i7 ? i7 : i17;
            int[] iArr = this.f28773g;
            iArr[i14] = i9;
            iArr[bArr.length + i14] = i16;
            oVar2.f28766d = true;
            i14++;
            oVar2 = oVar2.f28768f;
        }
    }

    private f i() {
        return new f(g());
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String a() {
        return i().a();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String b() {
        return i().b();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f c() {
        return i().c();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f d() {
        return i().d();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public int e() {
        return this.f28773g[this.f28772f.length - 1];
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.e() == e() && a(0, fVar, 0, e())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f f() {
        return i().f();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public byte[] g() {
        int[] iArr = this.f28773g;
        byte[][] bArr = this.f28772f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i7 = 0;
        int i9 = 0;
        while (i7 < length) {
            int[] iArr2 = this.f28773g;
            int i10 = iArr2[length + i7];
            int i11 = iArr2[i7];
            System.arraycopy(this.f28772f[i7], i10, bArr2, i9, i11 - i9);
            i7++;
            i9 = i11;
        }
        return bArr2;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String h() {
        return i().h();
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public int hashCode() {
        int i7 = this.f28737b;
        if (i7 != 0) {
            return i7;
        }
        int length = this.f28772f.length;
        int i9 = 0;
        int i10 = 1;
        int i11 = 0;
        while (i9 < length) {
            byte[] bArr = this.f28772f[i9];
            int[] iArr = this.f28773g;
            int i12 = iArr[length + i9];
            int i13 = iArr[i9];
            int i14 = (i13 - i11) + i12;
            while (i12 < i14) {
                i10 = (i10 * 31) + bArr[i12];
                i12++;
            }
            i9++;
            i11 = i13;
        }
        this.f28737b = i10;
        return i10;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public String toString() {
        return i().toString();
    }

    private int b(int i7) {
        int iBinarySearch = Arrays.binarySearch(this.f28773g, 0, this.f28772f.length, i7 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public f a(int i7, int i9) {
        return i().a(i7, i9);
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public byte a(int i7) {
        u.a(this.f28773g[this.f28772f.length - 1], i7, 1L);
        int iB = b(i7);
        int i9 = iB == 0 ? 0 : this.f28773g[iB - 1];
        int[] iArr = this.f28773g;
        byte[][] bArr = this.f28772f;
        return bArr[iB][(i7 - i9) + iArr[bArr.length + iB]];
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public void a(c cVar) {
        int length = this.f28772f.length;
        int i7 = 0;
        int i9 = 0;
        while (i7 < length) {
            int[] iArr = this.f28773g;
            int i10 = iArr[length + i7];
            int i11 = iArr[i7];
            o oVar = new o(this.f28772f[i7], i10, (i10 + i11) - i9, true, false);
            o oVar2 = cVar.f28731a;
            if (oVar2 == null) {
                oVar.f28769g = oVar;
                oVar.f28768f = oVar;
                cVar.f28731a = oVar;
            } else {
                oVar2.f28769g.a(oVar);
            }
            i7++;
            i9 = i11;
        }
        cVar.f28732b += (long) i9;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public boolean a(int i7, f fVar, int i9, int i10) {
        if (i7 < 0 || i7 > e() - i10) {
            return false;
        }
        int iB = b(i7);
        while (i10 > 0) {
            int i11 = iB == 0 ? 0 : this.f28773g[iB - 1];
            int iMin = Math.min(i10, ((this.f28773g[iB] - i11) + i11) - i7);
            int[] iArr = this.f28773g;
            byte[][] bArr = this.f28772f;
            if (!fVar.a(i9, bArr[iB], (i7 - i11) + iArr[bArr.length + iB], iMin)) {
                return false;
            }
            i7 += iMin;
            i9 += iMin;
            i10 -= iMin;
            iB++;
        }
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okio.f
    public boolean a(int i7, byte[] bArr, int i9, int i10) {
        if (i7 < 0 || i7 > e() - i10 || i9 < 0 || i9 > bArr.length - i10) {
            return false;
        }
        int iB = b(i7);
        while (i10 > 0) {
            int i11 = iB == 0 ? 0 : this.f28773g[iB - 1];
            int iMin = Math.min(i10, ((this.f28773g[iB] - i11) + i11) - i7);
            int[] iArr = this.f28773g;
            byte[][] bArr2 = this.f28772f;
            if (!u.a(bArr2[iB], (i7 - i11) + iArr[bArr2.length + iB], bArr, i9, iMin)) {
                return false;
            }
            i7 += iMin;
            i9 += iMin;
            i10 -= iMin;
            iB++;
        }
        return true;
    }
}
