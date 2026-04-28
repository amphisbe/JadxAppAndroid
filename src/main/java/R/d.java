package r;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Collection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f36543a;

    public d(e eVar) {
        this.f36543a = eVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f36543a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f36543a.h(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f36543a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C4297a(this.f36543a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        e eVar = this.f36543a;
        int iH = eVar.h(obj);
        if (iH < 0) {
            return false;
        }
        eVar.k(iH);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        e eVar = this.f36543a;
        int i7 = eVar.f36573c;
        int i9 = 0;
        boolean z3 = false;
        while (i9 < i7) {
            if (collection.contains(eVar.m(i9))) {
                eVar.k(i9);
                i9--;
                i7--;
                z3 = true;
            }
            i9++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        e eVar = this.f36543a;
        int i7 = eVar.f36573c;
        int i9 = 0;
        boolean z3 = false;
        while (i9 < i7) {
            if (!collection.contains(eVar.m(i9))) {
                eVar.k(i9);
                i9--;
                i7--;
                z3 = true;
            }
            i9++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f36543a.f36573c;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        e eVar = this.f36543a;
        int i7 = eVar.f36573c;
        Object[] objArr = new Object[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            objArr[i9] = eVar.m(i9);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f36543a.o(1, objArr);
    }
}
