package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f9803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f9805c;

    public f0(c0 c0Var, Comparable comparable, Object obj) {
        this.f9805c = c0Var;
        this.f9803a = comparable;
        this.f9804b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f9803a.compareTo(((f0) obj).f9803a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.f9803a;
        if (comparable == null ? key == null : comparable.equals(key)) {
            Object obj2 = this.f9804b;
            Object value = entry.getValue();
            if (obj2 == null ? value == null : obj2.equals(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f9803a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f9804b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f9803a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f9804b;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f9805c.b();
        Object obj2 = this.f9804b;
        this.f9804b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f9803a + "=" + this.f9804b;
    }
}
