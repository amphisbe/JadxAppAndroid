package Za;

import eb.C3409a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3855b;
import la.InterfaceC3861h;
import na.AbstractC4067e;
import na.AbstractC4074l;
import na.C4066d;

/* JADX INFO: loaded from: classes4.dex */
public final class I {
    static {
        new I();
    }

    public I() {
        C0667f reportStrategy = C0667f.f8983b;
        Intrinsics.checkNotNullParameter(reportStrategy, "reportStrategy");
    }

    public final void a(InterfaceC3861h interfaceC3861h, InterfaceC3861h interfaceC3861h2) {
        HashSet hashSet = new HashSet();
        Iterator it = interfaceC3861h.iterator();
        while (it.hasNext()) {
            hashSet.add(((InterfaceC3855b) it.next()).b());
        }
        Iterator it2 = interfaceC3861h2.iterator();
        while (it2.hasNext()) {
            InterfaceC3855b annotation = (InterfaceC3855b) it2.next();
            if (hashSet.contains(annotation.b())) {
                Intrinsics.checkNotNullParameter(annotation, "annotation");
            }
        }
    }

    public final B b(Y1.h hVar, K k, boolean z3, int i7, boolean z7) {
        K k9;
        f0 f0Var = f0.f8984c;
        ka.V v10 = (ka.V) hVar.f8619c;
        U uC = c(new G(((Xa.w) v10).H0(), f0Var), hVar, null, i7);
        AbstractC0685y abstractC0685yB = uC.b();
        Intrinsics.checkNotNullExpressionValue(abstractC0685yB, "getType(...)");
        B b8 = AbstractC0664c.b(abstractC0685yB);
        if (AbstractC0664c.k(b8)) {
            return b8;
        }
        uC.a();
        a(b8.getAnnotations(), AbstractC0673l.a(k));
        if (!AbstractC0664c.k(b8)) {
            if (AbstractC0664c.k(b8)) {
                k9 = b8.c0();
            } else {
                K other = b8.c0();
                Intrinsics.checkNotNullParameter(other, "other");
                if (k.isEmpty() && other.isEmpty()) {
                    k9 = k;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Collection collectionValues = ((ConcurrentHashMap) K.f8938b.f8936b).values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        C0672k c0672k = (C0672k) k.f32414a.get(iIntValue);
                        C0672k c0672k2 = (C0672k) other.f32414a.get(iIntValue);
                        if (c0672k != null) {
                            if (c0672k2 != null) {
                                c0672k = new C0672k(com.bumptech.glide.d.r(c0672k.f8999a, c0672k2.f8999a));
                            }
                            c0672k2 = c0672k;
                        } else if (c0672k2 == null) {
                            c0672k2 = null;
                        } else if (c0672k != null) {
                            c0672k2 = new C0672k(com.bumptech.glide.d.r(c0672k2.f8999a, c0672k.f8999a));
                        }
                        jb.m.b(arrayList, c0672k2);
                    }
                    k9 = J.k(arrayList);
                }
            }
            b8 = AbstractC0664c.r(b8, null, k9, 1);
        }
        B bI = c0.i(b8, z3);
        Intrinsics.checkNotNullExpressionValue(bI, "let(...)");
        if (!z7) {
            return bI;
        }
        C4066d c4066d = ((AbstractC4067e) v10).f35103h;
        Intrinsics.checkNotNullExpressionValue(c4066d, "getTypeConstructor(...)");
        return AbstractC0664c.G(bI, AbstractC0664c.w(Sa.n.f7370b, k, c4066d, (List) hVar.f8620d, z3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final U c(U u10, Y1.h hVar, ka.W w9, int i7) {
        f0 variance;
        f0 f0Var;
        f0 f0Var2;
        U g10;
        InterfaceC3817l typeAlias = (ka.V) hVar.f8619c;
        if (i7 > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + ((AbstractC4074l) typeAlias).getName());
        }
        if (u10.c()) {
            Intrinsics.checkNotNull(w9);
            G gJ = c0.j(w9);
            Intrinsics.checkNotNullExpressionValue(gJ, "makeStarProjection(...)");
            return gJ;
        }
        AbstractC0685y abstractC0685yB = u10.b();
        Intrinsics.checkNotNullExpressionValue(abstractC0685yB, "getType(...)");
        P constructor = abstractC0685yB.h0();
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        InterfaceC3814i interfaceC3814iD = constructor.d();
        U u11 = interfaceC3814iD instanceof ka.W ? (U) ((Map) hVar.f8621e).get(interfaceC3814iD) : null;
        if (u11 != null) {
            if (u11.c()) {
                Intrinsics.checkNotNull(w9);
                G gJ2 = c0.j(w9);
                Intrinsics.checkNotNullExpressionValue(gJ2, "makeStarProjection(...)");
                return gJ2;
            }
            e0 substitutedArgument = u11.b().t0();
            f0 f0VarA = u11.a();
            Intrinsics.checkNotNullExpressionValue(f0VarA, "getProjectionKind(...)");
            f0 f0VarA2 = u10.a();
            Intrinsics.checkNotNullExpressionValue(f0VarA2, "getProjectionKind(...)");
            if (f0VarA2 != f0VarA && f0VarA2 != (f0Var2 = f0.f8984c)) {
                if (f0VarA == f0Var2) {
                    f0VarA = f0VarA2;
                } else {
                    Intrinsics.checkNotNullParameter(typeAlias, "typeAlias");
                    Intrinsics.checkNotNullParameter(substitutedArgument, "substitutedArgument");
                }
            }
            if (w9 == null || (variance = w9.getVariance()) == null) {
                variance = f0.f8984c;
            }
            if (variance != f0VarA && variance != (f0Var = f0.f8984c)) {
                if (f0VarA == f0Var) {
                    f0VarA = f0Var;
                } else {
                    Intrinsics.checkNotNullParameter(typeAlias, "typeAlias");
                    Intrinsics.checkNotNullParameter(substitutedArgument, "substitutedArgument");
                }
            }
            a(abstractC0685yB.getAnnotations(), substitutedArgument.getAnnotations());
            B bI = c0.i(AbstractC0664c.b(substitutedArgument), abstractC0685yB.m0());
            Intrinsics.checkNotNullExpressionValue(bI, "makeNullableIfNeeded(...)");
            K kC0 = abstractC0685yB.c0();
            if (!AbstractC0664c.k(bI)) {
                if (AbstractC0664c.k(bI)) {
                    kC0 = bI.c0();
                } else {
                    K other = bI.c0();
                    kC0.getClass();
                    Intrinsics.checkNotNullParameter(other, "other");
                    if (!kC0.isEmpty() || !other.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        Collection collectionValues = ((ConcurrentHashMap) K.f8938b.f8936b).values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        Iterator it = collectionValues.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            C0672k c0672k = (C0672k) kC0.f32414a.get(iIntValue);
                            C0672k c0672k2 = (C0672k) other.f32414a.get(iIntValue);
                            if (c0672k != null) {
                                if (c0672k2 != null) {
                                    c0672k = new C0672k(com.bumptech.glide.d.r(c0672k.f8999a, c0672k2.f8999a));
                                }
                                c0672k2 = c0672k;
                            } else if (c0672k2 == null) {
                                c0672k2 = null;
                            } else if (c0672k != null) {
                                c0672k2 = new C0672k(com.bumptech.glide.d.r(c0672k2.f8999a, c0672k.f8999a));
                            }
                            jb.m.b(arrayList, c0672k2);
                        }
                        kC0 = J.k(arrayList);
                    }
                }
                bI = AbstractC0664c.r(bI, null, kC0, 1);
            }
            return new G(bI, f0VarA);
        }
        e0 e0VarT0 = u10.b().t0();
        Intrinsics.checkNotNullParameter(e0VarT0, "<this>");
        e0VarT0.t0();
        B b8 = AbstractC0664c.b(e0VarT0);
        if (!AbstractC0664c.k(b8)) {
            Intrinsics.checkNotNullParameter(b8, "<this>");
            C3409a predicate = C3409a.f31640c;
            Intrinsics.checkNotNullParameter(b8, "<this>");
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            if (c0.c(b8, predicate, null)) {
                P pH0 = b8.h0();
                InterfaceC3814i interfaceC3814iD2 = pH0.d();
                pH0.getParameters().size();
                b8.b0().size();
                if (interfaceC3814iD2 instanceof ka.W) {
                    g10 = u10;
                } else {
                    int i9 = 0;
                    if (interfaceC3814iD2 instanceof ka.V) {
                        ka.V typeAlias2 = (ka.V) interfaceC3814iD2;
                        if (hVar.y(typeAlias2)) {
                            Intrinsics.checkNotNullParameter(typeAlias2, "typeAlias");
                            return new G(bb.l.c(bb.k.f11887f, ((AbstractC4074l) typeAlias2).getName().f4115a), f0.f8984c);
                        }
                        List listB0 = b8.b0();
                        ArrayList arrayList2 = new ArrayList(K9.q.k0(listB0, 10));
                        for (Object obj : listB0) {
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                K9.p.j0();
                                throw null;
                            }
                            arrayList2.add(c((U) obj, hVar, (ka.W) pH0.getParameters().get(i9), i7 + 1));
                            i9 = i10;
                        }
                        B b10 = b(AbstractC0664c.e(hVar, typeAlias2, arrayList2), b8.c0(), b8.m0(), i7 + 1, false);
                        B bD = d(b8, hVar, i7);
                        Intrinsics.checkNotNullParameter(b10, "<this>");
                        b10.t0();
                        g10 = new G(AbstractC0664c.G(b10, bD), u10.a());
                    } else {
                        B bD2 = d(b8, hVar, i7);
                        Intrinsics.checkNotNullExpressionValue(Z.d(bD2), "create(...)");
                        for (Object obj2 : bD2.b0()) {
                            int i11 = i9 + 1;
                            if (i9 < 0) {
                                K9.p.j0();
                                throw null;
                            }
                            U u12 = (U) obj2;
                            if (!u12.c()) {
                                AbstractC0685y abstractC0685yB2 = u12.b();
                                Intrinsics.checkNotNullExpressionValue(abstractC0685yB2, "getType(...)");
                                Intrinsics.checkNotNullParameter(abstractC0685yB2, "<this>");
                                C3409a predicate2 = C3409a.f31639b;
                                Intrinsics.checkNotNullParameter(abstractC0685yB2, "<this>");
                                Intrinsics.checkNotNullParameter(predicate2, "predicate");
                                if (!c0.c(abstractC0685yB2, predicate2, null)) {
                                }
                            }
                            i9 = i11;
                        }
                        g10 = new G(bD2, u10.a());
                    }
                }
                return g10;
            }
        }
        return u10;
    }

    public final B d(B b8, Y1.h hVar, int i7) {
        P pH0 = b8.h0();
        List listB0 = b8.b0();
        ArrayList arrayList = new ArrayList(K9.q.k0(listB0, 10));
        int i9 = 0;
        for (Object obj : listB0) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                K9.p.j0();
                throw null;
            }
            U u10 = (U) obj;
            U uC = c(u10, hVar, (ka.W) pH0.getParameters().get(i9), i7 + 1);
            if (!uC.c()) {
                uC = new G(c0.h(uC.b(), u10.b().m0()), uC.a());
            }
            arrayList.add(uC);
            i9 = i10;
        }
        return AbstractC0664c.r(b8, arrayList, null, 2);
    }
}
