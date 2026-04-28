package L9;

import K9.AbstractC0521e;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends AbstractC0521e implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f5367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f5370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f5371e;

    public b(Object[] backing, int i7, int i9, b bVar, c root) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        Intrinsics.checkNotNullParameter(root, "root");
        this.f5367a = backing;
        this.f5368b = i7;
        this.f5369c = i9;
        this.f5370d = bVar;
        this.f5371e = root;
        ((AbstractList) this).modCount = ((AbstractList) root).modCount;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f5371e.f5375c) {
            return new j(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        l();
        k();
        j(this.f5368b + this.f5369c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        l();
        k();
        int size = elements.size();
        i(this.f5368b + this.f5369c, elements, size);
        return size > 0;
    }

    @Override // K9.AbstractC0521e
    public final int b() {
        k();
        return this.f5369c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        l();
        k();
        n(this.f5368b, this.f5369c);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        k();
        if (obj != this) {
            if (obj instanceof List) {
                if (AbstractC3777b.a(this.f5367a, this.f5368b, this.f5369c, (List) obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // K9.AbstractC0521e
    public final Object g(int i7) {
        l();
        k();
        int i9 = this.f5369c;
        if (i7 < 0 || i7 >= i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        return m(this.f5368b + i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        k();
        int i9 = this.f5369c;
        if (i7 < 0 || i7 >= i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        return this.f5367a[this.f5368b + i7];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        k();
        Object[] objArr = this.f5367a;
        int i7 = this.f5369c;
        int iHashCode = 1;
        for (int i9 = 0; i9 < i7; i9++) {
            Object obj = objArr[this.f5368b + i9];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i7, Collection collection, int i9) {
        ((AbstractList) this).modCount++;
        c cVar = this.f5371e;
        b bVar = this.f5370d;
        if (bVar != null) {
            bVar.i(i7, collection, i9);
        } else {
            c cVar2 = c.f5372d;
            cVar.i(i7, collection, i9);
        }
        this.f5367a = cVar.f5373a;
        this.f5369c += i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        k();
        for (int i7 = 0; i7 < this.f5369c; i7++) {
            if (Intrinsics.areEqual(this.f5367a[this.f5368b + i7], obj)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        k();
        return this.f5369c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i7, Object obj) {
        ((AbstractList) this).modCount++;
        c cVar = this.f5371e;
        b bVar = this.f5370d;
        if (bVar != null) {
            bVar.j(i7, obj);
        } else {
            c cVar2 = c.f5372d;
            cVar.j(i7, obj);
        }
        this.f5367a = cVar.f5373a;
        this.f5369c++;
    }

    public final void k() {
        if (((AbstractList) this.f5371e).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void l() {
        if (this.f5371e.f5375c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        k();
        for (int i7 = this.f5369c - 1; i7 >= 0; i7--) {
            if (Intrinsics.areEqual(this.f5367a[this.f5368b + i7], obj)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object m(int i7) {
        Object objM;
        ((AbstractList) this).modCount++;
        b bVar = this.f5370d;
        if (bVar != null) {
            objM = bVar.m(i7);
        } else {
            c cVar = c.f5372d;
            objM = this.f5371e.m(i7);
        }
        this.f5369c--;
        return objM;
    }

    public final void n(int i7, int i9) {
        if (i9 > 0) {
            ((AbstractList) this).modCount++;
        }
        b bVar = this.f5370d;
        if (bVar != null) {
            bVar.n(i7, i9);
        } else {
            c cVar = c.f5372d;
            this.f5371e.n(i7, i9);
        }
        this.f5369c -= i9;
    }

    public final int o(int i7, int i9, Collection collection, boolean z3) {
        int iO;
        b bVar = this.f5370d;
        if (bVar != null) {
            iO = bVar.o(i7, i9, collection, z3);
        } else {
            c cVar = c.f5372d;
            iO = this.f5371e.o(i7, i9, collection, z3);
        }
        if (iO > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f5369c -= iO;
        return iO;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        l();
        k();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            g(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        l();
        k();
        return o(this.f5368b, this.f5369c, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        l();
        k();
        return o(this.f5368b, this.f5369c, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        l();
        k();
        int i9 = this.f5369c;
        if (i7 < 0 || i7 >= i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        Object[] objArr = this.f5367a;
        int i10 = this.f5368b;
        Object obj2 = objArr[i10 + i7];
        objArr[i10 + i7] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i7, int i9) {
        U8.b.n(i7, i9, this.f5369c);
        return new b(this.f5367a, this.f5368b + i7, i9 - i7, this, this.f5371e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        k();
        int length = array.length;
        int i7 = this.f5369c;
        int i9 = this.f5368b;
        if (length < i7) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f5367a, i9, i7 + i9, array.getClass());
            Intrinsics.checkNotNullExpressionValue(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        Yb.d.L(this.f5367a, 0, array, i9, i7 + i9);
        int i10 = this.f5369c;
        Intrinsics.checkNotNullParameter(array, "array");
        if (i10 < array.length) {
            array[i10] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        k();
        return AbstractC3777b.b(this.f5367a, this.f5368b, this.f5369c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        k();
        int i9 = this.f5369c;
        if (i7 < 0 || i7 > i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        return new a(this, i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        l();
        k();
        int i9 = this.f5369c;
        if (i7 >= 0 && i7 <= i9) {
            j(this.f5368b + i7, obj);
            return;
        }
        throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i7, Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        l();
        k();
        int i9 = this.f5369c;
        if (i7 >= 0 && i7 <= i9) {
            int size = elements.size();
            i(this.f5368b + i7, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        k();
        Object[] objArr = this.f5367a;
        int i7 = this.f5369c;
        int i9 = this.f5368b;
        return Yb.d.N(objArr, i9, i7 + i9);
    }
}
