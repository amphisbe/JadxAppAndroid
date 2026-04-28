package g6;

import com.yy.mobile.rollingtextview.CharOrder;
import m.AbstractC3879d;

/* JADX INFO: renamed from: g6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3516b extends P4.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f32328c;

    public C3516b(char c5) {
        this.f32328c = c5;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        char c5 = this.f32328c;
        for (int i7 = 0; i7 < 4; i7++) {
            cArr[5 - i7] = CharOrder.Hex.charAt(c5 & 15);
            c5 = (char) (c5 >> 4);
        }
        String strCopyValueOf = String.copyValueOf(cArr);
        return AbstractC3879d.l(AbstractC3879d.g(18, strCopyValueOf), "CharMatcher.is('", strCopyValueOf, "')");
    }
}
