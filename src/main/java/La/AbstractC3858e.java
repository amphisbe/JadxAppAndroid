package la;

import K9.F;
import Na.w;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import ha.C3637g;
import ha.o;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: la.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3858e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ia.f f34174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ia.f f34175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ia.f f34176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ia.f f34177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ia.f f34178e;

    static {
        Ia.f fVarE = Ia.f.e(PglCryptUtils.KEY_MESSAGE);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        f34174a = fVarE;
        Ia.f fVarE2 = Ia.f.e("replaceWith");
        Intrinsics.checkNotNullExpressionValue(fVarE2, "identifier(...)");
        f34175b = fVarE2;
        Ia.f fVarE3 = Ia.f.e(AppLovinEventTypes.USER_COMPLETED_LEVEL);
        Intrinsics.checkNotNullExpressionValue(fVarE3, "identifier(...)");
        f34176c = fVarE3;
        Ia.f fVarE4 = Ia.f.e("expression");
        Intrinsics.checkNotNullExpressionValue(fVarE4, "identifier(...)");
        f34177d = fVarE4;
        Ia.f fVarE5 = Ia.f.e("imports");
        Intrinsics.checkNotNullExpressionValue(fVarE5, "identifier(...)");
        f34178e = fVarE5;
    }

    public static final C3863j a(ha.i iVar, String message, String replaceWith, String level, boolean z3) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(replaceWith, "replaceWith");
        Intrinsics.checkNotNullParameter(level, "level");
        C3863j value = new C3863j(iVar, o.f32903o, F.C(new J9.j(f34177d, new w(replaceWith)), new J9.j(f34178e, new Na.b(K9.w.f4882a, new C3637g(iVar, 1)))));
        Ia.c cVar = o.f32901m;
        J9.j jVar = new J9.j(f34174a, new w(message));
        Intrinsics.checkNotNullParameter(value, "value");
        J9.j jVar2 = new J9.j(f34175b, new Na.a((Object) value));
        Ia.c topLevelFqName = o.f32902n;
        Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
        Ia.c cVarE = topLevelFqName.e();
        Ia.b bVar = new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)"));
        Ia.f fVarE = Ia.f.e(level);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return new C3863j(iVar, cVar, F.C(jVar, jVar2, new J9.j(f34176c, new Na.i(bVar, fVarE))));
    }
}
