package mb;

import K9.AbstractC0528l;
import aa.C0708d;
import aa.C0710f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class u extends r {
    public static boolean F(CharSequence charSequence, String other, boolean z3) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (other != null) {
            if (P(charSequence, other, 0, z3, 2) < 0) {
                return false;
            }
        } else if (N(charSequence, other, 0, charSequence.length(), z3, false) < 0) {
            return false;
        }
        return true;
    }

    public static boolean G(CharSequence charSequence, char c5) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return O(charSequence, c5, 0, false, 2) >= 0;
    }

    public static boolean H(String str, String suffix, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return !z3 ? str.endsWith(suffix) : V(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static boolean I(String str, char c5) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return str.length() > 0 && AbstractC3777b.i(str.charAt(L(str)), c5, false);
    }

    public static boolean J(String str, String str2) {
        return str == null ? str2 == null : str.equalsIgnoreCase(str2);
    }

    public static final J9.j K(CharSequence charSequence, Collection collection, int i7, boolean z3) {
        Object next;
        Object next2;
        if (!z3 && collection.size() == 1) {
            String str = (String) K9.t.S0(collection);
            int iP = P(charSequence, str, i7, false, 4);
            if (iP < 0) {
                return null;
            }
            return new J9.j(Integer.valueOf(iP), str);
        }
        if (i7 < 0) {
            i7 = 0;
        }
        C0710f c0710f = new C0710f(i7, charSequence.length(), 1);
        boolean z7 = charSequence instanceof String;
        int i9 = c0710f.f9128c;
        int i10 = c0710f.f9127b;
        if (z7) {
            if ((i9 > 0 && i7 <= i10) || (i9 < 0 && i10 <= i7)) {
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        if (V(str2, 0, (String) charSequence, i7, str2.length(), z3)) {
                            break;
                        }
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (i7 == i10) {
                            break;
                        }
                        i7 += i9;
                    } else {
                        return new J9.j(Integer.valueOf(i7), str3);
                    }
                }
            }
        } else if ((i9 > 0 && i7 <= i10) || (i9 < 0 && i10 <= i7)) {
            while (true) {
                Iterator it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    String str4 = (String) next;
                    if (W(str4, 0, charSequence, i7, str4.length(), z3)) {
                        break;
                    }
                }
                String str5 = (String) next;
                if (str5 == null) {
                    if (i7 == i10) {
                        break;
                    }
                    i7 += i9;
                } else {
                    return new J9.j(Integer.valueOf(i7), str5);
                }
            }
        }
        return null;
    }

    public static int L(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int M(int i7, CharSequence charSequence, String string, boolean z3) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        return (z3 || !(charSequence instanceof String)) ? N(charSequence, string, i7, charSequence.length(), z3, false) : ((String) charSequence).indexOf(string, i7);
    }

    public static final int N(CharSequence charSequence, String str, int i7, int i9, boolean z3, boolean z7) {
        C0708d c0708d;
        if (z7) {
            int iL = L(charSequence);
            if (i7 > iL) {
                i7 = iL;
            }
            if (i9 < 0) {
                i9 = 0;
            }
            c0708d = new C0708d(i7, i9, -1);
        } else {
            if (i7 < 0) {
                i7 = 0;
            }
            int length = charSequence.length();
            if (i9 > length) {
                i9 = length;
            }
            c0708d = new C0710f(i7, i9, 1);
        }
        boolean z10 = charSequence instanceof String;
        int i10 = c0708d.f9128c;
        int i11 = c0708d.f9127b;
        int i12 = c0708d.f9126a;
        if (!z10 || str == null) {
            if ((i10 > 0 && i12 <= i11) || (i10 < 0 && i11 <= i12)) {
                while (!W(str, 0, charSequence, i12, str.length(), z3)) {
                    if (i12 != i11) {
                        i12 += i10;
                    }
                }
                return i12;
            }
        } else if ((i10 > 0 && i12 <= i11) || (i10 < 0 && i11 <= i12)) {
            while (!V(str, 0, (String) charSequence, i12, str.length(), z3)) {
                if (i12 != i11) {
                    i12 += i10;
                }
            }
            return i12;
        }
        return -1;
    }

    public static int O(CharSequence charSequence, char c5, int i7, boolean z3, int i9) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return (z3 || !(charSequence instanceof String)) ? Q(charSequence, new char[]{c5}, i7, z3) : ((String) charSequence).indexOf(c5, i7);
    }

    public static /* synthetic */ int P(CharSequence charSequence, String str, int i7, boolean z3, int i9) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            z3 = false;
        }
        return M(i7, charSequence, str, z3);
    }

    public static final int Q(CharSequence charSequence, char[] chars, int i7, boolean z3) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        if (!z3 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC0528l.C0(chars), i7);
        }
        if (i7 < 0) {
            i7 = 0;
        }
        int iL = L(charSequence);
        if (i7 > iL) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i7);
            for (char c5 : chars) {
                if (AbstractC3777b.i(c5, cCharAt, z3)) {
                    return i7;
                }
            }
            if (i7 == iL) {
                return -1;
            }
            i7++;
        }
    }

    public static boolean R(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        for (int i7 = 0; i7 < charSequence.length(); i7++) {
            if (!AbstractC3777b.r(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static int S(CharSequence charSequence, char c5, int i7, int i9) {
        if ((i9 & 2) != 0) {
            i7 = L(charSequence);
        }
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c5, i7);
        }
        char[] chars = {c5};
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(AbstractC0528l.C0(chars), i7);
        }
        int iL = L(charSequence);
        if (i7 > iL) {
            i7 = iL;
        }
        while (-1 < i7) {
            if (AbstractC3777b.i(chars[0], charSequence.charAt(i7), false)) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public static int T(CharSequence charSequence, String string, int i7, int i9) {
        if ((i9 & 2) != 0) {
            i7 = L(charSequence);
        }
        int i10 = i7;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        return !(charSequence instanceof String) ? N(charSequence, string, i10, 0, false, true) : ((String) charSequence).lastIndexOf(string, i10);
    }

    public static final void U(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        throw new NumberFormatException(com.mbridge.msdk.video.bt.component.e.f('\'', "Invalid number format: '", input));
    }

    public static boolean V(String str, int i7, String other, int i9, int i10, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return !z3 ? str.regionMatches(i7, other, i9, i10) : str.regionMatches(z3, i7, other, i9, i10);
    }

    public static final boolean W(String str, int i7, CharSequence other, int i9, int i10, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i9 < 0 || i7 < 0 || i7 > str.length() - i10 || i9 > other.length() - i10) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!AbstractC3777b.i(str.charAt(i7 + i11), other.charAt(i9 + i11), z3)) {
                return false;
            }
        }
        return true;
    }

    public static String X(String str, String prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (!(str != null ? g0(str, prefix, false) : W(str, 0, prefix, 0, prefix.length(), false))) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String Y(String str, String suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (!(str != null ? H(str, suffix, false) : W(str, str.length() - suffix.length(), suffix, 0, suffix.length(), false))) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String Z(String str, char c5, char c8) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplace = str.replace(c5, c8);
        Intrinsics.checkNotNullExpressionValue(strReplace, "replace(...)");
        return strReplace;
    }

    public static String a0(String str, String oldValue, String newValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        int iM = M(0, str, oldValue, false);
        if (iM < 0) {
            return str;
        }
        int length = oldValue.length();
        int i7 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        int i9 = 0;
        do {
            sb2.append((CharSequence) str, i9, iM);
            sb2.append(newValue);
            i9 = iM + length;
            if (iM >= str.length()) {
                break;
            }
            iM = M(iM + i7, str, oldValue, false);
        } while (iM > 0);
        sb2.append((CharSequence) str, i9, str.length());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void b0(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List c0(int i7, CharSequence charSequence, String str, boolean z3) {
        b0(i7);
        int length = 0;
        int iM = M(0, charSequence, str, z3);
        if (iM == -1 || i7 == 1) {
            return Yb.l.X(charSequence.toString());
        }
        boolean z7 = i7 > 0;
        int i9 = 10;
        if (z7 && i7 <= 10) {
            i9 = i7;
        }
        ArrayList arrayList = new ArrayList(i9);
        do {
            arrayList.add(charSequence.subSequence(length, iM).toString());
            length = str.length() + iM;
            if (z7 && arrayList.size() == i7 - 1) {
                break;
            }
            iM = M(length, charSequence, str, z3);
        } while (iM != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List d0(CharSequence charSequence, String[] delimiters, int i7, int i9) {
        boolean z3 = false;
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return c0(i7, charSequence, str, false);
            }
        }
        b0(i7);
        C3932c<C0710f> c3932c = new C3932c(charSequence, 0, i7, new s(1, Yb.d.I(delimiters), z3));
        Intrinsics.checkNotNullParameter(c3932c, "<this>");
        ArrayList arrayList = new ArrayList(K9.q.k0(new Cb.j(c3932c, 3), 10));
        for (C0710f range : c3932c) {
            Intrinsics.checkNotNullParameter(charSequence, "<this>");
            Intrinsics.checkNotNullParameter(range, "range");
            arrayList.add(charSequence.subSequence(range.f9126a, range.f9127b + 1).toString());
        }
        return arrayList;
    }

    public static List e0(String str, char[] delimiters) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        boolean z3 = false;
        if (delimiters.length == 1) {
            return c0(0, str, String.valueOf(delimiters[0]), false);
        }
        b0(0);
        C3932c<C0710f> c3932c = new C3932c(str, 0, 0, new s(0, delimiters, z3));
        Intrinsics.checkNotNullParameter(c3932c, "<this>");
        ArrayList arrayList = new ArrayList(K9.q.k0(new Cb.j(c3932c, 3), 10));
        for (C0710f range : c3932c) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(range, "range");
            arrayList.add(str.subSequence(range.f9126a, range.f9127b + 1).toString());
        }
        return arrayList;
    }

    public static boolean f0(String str, int i7, String prefix, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return !z3 ? str.startsWith(prefix, i7) : V(str, i7, prefix, 0, prefix.length(), z3);
    }

    public static boolean g0(String str, String prefix, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return !z3 ? str.startsWith(prefix) : V(str, 0, prefix, 0, prefix.length(), z3);
    }

    public static boolean h0(String str, char c5) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return str.length() > 0 && AbstractC3777b.i(str.charAt(0), c5, false);
    }

    public static String i0(String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iO = O(missingDelimiterValue, '$', 0, false, 6);
        if (iO == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(iO + 1, missingDelimiterValue.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String j0(String missingDelimiterValue, String delimiter) {
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iP = P(missingDelimiterValue, delimiter, 0, false, 6);
        if (iP == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(delimiter.length() + iP, missingDelimiterValue.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String k0(char c5, String str, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iS = S(str, c5, 0, 6);
        if (iS == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iS + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String l0(String missingDelimiterValue, String delimiter) {
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iT = T(missingDelimiterValue, delimiter, 0, 6);
        if (iT == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(delimiter.length() + iT, missingDelimiterValue.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String m0(String missingDelimiterValue, char c5) {
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iO = O(missingDelimiterValue, c5, 0, false, 6);
        if (iO == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iO);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String n0(String missingDelimiterValue, String delimiter) {
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iP = P(missingDelimiterValue, delimiter, 0, false, 6);
        if (iP == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iP);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String o0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iT = T(str, delimiter, 0, 6);
        if (iT == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iT);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String p0(String missingDelimiterValue, char c5) {
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iS = S(missingDelimiterValue, c5, 0, 6);
        if (iS == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iS);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static Integer q0(String str) {
        boolean z3;
        int i7;
        int i9;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        AbstractC3777b.g(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char cCharAt = str.charAt(0);
        int i11 = -2147483647;
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i7 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z3 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i11 = Integer.MIN_VALUE;
                z3 = true;
            }
        } else {
            z3 = false;
            i7 = 0;
        }
        int i12 = -59652323;
        while (i7 < length) {
            int iDigit = Character.digit((int) str.charAt(i7), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i10 < i12 && (i12 != -59652323 || i10 < (i12 = i11 / 10))) || (i9 = i10 * 10) < i11 + iDigit) {
                return null;
            }
            i10 = i9 - iDigit;
            i7++;
        }
        return z3 ? Integer.valueOf(i10) : Integer.valueOf(-i10);
    }

    public static Long r0(String str) {
        boolean z3;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        AbstractC3777b.g(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i7 = 0;
        char cCharAt = str.charAt(0);
        long j = -9223372036854775807L;
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            z3 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z3 = false;
                i7 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i7 = 1;
            }
        } else {
            z3 = false;
        }
        long j9 = -256204778801521550L;
        long j10 = 0;
        long j11 = -256204778801521550L;
        while (i7 < length) {
            int iDigit = Character.digit((int) str.charAt(i7), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j10 < j11) {
                if (j11 != j9) {
                    return null;
                }
                j11 = j / ((long) 10);
                if (j10 < j11) {
                    return null;
                }
            }
            long j12 = j10 * ((long) 10);
            long j13 = iDigit;
            if (j12 < j + j13) {
                return null;
            }
            j10 = j12 - j13;
            i7++;
            j9 = -256204778801521550L;
        }
        return z3 ? Long.valueOf(j10) : Long.valueOf(-j10);
    }

    public static CharSequence s0(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length() - 1;
        int i7 = 0;
        boolean z3 = false;
        while (i7 <= length) {
            boolean zR = AbstractC3777b.r(str.charAt(!z3 ? i7 : length));
            if (z3) {
                if (!zR) {
                    break;
                }
                length--;
            } else if (zR) {
                i7++;
            } else {
                z3 = true;
            }
        }
        return str.subSequence(i7, length + 1);
    }

    public static String t0(String str, char... chars) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length() - 1;
        int i7 = 0;
        boolean z3 = false;
        while (i7 <= length) {
            char cCharAt = str.charAt(!z3 ? i7 : length);
            Intrinsics.checkNotNullParameter(chars, "<this>");
            Intrinsics.checkNotNullParameter(chars, "<this>");
            int length2 = chars.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length2) {
                    i9 = -1;
                    break;
                }
                if (cCharAt == chars[i9]) {
                    break;
                }
                i9++;
            }
            boolean z7 = i9 >= 0;
            if (z3) {
                if (!z7) {
                    break;
                }
                length--;
            } else if (z7) {
                i7++;
            } else {
                z3 = true;
            }
        }
        return str.subSequence(i7, length + 1).toString();
    }
}
