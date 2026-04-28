package Ja;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class J extends AbstractList implements RandomAccess, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f4518a;

    public J(r rVar) {
        this.f4518a = rVar;
    }

    @Override // Ja.s
    public final void a(u uVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        return (String) this.f4518a.get(i7);
    }

    @Override // Ja.s
    public final AbstractC0498e getByteString(int i7) {
        return this.f4518a.getByteString(i7);
    }

    @Override // Ja.s
    public final List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f4518a.f4567a);
    }

    @Override // Ja.s
    public final J getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new I(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        return new H(this, i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4518a.size();
    }
}
