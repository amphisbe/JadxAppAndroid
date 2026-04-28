package g6;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends f {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32334a;

    public g(Object obj) {
        this.f32334a = obj;
    }

    @Override // g6.f
    public final Object a() {
        return this.f32334a;
    }

    @Override // g6.f
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f32334a.equals(((g) obj).f32334a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f32334a.hashCode() + 1502476572;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f32334a);
        return AbstractC3879d.l(strValueOf.length() + 13, "Optional.of(", strValueOf, ")");
    }
}
