package y0;

import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: y0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4651m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f39132a;

    public C4651m(SparseBooleanArray sparseBooleanArray) {
        this.f39132a = sparseBooleanArray;
    }

    public final int a(int i7) {
        SparseBooleanArray sparseBooleanArray = this.f39132a;
        A0.b.f(i7, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4651m)) {
            return false;
        }
        C4651m c4651m = (C4651m) obj;
        int i7 = A0.A.f7a;
        SparseBooleanArray sparseBooleanArray = this.f39132a;
        if (i7 >= 24) {
            return sparseBooleanArray.equals(c4651m.f39132a);
        }
        if (sparseBooleanArray.size() != c4651m.f39132a.size()) {
            return false;
        }
        for (int i9 = 0; i9 < sparseBooleanArray.size(); i9++) {
            if (a(i9) != c4651m.a(i9)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i7 = A0.A.f7a;
        SparseBooleanArray sparseBooleanArray = this.f39132a;
        if (i7 >= 24) {
            return sparseBooleanArray.hashCode();
        }
        int size = sparseBooleanArray.size();
        for (int i9 = 0; i9 < sparseBooleanArray.size(); i9++) {
            size = (size * 31) + a(i9);
        }
        return size;
    }
}
