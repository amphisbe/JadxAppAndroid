package Xa;

import Da.A;
import Da.C0387j;
import Da.EnumC0386i;
import Da.Q;
import Da.X;
import Da.e0;
import Da.f0;
import Va.D;
import Za.B;
import Za.P;
import ab.C0716f;
import ab.C0722l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.C3801P;
import ka.C3804T;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3800O;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import la.InterfaceC3861h;
import na.AbstractC4064b;
import na.C4070h;
import na.C4082t;
import sa.EnumC4419c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends AbstractC4064b implements InterfaceC3817l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0387j f8513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Fa.a f8514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC3803S f8515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ia.b f8516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EnumC3786A f8517i;
    public final C3821p j;
    public final EnumC3812g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final D6.e f8518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Sa.p f8519m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i f8520n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C3801P f8521o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Y1.h f8522p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final InterfaceC3817l f8523q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Ya.h f8524r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Ya.i f8525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Ya.h f8526t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Ya.i f8527u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Ya.h f8528v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Va.u f8529w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final InterfaceC3861h f8530x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(D6.e outerContext, C0387j classProto, Fa.f nameResolver, Fa.a metadataVersion, InterfaceC3803S sourceElement) {
        EnumC3812g enumC3812g;
        Sa.p sVar;
        super(((Va.j) outerContext.f1488a).f7995a, com.bumptech.glide.e.o(nameResolver, classProto.f1896e).f());
        int i7 = 2;
        int i9 = 0;
        int i10 = 1;
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        this.f8513e = classProto;
        this.f8514f = metadataVersion;
        this.f8515g = sourceElement;
        this.f8516h = com.bumptech.glide.e.o(nameResolver, classProto.f1896e);
        this.f8517i = Va.k.f((A) Fa.e.f3054e.c(classProto.f1895d));
        this.j = com.facebook.appevents.g.m((f0) Fa.e.f3053d.c(classProto.f1895d));
        EnumC0386i enumC0386i = (EnumC0386i) Fa.e.f3055f.c(classProto.f1895d);
        switch (enumC0386i == null ? -1 : Va.w.f8053b[enumC0386i.ordinal()]) {
            case 1:
                enumC3812g = EnumC3812g.f34002a;
                break;
            case 2:
                enumC3812g = EnumC3812g.f34003b;
                break;
            case 3:
                enumC3812g = EnumC3812g.f34004c;
                break;
            case 4:
                enumC3812g = EnumC3812g.f34005d;
                break;
            case 5:
                enumC3812g = EnumC3812g.f34006e;
                break;
            case 6:
            case 7:
                enumC3812g = EnumC3812g.f34007f;
                break;
            default:
                enumC3812g = EnumC3812g.f34002a;
                break;
        }
        EnumC3812g enumC3812g2 = enumC3812g;
        this.k = enumC3812g2;
        List list = classProto.f1898g;
        Intrinsics.checkNotNullExpressionValue(list, "getTypeParameterList(...)");
        X x3 = classProto.f1889E;
        Intrinsics.checkNotNullExpressionValue(x3, "getTypeTable(...)");
        Fa.g gVar = new Fa.g(x3);
        Fa.h hVar = Fa.h.f3076b;
        e0 e0Var = classProto.f1891G;
        Intrinsics.checkNotNullExpressionValue(e0Var, "getVersionRequirementTable(...)");
        D6.e eVarA = outerContext.a(this, list, nameResolver, gVar, T8.a.g(e0Var), metadataVersion);
        this.f8518l = eVarA;
        boolean zR = AbstractC4549a.r(Fa.e.f3060m, classProto.f1895d, "get(...)");
        EnumC3812g enumC3812g3 = EnumC3812g.f34004c;
        Va.j jVar = (Va.j) eVarA.f1488a;
        if (enumC3812g2 == enumC3812g3) {
            sVar = new Sa.s(jVar.f7995a, this, zR || Intrinsics.areEqual(jVar.f8011s.d(), Boolean.TRUE));
        } else {
            sVar = Sa.n.f7370b;
        }
        this.f8519m = sVar;
        this.f8520n = new i(this);
        C3804T c3804t = C3801P.f33979d;
        Ya.o storageManager = jVar.f7995a;
        ((C0722l) jVar.f8009q).getClass();
        Wa.b scopeFactory = new Wa.b(i10, this, i7);
        c3804t.getClass();
        C0716f kotlinTypeRefinerForOwnerModule = C0716f.f9138a;
        Intrinsics.checkNotNullParameter(this, "classDescriptor");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        Intrinsics.checkNotNullParameter(scopeFactory, "scopeFactory");
        this.f8521o = new C3801P(this, storageManager, scopeFactory);
        this.f8522p = enumC3812g2 == enumC3812g3 ? new Y1.h(this) : null;
        InterfaceC3817l interfaceC3817l = (InterfaceC3817l) outerContext.f1490c;
        this.f8523q = interfaceC3817l;
        d dVar = new d(this, i9);
        Ya.o oVar = jVar.f7995a;
        Ya.l lVar = (Ya.l) oVar;
        lVar.getClass();
        this.f8524r = new Ya.h(lVar, dVar);
        d dVar2 = new d(this, i10);
        Ya.l lVar2 = (Ya.l) oVar;
        lVar2.getClass();
        this.f8525s = new Ya.i(lVar2, dVar2);
        d dVar3 = new d(this, i7);
        Ya.l lVar3 = (Ya.l) oVar;
        lVar3.getClass();
        this.f8526t = new Ya.h(lVar3, dVar3);
        d dVar4 = new d(this, 3);
        Ya.l lVar4 = (Ya.l) oVar;
        lVar4.getClass();
        this.f8527u = new Ya.i(lVar4, dVar4);
        d dVar5 = new d(this, 4);
        Ya.l lVar5 = (Ya.l) oVar;
        lVar5.getClass();
        this.f8528v = new Ya.h(lVar5, dVar5);
        k kVar = interfaceC3817l instanceof k ? (k) interfaceC3817l : null;
        this.f8529w = new Va.u(classProto, (Fa.f) eVarA.f1489b, (Fa.g) eVarA.f1491d, sourceElement, kVar != null ? kVar.f8529w : null);
        this.f8530x = !Fa.e.f3052c.c(classProto.f1895d).booleanValue() ? C3860g.f34179a : new y(oVar, new d(this, 5));
    }

    @Override // ka.InterfaceC3811f
    public final ka.X I() {
        return (ka.X) this.f8528v.invoke();
    }

    @Override // ka.InterfaceC3831z
    public final boolean L() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // na.AbstractC4064b, ka.InterfaceC3811f
    public final List M() {
        D6.e eVar = this.f8518l;
        Fa.g typeTable = (Fa.g) eVar.f1491d;
        C0387j c0387j = this.f8513e;
        Intrinsics.checkNotNullParameter(c0387j, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List list = c0387j.f1902m;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List list2 = c0387j.f1903n;
            Intrinsics.checkNotNullExpressionValue(list2, "getContextReceiverTypeIdList(...)");
            List<Integer> list3 = list2;
            arrayList = new ArrayList(K9.q.k0(list3, 10));
            for (Integer num : list3) {
                Intrinsics.checkNotNull(num);
                arrayList.add(typeTable.a(num.intValue()));
            }
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C4082t(s0(), new Ta.a(this, ((D) eVar.f1495h).g((Q) it.next()), (Ia.f) null), C3860g.f34179a));
        }
        return arrayList2;
    }

    @Override // ka.InterfaceC3811f
    public final boolean O() {
        return Fa.e.f3055f.c(this.f8513e.f1895d) == EnumC0386i.COMPANION_OBJECT;
    }

    @Override // ka.InterfaceC3811f
    public final boolean S() {
        return AbstractC4549a.r(Fa.e.f3059l, this.f8513e.f1895d, "get(...)");
    }

    @Override // ka.InterfaceC3831z
    public final boolean W() {
        return AbstractC4549a.r(Fa.e.j, this.f8513e.f1895d, "get(...)");
    }

    @Override // ka.InterfaceC3811f
    public final Sa.o X() {
        return this.f8519m;
    }

    @Override // ka.InterfaceC3811f
    public final InterfaceC3811f Y() {
        return (InterfaceC3811f) this.f8526t.invoke();
    }

    public final h b0() {
        ((C0722l) ((Va.j) this.f8518l.f1488a).f8009q).getClass();
        return (h) this.f8521o.a(C0716f.f9138a);
    }

    public final B c0(Ia.f fVar) {
        Iterator it = b0().d(fVar, EnumC4419c.f37293g).iterator();
        boolean z3 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z3) {
                    break;
                }
            } else {
                Object next = it.next();
                if (((InterfaceC3800O) next).C() == null) {
                    if (z3) {
                        break;
                    }
                    z3 = true;
                    obj = next;
                }
            }
        }
        obj = null;
        InterfaceC3800O interfaceC3800O = (InterfaceC3800O) obj;
        return (B) (interfaceC3800O != null ? interfaceC3800O.getType() : null);
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        return this.f8523q;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3815j
    public final List g() {
        return ((D) this.f8518l.f1495h).b();
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return this.f8530x;
    }

    @Override // ka.InterfaceC3811f
    public final EnumC3812g getKind() {
        return this.k;
    }

    @Override // ka.InterfaceC3818m
    public final InterfaceC3803S getSource() {
        return this.f8515g;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z, ka.InterfaceC3820o
    public final C3821p getVisibility() {
        return this.j;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z
    public final EnumC3786A h() {
        return this.f8517i;
    }

    @Override // ka.InterfaceC3831z
    public final boolean isExternal() {
        return AbstractC4549a.r(Fa.e.f3058i, this.f8513e.f1895d, "get(...)");
    }

    @Override // ka.InterfaceC3811f
    public final boolean isInline() {
        if (Fa.e.k.c(this.f8513e.f1895d).booleanValue()) {
            Fa.a aVar = this.f8514f;
            int i7 = aVar.f3030b;
            if (i7 < 1) {
                return true;
            }
            if (i7 <= 1) {
                int i9 = aVar.f3031c;
                if (i9 < 4) {
                    return true;
                }
                if (i9 <= 4 && aVar.f3032d <= 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final boolean isValue() {
        return Fa.e.k.c(this.f8513e.f1895d).booleanValue() && this.f8514f.a(1, 4, 2);
    }

    @Override // na.AbstractC4087y
    public final Sa.o k(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f8521o.a(kotlinTypeRefiner);
    }

    @Override // ka.InterfaceC3814i
    public final P l() {
        return this.f8520n;
    }

    @Override // ka.InterfaceC3811f
    public final Collection m() {
        return (Collection) this.f8525s.invoke();
    }

    @Override // ka.InterfaceC3811f
    public final Collection p() {
        return (Collection) this.f8527u.invoke();
    }

    @Override // ka.InterfaceC3815j
    public final boolean q() {
        return AbstractC4549a.r(Fa.e.f3056g, this.f8513e.f1895d, "get(...)");
    }

    @Override // ka.InterfaceC3811f
    public final boolean r0() {
        return AbstractC4549a.r(Fa.e.f3057h, this.f8513e.f1895d, "get(...)");
    }

    @Override // ka.InterfaceC3811f
    public final C4070h t() {
        return (C4070h) this.f8524r.invoke();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("deserialized ");
        sb2.append(W() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }
}
