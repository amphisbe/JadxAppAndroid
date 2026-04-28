package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends p0 {
    @Override // androidx.datastore.preferences.protobuf.p0
    public final boolean c(Object obj, long j) {
        return this.f9845a.getBoolean(obj, j);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final byte d(Object obj, long j) {
        return this.f9845a.getByte(obj, j);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final double e(Object obj, long j) {
        return this.f9845a.getDouble(obj, j);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final float f(Object obj, long j) {
        return this.f9845a.getFloat(obj, j);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void k(Object obj, long j, boolean z3) {
        this.f9845a.putBoolean(obj, j, z3);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void l(Object obj, long j, byte b8) {
        this.f9845a.putByte(obj, j, b8);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void m(Object obj, long j, double d9) {
        this.f9845a.putDouble(obj, j, d9);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void n(Object obj, long j, float f5) {
        this.f9845a.putFloat(obj, j, f5);
    }
}
