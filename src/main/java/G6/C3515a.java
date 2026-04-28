package g6;

/* JADX INFO: renamed from: g6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3515a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3515a f32327a = new C3515a();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f32327a;
    }

    @Override // g6.f
    public final Object a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // g6.f
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
