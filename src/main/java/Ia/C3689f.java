package ia;

import K9.q;
import K9.t;
import Za.AbstractC0685y;
import Za.Z;
import gb.AbstractC3555s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import la.InterfaceC3861h;
import na.AbstractC4081s;
import na.C4054J;
import na.C4061Q;
import na.C4080r;

/* JADX INFO: renamed from: ia.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3689f extends C4054J {
    public C3689f(InterfaceC3817l interfaceC3817l, C3689f c3689f, EnumC3808c enumC3808c, boolean z3) {
        super(interfaceC3817l, c3689f, C3860g.f34179a, AbstractC3555s.f32453g, enumC3808c, InterfaceC3803S.f33984a);
        this.f35163m = true;
        this.f35171u = z3;
        this.f35172v = false;
    }

    @Override // na.C4054J, na.AbstractC4081s
    public final AbstractC4081s H0(Ia.f fVar, EnumC3808c kind, InterfaceC3817l newOwner, InterfaceC3827v interfaceC3827v, InterfaceC3803S source, InterfaceC3861h annotations) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        return new C3689f(newOwner, (C3689f) interfaceC3827v, kind, this.f35171u);
    }

    @Override // na.AbstractC4081s
    public final AbstractC4081s I0(C4080r configuration) {
        Ia.f fVar;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        C3689f c3689f = (C3689f) super.I0(configuration);
        if (c3689f == null) {
            return null;
        }
        List listW = c3689f.w();
        Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
        List list = listW;
        if ((list instanceof Collection) && list.isEmpty()) {
            return c3689f;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0685y type = ((C4061Q) it.next()).getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (S3.b.s(type) != null) {
                List listW2 = c3689f.w();
                Intrinsics.checkNotNullExpressionValue(listW2, "getValueParameters(...)");
                List list2 = listW2;
                ArrayList arrayList = new ArrayList(q.k0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    AbstractC0685y type2 = ((C4061Q) it2.next()).getType();
                    Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                    arrayList.add(S3.b.s(type2));
                }
                int size = c3689f.w().size() - arrayList.size();
                boolean z3 = true;
                if (size == 0) {
                    List listW3 = c3689f.w();
                    Intrinsics.checkNotNullExpressionValue(listW3, "getValueParameters(...)");
                    ArrayList<J9.j> arrayListI1 = t.i1(arrayList, listW3);
                    if (arrayListI1.isEmpty()) {
                        return c3689f;
                    }
                    for (J9.j jVar : arrayListI1) {
                        if (!Intrinsics.areEqual((Ia.f) jVar.f4471a, ((C4061Q) jVar.f4472b).getName())) {
                        }
                    }
                    return c3689f;
                }
                List listW4 = c3689f.w();
                Intrinsics.checkNotNullExpressionValue(listW4, "getValueParameters(...)");
                List<C4061Q> list3 = listW4;
                ArrayList arrayList2 = new ArrayList(q.k0(list3, 10));
                for (C4061Q c4061q : list3) {
                    Ia.f name = c4061q.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    int i7 = c4061q.f35088f;
                    int i9 = i7 - size;
                    if (i9 >= 0 && (fVar = (Ia.f) arrayList.get(i9)) != null) {
                        name = fVar;
                    }
                    arrayList2.add(c4061q.F0(c3689f, name, i7));
                }
                C4080r c4080rL0 = c3689f.L0(Z.f8961b);
                if (arrayList.isEmpty()) {
                    z3 = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((Ia.f) it3.next()) == null) {
                            break;
                        }
                    }
                    z3 = false;
                }
                c4080rL0.f35151v = Boolean.valueOf(z3);
                c4080rL0.f35138g = arrayList2;
                c4080rL0.f35136e = c3689f.a();
                Intrinsics.checkNotNullExpressionValue(c4080rL0, "setOriginal(...)");
                AbstractC4081s abstractC4081sI0 = super.I0(c4080rL0);
                Intrinsics.checkNotNull(abstractC4081sI0);
                return abstractC4081sI0;
            }
        }
        return c3689f;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3831z
    public final boolean isExternal() {
        return false;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3827v
    public final boolean isInline() {
        return false;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3827v
    public final boolean s() {
        return false;
    }
}
