package k7;

import java.util.Arrays;

/* JADX INFO: renamed from: k7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3783b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f33955d;

    public C3783b(int i7, int i9) {
        if (i7 <= 0 || i9 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f33952a = i7;
        this.f33953b = i9;
        int i10 = (i7 + 31) / 32;
        this.f33954c = i10;
        this.f33955d = new int[i10 * i9];
    }

    public final boolean a(int i7, int i9) {
        return ((this.f33955d[(i7 / 32) + (i9 * this.f33954c)] >>> (i7 & 31)) & 1) != 0;
    }

    public final void b(int i7, int i9) {
        int i10 = (i7 / 32) + (i9 * this.f33954c);
        int[] iArr = this.f33955d;
        iArr[i10] = (1 << (i7 & 31)) | iArr[i10];
    }

    public final void c(int i7, int i9, int i10, int i11) {
        if (i9 < 0 || i7 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i11 <= 0 || i10 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i12 = i10 + i7;
        int i13 = i11 + i9;
        if (i13 > this.f33953b || i12 > this.f33952a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i9 < i13) {
            int i14 = this.f33954c * i9;
            for (int i15 = i7; i15 < i12; i15++) {
                int i16 = (i15 / 32) + i14;
                int[] iArr = this.f33955d;
                iArr[i16] = iArr[i16] | (1 << (i15 & 31));
            }
            i9++;
        }
    }

    public final Object clone() {
        return new C3783b((int[]) this.f33955d.clone(), this.f33952a, this.f33953b, this.f33954c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3783b)) {
            return false;
        }
        C3783b c3783b = (C3783b) obj;
        return this.f33952a == c3783b.f33952a && this.f33953b == c3783b.f33953b && this.f33954c == c3783b.f33954c && Arrays.equals(this.f33955d, c3783b.f33955d);
    }

    public final int hashCode() {
        int i7 = this.f33952a;
        return Arrays.hashCode(this.f33955d) + (((((((i7 * 31) + i7) * 31) + this.f33953b) * 31) + this.f33954c) * 31);
    }

    public final String toString() {
        int i7 = this.f33952a;
        int i9 = this.f33953b;
        StringBuilder sb2 = new StringBuilder((i7 + 1) * i9);
        for (int i10 = 0; i10 < i9; i10++) {
            for (int i11 = 0; i11 < i7; i11++) {
                sb2.append(a(i11, i10) ? "X " : "  ");
            }
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public C3783b(int[] iArr, int i7, int i9, int i10) {
        this.f33952a = i7;
        this.f33953b = i9;
        this.f33954c = i10;
        this.f33955d = iArr;
    }
}
