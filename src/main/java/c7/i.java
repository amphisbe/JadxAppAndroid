package c7;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f12187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f12188b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f12190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12191e;

    public i(l lVar, int i7) {
        this.f12191e = i7;
        this.f12190d = lVar;
        this.f12187a = lVar.f12209f.f12197d;
        this.f12189c = lVar.f12208e;
    }

    public final Object a() {
        return b();
    }

    public final k b() {
        k kVar = this.f12187a;
        l lVar = this.f12190d;
        if (kVar == lVar.f12209f) {
            throw new NoSuchElementException();
        }
        if (lVar.f12208e != this.f12189c) {
            throw new ConcurrentModificationException();
        }
        this.f12187a = kVar.f12197d;
        this.f12188b = kVar;
        return kVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12187a != this.f12190d.f12209f;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f12191e) {
            case 1:
                return b().f12199f;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        k kVar = this.f12188b;
        if (kVar == null) {
            throw new IllegalStateException();
        }
        l lVar = this.f12190d;
        lVar.d(kVar, true);
        this.f12188b = null;
        this.f12189c = lVar.f12208e;
    }
}
