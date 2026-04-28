package h6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends k0 implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f32771a;

    public u0(k0 k0Var) {
        this.f32771a = k0Var;
    }

    @Override // h6.k0
    public final k0 a() {
        return this.f32771a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f32771a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u0) {
            return this.f32771a.equals(((u0) obj).f32771a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f32771a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f32771a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 10);
        sb2.append(strValueOf);
        sb2.append(".reverse()");
        return sb2.toString();
    }
}
