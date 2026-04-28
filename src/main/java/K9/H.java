package K9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class H extends AbstractC0521e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4861a;

    public H(ArrayList delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f4861a = delegate;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        this.f4861a.add(s.s0(i7, this), obj);
    }

    @Override // K9.AbstractC0521e
    public final int b() {
        return this.f4861a.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f4861a.clear();
    }

    @Override // K9.AbstractC0521e
    public final Object g(int i7) {
        return this.f4861a.remove(s.r0(i7, this));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        return this.f4861a.get(s.r0(i7, this));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new G(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new G(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        return this.f4861a.set(s.r0(i7, this), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        return new G(this, i7);
    }
}
