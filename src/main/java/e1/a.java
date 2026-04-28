package E1;

import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static boolean a(String current, String str) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (Intrinsics.areEqual(current, str)) {
            return true;
        }
        if (current.length() != 0) {
            int i7 = 0;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                if (i7 < current.length()) {
                    char cCharAt = current.charAt(i7);
                    int i11 = i10 + 1;
                    if (i10 == 0 && cCharAt != '(') {
                        break;
                    }
                    if (cCharAt != '(') {
                        if (cCharAt == ')' && i9 - 1 == 0 && i10 != current.length() - 1) {
                            break;
                        }
                    } else {
                        i9++;
                    }
                    i7++;
                    i10 = i11;
                } else if (i9 == 0) {
                    String strSubstring = current.substring(1, current.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return Intrinsics.areEqual(u.s0(strSubstring).toString(), str);
                }
            }
        }
        return false;
    }
}
