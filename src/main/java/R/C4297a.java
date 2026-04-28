package r;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: r.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4297a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f36536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f36537e;

    public C4297a(int i7) {
        this.f36533a = i7;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f36534b < this.f36533a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objI;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f36534b;
        switch (this.f36536d) {
            case 0:
                objI = ((e) this.f36537e).i(i7);
                break;
            case 1:
                objI = ((e) this.f36537e).m(i7);
                break;
            default:
                objI = ((f) this.f36537e).f36553b[i7];
                break;
        }
        this.f36534b++;
        this.f36535c = true;
        return objI;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f36535c) {
            throw new IllegalStateException();
        }
        int i7 = this.f36534b - 1;
        this.f36534b = i7;
        switch (this.f36536d) {
            case 0:
                ((e) this.f36537e).k(i7);
                break;
            case 1:
                ((e) this.f36537e).k(i7);
                break;
            default:
                ((f) this.f36537e).i(i7);
                break;
        }
        this.f36533a--;
        this.f36535c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4297a(e eVar, int i7) {
        this(eVar.f36573c);
        this.f36536d = i7;
        switch (i7) {
            case 1:
                this.f36537e = eVar;
                this(eVar.f36573c);
                break;
            default:
                this.f36537e = eVar;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4297a(f fVar) {
        this(fVar.f36554c);
        this.f36536d = 2;
        this.f36537e = fVar;
    }
}
