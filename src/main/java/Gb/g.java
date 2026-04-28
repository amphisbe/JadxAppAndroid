package Gb;

import Fb.AbstractC0478b;
import kotlin.jvm.internal.Intrinsics;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Yb.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f3425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z5.e f3426c;

    public g(y lexer, AbstractC0478b json) {
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.f3425b = lexer;
        this.f3426c = json.f3082b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    @Override // Yb.d, Db.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte D() {
        /*
            r5 = this;
            Gb.y r0 = r5.f3425b
            java.lang.String r1 = r0.o()
            r2 = 0
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L33
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L33
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L33
            J9.s r3 = y6.u0.K(r1)     // Catch: java.lang.IllegalArgumentException -> L33
            if (r3 == 0) goto L22
            int r3 = r3.f4488a     // Catch: java.lang.IllegalArgumentException -> L33
            r4 = 255(0xff, float:3.57E-43)
            int r4 = java.lang.Integer.compareUnsigned(r3, r4)     // Catch: java.lang.IllegalArgumentException -> L33
            if (r4 <= 0) goto L24
        L22:
            r4 = r2
            goto L2a
        L24:
            byte r3 = (byte) r3     // Catch: java.lang.IllegalArgumentException -> L33
            J9.q r4 = new J9.q     // Catch: java.lang.IllegalArgumentException -> L33
            r4.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L33
        L2a:
            if (r4 == 0) goto L2f
            byte r0 = r4.f4485a     // Catch: java.lang.IllegalArgumentException -> L33
            return r0
        L2f:
            mb.u.U(r1)     // Catch: java.lang.IllegalArgumentException -> L33
            throw r2     // Catch: java.lang.IllegalArgumentException -> L33
        L33:
            java.lang.String r3 = "Failed to parse type 'UByte' for input '"
            r4 = 39
            java.lang.String r1 = com.mbridge.msdk.video.bt.component.e.f(r4, r3, r1)
            r3 = 6
            r4 = 0
            Gb.y.s(r0, r1, r4, r2, r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Gb.g.D():byte");
    }

    @Override // Db.c, Db.a
    public final Z5.e a() {
        return this.f3426c;
    }

    @Override // Yb.d, Db.c
    public final int i() {
        y yVar = this.f3425b;
        String strO = yVar.o();
        try {
            Intrinsics.checkNotNullParameter(strO, "<this>");
            Intrinsics.checkNotNullParameter(strO, "<this>");
            J9.s sVarK = u0.K(strO);
            if (sVarK != null) {
                return sVarK.f4488a;
            }
            mb.u.U(strO);
            throw null;
        } catch (IllegalArgumentException unused) {
            y.s(yVar, com.mbridge.msdk.video.bt.component.e.f('\'', "Failed to parse type 'UInt' for input '", strO), 0, null, 6);
            throw null;
        }
    }

    @Override // Db.a
    public final int j(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // Yb.d, Db.c
    public final long k() {
        y yVar = this.f3425b;
        String strO = yVar.o();
        try {
            Intrinsics.checkNotNullParameter(strO, "<this>");
            J9.u uVarL = u0.L(strO);
            if (uVarL != null) {
                return uVarL.f4491a;
            }
            mb.u.U(strO);
            throw null;
        } catch (IllegalArgumentException unused) {
            y.s(yVar, com.mbridge.msdk.video.bt.component.e.f('\'', "Failed to parse type 'ULong' for input '", strO), 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // Yb.d, Db.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final short p() {
        /*
            r5 = this;
            Gb.y r0 = r5.f3425b
            java.lang.String r1 = r0.o()
            r2 = 0
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L34
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L34
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L34
            J9.s r3 = y6.u0.K(r1)     // Catch: java.lang.IllegalArgumentException -> L34
            if (r3 == 0) goto L23
            int r3 = r3.f4488a     // Catch: java.lang.IllegalArgumentException -> L34
            r4 = 65535(0xffff, float:9.1834E-41)
            int r4 = java.lang.Integer.compareUnsigned(r3, r4)     // Catch: java.lang.IllegalArgumentException -> L34
            if (r4 <= 0) goto L25
        L23:
            r4 = r2
            goto L2b
        L25:
            short r3 = (short) r3     // Catch: java.lang.IllegalArgumentException -> L34
            J9.x r4 = new J9.x     // Catch: java.lang.IllegalArgumentException -> L34
            r4.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L34
        L2b:
            if (r4 == 0) goto L30
            short r0 = r4.f4495a     // Catch: java.lang.IllegalArgumentException -> L34
            return r0
        L30:
            mb.u.U(r1)     // Catch: java.lang.IllegalArgumentException -> L34
            throw r2     // Catch: java.lang.IllegalArgumentException -> L34
        L34:
            java.lang.String r3 = "Failed to parse type 'UShort' for input '"
            r4 = 39
            java.lang.String r1 = com.mbridge.msdk.video.bt.component.e.f(r4, r3, r1)
            r3 = 6
            r4 = 0
            Gb.y.s(r0, r1, r4, r2, r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Gb.g.p():short");
    }
}
