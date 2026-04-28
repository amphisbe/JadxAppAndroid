package h6;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends W {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Q f32737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f32738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f32739f;

    public n0(Q q10, Object[] objArr, int i7) {
        this.f32737d = q10;
        this.f32738e = objArr;
        this.f32739f = i7;
    }

    @Override // h6.F
    public final int c(int i7, Object[] objArr) {
        return b().c(i7, objArr);
    }

    @Override // h6.F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.f32737d.get(key));
    }

    @Override // h6.F
    public final boolean j() {
        return true;
    }

    @Override // h6.F
    /* JADX INFO: renamed from: k */
    public final B0 iterator() {
        return b().listIterator(0);
    }

    @Override // h6.W
    public final M o() {
        return new m0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f32739f;
    }
}
