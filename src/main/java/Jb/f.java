package jb;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f33516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f33518c;

    public f(g gVar) {
        this.f33518c = gVar;
        this.f33517b = ((AbstractList) gVar).modCount;
    }

    public final void a() {
        g gVar = this.f33518c;
        int i7 = ((AbstractList) gVar).modCount;
        int i9 = this.f33517b;
        if (i7 == i9) {
            return;
        }
        throw new ConcurrentModificationException("ModCount: " + ((AbstractList) gVar).modCount + "; expected: " + i9);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f33516a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f33516a) {
            throw new NoSuchElementException();
        }
        this.f33516a = true;
        a();
        return this.f33518c.f33520b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        this.f33518c.clear();
    }
}
