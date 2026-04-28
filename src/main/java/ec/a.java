package ec;

import dc.C3337h;
import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f31642a;

    static {
        Intrinsics.checkNotNullParameter("0123456789abcdef", "<this>");
        byte[] bytes = "0123456789abcdef".getBytes(AbstractC3930a.f34522a);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        f31642a = bytes;
    }

    public static final String a(C3337h c3337h, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(c3337h, "<this>");
        if (j > 0) {
            long j9 = j - 1;
            if (c3337h.o(j9) == 13) {
                String strW = c3337h.w(j9, AbstractC3930a.f34522a);
                c3337h.skip(2L);
                return strW;
            }
        }
        c3337h.getClass();
        String strW2 = c3337h.w(j, AbstractC3930a.f34522a);
        c3337h.skip(1L);
        return strW2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        if (r20 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int b(dc.C3337h r18, dc.y r19, boolean r20) {
        /*
            r0 = r18
            r1 = r19
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            java.lang.String r2 = "options"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            dc.E r0 = r0.f31222a
            r2 = -2
            r3 = -1
            if (r0 != 0) goto L19
            if (r20 == 0) goto L17
            goto L18
        L17:
            r2 = r3
        L18:
            return r2
        L19:
            int r4 = r0.f31188b
            int r5 = r0.f31189c
            int[] r1 = r1.f31263b
            r6 = 0
            byte[] r7 = r0.f31187a
            r9 = r0
            r10 = r3
            r8 = r6
        L25:
            int r11 = r8 + 1
            r12 = r1[r8]
            int r8 = r8 + 2
            r11 = r1[r11]
            if (r11 == r3) goto L30
            r10 = r11
        L30:
            if (r9 != 0) goto L33
            goto L63
        L33:
            r11 = 0
            if (r12 >= 0) goto L84
            int r12 = r12 * (-1)
            int r13 = r12 + r8
        L3a:
            int r12 = r4 + 1
            r4 = r7[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r14 = r8 + 1
            r8 = r1[r8]
            if (r4 == r8) goto L47
            return r10
        L47:
            if (r14 != r13) goto L4b
            r4 = 1
            goto L4c
        L4b:
            r4 = r6
        L4c:
            if (r12 != r5) goto L6d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            dc.E r5 = r9.f31192f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r7 = r5.f31188b
            int r8 = r5.f31189c
            byte[] r9 = r5.f31187a
            if (r5 != r0) goto L67
            if (r4 == 0) goto L63
            r5 = r8
            r8 = r11
            goto L70
        L63:
            if (r20 == 0) goto L66
            return r2
        L66:
            return r10
        L67:
            r16 = r8
            r8 = r5
            r5 = r16
            goto L70
        L6d:
            r8 = r9
            r9 = r7
            r7 = r12
        L70:
            if (r4 == 0) goto L7f
            r4 = r1[r14]
            r16 = r7
            r7 = r5
            r5 = r16
            r17 = r9
            r9 = r8
            r8 = r17
            goto Laa
        L7f:
            r4 = r7
            r7 = r9
            r9 = r8
            r8 = r14
            goto L3a
        L84:
            int r13 = r4 + 1
            r4 = r7[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r14 = r8 + r12
        L8c:
            if (r8 != r14) goto L8f
            return r10
        L8f:
            r15 = r1[r8]
            if (r4 != r15) goto Lb7
            int r8 = r8 + r12
            r4 = r1[r8]
            if (r13 != r5) goto La7
            dc.E r9 = r9.f31192f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            int r5 = r9.f31188b
            int r7 = r9.f31189c
            byte[] r8 = r9.f31187a
            if (r9 != r0) goto Laa
            r9 = r11
            goto Laa
        La7:
            r8 = r7
            r7 = r5
            r5 = r13
        Laa:
            if (r4 < 0) goto Lad
            return r4
        Lad:
            int r4 = -r4
            r16 = r8
            r8 = r4
            r4 = r5
            r5 = r7
            r7 = r16
            goto L25
        Lb7:
            int r8 = r8 + 1
            goto L8c
        */
        throw new UnsupportedOperationException("Method not decompiled: ec.a.b(dc.h, dc.y, boolean):int");
    }
}
