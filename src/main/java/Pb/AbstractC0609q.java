package Pb;

import com.mbridge.msdk.MBridgeConstans;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: renamed from: Pb.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0609q {
    public static int a(int i7, int i9, String str, boolean z3) {
        while (i7 < i9) {
            char cCharAt = str.charAt(i7);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z3)) {
                return i7;
            }
            i7++;
        }
        return i9;
    }

    public static boolean b(String str, String str2) {
        if (Intrinsics.areEqual(str, str2)) {
            return true;
        }
        if (mb.u.H(str, str2, false) && str.charAt((str.length() - str2.length()) - 1) == '.') {
            byte[] bArr = Qb.c.f6778a;
            Intrinsics.checkNotNullParameter(str, "<this>");
            if (!Qb.c.f6783f.b(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v3 */
    public static r c(String setCookie, F url) {
        long j;
        String str;
        String str2;
        int i7;
        int i9 = 1;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(setCookie, "setCookie");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(setCookie, "setCookie");
        byte[] bArr = Qb.c.f6778a;
        char c5 = ';';
        int iF = Qb.c.f(setCookie, 0, setCookie.length(), ';');
        char c8 = '=';
        int iF2 = Qb.c.f(setCookie, 0, iF, '=');
        if (iF2 != iF) {
            String strY = Qb.c.y(0, iF2, setCookie);
            if (strY.length() != 0 && Qb.c.l(strY) == -1) {
                String strY2 = Qb.c.y(iF2 + 1, iF, setCookie);
                if (Qb.c.l(strY2) == -1) {
                    int i10 = iF + 1;
                    int length = setCookie.length();
                    boolean z3 = false;
                    boolean z7 = false;
                    boolean z10 = 0;
                    boolean z11 = true;
                    long j9 = -1;
                    long jD = 253402300799999L;
                    String str3 = null;
                    String str4 = null;
                    while (i10 < length) {
                        int iF3 = Qb.c.f(setCookie, i10, length, c5);
                        int iF4 = Qb.c.f(setCookie, i10, iF3, c8);
                        String strY3 = Qb.c.y(i10, iF4, setCookie);
                        String input = iF4 < iF3 ? Qb.c.y(iF4 + i9, iF3, setCookie) : "";
                        if (mb.u.J(strY3, "expires")) {
                            try {
                                jD = d(input.length(), input);
                                i7 = i9;
                                z10 = i7;
                            } catch (NumberFormatException | IllegalArgumentException unused) {
                                i7 = 1;
                            }
                        } else if (mb.u.J(strY3, "max-age")) {
                            try {
                                j9 = Long.parseLong(input);
                                if (j9 <= 0) {
                                    j9 = Long.MIN_VALUE;
                                }
                            } catch (NumberFormatException e2) {
                                Pattern patternM = com.mbridge.msdk.video.bt.component.e.m("-?\\d+", "pattern", "-?\\d+", "compile(...)", "nativePattern");
                                Intrinsics.checkNotNullParameter(input, "input");
                                if (!patternM.matcher(input).matches()) {
                                    throw e2;
                                }
                                j9 = mb.u.g0(input, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                            }
                            i7 = 1;
                            z10 = 1;
                        } else if (!mb.u.J(strY3, "domain")) {
                            if (mb.u.J(strY3, MBridgeConstans.DYNAMIC_VIEW_WX_PATH)) {
                                str3 = input;
                            } else if (mb.u.J(strY3, "secure")) {
                                i7 = 1;
                                z3 = true;
                            } else if (mb.u.J(strY3, "httponly")) {
                                i7 = 1;
                                z7 = true;
                            }
                            i7 = 1;
                        } else {
                            if (mb.u.H(input, ".", false)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            String strB = Qb.a.b(mb.u.X(input, "."));
                            if (strB == null) {
                                throw new IllegalArgumentException();
                            }
                            str4 = strB;
                            i7 = 1;
                            z11 = false;
                        }
                        i10 = iF3 + 1;
                        i9 = i7;
                        c5 = ';';
                        c8 = '=';
                        z10 = z10;
                    }
                    if (j9 == Long.MIN_VALUE) {
                        j = Long.MIN_VALUE;
                    } else if (j9 != -1) {
                        long j10 = jCurrentTimeMillis + (j9 <= 9223372036854775L ? ((long) 1000) * j9 : Long.MAX_VALUE);
                        j = (j10 < jCurrentTimeMillis || j10 > 253402300799999L) ? 253402300799999L : j10;
                    } else {
                        j = jD;
                    }
                    String str5 = url.f6416d;
                    if (str4 == null) {
                        str = str5;
                    } else if (b(str5, str4)) {
                        str = str4;
                    }
                    if (str5.length() == str.length() || PublicSuffixDatabase.f35672g.a(str) != null) {
                        String strSubstring = "/";
                        if (str3 == null || !mb.u.g0(str3, "/", false)) {
                            String strB2 = url.b();
                            int iS = mb.u.S(strB2, '/', 0, 6);
                            if (iS != 0) {
                                strSubstring = strB2.substring(0, iS);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            }
                            str2 = strSubstring;
                        } else {
                            str2 = str3;
                        }
                        return new r(strY, strY2, j, str, str2, z3, z7, z10, z11);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long d(int r14, java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Pb.AbstractC0609q.d(int, java.lang.String):long");
    }
}
