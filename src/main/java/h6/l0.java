package h6;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 extends M {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l0 f32726e = new l0(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f32727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f32728d;

    public l0(Object[] objArr, int i7) {
        this.f32727c = objArr;
        this.f32728d = i7;
    }

    @Override // h6.M, h6.F
    public final int c(int i7, Object[] objArr) {
        Object[] objArr2 = this.f32727c;
        int i9 = this.f32728d;
        System.arraycopy(objArr2, 0, objArr, i7, i9);
        return i7 + i9;
    }

    @Override // h6.F
    public final Object[] g() {
        return this.f32727c;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        U8.b.j(i7, this.f32728d);
        Object obj = this.f32727c[i7];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // h6.F
    public final int h() {
        return this.f32728d;
    }

    @Override // h6.F
    public final int i() {
        return 0;
    }

    @Override // h6.F
    public final boolean j() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32728d;
    }
}
