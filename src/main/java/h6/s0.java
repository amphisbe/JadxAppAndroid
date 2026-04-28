package h6;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 extends AbstractC3605b0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final s0 f32762g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient M f32763f;

    static {
        I i7 = M.f32673b;
        f32762g = new s0(l0.f32726e, j0.f32722a);
    }

    public s0(M m3, Comparator comparator) {
        super(comparator);
        this.f32763f = m3;
    }

    @Override // h6.W, h6.F
    public final M b() {
        return this.f32763f;
    }

    @Override // h6.F
    public final int c(int i7, Object[] objArr) {
        return this.f32763f.c(i7, objArr);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iU = u(obj, true);
        M m3 = this.f32763f;
        if (iU == m3.size()) {
            return null;
        }
        return m3.get(iU);
    }

    @Override // h6.F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return Collections.binarySearch(this.f32763f, obj, this.f32695d) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof i0) {
            collection = ((i0) collection).y();
        }
        Comparator comparator = this.f32695d;
        if (!AbstractC3622t.h(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        B0 it = iterator();
        Iterator it2 = collection.iterator();
        I i7 = (I) it;
        if (!i7.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = i7.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare < 0) {
                    if (!i7.hasNext()) {
                        return false;
                    }
                    next2 = i7.next();
                } else if (iCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iCompare > 0) {
                    break;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f32763f.s().listIterator(0);
    }

    @Override // h6.W, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.f32763f.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.f32695d;
        if (!AbstractC3622t.h(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            B0 it2 = iterator();
            do {
                I i7 = (I) it2;
                if (!i7.hasNext()) {
                    return true;
                }
                next = i7.next();
                next2 = it.next();
                if (next2 == null) {
                    break;
                }
            } while (comparator.compare(next, next2) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f32763f.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iT = t(obj, true) - 1;
        if (iT == -1) {
            return null;
        }
        return this.f32763f.get(iT);
    }

    @Override // h6.F
    public final Object[] g() {
        return this.f32763f.g();
    }

    @Override // h6.F
    public final int h() {
        return this.f32763f.h();
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iU = u(obj, false);
        M m3 = this.f32763f;
        if (iU == m3.size()) {
            return null;
        }
        return m3.get(iU);
    }

    @Override // h6.F
    public final int i() {
        return this.f32763f.i();
    }

    @Override // h6.F
    public final boolean j() {
        return this.f32763f.j();
    }

    @Override // h6.F
    /* JADX INFO: renamed from: k */
    public final B0 iterator() {
        return this.f32763f.listIterator(0);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f32763f.get(r0.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iT = t(obj, false) - 1;
        if (iT == -1) {
            return null;
        }
        return this.f32763f.get(iT);
    }

    public final s0 s(int i7, int i9) {
        M m3 = this.f32763f;
        if (i7 == 0 && i9 == m3.size()) {
            return this;
        }
        Comparator comparator = this.f32695d;
        return i7 < i9 ? new s0(m3.subList(i7, i9), comparator) : AbstractC3605b0.q(comparator);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f32763f.size();
    }

    public final int t(Object obj, boolean z3) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f32763f, obj, this.f32695d);
        return iBinarySearch >= 0 ? z3 ? iBinarySearch + 1 : iBinarySearch : ~iBinarySearch;
    }

    public final int u(Object obj, boolean z3) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f32763f, obj, this.f32695d);
        return iBinarySearch >= 0 ? z3 ? iBinarySearch : iBinarySearch + 1 : ~iBinarySearch;
    }
}
