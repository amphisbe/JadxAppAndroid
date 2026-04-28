package K9;

import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class G implements ListIterator, KMutableListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListIterator f4859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f4860b;

    public G(H h9, int i7) {
        this.f4860b = h9;
        this.f4859a = h9.f4861a.listIterator(s.s0(i7, h9));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.f4859a;
        listIterator.add(obj);
        listIterator.previous();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f4859a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4859a.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f4859a.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return p.e0(this.f4860b) - this.f4859a.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f4859a.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return p.e0(this.f4860b) - this.f4859a.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f4859a.remove();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f4859a.set(obj);
    }
}
