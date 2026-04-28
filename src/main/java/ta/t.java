package ta;

import ba.InterfaceC1001f;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t extends FunctionReference implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f37599a = new t(1);

    @Override // kotlin.jvm.internal.CallableReference, ba.InterfaceC0998c
    public final String getName() {
        return "getDefaultReportLevelForAnnotation";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1001f getOwner() {
        return Reflection.getOrCreateKotlinPackage(r.class, "compiler.common.jvm");
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    @Override // W9.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r6) {
        /*
            r5 = this;
            Ia.c r6 = (Ia.c) r6
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            Ia.c r0 = ta.r.f37591a
            java.lang.String r0 = "annotationFqName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            ta.A r0 = ta.InterfaceC4448B.f37514m8
            r0.getClass()
            androidx.viewpager.widget.b r0 = ta.C4447A.f37513b
            J9.f r1 = new J9.f
            r2 = 20
            r3 = 1
            r4 = 7
            r1.<init>(r3, r4, r2)
            java.lang.String r2 = "annotation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            java.lang.String r2 = "configuredReportLevels"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            java.lang.String r2 = "configuredKotlinVersion"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            r0.getClass()
            java.lang.String r2 = "fqName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            java.lang.Object r0 = r0.f10327c
            Ya.j r0 = (Ya.j) r0
            java.lang.Object r0 = r0.invoke(r6)
            ta.C r0 = (ta.EnumC4449C) r0
            if (r0 == 0) goto L42
            goto L70
        L42:
            androidx.viewpager.widget.b r0 = ta.r.f37593c
            r0.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            java.lang.Object r0 = r0.f10327c
            Ya.j r0 = (Ya.j) r0
            java.lang.Object r6 = r0.invoke(r6)
            ta.s r6 = (ta.s) r6
            if (r6 != 0) goto L59
            ta.C r0 = ta.EnumC4449C.f37515b
            goto L70
        L59:
            J9.f r0 = r6.f37597b
            if (r0 == 0) goto L6d
            java.lang.String r2 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            int r0 = r0.f4466d
            int r1 = r1.f4466d
            int r0 = r0 - r1
            if (r0 > 0) goto L6d
            ta.C r6 = r6.f37598c
        L6b:
            r0 = r6
            goto L70
        L6d:
            ta.C r6 = r6.f37596a
            goto L6b
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ta.t.invoke(java.lang.Object):java.lang.Object");
    }
}
