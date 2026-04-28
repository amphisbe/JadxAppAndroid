package Za;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import ya.C4724a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bb.i f8969a = bb.l.c(bb.k.f11891l, new String[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bb.i f8970b = bb.l.c(bb.k.f11890i, new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f8971c = new b0("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b0 f8972d = new b0("UNIT_EXPECTED_TYPE");

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r27) {
        /*
            Method dump skipped, instruction units count: 774
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.c0.a(int):void");
    }

    public static boolean b(AbstractC0685y abstractC0685y) {
        if (abstractC0685y == null) {
            a(28);
            throw null;
        }
        if (abstractC0685y.m0()) {
            return true;
        }
        if (!AbstractC0664c.l(abstractC0685y)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        e0 e0VarT0 = abstractC0685y.t0();
        Intrinsics.checkNotNull(e0VarT0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return b(((AbstractC0680t) e0VarT0).f9012c);
    }

    public static boolean c(AbstractC0685y abstractC0685y, W9.l lVar, jb.j jVar) {
        if (abstractC0685y == null) {
            return false;
        }
        e0 e0VarT0 = abstractC0685y.t0();
        if (l(abstractC0685y)) {
            return ((Boolean) lVar.invoke(e0VarT0)).booleanValue();
        }
        if (jVar != null && jVar.contains(abstractC0685y)) {
            return false;
        }
        if (((Boolean) lVar.invoke(e0VarT0)).booleanValue()) {
            return true;
        }
        if (jVar == null) {
            jVar = new jb.j();
        }
        jVar.add(abstractC0685y);
        AbstractC0680t abstractC0680t = e0VarT0 instanceof AbstractC0680t ? (AbstractC0680t) e0VarT0 : null;
        if (abstractC0680t != null && (c(abstractC0680t.f9011b, lVar, jVar) || c(abstractC0680t.f9012c, lVar, jVar))) {
            return true;
        }
        if ((e0VarT0 instanceof C0677p) && c(((C0677p) e0VarT0).f9006b, lVar, jVar)) {
            return true;
        }
        P pH0 = abstractC0685y.h0();
        if (pH0 instanceof C0684x) {
            Iterator it = ((C0684x) pH0).f9019b.iterator();
            while (it.hasNext()) {
                if (c((AbstractC0685y) it.next(), lVar, jVar)) {
                    return true;
                }
            }
            return false;
        }
        for (U u10 : abstractC0685y.b0()) {
            if (!u10.c() && c(u10.b(), lVar, jVar)) {
                return true;
            }
        }
        return false;
    }

    public static List d(List list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new G(((ka.W) it.next()).f()));
        }
        List listC1 = K9.t.c1(arrayList);
        if (listC1 != null) {
            return listC1;
        }
        a(17);
        throw null;
    }

    public static boolean e(AbstractC0685y abstractC0685y) {
        if (abstractC0685y == null) {
            a(27);
            throw null;
        }
        if (abstractC0685y.m0()) {
            return true;
        }
        if (AbstractC0664c.l(abstractC0685y)) {
            Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
            e0 e0VarT0 = abstractC0685y.t0();
            Intrinsics.checkNotNull(e0VarT0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
            if (e(((AbstractC0680t) e0VarT0).f9012c)) {
                return true;
            }
        }
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        if (abstractC0685y.t0() instanceof C0677p) {
            return false;
        }
        if (!f(abstractC0685y)) {
            P pH0 = abstractC0685y.h0();
            if (pH0 instanceof C0684x) {
                Iterator it = ((C0684x) pH0).f9019b.iterator();
                while (it.hasNext()) {
                    if (e((AbstractC0685y) it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (!(abstractC0685y.h0().d() instanceof InterfaceC3811f)) {
            Z zD = Z.d(abstractC0685y);
            Collection<AbstractC0685y> collectionE = abstractC0685y.h0().e();
            ArrayList arrayList = new ArrayList(collectionE.size());
            for (AbstractC0685y abstractC0685y2 : collectionE) {
                if (abstractC0685y2 == null) {
                    a(21);
                    throw null;
                }
                AbstractC0685y abstractC0685yJ = zD.j(abstractC0685y2, f0.f8984c);
                AbstractC0685y abstractC0685yH = abstractC0685yJ != null ? h(abstractC0685yJ, abstractC0685y.m0()) : null;
                if (abstractC0685yH != null) {
                    arrayList.add(abstractC0685yH);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (e((AbstractC0685y) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean f(AbstractC0685y abstractC0685y) {
        if (abstractC0685y == null) {
            a(60);
            throw null;
        }
        if ((abstractC0685y.h0().d() instanceof ka.W ? (ka.W) abstractC0685y.h0().d() : null) != null) {
            return true;
        }
        abstractC0685y.h0();
        return false;
    }

    public static e0 g(AbstractC0685y abstractC0685y, boolean z3) {
        if (abstractC0685y == null) {
            a(3);
            throw null;
        }
        e0 e0VarU0 = abstractC0685y.t0().u0(z3);
        if (e0VarU0 != null) {
            return e0VarU0;
        }
        a(4);
        throw null;
    }

    public static AbstractC0685y h(AbstractC0685y abstractC0685y, boolean z3) {
        if (abstractC0685y != null) {
            return z3 ? g(abstractC0685y, true) : abstractC0685y;
        }
        a(8);
        throw null;
    }

    public static B i(B b8, boolean z3) {
        if (b8 == null) {
            a(5);
            throw null;
        }
        if (!z3) {
            if (b8 != null) {
                return b8;
            }
            a(7);
            throw null;
        }
        B bX0 = b8.u0(true);
        if (bX0 != null) {
            return bX0;
        }
        a(6);
        throw null;
    }

    public static G j(ka.W w9) {
        if (w9 != null) {
            return new G(w9);
        }
        a(45);
        throw null;
    }

    public static U k(ka.W w9, C4724a c4724a) {
        if (w9 != null) {
            return c4724a.f39807a == a0.f8965a ? new G(AbstractC0664c.y(w9)) : new G(w9);
        }
        a(46);
        throw null;
    }

    public static boolean l(AbstractC0685y abstractC0685y) {
        if (abstractC0685y != null) {
            return abstractC0685y == f8971c || abstractC0685y == f8972d;
        }
        a(0);
        throw null;
    }
}
