package K9;

import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class I implements ListIterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListIterator f4862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f4863b;

    public I(J j, int i7) {
        this.f4863b = j;
        this.f4862a = ((List) j.f4865b).listIterator(s.s0(i7, j));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f4862a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4862a.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f4862a.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return p.e0(this.f4863b) - this.f4862a.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f4862a.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return p.e0(this.f4863b) - this.f4862a.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
