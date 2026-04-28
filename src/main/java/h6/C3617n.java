package h6;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: h6.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3617n extends AbstractCollection implements List {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Collection f32732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3617n f32733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Collection f32734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC3618o f32735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC3618o f32736f;

    public C3617n(AbstractC3618o abstractC3618o, Object obj, List list, C3617n c3617n) {
        this.f32736f = abstractC3618o;
        this.f32735e = abstractC3618o;
        this.f32731a = obj;
        this.f32732b = list;
        this.f32733c = c3617n;
        this.f32734d = c3617n == null ? null : c3617n.f32732b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c();
        boolean zIsEmpty = this.f32732b.isEmpty();
        boolean zAdd = this.f32732b.add(obj);
        if (zAdd) {
            this.f32735e.f32741e++;
            if (zIsEmpty) {
                b();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f32732b.addAll(collection);
        if (zAddAll) {
            this.f32735e.f32741e += this.f32732b.size() - size;
            if (size == 0) {
                b();
            }
        }
        return zAddAll;
    }

    public final void b() {
        C3617n c3617n = this.f32733c;
        if (c3617n != null) {
            c3617n.b();
        } else {
            this.f32735e.f32740d.put(this.f32731a, this.f32732b);
        }
    }

    public final void c() {
        Collection collection;
        C3617n c3617n = this.f32733c;
        if (c3617n != null) {
            c3617n.c();
            if (c3617n.f32732b != this.f32734d) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f32732b.isEmpty() || (collection = (Collection) this.f32735e.f32740d.get(this.f32731a)) == null) {
                return;
            }
            this.f32732b = collection;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f32732b.clear();
        this.f32735e.f32741e -= size;
        g();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        c();
        return this.f32732b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        c();
        return this.f32732b.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        c();
        return this.f32732b.equals(obj);
    }

    public final void g() {
        C3617n c3617n = this.f32733c;
        if (c3617n != null) {
            c3617n.g();
        } else if (this.f32732b.isEmpty()) {
            this.f32735e.f32740d.remove(this.f32731a);
        }
    }

    @Override // java.util.List
    public final Object get(int i7) {
        c();
        return ((List) this.f32732b).get(i7);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        c();
        return this.f32732b.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        c();
        return ((List) this.f32732b).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        c();
        return new C3608e(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        c();
        return ((List) this.f32732b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        c();
        return new C3616m(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        c();
        boolean zRemove = this.f32732b.remove(obj);
        if (zRemove) {
            AbstractC3618o abstractC3618o = this.f32735e;
            abstractC3618o.f32741e--;
            g();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f32732b.removeAll(collection);
        if (zRemoveAll) {
            this.f32735e.f32741e += this.f32732b.size() - size;
            g();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f32732b.retainAll(collection);
        if (zRetainAll) {
            this.f32735e.f32741e += this.f32732b.size() - size;
            g();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i7, Object obj) {
        c();
        return ((List) this.f32732b).set(i7, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        c();
        return this.f32732b.size();
    }

    @Override // java.util.List
    public final List subList(int i7, int i9) {
        c();
        List listSubList = ((List) this.f32732b).subList(i7, i9);
        C3617n c3617n = this.f32733c;
        if (c3617n == null) {
            c3617n = this;
        }
        AbstractC3618o abstractC3618o = this.f32736f;
        abstractC3618o.getClass();
        boolean z3 = listSubList instanceof RandomAccess;
        Object obj = this.f32731a;
        return z3 ? new C3613j(abstractC3618o, obj, listSubList, c3617n) : new C3617n(abstractC3618o, obj, listSubList, c3617n);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        c();
        return this.f32732b.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i7) {
        c();
        return new C3616m(this, i7);
    }

    @Override // java.util.List
    public final Object remove(int i7) {
        c();
        Object objRemove = ((List) this.f32732b).remove(i7);
        AbstractC3618o abstractC3618o = this.f32736f;
        abstractC3618o.f32741e--;
        g();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i7, Object obj) {
        c();
        boolean zIsEmpty = this.f32732b.isEmpty();
        ((List) this.f32732b).add(i7, obj);
        this.f32736f.f32741e++;
        if (zIsEmpty) {
            b();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i7, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f32732b).addAll(i7, collection);
        if (zAddAll) {
            this.f32736f.f32741e += this.f32732b.size() - size;
            if (size == 0) {
                b();
            }
        }
        return zAddAll;
    }
}
