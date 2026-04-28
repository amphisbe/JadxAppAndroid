package Za;

import ab.C0716f;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends AbstractC0678q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8968b;

    public b0(String str) {
        this.f8968b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void C0(int r9) {
        /*
            r0 = 4
            r1 = 1
            if (r9 == r1) goto L9
            if (r9 == r0) goto L9
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lb
        L9:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Lb:
            r3 = 3
            r4 = 2
            if (r9 == r1) goto L13
            if (r9 == r0) goto L13
            r5 = r3
            goto L14
        L13:
            r5 = r4
        L14:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType"
            r7 = 0
            if (r9 == r1) goto L30
            if (r9 == r4) goto L2b
            if (r9 == r3) goto L26
            if (r9 == r0) goto L30
            java.lang.String r8 = "newAttributes"
            r5[r7] = r8
            goto L32
        L26:
            java.lang.String r8 = "kotlinTypeRefiner"
            r5[r7] = r8
            goto L32
        L2b:
            java.lang.String r8 = "delegate"
            r5[r7] = r8
            goto L32
        L30:
            r5[r7] = r6
        L32:
            java.lang.String r7 = "refine"
            if (r9 == r1) goto L3e
            if (r9 == r0) goto L3b
            r5[r1] = r6
            goto L42
        L3b:
            r5[r1] = r7
            goto L42
        L3e:
            java.lang.String r6 = "toString"
            r5[r1] = r6
        L42:
            if (r9 == r1) goto L56
            if (r9 == r4) goto L52
            if (r9 == r3) goto L4f
            if (r9 == r0) goto L56
            java.lang.String r3 = "replaceAttributes"
            r5[r4] = r3
            goto L56
        L4f:
            r5[r4] = r7
            goto L56
        L52:
            java.lang.String r3 = "replaceDelegate"
            r5[r4] = r3
        L56:
            java.lang.String r2 = java.lang.String.format(r2, r5)
            if (r9 == r1) goto L64
            if (r9 == r0) goto L64
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            goto L69
        L64:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
        L69:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.b0.C0(int):void");
    }

    @Override // Za.AbstractC0678q
    /* JADX INFO: renamed from: A0 */
    public final B v0(C0716f c0716f) {
        if (c0716f != null) {
            return this;
        }
        C0(3);
        throw null;
    }

    @Override // Za.AbstractC0678q
    public final AbstractC0678q B0(B b8) {
        if (b8 != null) {
            throw new IllegalStateException(this.f8968b);
        }
        C0(2);
        throw null;
    }

    @Override // Za.AbstractC0678q, Za.AbstractC0685y
    /* JADX INFO: renamed from: q0 */
    public final AbstractC0685y v0(C0716f c0716f) {
        if (c0716f != null) {
            return this;
        }
        C0(3);
        throw null;
    }

    @Override // Za.B
    public final String toString() {
        String str = this.f8968b;
        if (str != null) {
            return str;
        }
        C0(1);
        throw null;
    }

    @Override // Za.B, Za.e0
    public final /* bridge */ /* synthetic */ e0 u0(boolean z3) {
        u0(z3);
        throw null;
    }

    @Override // Za.AbstractC0678q, Za.e0
    public final e0 v0(C0716f c0716f) {
        if (c0716f != null) {
            return this;
        }
        C0(3);
        throw null;
    }

    @Override // Za.B, Za.e0
    public final /* bridge */ /* synthetic */ e0 w0(K k) {
        w0(k);
        throw null;
    }

    @Override // Za.B
    /* JADX INFO: renamed from: x0 */
    public final B u0(boolean z3) {
        throw new IllegalStateException(this.f8968b);
    }

    @Override // Za.B
    /* JADX INFO: renamed from: y0 */
    public final B w0(K k) {
        if (k != null) {
            throw new IllegalStateException(this.f8968b);
        }
        C0(0);
        throw null;
    }

    @Override // Za.AbstractC0678q
    public final B z0() {
        throw new IllegalStateException(this.f8968b);
    }
}
