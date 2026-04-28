package ta;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f37600d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f37601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f37602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37603c;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    static {
        /*
            ta.u r0 = new ta.u
            Ia.c r1 = ta.r.f37591a
            J9.f r1 = J9.f.f4462e
            java.lang.String r2 = "configuredKotlinVersion"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            ta.s r2 = ta.r.f37594d
            J9.f r3 = r2.f37597b
            if (r3 == 0) goto L20
            java.lang.String r4 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            int r3 = r3.f4466d
            int r1 = r1.f4466d
            int r3 = r3 - r1
            if (r3 > 0) goto L20
            ta.C r1 = r2.f37598c
            goto L22
        L20:
            ta.C r1 = r2.f37596a
        L22:
            java.lang.String r2 = "globalReportLevel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            ta.C r2 = ta.EnumC4449C.f37516c
            if (r1 != r2) goto L2d
            r2 = 0
            goto L2e
        L2d:
            r2 = r1
        L2e:
            ta.w r3 = new ta.w
            r3.<init>(r1, r2)
            ta.t r1 = ta.t.f37599a
            r0.<init>(r3, r1)
            ta.u.f37600d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ta.u.<clinit>():void");
    }

    public u(w jsr305, t getReportLevelForAnnotation) {
        Intrinsics.checkNotNullParameter(jsr305, "jsr305");
        Intrinsics.checkNotNullParameter(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f37601a = jsr305;
        this.f37602b = getReportLevelForAnnotation;
        this.f37603c = jsr305.f37608d || getReportLevelForAnnotation.invoke(r.f37591a) == EnumC4449C.f37515b;
    }

    public final String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f37601a + ", getReportLevelForAnnotation=" + this.f37602b + ')';
    }
}
