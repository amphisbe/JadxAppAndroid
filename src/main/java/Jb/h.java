package jb;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Iterator, KMutableIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f33521a;

    public h(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f33521a = ArrayIteratorKt.iterator(array);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f33521a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f33521a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
