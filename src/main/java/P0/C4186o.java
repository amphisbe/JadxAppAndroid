package p0;

import android.util.SparseArray;

/* JADX INFO: renamed from: p0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4186o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f35805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4182k f35806b;

    public C4186o(int i7) {
        this.f35805a = new SparseArray(i7);
    }

    public final void a(C4182k c4182k, int i7, int i9) {
        int iA = c4182k.a(i7);
        SparseArray sparseArray = this.f35805a;
        C4186o c4186o = sparseArray == null ? null : (C4186o) sparseArray.get(iA);
        if (c4186o == null) {
            c4186o = new C4186o(1);
            sparseArray.put(c4182k.a(i7), c4186o);
        }
        if (i9 > i7) {
            c4186o.a(c4182k, i7 + 1, i9);
        } else {
            c4186o.f35806b = c4182k;
        }
    }
}
