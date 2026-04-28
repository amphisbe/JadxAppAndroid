package P4;

import Yb.l;
import android.text.TextUtils;
import com.facebook.v;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f6351a = new g();

    public static final int a(int[] iArr) {
        if (iArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int i7 = iArr[0];
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i9 = 1;
        int length = iArr.length - 1;
        if (1 <= length) {
            while (true) {
                i7 *= iArr[i9];
                if (i9 == length) {
                    break;
                }
                i9++;
            }
        }
        return i7;
    }

    public static final File b() {
        if (Y4.a.b(g.class)) {
            return null;
        }
        try {
            File file = new File(v.a().getFilesDir(), "facebook_ml/");
            if (!file.exists()) {
                if (!file.mkdirs()) {
                    return null;
                }
            }
            return file;
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
            return null;
        }
    }

    public String c(String str) {
        List listX;
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(str, "str");
            int length = str.length() - 1;
            int i7 = 0;
            boolean z3 = false;
            while (i7 <= length) {
                boolean z7 = Intrinsics.compare((int) str.charAt(!z3 ? i7 : length), 32) <= 0;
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
            String input = str.subSequence(i7, length + 1).toString();
            Intrinsics.checkNotNullParameter("\\s+", "pattern");
            Pattern nativePattern = Pattern.compile("\\s+");
            Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
            Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
            Intrinsics.checkNotNullParameter(input, "input");
            u.b0(0);
            Matcher matcher = nativePattern.matcher(input);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(input.subSequence(iEnd, input.length()).toString());
                listX = arrayList;
            } else {
                listX = l.X(input.toString());
            }
            Object[] array = listX.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String strJoin = TextUtils.join(" ", (String[]) array);
            Intrinsics.checkNotNullExpressionValue(strJoin, "join(\" \", strArray)");
            return strJoin;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public int[] d(String texts) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(texts, "texts");
            int[] iArr = new int[128];
            String strC = c(texts);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(\"UTF-8\")");
            if (strC == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = strC.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                if (i7 < bytes.length) {
                    iArr[i7] = bytes[i7] & 255;
                } else {
                    iArr[i7] = 0;
                }
                if (i9 >= 128) {
                    return iArr;
                }
                i7 = i9;
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }
}
