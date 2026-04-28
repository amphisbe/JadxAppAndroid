package Pb;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f6422d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f6423e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f6426c;

    public J(String str, String str2, String[] strArr, String str3) {
        this.f6424a = str;
        this.f6425b = str2;
        this.f6426c = strArr;
    }

    public final Charset a(Charset charset) {
        String str;
        Intrinsics.checkNotNullParameter("charset", "name");
        String[] strArr = this.f6426c;
        int i7 = 0;
        int iL = I4.d.l(0, strArr.length - 1, 2);
        if (iL < 0) {
            str = null;
            break;
        }
        while (!mb.u.J(strArr[i7], "charset")) {
            if (i7 == iL) {
                str = null;
                break;
            }
            i7 += 2;
        }
        str = strArr[i7 + 1];
        if (str == null) {
            return charset;
        }
        try {
            return Charset.forName(str);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof J) && Intrinsics.areEqual(((J) obj).f6424a, this.f6424a);
    }

    public final int hashCode() {
        return this.f6424a.hashCode();
    }

    public final String toString() {
        return this.f6424a;
    }
}
