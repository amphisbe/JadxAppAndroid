package L9;

import K9.AbstractC0521e;
import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements ListIterator, KMutableListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5362a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0521e f5366e;

    public a(c list, int i7) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f5366e = list;
        this.f5363b = i7;
        this.f5364c = -1;
        this.f5365d = ((AbstractList) list).modCount;
    }

    public void a() {
        if (((AbstractList) ((b) this.f5366e).f5371e).modCount != this.f5365d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f5362a) {
            case 0:
                a();
                int i7 = this.f5363b;
                this.f5363b = i7 + 1;
                b bVar = (b) this.f5366e;
                bVar.add(i7, obj);
                this.f5364c = -1;
                this.f5365d = ((AbstractList) bVar).modCount;
                break;
            default:
                b();
                int i9 = this.f5363b;
                this.f5363b = i9 + 1;
                c cVar = (c) this.f5366e;
                cVar.add(i9, obj);
                this.f5364c = -1;
                this.f5365d = ((AbstractList) cVar).modCount;
                break;
        }
    }

    public void b() {
        if (((AbstractList) ((c) this.f5366e)).modCount != this.f5365d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5362a) {
            case 0:
                if (this.f5363b < ((b) this.f5366e).f5369c) {
                }
                break;
            default:
                if (this.f5363b < ((c) this.f5366e).f5374b) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f5362a) {
            case 0:
                if (this.f5363b > 0) {
                }
                break;
            default:
                if (this.f5363b > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f5362a) {
            case 0:
                a();
                int i7 = this.f5363b;
                b bVar = (b) this.f5366e;
                if (i7 >= bVar.f5369c) {
                    throw new NoSuchElementException();
                }
                this.f5363b = i7 + 1;
                this.f5364c = i7;
                return bVar.f5367a[bVar.f5368b + i7];
            default:
                b();
                int i9 = this.f5363b;
                c cVar = (c) this.f5366e;
                if (i9 >= cVar.f5374b) {
                    throw new NoSuchElementException();
                }
                this.f5363b = i9 + 1;
                this.f5364c = i9;
                return cVar.f5373a[i9];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f5362a) {
        }
        return this.f5363b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f5362a) {
            case 0:
                a();
                int i7 = this.f5363b;
                if (i7 <= 0) {
                    throw new NoSuchElementException();
                }
                int i9 = i7 - 1;
                this.f5363b = i9;
                this.f5364c = i9;
                b bVar = (b) this.f5366e;
                return bVar.f5367a[bVar.f5368b + i9];
            default:
                b();
                int i10 = this.f5363b;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f5363b = i11;
                this.f5364c = i11;
                return ((c) this.f5366e).f5373a[i11];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f5362a) {
        }
        return this.f5363b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f5362a) {
            case 0:
                a();
                int i7 = this.f5364c;
                if (i7 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                b bVar = (b) this.f5366e;
                bVar.g(i7);
                this.f5363b = this.f5364c;
                this.f5364c = -1;
                this.f5365d = ((AbstractList) bVar).modCount;
                return;
            default:
                b();
                int i9 = this.f5364c;
                if (i9 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                c cVar = (c) this.f5366e;
                cVar.g(i9);
                this.f5363b = this.f5364c;
                this.f5364c = -1;
                this.f5365d = ((AbstractList) cVar).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f5362a) {
            case 0:
                a();
                int i7 = this.f5364c;
                if (i7 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((b) this.f5366e).set(i7, obj);
                return;
            default:
                b();
                int i9 = this.f5364c;
                if (i9 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((c) this.f5366e).set(i9, obj);
                return;
        }
    }

    public a(b list, int i7) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f5366e = list;
        this.f5363b = i7;
        this.f5364c = -1;
        this.f5365d = ((AbstractList) list).modCount;
    }
}
