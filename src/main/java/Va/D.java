package Va;

import Da.Q;
import Da.W;
import K9.F;
import Za.AbstractC0685y;
import Za.C0672k;
import Za.C0676o;
import Za.J;
import Za.K;
import Za.P;
import Za.U;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D6.e f7971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f7972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ya.j f7975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ya.j f7976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f7977g;

    public D(D6.e c5, D d9, List typeParameterProtos, String debugName, String containerPresentableName) {
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(typeParameterProtos, "typeParameterProtos");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(containerPresentableName, "containerPresentableName");
        this.f7971a = c5;
        this.f7972b = d9;
        this.f7973c = debugName;
        this.f7974d = containerPresentableName;
        this.f7975e = ((Ya.l) ((j) c5.f1488a).f7995a).c(new z(this, 0));
        this.f7976f = ((Ya.l) ((j) c5.f1488a).f7995a).c(new z(this, 1));
        if (typeParameterProtos.isEmpty()) {
            F.x();
            linkedHashMap = K9.x.f4883a;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = typeParameterProtos.iterator();
            int i7 = 0;
            while (it.hasNext()) {
                W w9 = (W) it.next();
                linkedHashMap.put(Integer.valueOf(w9.f1728d), new Xa.x(this.f7971a, w9, i7));
                i7++;
            }
        }
        this.f7977g = linkedHashMap;
    }

    public static Za.B a(Za.B b8, AbstractC0685y abstractC0685y) {
        ha.i iVarN = com.bumptech.glide.e.n(b8);
        InterfaceC3861h annotations = b8.getAnnotations();
        AbstractC0685y abstractC0685yA = S3.b.A(b8);
        List listV = S3.b.v(b8);
        List listY0 = K9.t.y0(S3.b.C(b8));
        ArrayList arrayList = new ArrayList(K9.q.k0(listY0, 10));
        Iterator it = listY0.iterator();
        while (it.hasNext()) {
            arrayList.add(((U) it.next()).b());
        }
        return S3.b.q(iVarN, annotations, abstractC0685yA, listV, arrayList, abstractC0685y, true).u0(b8.m0());
    }

    public static final ArrayList e(Q q10, D d9) {
        List list = q10.f1678d;
        Intrinsics.checkNotNullExpressionValue(list, "getArgumentList(...)");
        List list2 = list;
        Q qY = P4.f.y(q10, (Fa.g) d9.f7971a.f1491d);
        Iterable iterableE = qY != null ? e(qY, d9) : null;
        if (iterableE == null) {
            iterableE = K9.w.f4882a;
        }
        return K9.t.Q0(iterableE, list2);
    }

    public static K f(List list, InterfaceC3861h annotations, P p7, InterfaceC3817l interfaceC3817l) {
        K k;
        List list2 = list;
        ArrayList arrayList = new ArrayList(K9.q.k0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((C0676o) it.next()).getClass();
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            if (annotations.isEmpty()) {
                K.f8938b.getClass();
                k = K.f8939c;
            } else {
                J j = K.f8938b;
                List listX = Yb.l.X(new C0672k(annotations));
                j.getClass();
                k = J.k(listX);
            }
            arrayList.add(k);
        }
        ArrayList arrayListL0 = K9.q.l0(arrayList);
        K.f8938b.getClass();
        return J.k(arrayListL0);
    }

    public static final InterfaceC3811f h(D d9, Q q10, int i7) {
        Ia.b bVarO = com.bumptech.glide.e.o((Fa.f) d9.f7971a.f1489b, i7);
        lb.q qVarV = lb.k.V(lb.k.T(new z(d9, 2), q10), B.f7969a);
        Intrinsics.checkNotNullParameter(qVarV, "<this>");
        ArrayList destination = new ArrayList();
        Intrinsics.checkNotNullParameter(qVarV, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Iterator it = qVarV.iterator();
        while (true) {
            lb.p pVar = (lb.p) it;
            if (!pVar.hasNext()) {
                break;
            }
            destination.add(pVar.next());
        }
        int iL = lb.k.L(lb.k.T(C.f7970a, bVarO));
        while (destination.size() < iL) {
            destination.add(0);
        }
        return ((j) d9.f7971a.f1488a).f8004l.t(bVarO, destination);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final List b() {
        return K9.t.c1(this.f7977g.values());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final ka.W c(int i7) {
        ka.W w9 = (ka.W) this.f7977g.get(Integer.valueOf(i7));
        if (w9 != null) {
            return w9;
        }
        D d9 = this.f7972b;
        if (d9 != null) {
            return d9.c(i7);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03ab A[PHI: r5
  0x03ab: PHI (r5v11 Za.B) = (r5v10 Za.B), (r5v16 Za.B) binds: [B:151:0x03c6, B:145:0x039d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Za.B d(Da.Q r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 1044
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Va.D.d(Da.Q, boolean):Za.B");
    }

    public final AbstractC0685y g(Q proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        if (!((proto.f1677c & 2) == 2)) {
            return d(proto, true);
        }
        D6.e eVar = this.f7971a;
        String string = ((Fa.f) eVar.f1489b).getString(proto.f1680f);
        Za.B bD = d(proto, true);
        Intrinsics.checkNotNullParameter(proto, "<this>");
        Fa.g typeTable = (Fa.g) eVar.f1491d;
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        int i7 = proto.f1677c;
        Q qA = (i7 & 4) == 4 ? proto.f1681g : (i7 & 8) == 8 ? typeTable.a(proto.f1682h) : null;
        Intrinsics.checkNotNull(qA);
        return ((j) eVar.f1488a).j.a(proto, string, bD, d(qA, true));
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f7973c);
        D d9 = this.f7972b;
        if (d9 == null) {
            str = "";
        } else {
            str = ". Child of " + d9.f7973c;
        }
        sb2.append(str);
        return sb2.toString();
    }
}
