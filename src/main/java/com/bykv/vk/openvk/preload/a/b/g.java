package com.bykv.vk.openvk.preload.a.b;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<Comparable> f16803d = new Comparator<Comparable>() { // from class: com.bykv.vk.openvk.preload.a.b.g.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static /* synthetic */ boolean f16804i = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f16805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f16806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d<K, V> f16807c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Comparator<? super K> f16808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d<K, V> f16809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g<K, V>.a f16810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g<K, V>.b f16811h;

    public class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && g.this.a((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new c(this) { // from class: com.bykv.vk.openvk.preload.a.b.g.a.1
                {
                    g gVar = g.this;
                }

                @Override // java.util.Iterator
                public final /* synthetic */ Object next() {
                    return a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            d<K, V> dVarA;
            if (!(obj instanceof Map.Entry) || (dVarA = g.this.a((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            g.this.a((d) dVarA, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return g.this.f16805a;
        }
    }

    public final class b extends AbstractSet<K> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return g.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new c(this) { // from class: com.bykv.vk.openvk.preload.a.b.g.b.1
                {
                    g gVar = g.this;
                }

                @Override // java.util.Iterator
                public final K next() {
                    return a().f16823f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return g.this.a(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return g.this.f16805a;
        }
    }

    public abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d<K, V> f16814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d<K, V> f16815b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16816c;

        public c() {
            this.f16814a = g.this.f16807c.f16821d;
            this.f16816c = g.this.f16806b;
        }

        public final d<K, V> a() {
            d<K, V> dVar = this.f16814a;
            g gVar = g.this;
            if (dVar == gVar.f16807c) {
                throw new NoSuchElementException();
            }
            if (gVar.f16806b != this.f16816c) {
                throw new ConcurrentModificationException();
            }
            this.f16814a = dVar.f16821d;
            this.f16815b = dVar;
            return dVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f16814a != g.this.f16807c;
        }

        @Override // java.util.Iterator
        public final void remove() {
            d<K, V> dVar = this.f16815b;
            if (dVar == null) {
                throw new IllegalStateException();
            }
            g.this.a((d) dVar, true);
            this.f16815b = null;
            this.f16816c = g.this.f16806b;
        }
    }

    public g() {
        this(f16803d);
    }

    private d<K, V> a(K k, boolean z3) {
        int iCompareTo;
        d<K, V> dVar;
        Comparator<? super K> comparator = this.f16808e;
        d<K, V> dVar2 = this.f16809f;
        if (dVar2 != null) {
            Comparable comparable = comparator == f16803d ? (Comparable) k : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(dVar2.f16823f) : comparator.compare(k, dVar2.f16823f);
                if (iCompareTo != 0) {
                    d<K, V> dVar3 = iCompareTo < 0 ? dVar2.f16819b : dVar2.f16820c;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar2 = dVar3;
                } else {
                    return dVar2;
                }
            }
        } else {
            iCompareTo = 0;
        }
        if (!z3) {
            return null;
        }
        d<K, V> dVar4 = this.f16807c;
        if (dVar2 != null) {
            dVar = new d<>(dVar2, k, dVar4, dVar4.f16822e);
            if (iCompareTo < 0) {
                dVar2.f16819b = dVar;
            } else {
                dVar2.f16820c = dVar;
            }
            b(dVar2, true);
        } else {
            if (comparator == f16803d && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName().concat(" is not Comparable"));
            }
            dVar = new d<>(dVar2, k, dVar4, dVar4.f16822e);
            this.f16809f = dVar;
        }
        this.f16805a++;
        this.f16806b++;
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d<K, V> b(Object obj) {
        if (obj != 0) {
            try {
                return a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f16809f = null;
        this.f16805a = 0;
        this.f16806b++;
        d<K, V> dVar = this.f16807c;
        dVar.f16822e = dVar;
        dVar.f16821d = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return b(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        g<K, V>.a aVar = this.f16810g;
        if (aVar != null) {
            return aVar;
        }
        g<K, V>.a aVar2 = new a();
        this.f16810g = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        d<K, V> dVarB = b(obj);
        if (dVarB != null) {
            return dVarB.f16824g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        g<K, V>.b bVar = this.f16811h;
        if (bVar != null) {
            return bVar;
        }
        g<K, V>.b bVar2 = new b();
        this.f16811h = bVar2;
        return bVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k, V v10) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        d<K, V> dVarA = a((Object) k, true);
        V v11 = dVarA.f16824g;
        dVarA.f16824g = v10;
        return v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        d<K, V> dVarA = a(obj);
        if (dVarA != null) {
            return dVarA.f16824g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f16805a;
    }

    private g(Comparator<? super K> comparator) {
        this.f16805a = 0;
        this.f16806b = 0;
        this.f16807c = new d<>();
        this.f16808e = comparator == null ? f16803d : comparator;
    }

    private void b(d<K, V> dVar, boolean z3) {
        while (dVar != null) {
            d<K, V> dVar2 = dVar.f16819b;
            d<K, V> dVar3 = dVar.f16820c;
            int i7 = dVar2 != null ? dVar2.f16825h : 0;
            int i9 = dVar3 != null ? dVar3.f16825h : 0;
            int i10 = i7 - i9;
            if (i10 == -2) {
                d<K, V> dVar4 = dVar3.f16819b;
                d<K, V> dVar5 = dVar3.f16820c;
                int i11 = (dVar4 != null ? dVar4.f16825h : 0) - (dVar5 != null ? dVar5.f16825h : 0);
                if (i11 == -1 || (i11 == 0 && !z3)) {
                    a((d) dVar);
                } else {
                    if (!f16804i && i11 != 1) {
                        throw new AssertionError();
                    }
                    b((d) dVar3);
                    a((d) dVar);
                }
                if (z3) {
                    return;
                }
            } else if (i10 == 2) {
                d<K, V> dVar6 = dVar2.f16819b;
                d<K, V> dVar7 = dVar2.f16820c;
                int i12 = (dVar6 != null ? dVar6.f16825h : 0) - (dVar7 != null ? dVar7.f16825h : 0);
                if (i12 == 1 || (i12 == 0 && !z3)) {
                    b((d) dVar);
                } else {
                    if (!f16804i && i12 != -1) {
                        throw new AssertionError();
                    }
                    a((d) dVar2);
                    b((d) dVar);
                }
                if (z3) {
                    return;
                }
            } else if (i10 == 0) {
                dVar.f16825h = i7 + 1;
                if (z3) {
                    return;
                }
            } else {
                if (!f16804i && i10 != -1 && i10 != 1) {
                    throw new AssertionError();
                }
                dVar.f16825h = Math.max(i7, i9) + 1;
                if (!z3) {
                    return;
                }
            }
            dVar = dVar.f16818a;
        }
    }

    public static final class d<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        d<K, V> f16818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<K, V> f16819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        d<K, V> f16820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d<K, V> f16821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        d<K, V> f16822e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f16823f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        V f16824g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f16825h;

        public d() {
            this.f16823f = null;
            this.f16822e = this;
            this.f16821d = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k = this.f16823f;
                if (k != null ? k.equals(entry.getKey()) : entry.getKey() == null) {
                    V v10 = this.f16824g;
                    if (v10 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v10.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f16823f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f16824g;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k = this.f16823f;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v10 = this.f16824g;
            return iHashCode ^ (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            V v11 = this.f16824g;
            this.f16824g = v10;
            return v11;
        }

        public final String toString() {
            return this.f16823f + "=" + this.f16824g;
        }

        public d(d<K, V> dVar, K k, d<K, V> dVar2, d<K, V> dVar3) {
            this.f16818a = dVar;
            this.f16823f = k;
            this.f16825h = 1;
            this.f16821d = dVar2;
            this.f16822e = dVar3;
            dVar3.f16821d = this;
            dVar2.f16822e = this;
        }
    }

    public final d<K, V> a(Map.Entry<?, ?> entry) {
        d<K, V> dVarB = b(entry.getKey());
        if (dVarB == null) {
            return null;
        }
        V v10 = dVarB.f16824g;
        Object value = entry.getValue();
        if (v10 == value || (v10 != null && v10.equals(value))) {
            return dVarB;
        }
        return null;
    }

    public final void a(d<K, V> dVar, boolean z3) {
        int i7;
        if (z3) {
            d<K, V> dVar2 = dVar.f16822e;
            dVar2.f16821d = dVar.f16821d;
            dVar.f16821d.f16822e = dVar2;
        }
        d<K, V> dVar3 = dVar.f16819b;
        d<K, V> dVar4 = dVar.f16820c;
        d<K, V> dVar5 = dVar.f16818a;
        int i9 = 0;
        if (dVar3 != null && dVar4 != null) {
            if (dVar3.f16825h > dVar4.f16825h) {
                d<K, V> dVar6 = dVar3.f16820c;
                while (true) {
                    d<K, V> dVar7 = dVar6;
                    dVar4 = dVar3;
                    dVar3 = dVar7;
                    if (dVar3 == null) {
                        break;
                    } else {
                        dVar6 = dVar3.f16820c;
                    }
                }
            } else {
                while (true) {
                    d<K, V> dVar8 = dVar4.f16819b;
                    if (dVar8 == null) {
                        break;
                    } else {
                        dVar4 = dVar8;
                    }
                }
            }
            a((d) dVar4, false);
            d<K, V> dVar9 = dVar.f16819b;
            if (dVar9 != null) {
                i7 = dVar9.f16825h;
                dVar4.f16819b = dVar9;
                dVar9.f16818a = dVar4;
                dVar.f16819b = null;
            } else {
                i7 = 0;
            }
            d<K, V> dVar10 = dVar.f16820c;
            if (dVar10 != null) {
                i9 = dVar10.f16825h;
                dVar4.f16820c = dVar10;
                dVar10.f16818a = dVar4;
                dVar.f16820c = null;
            }
            dVar4.f16825h = Math.max(i7, i9) + 1;
            a(dVar, dVar4);
            return;
        }
        if (dVar3 != null) {
            a(dVar, dVar3);
            dVar.f16819b = null;
        } else if (dVar4 != null) {
            a(dVar, dVar4);
            dVar.f16820c = null;
        } else {
            a(dVar, (d) null);
        }
        b(dVar5, false);
        this.f16805a--;
        this.f16806b++;
    }

    private void b(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f16819b;
        d<K, V> dVar3 = dVar.f16820c;
        d<K, V> dVar4 = dVar2.f16819b;
        d<K, V> dVar5 = dVar2.f16820c;
        dVar.f16819b = dVar5;
        if (dVar5 != null) {
            dVar5.f16818a = dVar;
        }
        a(dVar, dVar2);
        dVar2.f16820c = dVar;
        dVar.f16818a = dVar2;
        int iMax = Math.max(dVar3 != null ? dVar3.f16825h : 0, dVar5 != null ? dVar5.f16825h : 0) + 1;
        dVar.f16825h = iMax;
        dVar2.f16825h = Math.max(iMax, dVar4 != null ? dVar4.f16825h : 0) + 1;
    }

    public final d<K, V> a(Object obj) {
        d<K, V> dVarB = b(obj);
        if (dVarB != null) {
            a((d) dVarB, true);
        }
        return dVarB;
    }

    private void a(d<K, V> dVar, d<K, V> dVar2) {
        d<K, V> dVar3 = dVar.f16818a;
        dVar.f16818a = null;
        if (dVar2 != null) {
            dVar2.f16818a = dVar3;
        }
        if (dVar3 != null) {
            if (dVar3.f16819b == dVar) {
                dVar3.f16819b = dVar2;
                return;
            } else {
                if (!f16804i && dVar3.f16820c != dVar) {
                    throw new AssertionError();
                }
                dVar3.f16820c = dVar2;
                return;
            }
        }
        this.f16809f = dVar2;
    }

    private void a(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f16819b;
        d<K, V> dVar3 = dVar.f16820c;
        d<K, V> dVar4 = dVar3.f16819b;
        d<K, V> dVar5 = dVar3.f16820c;
        dVar.f16820c = dVar4;
        if (dVar4 != null) {
            dVar4.f16818a = dVar;
        }
        a(dVar, dVar3);
        dVar3.f16819b = dVar;
        dVar.f16818a = dVar3;
        int iMax = Math.max(dVar2 != null ? dVar2.f16825h : 0, dVar4 != null ? dVar4.f16825h : 0) + 1;
        dVar.f16825h = iMax;
        dVar3.f16825h = Math.max(iMax, dVar5 != null ? dVar5.f16825h : 0) + 1;
    }
}
