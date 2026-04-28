package lb;

import J9.A;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements Iterator, N9.d, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f34249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N9.d f34250d;

    public final RuntimeException a() {
        int i7 = this.f34247a;
        if (i7 == 4) {
            return new NoSuchElementException();
        }
        if (i7 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f34247a);
    }

    @Override // N9.d
    public final N9.i getContext() {
        return N9.j.f5971a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i7 = this.f34247a;
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 == 2 || i7 == 3) {
                        return true;
                    }
                    if (i7 == 4) {
                        return false;
                    }
                    throw a();
                }
                Iterator it = this.f34249c;
                Intrinsics.checkNotNull(it);
                if (it.hasNext()) {
                    this.f34247a = 2;
                    return true;
                }
                this.f34249c = null;
            }
            this.f34247a = 5;
            N9.d dVar = this.f34250d;
            Intrinsics.checkNotNull(dVar);
            this.f34250d = null;
            dVar.resumeWith(A.f4453a);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7 = this.f34247a;
        if (i7 == 0 || i7 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i7 == 2) {
            this.f34247a = 1;
            Iterator it = this.f34249c;
            Intrinsics.checkNotNull(it);
            return it.next();
        }
        if (i7 != 3) {
            throw a();
        }
        this.f34247a = 0;
        Object obj = this.f34248b;
        this.f34248b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // N9.d
    public final void resumeWith(Object obj) {
        I4.d.u(obj);
        this.f34247a = 4;
    }
}
