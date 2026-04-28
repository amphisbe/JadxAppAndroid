package K9;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: renamed from: K9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0517a implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4867b;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i7 = this.f4866a;
        if (i7 == 0) {
            this.f4866a = 3;
            a();
            if (this.f4866a != 1) {
                return false;
            }
        } else if (i7 != 1) {
            if (i7 == 2) {
                return false;
            }
            throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7 = this.f4866a;
        if (i7 == 1) {
            this.f4866a = 0;
            return this.f4867b;
        }
        if (i7 != 2) {
            this.f4866a = 3;
            a();
            if (this.f4866a == 1) {
                this.f4866a = 0;
                return this.f4867b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
