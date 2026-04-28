package com.google.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class H1 implements Map.Entry, Comparable {
    private final Comparable<Object> key;
    final /* synthetic */ K1 this$0;
    private Object value;

    public H1(K1 k12, Map.Entry<Comparable<Object>, Object> entry) {
        this(k12, entry.getKey(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return equals(this.key, entry.getKey()) && equals(this.value, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.value;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Comparable<Object> comparable = this.key;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.value;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        this.this$0.checkMutable();
        Object obj2 = this.value;
        this.value = obj;
        return obj2;
    }

    public String toString() {
        return this.key + "=" + this.value;
    }

    public H1(K1 k12, Comparable<Object> comparable, Object obj) {
        this.this$0 = k12;
        this.key = comparable;
        this.value = obj;
    }

    @Override // java.lang.Comparable
    public int compareTo(H1 h12) {
        return getKey().compareTo(h12.getKey());
    }

    @Override // java.util.Map.Entry
    public Comparable<Object> getKey() {
        return this.key;
    }

    private boolean equals(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }
}
