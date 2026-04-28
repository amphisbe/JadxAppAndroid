package lb;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f34262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f34263b;

    public p(q qVar) {
        this.f34263b = qVar;
        this.f34262a = qVar.f34264a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f34262a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f34263b.f34265b.invoke(this.f34262a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
