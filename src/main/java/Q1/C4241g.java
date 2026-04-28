package q1;

/* JADX INFO: renamed from: q1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4241g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f36154c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f36152a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f36153b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36155d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f36156e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36157f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36158g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f36159h = -3.4028235E38f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36160i = Integer.MIN_VALUE;
    public float j = 1.0f;
    public int k = Integer.MIN_VALUE;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final z0.C4736a a() {
        /*
            r13 = this;
            float r0 = r13.f36159h
            r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r3 = 0
            r4 = 1056964608(0x3f000000, float:0.5)
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 5
            r7 = 4
            if (r2 == 0) goto L11
            goto L1c
        L11:
            int r0 = r13.f36155d
            if (r0 == r7) goto L1b
            if (r0 == r6) goto L19
            r0 = r4
            goto L1c
        L19:
            r0 = r5
            goto L1c
        L1b:
            r0 = r3
        L1c:
            int r2 = r13.f36160i
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = 3
            r10 = 2
            r11 = 1
            if (r2 == r8) goto L26
            goto L35
        L26:
            int r2 = r13.f36155d
            if (r2 == r11) goto L34
            if (r2 == r9) goto L32
            if (r2 == r7) goto L34
            if (r2 == r6) goto L32
            r2 = r11
            goto L35
        L32:
            r2 = r10
            goto L35
        L34:
            r2 = 0
        L35:
            z0.a r8 = new z0.a
            r8.<init>()
            int r12 = r13.f36155d
            if (r12 == r11) goto L57
            if (r12 == r10) goto L54
            if (r12 == r9) goto L51
            if (r12 == r7) goto L57
            if (r12 == r6) goto L51
            r6 = 34
            java.lang.String r7 = "Unknown textAlignment: "
            java.lang.String r9 = "WebvttCueParser"
            w1.AbstractC4549a.m(r6, r12, r7, r9)
            r6 = 0
            goto L59
        L51:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L59
        L54:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L59
        L57:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_NORMAL
        L59:
            r8.f39849c = r6
            float r6 = r13.f36156e
            int r7 = r13.f36157f
            int r9 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r9 == 0) goto L6f
            if (r7 != 0) goto L6f
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 < 0) goto L6d
            int r3 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r3 <= 0) goto L6f
        L6d:
            r1 = r5
            goto L76
        L6f:
            if (r9 == 0) goto L73
            r1 = r6
            goto L76
        L73:
            if (r7 != 0) goto L76
            goto L6d
        L76:
            r8.f39851e = r1
            r8.f39852f = r7
            int r1 = r13.f36158g
            r8.f39853g = r1
            r8.f39854h = r0
            r8.f39855i = r2
            float r1 = r13.j
            if (r2 == 0) goto La1
            if (r2 == r11) goto L95
            if (r2 != r10) goto L8b
            goto La3
        L8b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = java.lang.String.valueOf(r2)
            r0.<init>(r1)
            throw r0
        L95:
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r3 = 1073741824(0x40000000, float:2.0)
            if (r2 > 0) goto L9d
            float r0 = r0 * r3
            goto La3
        L9d:
            float r5 = r5 - r0
            float r0 = r5 * r3
            goto La3
        La1:
            float r0 = r5 - r0
        La3:
            float r0 = java.lang.Math.min(r1, r0)
            r8.f39856l = r0
            int r0 = r13.k
            r8.f39860p = r0
            java.lang.CharSequence r0 = r13.f36154c
            if (r0 == 0) goto Lb3
            r8.f39847a = r0
        Lb3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.C4241g.a():z0.a");
    }
}
