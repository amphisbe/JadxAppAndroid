package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends AbstractList implements C, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f9833a;

    public l0(B b8) {
        this.f9833a = b8;
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final void e(C0729f c0729f) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        return (String) this.f9833a.get(i7);
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final Object getRaw(int i7) {
        return this.f9833a.f9738b.get(i7);
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f9833a.f9738b);
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public final C getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new k0(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        return new j0(this, i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9833a.size();
    }
}
