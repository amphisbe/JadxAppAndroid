package K4;

import android.widget.TextView;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f4701a = new f();

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059 A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #1 {all -> 0x00c4, blocks: (B:5:0x000a, B:8:0x0010, B:20:0x0034, B:22:0x003d, B:32:0x0059, B:42:0x0075, B:52:0x0090, B:66:0x00bd, B:50:0x008a, B:40:0x006f, B:30:0x0053, B:18:0x002e, B:25:0x0048, B:45:0x0080, B:55:0x009a, B:58:0x00a4, B:60:0x00aa, B:63:0x00b1, B:12:0x001c, B:15:0x0026, B:35:0x0064), top: B:78:0x000a, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075 A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #1 {all -> 0x00c4, blocks: (B:5:0x000a, B:8:0x0010, B:20:0x0034, B:22:0x003d, B:32:0x0059, B:42:0x0075, B:52:0x0090, B:66:0x00bd, B:50:0x008a, B:40:0x006f, B:30:0x0053, B:18:0x002e, B:25:0x0048, B:45:0x0080, B:55:0x009a, B:58:0x00a4, B:60:0x00aa, B:63:0x00b1, B:12:0x001c, B:15:0x0026, B:35:0x0064), top: B:78:0x000a, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090 A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #1 {all -> 0x00c4, blocks: (B:5:0x000a, B:8:0x0010, B:20:0x0034, B:22:0x003d, B:32:0x0059, B:42:0x0075, B:52:0x0090, B:66:0x00bd, B:50:0x008a, B:40:0x006f, B:30:0x0053, B:18:0x002e, B:25:0x0048, B:45:0x0080, B:55:0x009a, B:58:0x00a4, B:60:0x00aa, B:63:0x00b1, B:12:0x001c, B:15:0x0026, B:35:0x0064), top: B:78:0x000a, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean b(android.view.View r7) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: K4.f.b(android.view.View):boolean");
    }

    public final boolean a(TextView textView) {
        int i7;
        if (Y4.a.b(this)) {
            return false;
        }
        try {
            String input = g.i(textView);
            Intrinsics.checkNotNullParameter("\\s", "pattern");
            Pattern nativePattern = Pattern.compile("\\s");
            Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
            Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter("", "replacement");
            String strReplaceAll = nativePattern.matcher(input).replaceAll("");
            Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
            int length = strReplaceAll.length();
            if (length >= 12 && length <= 19) {
                int i9 = length - 1;
                if (i9 >= 0) {
                    boolean z3 = false;
                    i7 = 0;
                    while (true) {
                        int i10 = i9 - 1;
                        char cCharAt = strReplaceAll.charAt(i9);
                        if (!Character.isDigit(cCharAt)) {
                            return false;
                        }
                        int iDigit = Character.digit((int) cCharAt, 10);
                        if (iDigit < 0) {
                            throw new IllegalArgumentException("Char " + cCharAt + " is not a decimal digit");
                        }
                        if (z3 && (iDigit = iDigit * 2) > 9) {
                            iDigit = (iDigit % 10) + 1;
                        }
                        i7 += iDigit;
                        z3 = !z3;
                        if (i10 < 0) {
                            break;
                        }
                        i9 = i10;
                    }
                } else {
                    i7 = 0;
                }
                return i7 % 10 == 0;
            }
            return false;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return false;
        }
    }
}
