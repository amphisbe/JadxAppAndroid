package Pb;

import aa.C0708d;
import dc.C3337h;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Pb.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0612u implements InterfaceC0594b, InterfaceC0610s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0612u f6645c = new C0612u();

    public static final C0606n c(C0612u c0612u, String str) {
        C0606n c0606n = new C0606n(str);
        C0606n.f6606d.put(str, c0606n);
        return c0606n;
    }

    public static String d(String str, int i7, int i9, String encodeSet, boolean z3, boolean z7, boolean z10, boolean z11, Charset charset, int i10) throws EOFException {
        int i11 = (i10 & 1) != 0 ? 0 : i7;
        int length = (i10 & 2) != 0 ? str.length() : i9;
        boolean z12 = (i10 & 8) != 0 ? false : z3;
        boolean z13 = (i10 & 16) != 0 ? false : z7;
        boolean z14 = (i10 & 32) != 0 ? false : z10;
        boolean z15 = (i10 & 64) == 0 ? z11 : false;
        int i12 = 128;
        Charset charset2 = (i10 & 128) != 0 ? null : charset;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
        int iCharCount = i11;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i13 = 32;
            int i14 = 43;
            int i15 = 127;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= i12 && !z15) || mb.u.G(encodeSet, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z12 || (z13 && !f(iCharCount, length, str)))) || (iCodePointAt == 43 && z14)))) {
                C3337h c3337h = new C3337h();
                c3337h.b0(i11, iCharCount, str);
                C3337h c3337h2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z12 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == i14 && z14) {
                            c3337h.c0(z12 ? "+" : "%2B");
                        } else {
                            if (iCodePointAt2 >= i13 && iCodePointAt2 != i15) {
                                if ((iCodePointAt2 < 128 || z15) && !mb.u.G(encodeSet, (char) iCodePointAt2) && (iCodePointAt2 != 37 || (z12 && (!z13 || f(iCharCount, length, str))))) {
                                    c3337h.d0(iCodePointAt2);
                                }
                            }
                            if (c3337h2 == null) {
                                c3337h2 = new C3337h();
                            }
                            if (charset2 == null || Intrinsics.areEqual(charset2, StandardCharsets.UTF_8)) {
                                c3337h2.d0(iCodePointAt2);
                            } else {
                                c3337h2.a0(str, iCharCount, Character.charCount(iCodePointAt2) + iCharCount, charset2);
                            }
                            while (!c3337h2.n()) {
                                byte b8 = c3337h2.readByte();
                                c3337h.U(37);
                                char[] cArr = F.k;
                                c3337h.U(cArr[((b8 & 255) >> 4) & 15]);
                                c3337h.U(cArr[b8 & 15]);
                            }
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i15 = 127;
                    i13 = 32;
                    i14 = 43;
                }
                return c3337h.y();
            }
            iCharCount += Character.charCount(iCodePointAt);
            i12 = 128;
        }
        String strSubstring = str.substring(i11, length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static boolean f(int i7, int i9, String str) {
        int i10 = i7 + 2;
        return i10 < i9 && str.charAt(i7) == '%' && Qb.c.q(str.charAt(i7 + 1)) != -1 && Qb.c.q(str.charAt(i10)) != -1;
    }

    public static String g(int i7, int i9, String str, int i10, boolean z3) {
        int i11;
        if ((i10 & 1) != 0) {
            i7 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        if ((i10 & 4) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iCharCount = i7;
        while (iCharCount < i9) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z3)) {
                C3337h c3337h = new C3337h();
                c3337h.b0(i7, iCharCount, str);
                while (iCharCount < i9) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i11 = iCharCount + 2) < i9) {
                        int iQ = Qb.c.q(str.charAt(iCharCount + 1));
                        int iQ2 = Qb.c.q(str.charAt(i11));
                        if (iQ == -1 || iQ2 == -1) {
                            c3337h.d0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            c3337h.U((iQ << 4) + iQ2);
                            iCharCount = Character.charCount(iCodePointAt) + i11;
                        }
                    } else if (iCodePointAt == 43 && z3) {
                        c3337h.U(32);
                        iCharCount++;
                    } else {
                        c3337h.d0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return c3337h.y();
            }
            iCharCount++;
        }
        String strSubstring = str.substring(i7, i9);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String h(String str) {
        if (mb.u.g0(str, "TLS_", false)) {
            StringBuilder sb2 = new StringBuilder("SSL_");
            String strSubstring = str.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            sb2.append(strSubstring);
            return sb2.toString();
        }
        if (!mb.u.g0(str, "SSL_", false)) {
            return str;
        }
        StringBuilder sb3 = new StringBuilder("TLS_");
        String strSubstring2 = str.substring(4);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
        sb3.append(strSubstring2);
        return sb3.toString();
    }

    public static ArrayList i(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (i7 <= str.length()) {
            int iO = mb.u.O(str, '&', i7, false, 4);
            if (iO == -1) {
                iO = str.length();
            }
            int iO2 = mb.u.O(str, '=', i7, false, 4);
            if (iO2 == -1 || iO2 > iO) {
                String strSubstring = str.substring(i7, iO);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring);
                arrayList.add(null);
            } else {
                String strSubstring2 = str.substring(i7, iO2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring2);
                String strSubstring3 = str.substring(iO2 + 1, iO);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring3);
            }
            i7 = iO + 1;
        }
        return arrayList;
    }

    public static void j(ArrayList arrayList, StringBuilder out) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        C0708d c0708dM = S3.b.M(S3.b.O(0, arrayList.size()), 2);
        int i7 = c0708dM.f9126a;
        int i9 = c0708dM.f9127b;
        int i10 = c0708dM.f9128c;
        if ((i10 <= 0 || i7 > i9) && (i10 >= 0 || i9 > i7)) {
            return;
        }
        while (true) {
            String str = (String) arrayList.get(i7);
            String str2 = (String) arrayList.get(i7 + 1);
            if (i7 > 0) {
                out.append('&');
            }
            out.append(str);
            if (str2 != null) {
                out.append('=');
                out.append(str2);
            }
            if (i7 == i9) {
                return;
            } else {
                i7 += i10;
            }
        }
    }

    @Override // Pb.InterfaceC0610s
    public void a(F url, List cookies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
    }

    @Override // Pb.InterfaceC0610s
    public List b(F url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return K9.w.f4882a;
    }

    public synchronized C0606n e(String javaName) {
        C0606n c0606n;
        try {
            Intrinsics.checkNotNullParameter(javaName, "javaName");
            LinkedHashMap linkedHashMap = C0606n.f6606d;
            c0606n = (C0606n) linkedHashMap.get(javaName);
            if (c0606n == null) {
                c0606n = (C0606n) linkedHashMap.get(h(javaName));
                if (c0606n == null) {
                    c0606n = new C0606n(javaName);
                }
                linkedHashMap.put(javaName, c0606n);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0606n;
    }
}
