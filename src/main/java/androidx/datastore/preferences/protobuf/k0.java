package androidx.datastore.preferences.protobuf;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f9830a;

    public k0(l0 l0Var) {
        this.f9830a = l0Var.f9833a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9830a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f9830a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
