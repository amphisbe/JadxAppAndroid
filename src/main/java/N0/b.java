package N0;

import h6.H;
import java.util.ArrayList;
import java.util.Arrays;
import y0.C4655q;
import y0.Y;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f5849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f5851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4655q[] f5852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5853e;

    public b(Y y10, int[] iArr) {
        C4655q[] c4655qArr;
        A0.b.g(iArr.length > 0);
        y10.getClass();
        this.f5849a = y10;
        int length = iArr.length;
        this.f5850b = length;
        this.f5852d = new C4655q[length];
        int i7 = 0;
        while (true) {
            int length2 = iArr.length;
            c4655qArr = y10.f39028b;
            if (i7 >= length2) {
                break;
            }
            this.f5852d[i7] = c4655qArr[iArr[i7]];
            i7++;
        }
        Arrays.sort(this.f5852d, new B6.a(3));
        this.f5851c = new int[this.f5850b];
        int i9 = 0;
        while (true) {
            int i10 = this.f5850b;
            if (i9 >= i10) {
                long[] jArr = new long[i10];
                return;
            }
            int[] iArr2 = this.f5851c;
            C4655q c4655q = this.f5852d[i9];
            int i11 = 0;
            while (true) {
                if (i11 >= c4655qArr.length) {
                    i11 = -1;
                    break;
                } else if (c4655q == c4655qArr[i11]) {
                    break;
                } else {
                    i11++;
                }
            }
            iArr2[i9] = i11;
            i9++;
        }
    }

    public static void a(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j9 : jArr) {
            j += j9;
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            H h9 = (H) arrayList.get(i7);
            if (h9 != null) {
                h9.a(new a(j, jArr[i7]));
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5849a == bVar.f5849a && Arrays.equals(this.f5851c, bVar.f5851c);
    }

    public final int hashCode() {
        if (this.f5853e == 0) {
            this.f5853e = Arrays.hashCode(this.f5851c) + (System.identityHashCode(this.f5849a) * 31);
        }
        return this.f5853e;
    }
}
