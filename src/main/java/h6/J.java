package h6;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class J extends M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient M f32668c;

    public J(M m3) {
        this.f32668c = m3;
    }

    @Override // h6.M, h6.F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f32668c.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i7) {
        M m3 = this.f32668c;
        U8.b.j(i7, m3.size());
        return m3.get((m3.size() - 1) - i7);
    }

    @Override // h6.M, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f32668c.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (r0.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // h6.M, h6.F, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // h6.F
    public final boolean j() {
        return this.f32668c.j();
    }

    @Override // h6.M, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f32668c.indexOf(obj);
        if (iIndexOf >= 0) {
            return (r0.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // h6.M, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // h6.M
    public final M s() {
        return this.f32668c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32668c.size();
    }

    @Override // h6.M, java.util.List
    /* JADX INFO: renamed from: t */
    public final M subList(int i7, int i9) {
        M m3 = this.f32668c;
        U8.b.m(i7, i9, m3.size());
        return m3.subList(m3.size() - i9, m3.size() - i7).s();
    }

    @Override // h6.M, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }
}
