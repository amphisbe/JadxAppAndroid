package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends AbstractMap {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f9791g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9792a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Ja.G f9796e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f9793b = Collections.emptyList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f9794c = Collections.emptyMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f9797f = Collections.emptyMap();

    public c0(int i7) {
        this.f9792a = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(java.lang.Comparable r5) {
        /*
            r4 = this;
            java.util.List r0 = r4.f9793b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L21
            java.util.List r2 = r4.f9793b
            java.lang.Object r2 = r2.get(r1)
            androidx.datastore.preferences.protobuf.f0 r2 = (androidx.datastore.preferences.protobuf.f0) r2
            java.lang.Comparable r2 = r2.f9803a
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L1e
            int r0 = r0 + 1
        L1c:
            int r5 = -r0
            return r5
        L1e:
            if (r2 != 0) goto L21
            return r1
        L21:
            r0 = 0
        L22:
            if (r0 > r1) goto L43
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List r3 = r4.f9793b
            java.lang.Object r3 = r3.get(r2)
            androidx.datastore.preferences.protobuf.f0 r3 = (androidx.datastore.preferences.protobuf.f0) r3
            java.lang.Comparable r3 = r3.f9803a
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L3c
            int r2 = r2 + (-1)
            r1 = r2
            goto L22
        L3c:
            if (r3 <= 0) goto L42
            int r2 = r2 + 1
            r0 = r2
            goto L22
        L42:
            return r2
        L43:
            int r0 = r0 + 1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.c0.a(java.lang.Comparable):int");
    }

    public final void b() {
        if (this.f9795d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f9793b.isEmpty()) {
            this.f9793b.clear();
        }
        if (this.f9794c.isEmpty()) {
            return;
        }
        this.f9794c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f9794c.containsKey(comparable);
    }

    public final Map.Entry d(int i7) {
        return (Map.Entry) this.f9793b.get(i7);
    }

    public final Iterable e() {
        return this.f9794c.isEmpty() ? P.f9754b : this.f9794c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f9796e == null) {
            this.f9796e = new Ja.G(this, 1);
        }
        return this.f9796e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return super.equals(obj);
        }
        c0 c0Var = (c0) obj;
        int size = size();
        if (size != c0Var.size()) {
            return false;
        }
        int size2 = this.f9793b.size();
        if (size2 != c0Var.f9793b.size()) {
            return ((AbstractSet) entrySet()).equals(c0Var.entrySet());
        }
        for (int i7 = 0; i7 < size2; i7++) {
            if (!d(i7).equals(c0Var.d(i7))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.f9794c.equals(c0Var.f9794c);
        }
        return true;
    }

    public final SortedMap f() {
        b();
        if (this.f9794c.isEmpty() && !(this.f9794c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f9794c = treeMap;
            this.f9797f = treeMap.descendingMap();
        }
        return (SortedMap) this.f9794c;
    }

    public final Object g(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((f0) this.f9793b.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.f9793b.isEmpty();
        int i7 = this.f9792a;
        if (zIsEmpty && !(this.f9793b instanceof ArrayList)) {
            this.f9793b = new ArrayList(i7);
        }
        int i9 = -(iA + 1);
        if (i9 >= i7) {
            return f().put(comparable, obj);
        }
        if (this.f9793b.size() == i7) {
            f0 f0Var = (f0) this.f9793b.remove(i7 - 1);
            f().put(f0Var.f9803a, f0Var.f9804b);
        }
        this.f9793b.add(i9, new f0(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((f0) this.f9793b.get(iA)).f9804b : this.f9794c.get(comparable);
    }

    public final Object h(int i7) {
        b();
        Object obj = ((f0) this.f9793b.remove(i7)).f9804b;
        if (!this.f9794c.isEmpty()) {
            Iterator it = f().entrySet().iterator();
            List list = this.f9793b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new f0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f9793b.size();
        int iHashCode = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iHashCode += ((f0) this.f9793b.get(i7)).hashCode();
        }
        return this.f9794c.size() > 0 ? iHashCode + this.f9794c.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        AbstractC4549a.o(obj);
        return g(null, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return h(iA);
        }
        if (this.f9794c.isEmpty()) {
            return null;
        }
        return this.f9794c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f9794c.size() + this.f9793b.size();
    }
}
