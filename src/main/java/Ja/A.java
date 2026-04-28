package Ja;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class A extends AbstractMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f4497f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f4499b = Collections.emptyList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f4500c = Collections.emptyMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile G f4502e;

    public A(int i7) {
        this.f4498a = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(java.lang.Comparable r5) {
        /*
            r4 = this;
            java.util.List r0 = r4.f4499b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L21
            java.util.List r2 = r4.f4499b
            java.lang.Object r2 = r2.get(r1)
            Ja.E r2 = (Ja.E) r2
            java.lang.Comparable r2 = r2.f4505a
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
            java.util.List r3 = r4.f4499b
            java.lang.Object r3 = r3.get(r2)
            Ja.E r3 = (Ja.E) r3
            java.lang.Comparable r3 = r3.f4505a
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
        throw new UnsupportedOperationException("Method not decompiled: Ja.A.a(java.lang.Comparable):int");
    }

    public final void b() {
        if (this.f4501d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f4499b.isEmpty()) {
            this.f4499b.clear();
        }
        if (this.f4500c.isEmpty()) {
            return;
        }
        this.f4500c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f4500c.containsKey(comparable);
    }

    public final Iterable d() {
        return this.f4500c.isEmpty() ? D.f4504b : this.f4500c.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f4500c.isEmpty() && !(this.f4500c instanceof TreeMap)) {
            this.f4500c = new TreeMap();
        }
        return (SortedMap) this.f4500c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f4502e == null) {
            this.f4502e = new G(this, 0);
        }
        return this.f4502e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((E) this.f4499b.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.f4499b.isEmpty();
        int i7 = this.f4498a;
        if (zIsEmpty && !(this.f4499b instanceof ArrayList)) {
            this.f4499b = new ArrayList(i7);
        }
        int i9 = -(iA + 1);
        if (i9 >= i7) {
            return e().put(comparable, obj);
        }
        if (this.f4499b.size() == i7) {
            E e2 = (E) this.f4499b.remove(i7 - 1);
            e().put(e2.f4505a, e2.f4506b);
        }
        this.f4499b.add(i9, new E(this, comparable, obj));
        return null;
    }

    public final Object g(int i7) {
        b();
        Object obj = ((E) this.f4499b.remove(i7)).f4506b;
        if (!this.f4500c.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f4499b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new E(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((E) this.f4499b.get(iA)).f4506b : this.f4500c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return g(iA);
        }
        if (this.f4500c.isEmpty()) {
            return null;
        }
        return this.f4500c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f4500c.size() + this.f4499b.size();
    }
}
