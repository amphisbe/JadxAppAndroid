package lb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f34233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f34235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f34236e;

    public e(f fVar) {
        this.f34232a = 0;
        this.f34236e = fVar;
        this.f34233b = fVar.f34237a.iterator();
        this.f34234c = -1;
    }

    public void a() {
        Object next;
        f fVar;
        do {
            Iterator it = this.f34233b;
            if (!it.hasNext()) {
                this.f34234c = 0;
                return;
            } else {
                next = it.next();
                fVar = (f) this.f34236e;
            }
        } while (((Boolean) fVar.f34239c.invoke(next)).booleanValue() != fVar.f34238b);
        this.f34235d = next;
        this.f34234c = 1;
    }

    public void b() {
        Iterator it = this.f34233b;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((W9.l) ((U9.h) this.f34236e).f7865c).invoke(next)).booleanValue()) {
                this.f34234c = 1;
                this.f34235d = next;
                return;
            }
        }
        this.f34234c = 0;
    }

    public boolean e() {
        Iterator it;
        Iterator it2 = (Iterator) this.f34235d;
        if (it2 != null && it2.hasNext()) {
            this.f34234c = 1;
            return true;
        }
        do {
            Iterator it3 = this.f34233b;
            if (!it3.hasNext()) {
                this.f34234c = 2;
                this.f34235d = null;
                return false;
            }
            Object next = it3.next();
            g gVar = (g) this.f34236e;
            it = (Iterator) gVar.f34242c.invoke(gVar.f34241b.invoke(next));
        } while (!it.hasNext());
        this.f34235d = it;
        this.f34234c = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f34232a) {
            case 0:
                if (this.f34234c == -1) {
                    a();
                }
                return this.f34234c == 1;
            case 1:
                int i7 = this.f34234c;
                if (i7 == 1) {
                    return true;
                }
                if (i7 == 2) {
                    return false;
                }
                return e();
            default:
                if (this.f34234c == -1) {
                    b();
                }
                return this.f34234c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f34232a) {
            case 0:
                if (this.f34234c == -1) {
                    a();
                }
                if (this.f34234c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f34235d;
                this.f34235d = null;
                this.f34234c = -1;
                return obj;
            case 1:
                int i7 = this.f34234c;
                if (i7 == 2) {
                    throw new NoSuchElementException();
                }
                if (i7 == 0 && !e()) {
                    throw new NoSuchElementException();
                }
                this.f34234c = 0;
                Iterator it = (Iterator) this.f34235d;
                Intrinsics.checkNotNull(it);
                return it.next();
            default:
                if (this.f34234c == -1) {
                    b();
                }
                if (this.f34234c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f34235d;
                this.f34235d = null;
                this.f34234c = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f34232a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(g gVar) {
        this.f34232a = 1;
        this.f34236e = gVar;
        this.f34233b = gVar.f34240a.iterator();
    }

    public e(U9.h hVar) {
        this.f34232a = 2;
        this.f34236e = hVar;
        this.f34233b = ((i) hVar.f7864b).iterator();
        this.f34234c = -1;
    }
}
