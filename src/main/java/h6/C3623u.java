package h6;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: h6.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3623u implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3626x f32768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f32769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C3626x f32770f;

    public C3623u(C3626x c3626x, int i7) {
        this.f32769e = i7;
        this.f32770f = c3626x;
        this.f32768d = c3626x;
        this.f32765a = c3626x.f32787e;
        this.f32766b = c3626x.isEmpty() ? -1 : 0;
        this.f32767c = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32766b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object c3625w;
        C3626x c3626x = this.f32768d;
        if (c3626x.f32787e != this.f32765a) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f32766b;
        this.f32767c = i7;
        switch (this.f32769e) {
            case 0:
                c3625w = this.f32770f.l()[i7];
                break;
            case 1:
                c3625w = new C3625w(this.f32770f, i7);
                break;
            default:
                c3625w = this.f32770f.m()[i7];
                break;
        }
        int i9 = this.f32766b + 1;
        if (i9 >= c3626x.f32788f) {
            i9 = -1;
        }
        this.f32766b = i9;
        return c3625w;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C3626x c3626x = this.f32768d;
        if (c3626x.f32787e != this.f32765a) {
            throw new ConcurrentModificationException();
        }
        U8.b.o(this.f32767c >= 0, "no calls to next() since the last call to remove()");
        this.f32765a += 32;
        c3626x.remove(c3626x.l()[this.f32767c]);
        this.f32766b--;
        this.f32767c = -1;
    }
}
