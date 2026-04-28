package com.bytedance.adsdk.ed;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class GEA<K, V> {
    GEA<K, V>.ed ed;

    public final class ZAy<T> implements Iterator<T> {
        int JXf;
        final int ZAy;
        int ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        boolean f17124pc = false;

        public ZAy(int i7) {
            this.ZAy = i7;
            this.ed = GEA.this.ZAy();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.JXf < this.ed;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t10 = (T) GEA.this.ZAy(this.JXf, this.ZAy);
            this.JXf++;
            this.f17124pc = true;
            return t10;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f17124pc) {
                throw new IllegalStateException();
            }
            int i7 = this.JXf - 1;
            this.JXf = i7;
            this.ed--;
            this.f17124pc = false;
            GEA.this.ZAy(i7);
        }
    }

    public final class ed implements Set<K> {
        public ed() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            GEA.this.JXf();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return GEA.this.ZAy(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return GEA.ZAy(GEA.this.ed(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return GEA.ZAy(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iZAy = GEA.this.ZAy() - 1; iZAy >= 0; iZAy--) {
                Object objZAy = GEA.this.ZAy(iZAy, 0);
                iHashCode += objZAy == null ? 0 : objZAy.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return GEA.this.ZAy() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new ZAy(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iZAy = GEA.this.ZAy(obj);
            if (iZAy < 0) {
                return false;
            }
            GEA.this.ZAy(iZAy);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return GEA.ed(GEA.this.ed(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return GEA.JXf(GEA.this.ed(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return GEA.this.ZAy();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return GEA.this.ed(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) GEA.this.ZAy(tArr, 0);
        }
    }

    public static <K, V> boolean JXf(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public static <K, V> boolean ZAy(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static <K, V> boolean ed(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    public abstract void JXf();

    public abstract int ZAy();

    public abstract int ZAy(Object obj);

    public abstract Object ZAy(int i7, int i9);

    public abstract void ZAy(int i7);

    public abstract Map<K, V> ed();

    public Set<K> pc() {
        if (this.ed == null) {
            this.ed = new ed();
        }
        return this.ed;
    }

    public <T> T[] ZAy(T[] tArr, int i7) {
        int iZAy = ZAy();
        if (tArr.length < iZAy) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iZAy));
        }
        for (int i9 = 0; i9 < iZAy; i9++) {
            tArr[i9] = ZAy(i9, i7);
        }
        if (tArr.length > iZAy) {
            tArr[iZAy] = null;
        }
        return tArr;
    }

    public Object[] ed(int i7) {
        int iZAy = ZAy();
        Object[] objArr = new Object[iZAy];
        for (int i9 = 0; i9 < iZAy; i9++) {
            objArr[i9] = ZAy(i9, i7);
        }
        return objArr;
    }

    public static <T> boolean ZAy(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}
