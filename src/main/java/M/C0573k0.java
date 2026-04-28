package M;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: renamed from: M.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0573k0 implements Iterator, KMutableIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f5533b;

    public C0573k0(ViewGroup viewGroup) {
        this.f5533b = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5532a < this.f5533b.getChildCount();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7 = this.f5532a;
        this.f5532a = i7 + 1;
        View childAt = this.f5533b.getChildAt(i7);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f5532a - 1;
        this.f5532a = i7;
        this.f5533b.removeViewAt(i7);
    }
}
