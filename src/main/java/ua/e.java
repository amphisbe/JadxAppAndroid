package ua;

import K9.F;
import K9.q;
import K9.r;
import K9.y;
import ha.o;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import la.EnumC3866m;
import la.EnumC3867n;
import qa.s;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f37880a = F.C(new J9.j("PACKAGE", EnumSet.noneOf(EnumC3867n.class)), new J9.j("TYPE", EnumSet.of(EnumC3867n.f34214o, EnumC3867n.f34193A)), new J9.j("ANNOTATION_TYPE", EnumSet.of(EnumC3867n.f34215p)), new J9.j("TYPE_PARAMETER", EnumSet.of(EnumC3867n.f34216q)), new J9.j("FIELD", EnumSet.of(EnumC3867n.f34218s)), new J9.j("LOCAL_VARIABLE", EnumSet.of(EnumC3867n.f34219t)), new J9.j("PARAMETER", EnumSet.of(EnumC3867n.f34220u)), new J9.j("CONSTRUCTOR", EnumSet.of(EnumC3867n.f34221v)), new J9.j("METHOD", EnumSet.of(EnumC3867n.f34222w, EnumC3867n.f34223x, EnumC3867n.f34224y)), new J9.j("TYPE_USE", EnumSet.of(EnumC3867n.f34225z)));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f37881b = F.C(new J9.j("RUNTIME", EnumC3866m.f34189a), new J9.j("CLASS", EnumC3866m.f34190b), new J9.j("SOURCE", EnumC3866m.f34191c));

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public static Na.b a(List arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        ArrayList arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof s) {
                arrayList.add(obj);
            }
        }
        ArrayList<EnumC3867n> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) f37880a.get(Ia.f.e(((s) it.next()).f36432b.name()).b());
            if (iterable == null) {
                iterable = y.f4884a;
            }
            r.o0(iterable, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(q.k0(arrayList2, 10));
        for (EnumC3867n enumC3867n : arrayList2) {
            Ia.c topLevelFqName = o.f32909u;
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            Ia.c cVarE = topLevelFqName.e();
            Ia.b bVar = new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)"));
            Ia.f fVarE = Ia.f.e(enumC3867n.name());
            Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
            arrayList3.add(new Na.i(bVar, fVarE));
        }
        return new Na.b(arrayList3, d.f37879a);
    }
}
