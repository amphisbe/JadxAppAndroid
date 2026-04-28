package dc;

import K9.AbstractC0520d;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends AbstractC0520d implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3340k[] f31262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f31263b;

    public y(C3340k[] c3340kArr, int[] iArr) {
        this.f31262a = c3340kArr;
        this.f31263b = iArr;
    }

    @Override // K9.AbstractC0520d
    public final int b() {
        return this.f31262a.length;
    }

    @Override // K9.AbstractC0520d, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C3340k) {
            return super.contains((C3340k) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        return this.f31262a[i7];
    }

    @Override // K9.AbstractC0520d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C3340k) {
            return super.indexOf((C3340k) obj);
        }
        return -1;
    }

    @Override // K9.AbstractC0520d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C3340k) {
            return super.lastIndexOf((C3340k) obj);
        }
        return -1;
    }
}
