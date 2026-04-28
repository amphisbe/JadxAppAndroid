package h6;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class L extends M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f32670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f32671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M f32672e;

    public L(M m3, int i7, int i9) {
        this.f32672e = m3;
        this.f32670c = i7;
        this.f32671d = i9;
    }

    @Override // h6.F
    public final Object[] g() {
        return this.f32672e.g();
    }

    @Override // java.util.List
    public final Object get(int i7) {
        U8.b.j(i7, this.f32671d);
        return this.f32672e.get(i7 + this.f32670c);
    }

    @Override // h6.F
    public final int h() {
        return this.f32672e.i() + this.f32670c + this.f32671d;
    }

    @Override // h6.F
    public final int i() {
        return this.f32672e.i() + this.f32670c;
    }

    @Override // h6.M, h6.F, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // h6.F
    public final boolean j() {
        return true;
    }

    @Override // h6.M, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32671d;
    }

    @Override // h6.M, java.util.List
    /* JADX INFO: renamed from: t */
    public final M subList(int i7, int i9) {
        U8.b.m(i7, i9, this.f32671d);
        int i10 = this.f32670c;
        return this.f32672e.subList(i7 + i10, i9 + i10);
    }

    @Override // h6.M, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }
}
