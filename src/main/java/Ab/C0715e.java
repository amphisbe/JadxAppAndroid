package ab;

import Za.AbstractC0664c;
import Za.AbstractC0680t;
import Za.AbstractC0685y;
import Za.B;
import Za.C0684x;
import Za.P;
import Za.U;
import Za.e0;
import Za.f0;
import db.EnumC3327b;
import db.InterfaceC3329d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ab.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0715e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0715e f9137a = new C0715e();

    public static B b(B b8) {
        AbstractC0685y abstractC0685yB;
        P pH0 = b8.h0();
        C0684x c0684x = null;
        e0VarT0 = null;
        e0 e0VarT0 = null;
        if (pH0 instanceof Ma.c) {
            Ma.c cVar = (Ma.c) pH0;
            U u10 = cVar.f5823a;
            if (u10.a() != f0.f8985d) {
                u10 = null;
            }
            if (u10 != null && (abstractC0685yB = u10.b()) != null) {
                e0VarT0 = abstractC0685yB.t0();
            }
            e0 e0Var = e0VarT0;
            if (cVar.f5824b == null) {
                Collection collectionE = cVar.e();
                ArrayList supertypes = new ArrayList(K9.q.k0(collectionE, 10));
                Iterator it = collectionE.iterator();
                while (it.hasNext()) {
                    supertypes.add(((AbstractC0685y) it.next()).t0());
                }
                U projection = cVar.f5823a;
                Intrinsics.checkNotNullParameter(projection, "projection");
                Intrinsics.checkNotNullParameter(supertypes, "supertypes");
                cVar.f5824b = new C0719i(projection, new Xa.e(1, supertypes), null, null, 8);
            }
            EnumC3327b enumC3327b = EnumC3327b.f31166a;
            C0719i c0719i = cVar.f5824b;
            Intrinsics.checkNotNull(c0719i);
            return new C0718h(enumC3327b, c0719i, e0Var, b8.c0(), b8.m0(), 32);
        }
        if (!(pH0 instanceof C0684x) || !b8.m0()) {
            return b8;
        }
        C0684x c0684x2 = (C0684x) pH0;
        LinkedHashSet linkedHashSet = c0684x2.f9019b;
        ArrayList typesToIntersect = new ArrayList(K9.q.k0(linkedHashSet, 10));
        Iterator it2 = linkedHashSet.iterator();
        boolean z3 = false;
        while (it2.hasNext()) {
            typesToIntersect.add(com.bumptech.glide.e.y((AbstractC0685y) it2.next()));
            z3 = true;
        }
        if (z3) {
            AbstractC0685y abstractC0685y = c0684x2.f9018a;
            e0 e0VarY = abstractC0685y != null ? com.bumptech.glide.e.y(abstractC0685y) : null;
            Intrinsics.checkNotNullParameter(typesToIntersect, "typesToIntersect");
            typesToIntersect.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(typesToIntersect);
            linkedHashSet2.hashCode();
            C0684x c0684x3 = new C0684x(linkedHashSet2);
            c0684x3.f9018a = e0VarY;
            c0684x = c0684x3;
        }
        if (c0684x != null) {
            c0684x2 = c0684x;
        }
        return c0684x2.b();
    }

    public final e0 a(InterfaceC3329d type) {
        e0 e0VarF;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(type instanceof AbstractC0685y)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        e0 origin = ((AbstractC0685y) type).t0();
        if (origin instanceof B) {
            e0VarF = b((B) origin);
        } else {
            if (!(origin instanceof AbstractC0680t)) {
                throw new A0.f();
            }
            AbstractC0680t abstractC0680t = (AbstractC0680t) origin;
            B b8 = b(abstractC0680t.f9011b);
            B b10 = abstractC0680t.f9012c;
            B b11 = b(b10);
            e0VarF = (b8 == abstractC0680t.f9011b && b11 == b10) ? origin : AbstractC0664c.f(b8, b11);
        }
        Wa.b transform = new Wa.b(1, this, 3);
        Intrinsics.checkNotNullParameter(e0VarF, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(transform, "transform");
        AbstractC0685y abstractC0685yG = AbstractC0664c.g(origin);
        return AbstractC0664c.H(e0VarF, abstractC0685yG != null ? (AbstractC0685y) transform.invoke(abstractC0685yG) : null);
    }
}
