package gb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: renamed from: gb.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3552p implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f32442a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3553q f32443b;

    public C3552p(C3553q c3553q) {
        this.f32443b = c3553q;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32442a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f32442a) {
            throw new NoSuchElementException();
        }
        this.f32442a = false;
        return this.f32443b.f32444a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
