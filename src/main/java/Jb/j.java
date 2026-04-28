package jb;

import K9.AbstractC0523g;
import K9.AbstractC0528l;
import K9.F;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends AbstractC0523g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f33524c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f33525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33526b;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Object obj2;
        int i7 = this.f33526b;
        if (i7 == 0) {
            this.f33525a = obj;
        } else if (i7 == 1) {
            if (Intrinsics.areEqual(this.f33525a, obj)) {
                return false;
            }
            this.f33525a = new Object[]{this.f33525a, obj};
        } else if (i7 < 5) {
            Object obj3 = this.f33525a;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj3;
            if (AbstractC0528l.q0(objArr, obj)) {
                return false;
            }
            int i9 = this.f33526b;
            if (i9 == 4) {
                Object[] elements = Arrays.copyOf(objArr, objArr.length);
                Intrinsics.checkNotNullParameter(elements, "elements");
                LinkedHashSet linkedHashSet = new LinkedHashSet(F.A(elements.length));
                AbstractC0528l.E0(elements, linkedHashSet);
                linkedHashSet.add(obj);
                obj2 = linkedHashSet;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, i9 + 1);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                obj2 = objArrCopyOf;
            }
            this.f33525a = obj2;
        } else {
            Object obj4 = this.f33525a;
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!TypeIntrinsics.asMutableSet(obj4).add(obj)) {
                return false;
            }
        }
        this.f33526b++;
        return true;
    }

    @Override // K9.AbstractC0523g
    public final int b() {
        return this.f33526b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f33525a = null;
        this.f33526b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (b() == 0) {
            return false;
        }
        if (b() == 1) {
            return Intrinsics.areEqual(this.f33525a, obj);
        }
        if (b() < 5) {
            Object obj2 = this.f33525a;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return AbstractC0528l.q0((Object[]) obj2, obj);
        }
        Object obj3 = this.f33525a;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (b() == 0) {
            return Collections.emptySet().iterator();
        }
        if (b() == 1) {
            return new i(this.f33525a);
        }
        if (b() < 5) {
            Object obj = this.f33525a;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new h((Object[]) obj);
        }
        Object obj2 = this.f33525a;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return TypeIntrinsics.asMutableSet(obj2).iterator();
    }
}
