package h6;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: renamed from: h6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3609f extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient C3607d f32711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient C3620q f32712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Map f32713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f32714d;

    public C3609f(h0 h0Var, Map map) {
        this.f32714d = h0Var;
        this.f32713c = map;
    }

    public final G a(Map.Entry entry) {
        Object key = entry.getKey();
        Collection collection = (Collection) entry.getValue();
        h0 h0Var = this.f32714d;
        List list = (List) collection;
        return new G(key, list instanceof RandomAccess ? new C3613j(h0Var, key, list, null) : new C3617n(h0Var, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        h0 h0Var = this.f32714d;
        if (this.f32713c == h0Var.f32740d) {
            h0Var.d();
            return;
        }
        C3608e c3608e = new C3608e(this);
        while (c3608e.hasNext()) {
            c3608e.next();
            c3608e.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f32713c;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C3607d c3607d = this.f32711a;
        if (c3607d != null) {
            return c3607d;
        }
        C3607d c3607d2 = new C3607d(this);
        this.f32711a = c3607d2;
        return c3607d2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f32713c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f32713c;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        h0 h0Var = this.f32714d;
        List list = (List) collection;
        return list instanceof RandomAccess ? new C3613j(h0Var, obj, list, null) : new C3617n(h0Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f32713c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        h0 h0Var = this.f32714d;
        Set c3612i = h0Var.f32753a;
        if (c3612i == null) {
            Map map = h0Var.f32740d;
            c3612i = map instanceof NavigableMap ? new C3612i(h0Var, (NavigableMap) h0Var.f32740d) : map instanceof SortedMap ? new C3615l(h0Var, (SortedMap) h0Var.f32740d) : new C3610g(h0Var, h0Var.f32740d);
            h0Var.f32753a = c3612i;
        }
        return c3612i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f32713c.remove(obj);
        if (collection == null) {
            return null;
        }
        h0 h0Var = this.f32714d;
        List list = (List) h0Var.f32720f.get();
        list.addAll(collection);
        h0Var.f32741e -= collection.size();
        collection.clear();
        return list;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f32713c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f32713c.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C3620q c3620q = this.f32712b;
        if (c3620q != null) {
            return c3620q;
        }
        C3620q c3620q2 = new C3620q(this);
        this.f32712b = c3620q2;
        return c3620q2;
    }
}
