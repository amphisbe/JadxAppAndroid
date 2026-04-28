package N0;

import A0.A;
import B.L;
import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import h6.C3627y;
import h6.k0;
import java.util.concurrent.atomic.AtomicReference;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class j extends L {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f5910d = new int[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k0 f5911e = new C3627y(new B6.a(4));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k0 f5912f = new C3627y(new B6.a(5));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rb.c f5913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f5914c;

    public j(Context context) {
        Rb.c cVar = new Rb.c(10);
        int i7 = e.f5868L;
        e eVar = new e(new f(context));
        this.f5913b = cVar;
        this.f5914c = new AtomicReference(eVar);
    }

    public static int D0(C4655q c4655q, String str, boolean z3) {
        if (!TextUtils.isEmpty(str) && str.equals(c4655q.f39171c)) {
            return 4;
        }
        String strH0 = H0(str);
        String strH02 = H0(c4655q.f39171c);
        if (strH02 == null || strH0 == null) {
            return (z3 && strH02 == null) ? 1 : 0;
        }
        if (strH02.startsWith(strH0) || strH0.startsWith(strH02)) {
            return 3;
        }
        int i7 = A.f7a;
        return strH02.split("-", 2)[0].equals(strH0.split("-", 2)[0]) ? 2 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList E0(y0.Y r16, int r17, int r18, boolean r19) {
        /*
            r0 = r16
            r1 = r17
            r2 = r18
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r0.f39027a
            r3.<init>(r4)
            r4 = 0
            r5 = r4
        Lf:
            int r6 = r0.f39027a
            if (r5 >= r6) goto L1d
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r3.add(r6)
            int r5 = r5 + 1
            goto Lf
        L1d:
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r5) goto La2
            if (r2 != r5) goto L26
            goto La2
        L26:
            r7 = r4
            r8 = r5
        L28:
            r9 = 1
            y0.q[] r10 = r0.f39028b
            if (r7 >= r6) goto L7e
            r10 = r10[r7]
            int r11 = r10.f39183q
            if (r11 <= 0) goto L7b
            int r12 = r10.f39184r
            if (r12 <= 0) goto L7b
            if (r19 == 0) goto L47
            if (r11 <= r12) goto L3d
            r13 = r9
            goto L3e
        L3d:
            r13 = r4
        L3e:
            if (r1 <= r2) goto L41
            goto L42
        L41:
            r9 = r4
        L42:
            if (r13 == r9) goto L47
            r9 = r1
            r13 = r2
            goto L49
        L47:
            r13 = r1
            r9 = r2
        L49:
            int r14 = r11 * r9
            int r15 = r12 * r13
            if (r14 < r15) goto L59
            android.graphics.Point r9 = new android.graphics.Point
            int r11 = A0.A.g(r15, r11)
            r9.<init>(r13, r11)
            goto L63
        L59:
            android.graphics.Point r11 = new android.graphics.Point
            int r13 = A0.A.g(r14, r12)
            r11.<init>(r13, r9)
            r9 = r11
        L63:
            int r10 = r10.f39183q
            int r11 = r10 * r12
            int r13 = r9.x
            float r13 = (float) r13
            r14 = 1065017672(0x3f7ae148, float:0.98)
            float r13 = r13 * r14
            int r13 = (int) r13
            if (r10 < r13) goto L7b
            int r9 = r9.y
            float r9 = (float) r9
            float r9 = r9 * r14
            int r9 = (int) r9
            if (r12 < r9) goto L7b
            if (r11 >= r8) goto L7b
            r8 = r11
        L7b:
            int r7 = r7 + 1
            goto L28
        L7e:
            if (r8 == r5) goto La2
            int r0 = r3.size()
            int r0 = r0 - r9
        L85:
            if (r0 < 0) goto La2
            java.lang.Object r1 = r3.get(r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r1 = r10[r1]
            int r1 = r1.b()
            r2 = -1
            if (r1 == r2) goto L9c
            if (r1 <= r8) goto L9f
        L9c:
            r3.remove(r0)
        L9f:
            int r0 = r0 + (-1)
            goto L85
        La2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: N0.j.E0(y0.Y, int, int, boolean):java.util.ArrayList");
    }

    public static boolean F0(int i7, boolean z3) {
        int i9 = i7 & 7;
        return i9 == 4 || (z3 && i9 == 3);
    }

    public static boolean G0(C4655q c4655q, String str, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18;
        if ((c4655q.f39173e & 16384) != 0 || !F0(i7, false) || (i7 & i9) == 0) {
            return false;
        }
        if (str != null && !A.a(c4655q.f39178l, str)) {
            return false;
        }
        int i19 = c4655q.f39183q;
        if (i19 != -1 && (i14 > i19 || i19 > i10)) {
            return false;
        }
        int i20 = c4655q.f39184r;
        if (i20 != -1 && (i15 > i20 || i20 > i11)) {
            return false;
        }
        float f5 = c4655q.f39185s;
        return (f5 == -1.0f || (((float) i16) <= f5 && f5 <= ((float) i12))) && (i18 = c4655q.f39176h) != -1 && i17 <= i18 && i18 <= i13;
    }

    public static String H0(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }
}
