package Pb;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;

/* JADX INFO: loaded from: classes4.dex */
public final class U {
    public static T a(J j, byte[] bArr, int i7, int i9) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        long length = bArr.length;
        long j9 = i7;
        long j10 = i9;
        byte[] bArr2 = Qb.c.f6778a;
        if ((j9 | j10) < 0 || j9 > length || length - j9 < j10) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return new T(j, bArr, i9, i7);
    }

    public static T b(String str, J j) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Charset charset = AbstractC3930a.f34522a;
        if (j != null) {
            Pattern pattern = J.f6422d;
            Charset charsetA = j.a(null);
            if (charsetA == null) {
                j = I.b(j + "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return a(j, bytes, 0, bytes.length);
    }

    public static T c(U u10, J j, byte[] content, int i7, int i9) {
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        int length = content.length;
        u10.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return a(j, content, i7, length);
    }

    public static /* synthetic */ T d(U u10, byte[] bArr, J j, int i7, int i9) {
        if ((i9 & 1) != 0) {
            j = null;
        }
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        int length = bArr.length;
        u10.getClass();
        return a(j, bArr, i7, length);
    }
}
