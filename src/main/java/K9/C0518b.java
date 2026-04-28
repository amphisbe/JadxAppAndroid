package K9;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: K9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0518b extends Cb.i implements ListIterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC0520d f4868d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0518b(AbstractC0520d abstractC0520d, int i7) {
        super(abstractC0520d);
        this.f4868d = abstractC0520d;
        int iB = abstractC0520d.b();
        if (i7 < 0 || i7 > iB) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, iB, "index: ", ", size: "));
        }
        this.f1088b = i7;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1088b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1088b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f1088b - 1;
        this.f1088b = i7;
        return this.f4868d.get(i7);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1088b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
