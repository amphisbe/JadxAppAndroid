package ic;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Map {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f33265a;

    @Override // java.util.Map
    public final synchronized void clear() {
        this.f33265a.clear();
    }

    @Override // java.util.Map
    public final synchronized boolean containsKey(Object obj) {
        return this.f33265a.containsKey(obj);
    }

    @Override // java.util.Map
    public final synchronized boolean containsValue(Object obj) {
        return this.f33265a.containsValue(obj);
    }

    @Override // java.util.Map
    public final synchronized Set entrySet() {
        return this.f33265a.entrySet();
    }

    @Override // java.util.Map
    public final synchronized boolean equals(Object obj) {
        return this.f33265a.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        Collection collection;
        synchronized (this) {
            collection = (Collection) this.f33265a.get(obj);
        }
        return collection;
    }

    @Override // java.util.Map
    public final synchronized int hashCode() {
        return this.f33265a.hashCode();
    }

    @Override // java.util.Map
    public final synchronized boolean isEmpty() {
        return this.f33265a.isEmpty();
    }

    @Override // java.util.Map
    public final synchronized Set keySet() {
        return this.f33265a.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        Collection collection;
        Collection collection2 = (Collection) obj2;
        synchronized (this) {
            collection = (Collection) this.f33265a.put(obj, collection2);
        }
        return collection;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f33265a.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        Collection collection;
        synchronized (this) {
            collection = (Collection) this.f33265a.remove(obj);
        }
        return collection;
    }

    @Override // java.util.Map
    public final synchronized int size() {
        return this.f33265a.size();
    }

    @Override // java.util.Map
    public final synchronized Collection values() {
        return this.f33265a.values();
    }
}
