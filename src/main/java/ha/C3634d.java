package ha;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ha.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3634d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3634d f32827a = new C3634d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashSet f32828b;

    static {
        Set<k> set = k.f32843e;
        ArrayList arrayList = new ArrayList(K9.q.k0(set, 10));
        for (k primitiveType : set) {
            Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
            Ia.c cVarC = p.f32924l.c(primitiveType.f32851a);
            Intrinsics.checkNotNullExpressionValue(cVarC, "child(...)");
            arrayList.add(cVarC);
        }
        ArrayList<Ia.c> arrayListR0 = K9.t.R0(K9.t.R0(K9.t.R0(arrayList, o.f32896f.g()), o.f32898h.g()), o.j.g());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Ia.c topLevelFqName : arrayListR0) {
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            Ia.c cVarE = topLevelFqName.e();
            linkedHashSet.add(new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")));
        }
        f32828b = linkedHashSet;
    }
}
