package h6;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class I extends B0 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f32667c;

    public I(M m3, int i7) {
        int size = m3.size();
        U8.b.l(i7, size);
        this.f32665a = size;
        this.f32666b = i7;
        this.f32667c = m3;
    }

    public final Object a(int i7) {
        return this.f32667c.get(i7);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f32666b < this.f32665a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f32666b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f32666b;
        this.f32666b = i7 + 1;
        return a(i7);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f32666b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f32666b - 1;
        this.f32666b = i7;
        return a(i7);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f32666b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
