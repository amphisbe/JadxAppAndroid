package com.kwai.network.a;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class s6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f23233a = Charset.forName("ISO-8859-1");

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f23234c = new a(false, false);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int[] f23235d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int[] f23236e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f23237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f23238b;

        static {
            int i7 = 0;
            new a(true, false);
            int[] iArr = new int[256];
            f23235d = iArr;
            f23236e = new int[256];
            Arrays.fill(iArr, -1);
            int i9 = 0;
            while (true) {
                char[] cArr = b.f23240f;
                if (i9 >= cArr.length) {
                    break;
                }
                f23235d[cArr[i9]] = i9;
                i9++;
            }
            f23235d[61] = -2;
            Arrays.fill(f23236e, -1);
            while (true) {
                char[] cArr2 = b.f23241g;
                if (i7 >= cArr2.length) {
                    f23236e[61] = -2;
                    return;
                } else {
                    f23236e[cArr2[i7]] = i7;
                    i7++;
                }
            }
        }

        public a(boolean z3, boolean z7) {
            this.f23237a = z3;
            this.f23238b = z7;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f23239e = new b(false, null, -1, true);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final char[] f23240f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final char[] f23241g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f23242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f23244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f23245d;

        static {
            new b(true, null, -1, false);
            f23240f = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
            f23241g = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};
        }

        public b(boolean z3, byte[] bArr, int i7, boolean z7) {
            this.f23244c = z3;
            this.f23242a = bArr;
            this.f23243b = i7;
            this.f23245d = z7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ba, code lost:
    
        if (r13 != 18) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.String r16) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.s6.a(java.lang.String):java.lang.String");
    }

    public static String b(String str) {
        int length;
        int i7;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("sDAkk/dS");
        b bVar = b.f23239e;
        byte[] bytes = str.getBytes();
        bVar.getClass();
        int length2 = bytes.length;
        if (bVar.f23245d) {
            length = ((length2 + 2) / 3) * 4;
        } else {
            int i9 = length2 % 3;
            length = ((length2 / 3) * 4) + (i9 == 0 ? 0 : i9 + 1);
        }
        int i10 = bVar.f23243b;
        if (i10 > 0) {
            length += ((length - 1) / i10) * bVar.f23242a.length;
        }
        byte[] bArrCopyOf = new byte[length];
        int length3 = bytes.length;
        char[] cArr = bVar.f23244c ? b.f23241g : b.f23240f;
        int i11 = (length3 / 3) * 3;
        if (i10 <= 0 || i11 <= (i7 = (i10 / 4) * 3)) {
            i7 = i11;
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int iMin = Math.min(i12 + i7, i11);
            int i14 = i13;
            for (int i15 = i12; i15 < iMin; i15 += 3) {
                int i16 = i7;
                int i17 = ((bytes[i15 + 1] & 255) << 8) | ((bytes[i15] & 255) << 16) | (bytes[i15 + 2] & 255);
                bArrCopyOf[i14] = (byte) cArr[(i17 >>> 18) & 63];
                bArrCopyOf[i14 + 1] = (byte) cArr[(i17 >>> 12) & 63];
                int i18 = i14 + 3;
                bArrCopyOf[i14 + 2] = (byte) cArr[(i17 >>> 6) & 63];
                i14 += 4;
                bArrCopyOf[i18] = (byte) cArr[i17 & 63];
                i11 = i11;
                i7 = i16;
            }
            int i19 = i7;
            int i20 = i11;
            int i21 = ((iMin - i12) / 3) * 4;
            i13 += i21;
            if (i21 == bVar.f23243b && iMin < length3) {
                byte[] bArr = bVar.f23242a;
                int length4 = bArr.length;
                int i22 = 0;
                while (i22 < length4) {
                    bArrCopyOf[i13] = bArr[i22];
                    i22++;
                    i13++;
                }
            }
            i12 = iMin;
            i11 = i20;
            i7 = i19;
        }
        if (i12 < length3) {
            int i23 = i12 + 1;
            int i24 = bytes[i12] & 255;
            int i25 = i13 + 1;
            bArrCopyOf[i13] = (byte) cArr[i24 >> 2];
            if (i23 == length3) {
                int i26 = i13 + 2;
                bArrCopyOf[i25] = (byte) cArr[(i24 << 4) & 63];
                if (bVar.f23245d) {
                    int i27 = i13 + 3;
                    bArrCopyOf[i26] = 61;
                    i13 += 4;
                    bArrCopyOf[i27] = 61;
                } else {
                    i13 = i26;
                }
            } else {
                int i28 = bytes[i23] & 255;
                bArrCopyOf[i25] = (byte) cArr[((i24 << 4) & 63) | (i28 >> 4)];
                int i29 = i13 + 3;
                bArrCopyOf[i13 + 2] = (byte) cArr[(i28 << 2) & 63];
                if (bVar.f23245d) {
                    i13 += 4;
                    bArrCopyOf[i29] = 61;
                } else {
                    i13 = i29;
                }
            }
        }
        if (i13 != length) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i13);
        }
        sb2.append(new String(bArrCopyOf, e7.f21989b));
        return sb2.toString();
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("sDAkk/dS");
    }
}
