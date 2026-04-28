package h6;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public abstract class M extends F implements List, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I f32673b = new I(l0.f32726e, 0);

    public static l0 l(int i7, Object[] objArr) {
        return i7 == 0 ? l0.f32726e : new l0(objArr, i7);
    }

    public static H m() {
        return new H();
    }

    public static M n(Collection collection) {
        if (!(collection instanceof F)) {
            Object[] array = collection.toArray();
            AbstractC3622t.b(array.length, array);
            return l(array.length, array);
        }
        M mB = ((F) collection).b();
        if (!mB.j()) {
            return mB;
        }
        Object[] array2 = mB.toArray(F.f32662a);
        return l(array2.length, array2);
    }

    public static l0 o(Object[] objArr) {
        if (objArr.length == 0) {
            return l0.f32726e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        AbstractC3622t.b(objArr2.length, objArr2);
        return l(objArr2.length, objArr2);
    }

    public static l0 q(Long l9, Long l10, Long l11, Long l12, Long l13) {
        Object[] objArr = {l9, l10, l11, l12, l13};
        AbstractC3622t.b(5, objArr);
        return l(5, objArr);
    }

    public static l0 r(Object obj) {
        Object[] objArr = {obj};
        AbstractC3622t.b(1, objArr);
        return l(1, objArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.List
    public final void add(int i7, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i7, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // h6.F
    public final M b() {
        return this;
    }

    @Override // h6.F
    public int c(int i7, Object[] objArr) {
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            objArr[i7 + i9] = get(i9);
        }
        return i7 + size;
    }

    @Override // h6.F, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i7 = 0; i7 < size; i7++) {
                        if (T8.a.i(get(i7), list.get(i7))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && T8.a.i(it.next(), it2.next())) {
                    }
                }
                return !it2.hasNext();
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i7 = 1;
        for (int i9 = 0; i9 < size; i9++) {
            i7 = ~(~(get(i9).hashCode() + (i7 * 31)));
        }
        return i7;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (obj.equals(get(i7))) {
                return i7;
            }
        }
        return -1;
    }

    @Override // h6.F, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // h6.F
    /* JADX INFO: renamed from: k */
    public final B0 iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final I listIterator(int i7) {
        U8.b.l(i7, size());
        return isEmpty() ? f32673b : new I(this, i7);
    }

    @Override // java.util.List
    public final Object remove(int i7) {
        throw new UnsupportedOperationException();
    }

    public M s() {
        return size() <= 1 ? this : new J(this);
    }

    @Override // java.util.List
    public final Object set(int i7, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public M subList(int i7, int i9) {
        U8.b.m(i7, i9, size());
        int i10 = i9 - i7;
        return i10 == size() ? this : i10 == 0 ? l0.f32726e : new L(this, i7, i10);
    }

    @Override // h6.F
    public Object writeReplace() {
        return new K(toArray(F.f32662a));
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }
}
