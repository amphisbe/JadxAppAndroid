package d7;

import java.util.TimeZone;

/* JADX INFO: renamed from: d7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3323a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f31163a = TimeZone.getTimeZone("UTC");

    public static boolean a(String str, int i7, char c5) {
        return i7 < str.length() && str.charAt(i7) == c5;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Date b(java.lang.String r18, java.text.ParsePosition r19) {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.AbstractC3323a.b(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    public static int c(int i7, int i9, String str) {
        int i10;
        int i11;
        if (i7 < 0 || i9 > str.length() || i7 > i9) {
            throw new NumberFormatException(str);
        }
        if (i7 < i9) {
            i11 = i7 + 1;
            int iDigit = Character.digit(str.charAt(i7), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i7, i9));
            }
            i10 = -iDigit;
        } else {
            i10 = 0;
            i11 = i7;
        }
        while (i11 < i9) {
            int i12 = i11 + 1;
            int iDigit2 = Character.digit(str.charAt(i11), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i7, i9));
            }
            i10 = (i10 * 10) - iDigit2;
            i11 = i12;
        }
        return -i10;
    }
}
