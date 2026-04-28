package dc;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class G extends C3340k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient byte[][] f31197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int[] f31198f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(byte[][] segments, int[] directory) {
        super(C3340k.f31224d.f31225a);
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.f31197e = segments;
        this.f31198f = directory;
    }

    private final Object writeReplace() {
        C3340k c3340kU = u();
        Intrinsics.checkNotNull(c3340kU, "null cannot be cast to non-null type java.lang.Object");
        return c3340kU;
    }

    @Override // dc.C3340k
    public final String a() {
        throw null;
    }

    @Override // dc.C3340k
    public final C3340k c(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        byte[][] bArr = this.f31197e;
        int length = bArr.length;
        int i7 = 0;
        int i9 = 0;
        while (i7 < length) {
            int[] iArr = this.f31198f;
            int i10 = iArr[length + i7];
            int i11 = iArr[i7];
            messageDigest.update(bArr[i7], i10, i11 - i9);
            i7++;
            i9 = i11;
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new C3340k(bArrDigest);
    }

    @Override // dc.C3340k
    public final int d() {
        return this.f31198f[this.f31197e.length - 1];
    }

    @Override // dc.C3340k
    public final String e() {
        return u().e();
    }

    @Override // dc.C3340k
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3340k) {
            C3340k c3340k = (C3340k) obj;
            if (c3340k.d() == d() && n(0, c3340k, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // dc.C3340k
    public final int f(int i7, byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return u().f(i7, other);
    }

    @Override // dc.C3340k
    public final byte[] h() {
        return t();
    }

    @Override // dc.C3340k
    public final int hashCode() {
        int i7 = this.f31226b;
        if (i7 != 0) {
            return i7;
        }
        byte[][] bArr = this.f31197e;
        int length = bArr.length;
        int i9 = 0;
        int i10 = 1;
        int i11 = 0;
        while (i9 < length) {
            int[] iArr = this.f31198f;
            int i12 = iArr[length + i9];
            int i13 = iArr[i9];
            byte[] bArr2 = bArr[i9];
            int i14 = (i13 - i11) + i12;
            while (i12 < i14) {
                i10 = (i10 * 31) + bArr2[i12];
                i12++;
            }
            i9++;
            i11 = i13;
        }
        this.f31226b = i10;
        return i10;
    }

    @Override // dc.C3340k
    public final byte i(int i7) {
        byte[][] bArr = this.f31197e;
        int length = bArr.length - 1;
        int[] iArr = this.f31198f;
        P4.f.i(iArr[length], i7, 1L);
        int iA = ec.d.a(this, i7);
        return bArr[iA][(i7 - (iA == 0 ? 0 : iArr[iA - 1])) + iArr[bArr.length + iA]];
    }

    @Override // dc.C3340k
    public final int j(int i7, byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return u().j(i7, other);
    }

    @Override // dc.C3340k
    public final boolean m(int i7, int i9, int i10, byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i7 < 0 || i7 > d() - i10 || i9 < 0 || i9 > other.length - i10) {
            return false;
        }
        int i11 = i10 + i7;
        int iA = ec.d.a(this, i7);
        while (i7 < i11) {
            int[] iArr = this.f31198f;
            int i12 = iA == 0 ? 0 : iArr[iA - 1];
            int i13 = iArr[iA] - i12;
            byte[][] bArr = this.f31197e;
            int i14 = iArr[bArr.length + iA];
            int iMin = Math.min(i11, i13 + i12) - i7;
            if (!P4.f.h(bArr[iA], (i7 - i12) + i14, i9, other, iMin)) {
                return false;
            }
            i9 += iMin;
            i7 += iMin;
            iA++;
        }
        return true;
    }

    @Override // dc.C3340k
    public final boolean n(int i7, C3340k other, int i9) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i7 < 0 || i7 > d() - i9) {
            return false;
        }
        int i10 = i9 + i7;
        int iA = ec.d.a(this, i7);
        int i11 = 0;
        while (i7 < i10) {
            int[] iArr = this.f31198f;
            int i12 = iA == 0 ? 0 : iArr[iA - 1];
            int i13 = iArr[iA] - i12;
            byte[][] bArr = this.f31197e;
            int i14 = iArr[bArr.length + iA];
            int iMin = Math.min(i10, i13 + i12) - i7;
            if (!other.m(i11, (i7 - i12) + i14, iMin, bArr[iA])) {
                return false;
            }
            i11 += iMin;
            i7 += iMin;
            iA++;
        }
        return true;
    }

    @Override // dc.C3340k
    public final C3340k o(int i7, int i9) {
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (i9 == -1234567890) {
            i9 = d();
        }
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC4549a.e(i7, "beginIndex=", " < 0").toString());
        }
        if (i9 > d()) {
            StringBuilder sbQ = AbstractC3879d.q(i9, "endIndex=", " > length(");
            sbQ.append(d());
            sbQ.append(')');
            throw new IllegalArgumentException(sbQ.toString().toString());
        }
        int i10 = i9 - i7;
        if (i10 < 0) {
            throw new IllegalArgumentException(Z1.a.e(i9, i7, "endIndex=", " < beginIndex=").toString());
        }
        if (i7 == 0 && i9 == d()) {
            return this;
        }
        if (i7 == i9) {
            return C3340k.f31224d;
        }
        int iA = ec.d.a(this, i7);
        int iA2 = ec.d.a(this, i9 - 1);
        byte[][] bArr = this.f31197e;
        byte[][] bArr2 = (byte[][]) Yb.d.N(bArr, iA, iA2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f31198f;
        if (iA <= iA2) {
            int i11 = iA;
            int i12 = 0;
            while (true) {
                iArr[i12] = Math.min(iArr2[i11] - i7, i10);
                int i13 = i12 + 1;
                iArr[i12 + bArr2.length] = iArr2[bArr.length + i11];
                if (i11 == iA2) {
                    break;
                }
                i11++;
                i12 = i13;
            }
        }
        int i14 = iA != 0 ? iArr2[iA - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i7 - i14) + iArr[length];
        return new G(bArr2, iArr);
    }

    @Override // dc.C3340k
    public final C3340k q() {
        return u().q();
    }

    @Override // dc.C3340k
    public final void s(C3337h buffer, int i7) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int iA = ec.d.a(this, 0);
        int i9 = 0;
        while (i9 < i7) {
            int[] iArr = this.f31198f;
            int i10 = iA == 0 ? 0 : iArr[iA - 1];
            int i11 = iArr[iA] - i10;
            byte[][] bArr = this.f31197e;
            int i12 = iArr[bArr.length + iA];
            int iMin = Math.min(i7, i11 + i10) - i9;
            int i13 = (i9 - i10) + i12;
            E e2 = new E(bArr[iA], i13, i13 + iMin, true);
            E e10 = buffer.f31222a;
            if (e10 == null) {
                e2.f31193g = e2;
                e2.f31192f = e2;
                buffer.f31222a = e2;
            } else {
                Intrinsics.checkNotNull(e10);
                E e11 = e10.f31193g;
                Intrinsics.checkNotNull(e11);
                e11.b(e2);
            }
            i9 += iMin;
            iA++;
        }
        buffer.f31223b += (long) i7;
    }

    public final byte[] t() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.f31197e;
        int length = bArr2.length;
        int i7 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i7 < length) {
            int[] iArr = this.f31198f;
            int i11 = iArr[length + i7];
            int i12 = iArr[i7];
            int i13 = i12 - i9;
            Yb.d.K(bArr2[i7], i10, i11, bArr, i11 + i13);
            i10 += i13;
            i7++;
            i9 = i12;
        }
        return bArr;
    }

    @Override // dc.C3340k
    public final String toString() {
        return u().toString();
    }

    public final C3340k u() {
        return new C3340k(t());
    }
}
