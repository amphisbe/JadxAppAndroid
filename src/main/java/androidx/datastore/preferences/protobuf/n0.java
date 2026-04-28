package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9836b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(Unsafe unsafe, int i7) {
        super(unsafe);
        this.f9836b = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final boolean c(Object obj, long j) {
        switch (this.f9836b) {
            case 0:
                if (q0.f9852g) {
                    if (q0.g(obj, j) == 0) {
                    }
                } else if (q0.h(obj, j) == 0) {
                }
                break;
            default:
                if (q0.f9852g) {
                    if (q0.g(obj, j) == 0) {
                    }
                } else if (q0.h(obj, j) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final byte d(Object obj, long j) {
        switch (this.f9836b) {
            case 0:
                if (!q0.f9852g) {
                }
                break;
            default:
                if (!q0.f9852g) {
                }
                break;
        }
        return q0.h(obj, j);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final double e(Object obj, long j) {
        switch (this.f9836b) {
        }
        return Double.longBitsToDouble(h(obj, j));
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final float f(Object obj, long j) {
        switch (this.f9836b) {
        }
        return Float.intBitsToFloat(g(obj, j));
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void k(Object obj, long j, boolean z3) {
        switch (this.f9836b) {
            case 0:
                if (!q0.f9852g) {
                    q0.o(obj, j, z3 ? (byte) 1 : (byte) 0);
                } else {
                    q0.n(obj, j, z3 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!q0.f9852g) {
                    q0.o(obj, j, z3 ? (byte) 1 : (byte) 0);
                } else {
                    q0.n(obj, j, z3 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void l(Object obj, long j, byte b8) {
        switch (this.f9836b) {
            case 0:
                if (!q0.f9852g) {
                    q0.o(obj, j, b8);
                } else {
                    q0.n(obj, j, b8);
                }
                break;
            default:
                if (!q0.f9852g) {
                    q0.o(obj, j, b8);
                } else {
                    q0.n(obj, j, b8);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void m(Object obj, long j, double d9) {
        switch (this.f9836b) {
            case 0:
                p(obj, j, Double.doubleToLongBits(d9));
                break;
            default:
                p(obj, j, Double.doubleToLongBits(d9));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void n(Object obj, long j, float f5) {
        switch (this.f9836b) {
            case 0:
                o(obj, j, Float.floatToIntBits(f5));
                break;
            default:
                o(obj, j, Float.floatToIntBits(f5));
                break;
        }
    }
}
