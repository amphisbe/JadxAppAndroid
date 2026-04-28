package L9;

import K9.AbstractC0521e;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends AbstractC0521e implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f5372d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f5373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5375c;

    static {
        c cVar = new c(0);
        cVar.f5375c = true;
        f5372d = cVar;
    }

    public c(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f5373a = new Object[i7];
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f5375c) {
            return new j(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        k();
        int i7 = this.f5374b;
        ((AbstractList) this).modCount++;
        l(i7, 1);
        this.f5373a[i7] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        k();
        int size = elements.size();
        i(this.f5374b, elements, size);
        return size > 0;
    }

    @Override // K9.AbstractC0521e
    public final int b() {
        return this.f5374b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        k();
        n(0, this.f5374b);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            if (!AbstractC3777b.a(this.f5373a, 0, this.f5374b, (List) obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // K9.AbstractC0521e
    public final Object g(int i7) {
        k();
        int i9 = this.f5374b;
        if (i7 < 0 || i7 >= i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        return m(i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        int i9 = this.f5374b;
        if (i7 < 0 || i7 >= i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        return this.f5373a[i7];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f5373a;
        int i7 = this.f5374b;
        int iHashCode = 1;
        for (int i9 = 0; i9 < i7; i9++) {
            Object obj = objArr[i9];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i7, Collection collection, int i9) {
        ((AbstractList) this).modCount++;
        l(i7, i9);
        Iterator it = collection.iterator();
        for (int i10 = 0; i10 < i9; i10++) {
            this.f5373a[i7 + i10] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i7 = 0; i7 < this.f5374b; i7++) {
            if (Intrinsics.areEqual(this.f5373a[i7], obj)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f5374b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i7, Object obj) {
        ((AbstractList) this).modCount++;
        l(i7, 1);
        this.f5373a[i7] = obj;
    }

    public final void k() {
        if (this.f5375c) {
            throw new UnsupportedOperationException();
        }
    }

    public final void l(int i7, int i9) {
        int i10 = this.f5374b + i9;
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f5373a;
        if (i10 > objArr.length) {
            int length = objArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 < 0) {
                i11 = i10;
            }
            if (i11 - 2147483639 > 0) {
                i11 = i10 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i11);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.f5373a = objArrCopyOf;
        }
        Object[] objArr2 = this.f5373a;
        Yb.d.L(objArr2, i7 + i9, objArr2, i7, this.f5374b);
        this.f5374b += i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i7 = this.f5374b - 1; i7 >= 0; i7--) {
            if (Intrinsics.areEqual(this.f5373a[i7], obj)) {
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
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f5373a;
        Object obj = objArr[i7];
        Yb.d.L(objArr, i7, objArr, i7 + 1, this.f5374b);
        Object[] objArr2 = this.f5373a;
        int i9 = this.f5374b - 1;
        Intrinsics.checkNotNullParameter(objArr2, "<this>");
        objArr2[i9] = null;
        this.f5374b--;
        return obj;
    }

    public final void n(int i7, int i9) {
        if (i9 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f5373a;
        Yb.d.L(objArr, i7, objArr, i7 + i9, this.f5374b);
        Object[] objArr2 = this.f5373a;
        int i10 = this.f5374b;
        AbstractC3777b.u(objArr2, i10 - i9, i10);
        this.f5374b -= i9;
    }

    public final int o(int i7, int i9, Collection collection, boolean z3) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int i12 = i7 + i10;
            if (collection.contains(this.f5373a[i12]) == z3) {
                Object[] objArr = this.f5373a;
                i10++;
                objArr[i11 + i7] = objArr[i12];
                i11++;
            } else {
                i10++;
            }
        }
        int i13 = i9 - i11;
        Object[] objArr2 = this.f5373a;
        Yb.d.L(objArr2, i7 + i11, objArr2, i9 + i7, this.f5374b);
        Object[] objArr3 = this.f5373a;
        int i14 = this.f5374b;
        AbstractC3777b.u(objArr3, i14 - i13, i14);
        if (i13 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f5374b -= i13;
        return i13;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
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
        k();
        return o(0, this.f5374b, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        k();
        return o(0, this.f5374b, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        k();
        int i9 = this.f5374b;
        if (i7 < 0 || i7 >= i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        Object[] objArr = this.f5373a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i7, int i9) {
        U8.b.n(i7, i9, this.f5374b);
        return new b(this.f5373a, i7, i9 - i7, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i7 = this.f5374b;
        if (length < i7) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f5373a, 0, i7, array.getClass());
            Intrinsics.checkNotNullExpressionValue(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        Yb.d.L(this.f5373a, 0, array, 0, i7);
        int i9 = this.f5374b;
        Intrinsics.checkNotNullParameter(array, "array");
        if (i9 < array.length) {
            array[i9] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC3777b.b(this.f5373a, 0, this.f5374b, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        int i9 = this.f5374b;
        if (i7 < 0 || i7 > i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        return new a(this, i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i7, Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        k();
        int i9 = this.f5374b;
        if (i7 >= 0 && i7 <= i9) {
            int size = elements.size();
            i(i7, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        k();
        int i9 = this.f5374b;
        if (i7 >= 0 && i7 <= i9) {
            ((AbstractList) this).modCount++;
            l(i7, 1);
            this.f5373a[i7] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return Yb.d.N(this.f5373a, 0, this.f5374b);
    }
}
