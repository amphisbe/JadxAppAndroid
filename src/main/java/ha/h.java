package Ha;

import Da.C;
import Da.C0378a;
import Da.C0387j;
import Da.C0389l;
import Da.C0401y;
import Da.G;
import Da.Q;
import Da.Z;
import Ga.k;
import H0.v;
import J9.j;
import Ja.AbstractC0495b;
import Ja.C0500g;
import Ja.C0506m;
import K9.p;
import K9.q;
import K9.t;
import M4.l;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0500g f3865a;

    static {
        C0500g c0500g = new C0500g();
        c0500g.a(k.f3390a);
        c0500g.a(k.f3391b);
        c0500g.a(k.f3392c);
        c0500g.a(k.f3393d);
        c0500g.a(k.f3394e);
        c0500g.a(k.f3395f);
        c0500g.a(k.f3396g);
        c0500g.a(k.f3397h);
        c0500g.a(k.f3398i);
        c0500g.a(k.j);
        c0500g.a(k.k);
        c0500g.a(k.f3399l);
        c0500g.a(k.f3400m);
        c0500g.a(k.f3401n);
        Intrinsics.checkNotNullExpressionValue(c0500g, "apply(...)");
        f3865a = c0500g;
    }

    public static e a(C0389l proto, Fa.f nameResolver, Fa.g typeTable) {
        String strJ0;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        C0506m constructorSignature = k.f3390a;
        Intrinsics.checkNotNullExpressionValue(constructorSignature, "constructorSignature");
        Ga.c cVar = (Ga.c) l.o(proto, constructorSignature);
        String string = (cVar == null || (cVar.f3335b & 1) != 1) ? "<init>" : nameResolver.getString(cVar.f3336c);
        if (cVar == null || (cVar.f3335b & 2) != 2) {
            List list = proto.f1924e;
            Intrinsics.checkNotNullExpressionValue(list, "getValueParameterList(...)");
            List<Z> list2 = list;
            ArrayList arrayList = new ArrayList(q.k0(list2, 10));
            for (Z z3 : list2) {
                Intrinsics.checkNotNull(z3);
                String strE = e(P4.f.N(z3, typeTable), nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList.add(strE);
            }
            strJ0 = t.J0(arrayList, "", "(", ")V", null, 56);
        } else {
            strJ0 = nameResolver.getString(cVar.f3337d);
        }
        return new e(string, strJ0);
    }

    public static d b(G proto, Fa.f nameResolver, Fa.g typeTable, boolean z3) {
        String strE;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        C0506m propertySignature = k.f3393d;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        Ga.e eVar = (Ga.e) l.o(proto, propertySignature);
        if (eVar == null) {
            return null;
        }
        Ga.b bVar = (eVar.f3347b & 1) == 1 ? eVar.f3348c : null;
        if (bVar == null && z3) {
            return null;
        }
        int i7 = (bVar == null || (bVar.f3327b & 1) != 1) ? proto.f1599f : bVar.f3328c;
        if (bVar == null || (bVar.f3327b & 2) != 2) {
            strE = e(P4.f.D(proto, typeTable), nameResolver);
            if (strE == null) {
                return null;
            }
        } else {
            strE = nameResolver.getString(bVar.f3329d);
        }
        return new d(nameResolver.getString(i7), strE);
    }

    public static e c(C0401y proto, Fa.f nameResolver, Fa.g typeTable) {
        String strI;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        C0506m methodSignature = k.f3391b;
        Intrinsics.checkNotNullExpressionValue(methodSignature, "methodSignature");
        Ga.c cVar = (Ga.c) l.o(proto, methodSignature);
        int i7 = (cVar == null || (cVar.f3335b & 1) != 1) ? proto.f2013f : cVar.f3336c;
        if (cVar == null || (cVar.f3335b & 2) != 2) {
            List listG0 = p.g0(P4.f.A(proto, typeTable));
            List list = proto.f2020o;
            Intrinsics.checkNotNullExpressionValue(list, "getValueParameterList(...)");
            List<Z> list2 = list;
            ArrayList arrayList = new ArrayList(q.k0(list2, 10));
            for (Z z3 : list2) {
                Intrinsics.checkNotNull(z3);
                arrayList.add(P4.f.N(z3, typeTable));
            }
            ArrayList arrayListQ0 = t.Q0(arrayList, listG0);
            ArrayList arrayList2 = new ArrayList(q.k0(arrayListQ0, 10));
            Iterator it = arrayListQ0.iterator();
            while (it.hasNext()) {
                String strE = e((Q) it.next(), nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList2.add(strE);
            }
            String strE2 = e(P4.f.C(proto, typeTable), nameResolver);
            if (strE2 == null) {
                return null;
            }
            strI = com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), t.J0(arrayList2, "", "(", ")", null, 56), strE2);
        } else {
            strI = nameResolver.getString(cVar.f3337d);
        }
        return new e(nameResolver.getString(i7), strI);
    }

    public static final boolean d(G proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Fa.b bVar = c.f3853a;
        Object objI = proto.i(k.f3394e);
        Intrinsics.checkNotNullExpressionValue(objI, "getExtension(...)");
        Boolean boolC = bVar.c(((Number) objI).intValue());
        Intrinsics.checkNotNullExpressionValue(boolC, "get(...)");
        return boolC.booleanValue();
    }

    public static String e(Q q10, Fa.f fVar) {
        if (q10.n()) {
            return b.b(fVar.j0(q10.f1683i));
        }
        return null;
    }

    public static final j f(String[] data, String[] strings) throws Ja.q {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        byte[] bytes = a.a(data);
        Intrinsics.checkNotNullExpressionValue(bytes, "decodeBytes(...)");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        g gVarG = g(byteArrayInputStream, strings);
        C0378a c0378a = C0387j.f1884K;
        c0378a.getClass();
        v vVar = new v(byteArrayInputStream);
        AbstractC0495b abstractC0495b = (AbstractC0495b) c0378a.a(vVar, f3865a);
        try {
            vVar.b(0);
            if (abstractC0495b.isInitialized()) {
                return new j(gVarG, (C0387j) abstractC0495b);
            }
            Ja.q qVar = new Ja.q(new A0.f().getMessage());
            qVar.f4565a = abstractC0495b;
            throw qVar;
        } catch (Ja.q e2) {
            e2.f4565a = abstractC0495b;
            throw e2;
        }
    }

    public static g g(ByteArrayInputStream byteArrayInputStream, String[] strArr) {
        Ga.j jVar = (Ga.j) Ga.j.f3383h.b(byteArrayInputStream, f3865a);
        Intrinsics.checkNotNullExpressionValue(jVar, "parseDelimitedFrom(...)");
        return new g(jVar, strArr);
    }

    public static final j h(String[] data, String[] strings) throws Ja.q {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        byte[] bytes = a.a(data);
        Intrinsics.checkNotNullExpressionValue(bytes, "decodeBytes(...)");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        g gVarG = g(byteArrayInputStream, strings);
        C0378a c0378a = C.f1558l;
        c0378a.getClass();
        v vVar = new v(byteArrayInputStream);
        AbstractC0495b abstractC0495b = (AbstractC0495b) c0378a.a(vVar, f3865a);
        try {
            vVar.b(0);
            if (abstractC0495b.isInitialized()) {
                return new j(gVarG, (C) abstractC0495b);
            }
            Ja.q qVar = new Ja.q(new A0.f().getMessage());
            qVar.f4565a = abstractC0495b;
            throw qVar;
        } catch (Ja.q e2) {
            e2.f4565a = abstractC0495b;
            throw e2;
        }
    }
}
