package Pb;

import dc.C3337h;
import dc.InterfaceC3339j;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 {
    public static Z a(J j, long j9, InterfaceC3339j interfaceC3339j) {
        Intrinsics.checkNotNullParameter(interfaceC3339j, "<this>");
        return new Z(j, j9, interfaceC3339j);
    }

    public static Z b(String string, J j) {
        Intrinsics.checkNotNullParameter(string, "<this>");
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
        C3337h c3337h = new C3337h();
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        c3337h.a0(string, 0, string.length(), charset);
        return a(j, c3337h.f31223b, c3337h);
    }

    public static Z c(byte[] bArr, J j) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        C3337h c3337h = new C3337h();
        c3337h.Q(bArr);
        return a(j, bArr.length, c3337h);
    }
}
