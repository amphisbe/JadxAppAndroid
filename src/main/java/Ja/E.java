package Ja;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class E implements Comparable, Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f4505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f4507c;

    public E(A a3, Comparable comparable, Object obj) {
        this.f4507c = a3;
        this.f4505a = comparable;
        this.f4506b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f4505a.compareTo(((E) obj).f4505a);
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
        Comparable comparable = this.f4505a;
        if (comparable == null ? key == null : comparable.equals(key)) {
            Object obj2 = this.f4506b;
            Object value = entry.getValue();
            if (obj2 == null ? value == null : obj2.equals(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4505a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4506b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f4505a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f4506b;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f4507c.b();
        Object obj2 = this.f4506b;
        this.f4506b = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f4505a);
        String strValueOf2 = String.valueOf(this.f4506b);
        return Z1.a.m(new StringBuilder(strValueOf2.length() + strValueOf.length() + 1), strValueOf, "=", strValueOf2);
    }
}
