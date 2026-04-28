package h6;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: h6.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3627y extends k0 implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator f32794a;

    public C3627y(Comparator comparator) {
        this.f32794a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f32794a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3627y) {
            return this.f32794a.equals(((C3627y) obj).f32794a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f32794a.hashCode();
    }

    public final String toString() {
        return this.f32794a.toString();
    }
}
