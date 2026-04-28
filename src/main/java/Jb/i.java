package jb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements Iterator, KMutableIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33523b = true;

    public i(Object obj) {
        this.f33522a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f33523b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f33523b) {
            throw new NoSuchElementException();
        }
        this.f33523b = false;
        return this.f33522a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
