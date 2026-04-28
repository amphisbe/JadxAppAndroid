package L;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f5004a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static char[] f5005b = new char[24];

    public static void a(StringBuilder sb2, Object obj) {
        int iLastIndexOf;
        if (obj == null) {
            sb2.append("null");
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(iLastIndexOf + 1);
        }
        sb2.append(simpleName);
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    public static void b(String str, boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void c(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void d(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void e(long j, PrintWriter printWriter) {
        synchronized (f5004a) {
            printWriter.print(new String(f5005b, 0, f(j)));
        }
    }

    public static int f(long j) {
        char c5;
        int i7;
        int i9;
        int i10;
        int i11;
        if (f5005b.length < 0) {
            f5005b = new char[0];
        }
        char[] cArr = f5005b;
        if (j == 0) {
            cArr[0] = '0';
            return 1;
        }
        if (j > 0) {
            c5 = '+';
        } else {
            j = -j;
            c5 = '-';
        }
        int i12 = (int) (j % 1000);
        int iFloor = (int) Math.floor(j / 1000);
        if (iFloor > 86400) {
            i7 = iFloor / 86400;
            iFloor -= 86400 * i7;
        } else {
            i7 = 0;
        }
        if (iFloor > 3600) {
            i9 = iFloor / 3600;
            iFloor -= i9 * 3600;
        } else {
            i9 = 0;
        }
        if (iFloor > 60) {
            int i13 = iFloor / 60;
            i10 = iFloor - (i13 * 60);
            i11 = i13;
        } else {
            i10 = iFloor;
            i11 = 0;
        }
        cArr[0] = c5;
        int iG = g(cArr, i7, 'd', 1, false, 0);
        int iG2 = g(cArr, i9, 'h', iG, iG != 1, 0);
        int iG3 = g(cArr, i11, 'm', iG2, iG2 != 1, 0);
        int iG4 = g(cArr, i12, 'm', g(cArr, i10, 's', iG3, iG3 != 1, 0), true, 0);
        cArr[iG4] = 's';
        return iG4 + 1;
    }

    public static int g(char[] cArr, int i7, char c5, int i9, boolean z3, int i10) {
        int i11;
        if (!z3 && i7 <= 0) {
            return i9;
        }
        if ((!z3 || i10 < 3) && i7 <= 99) {
            i11 = i9;
        } else {
            int i12 = i7 / 100;
            cArr[i9] = (char) (i12 + 48);
            i11 = i9 + 1;
            i7 -= i12 * 100;
        }
        if ((z3 && i10 >= 2) || i7 > 9 || i9 != i11) {
            int i13 = i7 / 10;
            cArr[i11] = (char) (i13 + 48);
            i11++;
            i7 -= i13 * 10;
        }
        cArr[i11] = (char) (i7 + 48);
        cArr[i11 + 1] = c5;
        return i11 + 2;
    }
}
