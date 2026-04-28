package M;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class I implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0571j0 f5476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5477b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f5478c;

    public I(C0573k0 c0573k0, C0571j0 c0571j0) {
        this.f5476a = c0571j0;
        this.f5478c = c0573k0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5478c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.f5478c.next();
        Iterator it = (Iterator) this.f5476a.invoke(next);
        ArrayList arrayList = this.f5477b;
        if (it == null || !it.hasNext()) {
            while (!this.f5478c.hasNext() && !arrayList.isEmpty()) {
                this.f5478c = (Iterator) K9.t.L0(arrayList);
                K9.r.q0(arrayList);
            }
        } else {
            arrayList.add(this.f5478c);
            this.f5478c = it;
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
