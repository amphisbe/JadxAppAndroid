package h6;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Q implements Map, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient n0 f32679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient o0 f32680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient p0 f32681c;

    public static B8.d a() {
        return new B8.d(4);
    }

    public static Q b(Map map) {
        if ((map instanceof Q) && !(map instanceof SortedMap)) {
            Q q10 = (Q) map;
            q10.getClass();
            return q10;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        boolean z3 = setEntrySet instanceof Collection;
        B8.d dVar = new B8.d(z3 ? setEntrySet.size() : 4);
        if (z3) {
            int size = setEntrySet.size() * 2;
            Object[] objArr = (Object[]) dVar.f577c;
            if (size > objArr.length) {
                dVar.f577c = Arrays.copyOf(objArr, E.d(objArr.length, size));
            }
        }
        for (Map.Entry entry : setEntrySet) {
            dVar.k(entry.getKey(), entry.getValue());
        }
        return dVar.c();
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final W entrySet() {
        n0 n0Var = this.f32679a;
        if (n0Var != null) {
            return n0Var;
        }
        q0 q0Var = (q0) this;
        n0 n0Var2 = new n0(q0Var, q0Var.f32751e, q0Var.f32752f);
        this.f32679a = n0Var2;
        return n0Var2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final F values() {
        p0 p0Var = this.f32681c;
        if (p0Var != null) {
            return p0Var;
        }
        q0 q0Var = (q0) this;
        p0 p0Var2 = new p0(q0Var.f32751e, 1, q0Var.f32752f);
        this.f32681c = p0Var2;
        return p0Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC3622t.i(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((q0) this).size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        o0 o0Var = this.f32680b;
        if (o0Var != null) {
            return o0Var;
        }
        q0 q0Var = (q0) this;
        o0 o0Var2 = new o0(q0Var, new p0(q0Var.f32751e, 0, q0Var.f32752f));
        this.f32680b = o0Var2;
        return o0Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int i7 = ((q0) this).f32752f;
        AbstractC3622t.d(i7, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i7) * 8, 1073741824L));
        sb2.append('{');
        B0 it = ((n0) entrySet()).iterator();
        boolean z3 = true;
        while (true) {
            I i9 = (I) it;
            if (!i9.hasNext()) {
                sb2.append('}');
                return sb2.toString();
            }
            Map.Entry entry = (Map.Entry) i9.next();
            if (!z3) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z3 = false;
        }
    }

    public Object writeReplace() {
        return new P(this);
    }
}
