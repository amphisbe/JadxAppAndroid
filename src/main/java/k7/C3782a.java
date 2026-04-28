package k7;

import java.util.Arrays;

/* JADX INFO: renamed from: k7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3782a implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33951b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f33950a = new int[1];

    public final void a(boolean z3) {
        c(this.f33951b + 1);
        if (z3) {
            int[] iArr = this.f33950a;
            int i7 = this.f33951b;
            int i9 = i7 / 32;
            iArr[i9] = (1 << (i7 & 31)) | iArr[i9];
        }
        this.f33951b++;
    }

    public final void b(int i7, int i9) {
        if (i9 < 0 || i9 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        c(this.f33951b + i9);
        while (i9 > 0) {
            boolean z3 = true;
            if (((i7 >> (i9 - 1)) & 1) != 1) {
                z3 = false;
            }
            a(z3);
            i9--;
        }
    }

    public final void c(int i7) {
        int[] iArr = this.f33950a;
        if (i7 > (iArr.length << 5)) {
            int[] iArr2 = new int[(i7 + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f33950a = iArr2;
        }
    }

    public final Object clone() {
        int[] iArr = (int[]) this.f33950a.clone();
        int i7 = this.f33951b;
        C3782a c3782a = new C3782a();
        c3782a.f33950a = iArr;
        c3782a.f33951b = i7;
        return c3782a;
    }

    public final boolean d(int i7) {
        return ((1 << (i7 & 31)) & this.f33950a[i7 / 32]) != 0;
    }

    public final int e() {
        return (this.f33951b + 7) / 8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3782a)) {
            return false;
        }
        C3782a c3782a = (C3782a) obj;
        return this.f33951b == c3782a.f33951b && Arrays.equals(this.f33950a, c3782a.f33950a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f33950a) + (this.f33951b * 31);
    }

    public final String toString() {
        int i7 = this.f33951b;
        StringBuilder sb2 = new StringBuilder((i7 / 8) + i7 + 1);
        for (int i9 = 0; i9 < this.f33951b; i9++) {
            if ((i9 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(d(i9) ? 'X' : '.');
        }
        return sb2.toString();
    }
}
