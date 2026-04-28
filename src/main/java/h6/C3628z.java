package h6;

/* JADX INFO: renamed from: h6.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3628z extends B {
    public static B f(int i7) {
        return i7 < 0 ? B.f32655b : i7 > 0 ? B.f32656c : B.f32654a;
    }

    @Override // h6.B
    public final B a(int i7, int i9) {
        return f(i7 < i9 ? -1 : i7 > i9 ? 1 : 0);
    }

    @Override // h6.B
    public final B b(Object obj, Object obj2, k0 k0Var) {
        return f(k0Var.compare(obj, obj2));
    }

    @Override // h6.B
    public final B c(boolean z3, boolean z7) {
        return f(z3 == z7 ? 0 : z3 ? 1 : -1);
    }

    @Override // h6.B
    public final B d(boolean z3, boolean z7) {
        return f(z7 == z3 ? 0 : z7 ? 1 : -1);
    }

    @Override // h6.B
    public final int e() {
        return 0;
    }
}
