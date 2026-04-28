package j7;

import k7.C3782a;
import k7.C3783b;
import l7.C3849a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f33428a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(C3783b c3783b, int i7, int i9) {
        for (int i10 = 0; i10 < i9; i10 += 2) {
            int i11 = i7 - i10;
            int i12 = i11;
            while (true) {
                int i13 = i7 + i10;
                if (i12 <= i13) {
                    c3783b.b(i12, i11);
                    c3783b.b(i12, i13);
                    c3783b.b(i11, i12);
                    c3783b.b(i13, i12);
                    i12++;
                }
            }
        }
        int i14 = i7 - i9;
        c3783b.b(i14, i14);
        int i15 = i14 + 1;
        c3783b.b(i15, i14);
        c3783b.b(i14, i15);
        int i16 = i7 + i9;
        c3783b.b(i16, i14);
        c3783b.b(i16, i15);
        c3783b.b(i16, i16 - 1);
    }

    public static C3782a b(C3782a c3782a, int i7, int i9) {
        C3849a c3849a;
        int i10 = c3782a.f33951b / i9;
        if (i9 == 4) {
            c3849a = C3849a.j;
        } else if (i9 == 6) {
            c3849a = C3849a.f34151i;
        } else if (i9 == 8) {
            c3849a = C3849a.f34152l;
        } else if (i9 == 10) {
            c3849a = C3849a.f34150h;
        } else {
            if (i9 != 12) {
                throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i9)));
            }
            c3849a = C3849a.f34149g;
        }
        androidx.viewpager.widget.b bVar = new androidx.viewpager.widget.b(c3849a);
        int i11 = i7 / i9;
        int[] iArr = new int[i11];
        int i12 = c3782a.f33951b / i9;
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < i9; i15++) {
                i14 |= c3782a.d((i13 * i9) + i15) ? 1 << ((i9 - i15) - 1) : 0;
            }
            iArr[i13] = i14;
        }
        bVar.l(i11 - i10, iArr);
        C3782a c3782a2 = new C3782a();
        c3782a2.b(0, i7 % i9);
        for (int i16 = 0; i16 < i11; i16++) {
            c3782a2.b(iArr[i16], i9);
        }
        return c3782a2;
    }

    public static C3782a c(C3782a c3782a, int i7) {
        C3782a c3782a2 = new C3782a();
        int i9 = c3782a.f33951b;
        int i10 = (1 << i7) - 2;
        int i11 = 0;
        while (i11 < i9) {
            int i12 = 0;
            for (int i13 = 0; i13 < i7; i13++) {
                int i14 = i11 + i13;
                if (i14 >= i9 || c3782a.d(i14)) {
                    i12 |= 1 << ((i7 - 1) - i13);
                }
            }
            int i15 = i12 & i10;
            if (i15 == i10) {
                c3782a2.b(i15, i7);
            } else if (i15 == 0) {
                c3782a2.b(i12 | 1, i7);
            } else {
                c3782a2.b(i12, i7);
                i11 += i7;
            }
            i11--;
            i11 += i7;
        }
        return c3782a2;
    }
}
