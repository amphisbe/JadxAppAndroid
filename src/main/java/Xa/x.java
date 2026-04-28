package Xa;

import Da.Q;
import Da.V;
import Da.W;
import Va.D;
import Za.AbstractC0685y;
import Za.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ka.C3804T;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.C3859f;
import la.C3860g;
import la.InterfaceC3861h;
import na.AbstractC4065c;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends AbstractC4065c {
    public final D6.e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final W f8576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f8577m;

    /* JADX WARN: Illegal instructions before constructor call */
    public x(D6.e c5, W proto, int i7) {
        f0 f0Var;
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Ya.o oVar = ((Va.j) c5.f1488a).f7995a;
        C3859f c3859f = C3860g.f34179a;
        Ia.f fVarQ = com.bumptech.glide.e.q((Fa.f) c5.f1489b, proto.f1729e);
        V variance = proto.f1731g;
        Intrinsics.checkNotNullExpressionValue(variance, "getVariance(...)");
        Intrinsics.checkNotNullParameter(variance, "variance");
        int iOrdinal = variance.ordinal();
        if (iOrdinal == 0) {
            f0Var = f0.f8985d;
        } else if (iOrdinal == 1) {
            f0Var = f0.f8986e;
        } else {
            if (iOrdinal != 2) {
                throw new A0.f();
            }
            f0Var = f0.f8984c;
        }
        f0 f0Var2 = f0Var;
        super(oVar, (InterfaceC3817l) c5.f1490c, c3859f, fVarQ, f0Var2, proto.f1730f, i7, C3804T.f33986c);
        this.k = c5;
        this.f8576l = proto;
        this.f8577m = new a(((Va.j) c5.f1488a).f7995a, new Ka.g(this, 9));
    }

    @Override // na.AbstractC4069g
    public final void G0(AbstractC0685y type) {
        Intrinsics.checkNotNullParameter(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    @Override // na.AbstractC4069g
    public final List H0() {
        D6.e eVar = this.k;
        Fa.g typeTable = (Fa.g) eVar.f1491d;
        W w9 = this.f8576l;
        Intrinsics.checkNotNullParameter(w9, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List list = w9.f1732h;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List list2 = w9.f1733i;
            Intrinsics.checkNotNullExpressionValue(list2, "getUpperBoundIdList(...)");
            List<Integer> list3 = list2;
            arrayList = new ArrayList(K9.q.k0(list3, 10));
            for (Integer num : list3) {
                Intrinsics.checkNotNull(num);
                arrayList.add(typeTable.a(num.intValue()));
            }
        }
        if (arrayList.isEmpty()) {
            return Yb.l.X(Pa.e.e(this).m());
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(((D) eVar.f1495h).g((Q) it.next()));
        }
        return arrayList2;
    }

    @Override // B.L, la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return this.f8577m;
    }
}
