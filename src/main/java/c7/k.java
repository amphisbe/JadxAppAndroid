package c7;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f12194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f12195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f12196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f12197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f12198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f12199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f12200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f12201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12202i;

    public k(boolean z3) {
        this.f12199f = null;
        this.f12200g = z3;
        this.f12198e = this;
        this.f12197d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.f12199f;
        if (obj2 == null) {
            if (entry.getKey() != null) {
                return false;
            }
        } else if (!obj2.equals(entry.getKey())) {
            return false;
        }
        Object obj3 = this.f12201h;
        if (obj3 == null) {
            if (entry.getValue() != null) {
                return false;
            }
        } else if (!obj3.equals(entry.getValue())) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f12199f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f12201h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f12199f;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f12201h;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f12200g) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.f12201h;
        this.f12201h = obj;
        return obj2;
    }

    public final String toString() {
        return this.f12199f + "=" + this.f12201h;
    }

    public k(boolean z3, k kVar, Object obj, k kVar2, k kVar3) {
        this.f12194a = kVar;
        this.f12199f = obj;
        this.f12200g = z3;
        this.f12202i = 1;
        this.f12197d = kVar2;
        this.f12198e = kVar3;
        kVar3.f12197d = this;
        kVar2.f12198e = this;
    }
}
