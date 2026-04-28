package K9;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import lb.C3869b;

/* JADX INFO: loaded from: classes4.dex */
public final class B implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4856a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f4857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4858c;

    public B(Iterator iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f4857b = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f4856a) {
            case 0:
                return this.f4857b.hasNext();
            case 1:
                break;
            default:
                return this.f4858c > 0 && this.f4857b.hasNext();
        }
        while (true) {
            int i7 = this.f4858c;
            it = this.f4857b;
            if (i7 > 0 && it.hasNext()) {
                it.next();
                this.f4858c--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f4856a) {
            case 0:
                int i7 = this.f4858c;
                this.f4858c = i7 + 1;
                if (i7 >= 0) {
                    return new A(i7, this.f4857b.next());
                }
                p.j0();
                throw null;
            case 1:
                break;
            default:
                int i9 = this.f4858c;
                if (i9 == 0) {
                    throw new NoSuchElementException();
                }
                this.f4858c = i9 - 1;
                return this.f4857b.next();
        }
        while (true) {
            int i10 = this.f4858c;
            it = this.f4857b;
            if (i10 > 0 && it.hasNext()) {
                it.next();
                this.f4858c--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4856a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public B(C3869b c3869b, byte b8) {
        this.f4858c = c3869b.f34230c;
        this.f4857b = c3869b.f34229b.iterator();
    }

    public B(C3869b c3869b) {
        this.f4857b = c3869b.f34229b.iterator();
        this.f4858c = c3869b.f34230c;
    }
}
