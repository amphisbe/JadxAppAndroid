package ga;

import Ia.c;
import K9.p;
import com.mbridge.msdk.video.bt.component.e;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ta.y;

/* JADX INFO: renamed from: ga.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3523b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f32389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ia.b f32390b;

    static {
        List<c> listF0 = p.f0(y.f37611a, y.f37618h, y.f37619i, y.f37613c, y.f37614d, y.f37616f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (c topLevelFqName : listF0) {
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            c cVarE = topLevelFqName.e();
            linkedHashSet.add(new Ia.b(cVarE, e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")));
        }
        f32389a = linkedHashSet;
        c topLevelFqName2 = y.f37617g;
        Intrinsics.checkNotNullExpressionValue(topLevelFqName2, "REPEATABLE_ANNOTATION");
        Intrinsics.checkNotNullParameter(topLevelFqName2, "topLevelFqName");
        c cVarE2 = topLevelFqName2.e();
        f32390b = new Ia.b(cVarE2, e.c(cVarE2, "parent(...)", topLevelFqName2, "shortName(...)"));
    }
}
