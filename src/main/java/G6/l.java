package g6;

import java.io.Serializable;
import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements i, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32348a;

    public l(Object obj) {
        this.f32348a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return T8.a.i(this.f32348a, ((l) obj).f32348a);
        }
        return false;
    }

    @Override // g6.i
    public final Object get() {
        return this.f32348a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f32348a});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f32348a);
        return AbstractC3879d.l(strValueOf.length() + 22, "Suppliers.ofInstance(", strValueOf, ")");
    }
}
