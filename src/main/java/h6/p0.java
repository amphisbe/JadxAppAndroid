package h6;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 extends M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f32744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f32745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f32746e;

    public p0(Object[] objArr, int i7, int i9) {
        this.f32744c = objArr;
        this.f32745d = i7;
        this.f32746e = i9;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        U8.b.j(i7, this.f32746e);
        Object obj = this.f32744c[(i7 * 2) + this.f32745d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // h6.F
    public final boolean j() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32746e;
    }
}
