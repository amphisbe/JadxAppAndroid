package l7;

/* JADX INFO: renamed from: l7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3850b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3849a f34159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f34160b;

    public C3850b(C3849a c3849a, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f34159a = c3849a;
        int length = iArr.length;
        int i7 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f34160b = iArr;
            return;
        }
        while (i7 < length && iArr[i7] == 0) {
            i7++;
        }
        if (i7 == length) {
            this.f34160b = new int[]{0};
            return;
        }
        int i9 = length - i7;
        int[] iArr2 = new int[i9];
        this.f34160b = iArr2;
        System.arraycopy(iArr, i7, iArr2, 0, i9);
    }

    public final C3850b a(C3850b c3850b) {
        C3849a c3849a = c3850b.f34159a;
        C3849a c3849a2 = this.f34159a;
        if (!c3849a2.equals(c3849a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        int[] iArr = this.f34160b;
        if (iArr[0] == 0) {
            return c3850b;
        }
        int[] iArr2 = c3850b.f34160b;
        if (iArr2[0] == 0) {
            return this;
        }
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i7 = length; i7 < iArr.length; i7++) {
            iArr3[i7] = iArr2[i7 - length] ^ iArr[i7];
        }
        return new C3850b(c3849a2, iArr3);
    }

    public final int b() {
        return this.f34160b.length - 1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(b() * 8);
        for (int iB = b(); iB >= 0; iB--) {
            int[] iArr = this.f34160b;
            int i7 = iArr[(iArr.length - 1) - iB];
            if (i7 != 0) {
                if (i7 < 0) {
                    sb2.append(" - ");
                    i7 = -i7;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iB == 0 || i7 != 1) {
                    C3849a c3849a = this.f34159a;
                    if (i7 == 0) {
                        c3849a.getClass();
                        throw new IllegalArgumentException();
                    }
                    int i9 = c3849a.f34154b[i7];
                    if (i9 == 0) {
                        sb2.append('1');
                    } else if (i9 == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(i9);
                    }
                }
                if (iB != 0) {
                    if (iB == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iB);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
