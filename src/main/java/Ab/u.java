package ab;

import K9.w;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.C0667f;
import Za.C0672k;
import Za.C0684x;
import Za.J;
import Za.K;
import Za.P;
import Za.e0;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f9165a = new u();

    public static ArrayList a(AbstractCollection abstractCollection, W9.p pVar) {
        ArrayList arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            B b8 = (B) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    B b10 = (B) it2.next();
                    if (b10 != b8) {
                        Intrinsics.checkNotNull(b10);
                        Intrinsics.checkNotNull(b8);
                        if (((Boolean) pVar.invoke(b10, b8)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7, types: [Za.K, gb.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [Za.K] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v19, types: [Za.B] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [Za.B, Za.y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.Set] */
    public final B b(ArrayList types) {
        B b8;
        B b10;
        Intrinsics.checkNotNullParameter(types, "types");
        types.size();
        ArrayList<B> arrayList = new ArrayList();
        Iterator it = types.iterator();
        while (it.hasNext()) {
            B b11 = (B) it.next();
            if (b11.h0() instanceof C0684x) {
                Collection collectionE = b11.h0().e();
                Intrinsics.checkNotNullExpressionValue(collectionE, "getSupertypes(...)");
                Collection<AbstractC0685y> collection = collectionE;
                ArrayList arrayList2 = new ArrayList(K9.q.k0(collection, 10));
                for (AbstractC0685y abstractC0685y : collection) {
                    Intrinsics.checkNotNull(abstractC0685y);
                    B bF = AbstractC0664c.F(abstractC0685y);
                    if (b11.m0()) {
                        bF = bF.u0(true);
                    }
                    arrayList2.add(bF);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(b11);
            }
        }
        s sVarA = s.f9159a;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            sVarA = sVarA.a((e0) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (B bU0 : arrayList) {
            if (sVarA == s.f9162d) {
                if (bU0 instanceof C0718h) {
                    C0718h c0718h = (C0718h) bU0;
                    Intrinsics.checkNotNullParameter(c0718h, "<this>");
                    bU0 = new C0718h(c0718h.f9140b, c0718h.f9141c, c0718h.f9142d, c0718h.f9143e, c0718h.f9144f, true);
                }
                Intrinsics.checkNotNullParameter(bU0, "<this>");
                B bM = C0667f.m(bU0, false);
                bU0 = (bM == null && (bM = AbstractC0664c.o(bU0)) == null) ? bU0.u0(false) : bM;
            }
            linkedHashSet.add(bU0);
        }
        ArrayList arrayList3 = new ArrayList(K9.q.k0(types, 10));
        Iterator it3 = types.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((B) it3.next()).c0());
        }
        Iterator it4 = arrayList3.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it4.next();
        while (it4.hasNext()) {
            K other = (K) it4.next();
            next = (K) next;
            next.getClass();
            Intrinsics.checkNotNullParameter(other, "other");
            if (!next.isEmpty() || !other.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                Collection collectionValues = ((ConcurrentHashMap) K.f8938b.f8936b).values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    C0672k c0672k = (C0672k) next.f32414a.get(iIntValue);
                    C0672k c0672k2 = (C0672k) other.f32414a.get(iIntValue);
                    if (c0672k != null) {
                        if (!Intrinsics.areEqual(c0672k2, c0672k)) {
                            c0672k = null;
                        }
                        c0672k2 = c0672k;
                    } else if (c0672k2 == null || !Intrinsics.areEqual(c0672k, c0672k2)) {
                        c0672k2 = null;
                    }
                    jb.m.b(arrayList4, c0672k2);
                }
                next = J.k(arrayList4);
            }
        }
        K k = (K) next;
        if (linkedHashSet.size() == 1) {
            b10 = (B) K9.t.S0(linkedHashSet);
        } else {
            ArrayList types2 = a(linkedHashSet, new t(2, this, 0));
            types2.isEmpty();
            Intrinsics.checkNotNullParameter(types2, "types");
            Na.m[] mVarArr = Na.m.f5984a;
            if (types2.isEmpty()) {
                b8 = null;
            } else {
                Iterator it6 = types2.iterator();
                if (!it6.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                ?? next2 = it6.next();
                while (it6.hasNext()) {
                    B b12 = (B) it6.next();
                    next2 = (B) next2;
                    if (next2 != 0 && b12 != null) {
                        P pH0 = next2.h0();
                        P pH02 = b12.h0();
                        boolean z3 = pH0 instanceof Na.n;
                        if (z3 && (pH02 instanceof Na.n)) {
                            Set set = ((Na.n) pH0).f5985a;
                            Set other2 = ((Na.n) pH02).f5985a;
                            Intrinsics.checkNotNullParameter(set, "<this>");
                            Intrinsics.checkNotNullParameter(other2, "other");
                            Set setF1 = K9.t.f1(set);
                            K9.r.o0(other2, setF1);
                            Na.n constructor = new Na.n(setF1);
                            K.f8938b.getClass();
                            K attributes = K.f8939c;
                            Intrinsics.checkNotNullParameter(attributes, "attributes");
                            Intrinsics.checkNotNullParameter(constructor, "constructor");
                            next2 = AbstractC0664c.w(bb.l.a(bb.h.f11862c, true, "unknown integer literal type"), attributes, constructor, w.f4882a, false);
                        } else if (z3) {
                            if (!((Na.n) pH0).f5985a.contains(b12)) {
                                b12 = null;
                            }
                            next2 = b12;
                        } else if (!(pH02 instanceof Na.n) || !((Na.n) pH02).f5985a.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                b8 = (B) next2;
            }
            if (b8 != null) {
                b10 = b8;
            } else {
                InterfaceC0721k.f9153b.getClass();
                ArrayList arrayListA = a(types2, new t(2, C0720j.f9152b, 1));
                arrayListA.isEmpty();
                b10 = arrayListA.size() < 2 ? (B) K9.t.S0(arrayListA) : new C0684x(linkedHashSet).b();
            }
        }
        return b10.w0(k);
    }
}
