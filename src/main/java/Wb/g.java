package Wb;

import dc.C3340k;
import kotlin.jvm.internal.Intrinsics;
import r6.C4350b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3340k f8178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f8179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f8180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f8181d;

    static {
        C3340k c3340k = C3340k.f31224d;
        f8178a = C4350b.r("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f8179b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f8180c = new String[64];
        String[] strArr = new String[256];
        for (int i7 = 0; i7 < 256; i7++) {
            String binaryString = Integer.toBinaryString(i7);
            Intrinsics.checkNotNullExpressionValue(binaryString, "toBinaryString(it)");
            strArr[i7] = mb.u.Z(Qb.c.h("%8s", binaryString), ' ', '0');
        }
        f8181d = strArr;
        String[] strArr2 = f8180c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i9 = iArr[0];
        strArr2[i9 | 8] = com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), strArr2[i9], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr2[i10];
            int i12 = iArr[0];
            String[] strArr3 = f8180c;
            int i13 = i12 | i11;
            strArr3[i13] = strArr3[i12] + '|' + strArr3[i11];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i12]);
            sb2.append('|');
            strArr3[i13 | 8] = com.mbridge.msdk.video.bt.component.e.i(sb2, strArr3[i11], "|PADDED");
        }
        int length = f8180c.length;
        for (int i14 = 0; i14 < length; i14++) {
            String[] strArr4 = f8180c;
            if (strArr4[i14] == null) {
                strArr4[i14] = f8181d[i14];
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(int r4, int r5, int r6, int r7, boolean r8) {
        /*
            java.lang.String[] r0 = Wb.g.f8179b
            int r1 = r0.length
            if (r6 >= r1) goto L8
            r0 = r0[r6]
            goto L16
        L8:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "0x%02x"
            java.lang.String r0 = Qb.c.h(r1, r0)
        L16:
            if (r7 != 0) goto L1b
            java.lang.String r6 = ""
            goto L69
        L1b:
            r1 = 2
            java.lang.String[] r2 = Wb.g.f8181d
            if (r6 == r1) goto L67
            r1 = 3
            if (r6 == r1) goto L67
            r1 = 4
            if (r6 == r1) goto L5e
            r1 = 6
            if (r6 == r1) goto L5e
            r1 = 7
            if (r6 == r1) goto L67
            r1 = 8
            if (r6 == r1) goto L67
            java.lang.String[] r1 = Wb.g.f8180c
            int r3 = r1.length
            if (r7 >= r3) goto L3b
            r1 = r1[r7]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            goto L3d
        L3b:
            r1 = r2[r7]
        L3d:
            r2 = 5
            if (r6 != r2) goto L4d
            r2 = r7 & 4
            if (r2 == 0) goto L4d
            java.lang.String r6 = "PUSH_PROMISE"
            java.lang.String r7 = "HEADERS"
            java.lang.String r6 = mb.u.a0(r1, r7, r6)
            goto L69
        L4d:
            if (r6 != 0) goto L5c
            r6 = r7 & 32
            if (r6 == 0) goto L5c
            java.lang.String r6 = "COMPRESSED"
            java.lang.String r7 = "PRIORITY"
            java.lang.String r6 = mb.u.a0(r1, r7, r6)
            goto L69
        L5c:
            r6 = r1
            goto L69
        L5e:
            r6 = 1
            if (r7 != r6) goto L64
            java.lang.String r6 = "ACK"
            goto L69
        L64:
            r6 = r2[r7]
            goto L69
        L67:
            r6 = r2[r7]
        L69:
            if (r8 == 0) goto L6e
            java.lang.String r7 = "<<"
            goto L70
        L6e:
            java.lang.String r7 = ">>"
        L70:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r7, r4, r5, r0, r6}
            java.lang.String r5 = "%s 0x%08x %5d %-13s %s"
            java.lang.String r4 = Qb.c.h(r5, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.g.a(int, int, int, int, boolean):java.lang.String");
    }
}
