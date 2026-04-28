package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends s implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f20688a = new ArrayList();

    @Override // com.google.gson.s
    public final double b() {
        return k().b();
    }

    @Override // com.google.gson.s
    public final float c() {
        return k().c();
    }

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof r) && ((r) obj).f20688a.equals(this.f20688a));
    }

    @Override // com.google.gson.s
    public final int g() {
        return k().g();
    }

    public final int hashCode() {
        return this.f20688a.hashCode();
    }

    @Override // com.google.gson.s
    public final long i() {
        return k().i();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f20688a.iterator();
    }

    @Override // com.google.gson.s
    public final String j() {
        return k().j();
    }

    public final s k() {
        ArrayList arrayList = this.f20688a;
        int size = arrayList.size();
        if (size == 1) {
            return (s) arrayList.get(0);
        }
        throw new IllegalStateException(AbstractC3879d.k(size, "Array must have size 1, but has size "));
    }
}
