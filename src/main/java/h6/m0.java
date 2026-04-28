package h6;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 extends M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0 f32730c;

    public m0(n0 n0Var) {
        this.f32730c = n0Var;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        n0 n0Var = this.f32730c;
        U8.b.j(i7, n0Var.f32739f);
        int i9 = i7 * 2;
        Object[] objArr = n0Var.f32738e;
        Object obj = objArr[i9];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i9 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // h6.F
    public final boolean j() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32730c.f32739f;
    }
}
