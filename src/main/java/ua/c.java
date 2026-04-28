package ua;

import K9.F;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import ha.o;
import kotlin.jvm.internal.Intrinsics;
import qa.AbstractC4285c;
import qa.C4286d;
import ta.y;
import va.InterfaceC4540g;
import xa.C4616f;
import za.InterfaceC4749b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ia.f f37875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ia.f f37876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ia.f f37877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f37878d;

    static {
        Ia.f fVarE = Ia.f.e(PglCryptUtils.KEY_MESSAGE);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        f37875a = fVarE;
        Ia.f fVarE2 = Ia.f.e("allowedTargets");
        Intrinsics.checkNotNullExpressionValue(fVarE2, "identifier(...)");
        f37876b = fVarE2;
        Ia.f fVarE3 = Ia.f.e(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Intrinsics.checkNotNullExpressionValue(fVarE3, "identifier(...)");
        f37877c = fVarE3;
        f37878d = F.C(new J9.j(o.f32908t, y.f37613c), new J9.j(o.f32911w, y.f37614d), new J9.j(o.f32912x, y.f37616f));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    public static InterfaceC4540g a(Ia.c kotlinName, InterfaceC4749b annotationOwner, A5.e c5) {
        C4286d c4286dA;
        Intrinsics.checkNotNullParameter(kotlinName, "kotlinName");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        Intrinsics.checkNotNullParameter(c5, "c");
        if (Intrinsics.areEqual(kotlinName, o.f32901m)) {
            Ia.c DEPRECATED_ANNOTATION = y.f37615e;
            Intrinsics.checkNotNullExpressionValue(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            C4286d c4286dA2 = annotationOwner.a(DEPRECATED_ANNOTATION);
            if (c4286dA2 != null) {
                return new g(c4286dA2, c5);
            }
        }
        Ia.c cVar = (Ia.c) f37878d.get(kotlinName);
        if (cVar == null || (c4286dA = annotationOwner.a(cVar)) == null) {
            return null;
        }
        return b(c5, c4286dA, false);
    }

    public static InterfaceC4540g b(A5.e c5, C4286d annotation, boolean z3) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(c5, "c");
        Ia.b bVarA = AbstractC4285c.a(com.bumptech.glide.d.y(com.bumptech.glide.d.v(annotation.f36415a)));
        Ia.c TARGET_ANNOTATION = y.f37613c;
        Intrinsics.checkNotNullExpressionValue(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (Intrinsics.areEqual(bVarA, com.facebook.appevents.g.G(TARGET_ANNOTATION))) {
            return new k(annotation, c5);
        }
        Ia.c RETENTION_ANNOTATION = y.f37614d;
        Intrinsics.checkNotNullExpressionValue(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (Intrinsics.areEqual(bVarA, com.facebook.appevents.g.G(RETENTION_ANNOTATION))) {
            return new i(annotation, c5);
        }
        Ia.c DOCUMENTED_ANNOTATION = y.f37616f;
        Intrinsics.checkNotNullExpressionValue(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (Intrinsics.areEqual(bVarA, com.facebook.appevents.g.G(DOCUMENTED_ANNOTATION))) {
            return new b(c5, annotation, o.f32912x);
        }
        Ia.c DEPRECATED_ANNOTATION = y.f37615e;
        Intrinsics.checkNotNullExpressionValue(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (Intrinsics.areEqual(bVarA, com.facebook.appevents.g.G(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new C4616f(c5, annotation, z3);
    }
}
