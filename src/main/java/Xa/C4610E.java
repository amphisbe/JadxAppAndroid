package xa;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.a0;
import Za.c0;
import Za.f0;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3818m;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4065c;
import qa.C4280B;
import ta.EnumC4453b;
import wa.C4568a;
import wa.C4570c;

/* JADX INFO: renamed from: xa.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4610E extends AbstractC4065c {
    public final A5.e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C4280B f38785l;

    public C4610E(A5.e c5, C4280B javaTypeParameter, int i7, InterfaceC3818m containingDeclaration) {
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Ya.l lVar = ((C4568a) c5.f190b).f38600a;
        C4570c c4570c = new C4570c(c5, javaTypeParameter, false);
        Ia.f fVarE = Ia.f.e(javaTypeParameter.f36398a.getName());
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        super(lVar, containingDeclaration, c4570c, fVarE, f0.f8984c, false, i7, ((C4568a) c5.f190b).f38610m);
        this.k = c5;
        this.f38785l = javaTypeParameter;
    }

    @Override // na.AbstractC4069g
    public final List F0(List bounds) {
        AbstractC0685y abstractC0685y;
        AbstractC0685y abstractC0685yA;
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        A5.e context = this.k;
        Aa.q qVar = ((C4568a) context.f190b).f38615r;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(this, "typeParameter");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(context, "context");
        List<AbstractC0685y> list = bounds;
        ArrayList arrayList = new ArrayList(K9.q.k0(list, 10));
        for (AbstractC0685y abstractC0685y2 : list) {
            Aa.p predicate = Aa.p.f303d;
            Intrinsics.checkNotNullParameter(abstractC0685y2, "<this>");
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            if (c0.c(abstractC0685y2, predicate, null)) {
                abstractC0685y = abstractC0685y2;
            } else {
                abstractC0685y = abstractC0685y2;
                abstractC0685yA = qVar.a(new Aa.t(this, false, context, EnumC4453b.f37557f, false), abstractC0685y2, K9.w.f4882a, null, false);
                if (abstractC0685yA == null) {
                }
                arrayList.add(abstractC0685yA);
            }
            abstractC0685yA = abstractC0685y;
            arrayList.add(abstractC0685yA);
        }
        return arrayList;
    }

    @Override // na.AbstractC4069g
    public final void G0(AbstractC0685y type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // na.AbstractC4069g
    public final List H0() {
        Type[] bounds = this.f38785l.f36398a.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new qa.p(type));
        }
        qa.p pVar = (qa.p) K9.t.V0(arrayList);
        Collection collection = arrayList;
        if (Intrinsics.areEqual(pVar != null ? pVar.f36429a : null, Object.class)) {
            collection = K9.w.f4882a;
        }
        Collection collection2 = collection;
        boolean zIsEmpty = collection2.isEmpty();
        A5.e eVar = this.k;
        if (zIsEmpty) {
            Za.B bE = ((C4568a) eVar.f190b).f38612o.f35195d.e();
            Intrinsics.checkNotNullExpressionValue(bE, "getAnyType(...)");
            Za.B bO = ((C4568a) eVar.f190b).f38612o.f35195d.o();
            Intrinsics.checkNotNullExpressionValue(bO, "getNullableAnyType(...)");
            return Yb.l.X(AbstractC0664c.f(bE, bO));
        }
        Collection collection3 = collection2;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(collection3, 10));
        Iterator it = collection3.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a2.f) eVar.f194f).G((qa.p) it.next(), J4.i.x(a0.f8966b, false, false, this, 3)));
        }
        return arrayList2;
    }
}
