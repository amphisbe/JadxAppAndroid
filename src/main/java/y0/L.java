package y0;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes.dex */
public final class L implements InterfaceC4644f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4651m f38985a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        A0.b.g(!false);
        new C4651m(sparseBooleanArray);
    }

    public L(C4651m c4651m) {
        this.f38985a = c4651m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L) {
            return this.f38985a.equals(((L) obj).f38985a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f38985a.hashCode();
    }
}
