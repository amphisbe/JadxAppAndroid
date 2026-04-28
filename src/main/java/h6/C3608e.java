package h6;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: renamed from: h6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3608e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32707a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f32708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f32709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32710d;

    public C3608e(C3617n c3617n) {
        this.f32710d = c3617n;
        Collection collection = c3617n.f32732b;
        this.f32709c = collection;
        this.f32708b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        C3617n c3617n = (C3617n) this.f32710d;
        c3617n.c();
        if (c3617n.f32732b != ((Collection) this.f32709c)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f32707a) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.f32708b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f32707a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f32708b.next();
                this.f32709c = (Collection) entry.getValue();
                return ((C3609f) this.f32710d).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f32708b.next();
                this.f32709c = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f32708b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f32707a) {
            case 0:
                U8.b.o(((Collection) this.f32709c) != null, "no calls to next() since the last call to remove()");
                this.f32708b.remove();
                ((C3609f) this.f32710d).f32714d.f32741e -= ((Collection) this.f32709c).size();
                ((Collection) this.f32709c).clear();
                this.f32709c = null;
                break;
            case 1:
                U8.b.o(((Map.Entry) this.f32709c) != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) ((Map.Entry) this.f32709c).getValue();
                this.f32708b.remove();
                ((C3610g) this.f32710d).f32717c.f32741e -= collection.size();
                collection.clear();
                this.f32709c = null;
                break;
            default:
                this.f32708b.remove();
                C3617n c3617n = (C3617n) this.f32710d;
                AbstractC3618o abstractC3618o = c3617n.f32735e;
                abstractC3618o.f32741e--;
                c3617n.g();
                break;
        }
    }

    public C3608e(C3617n c3617n, ListIterator listIterator) {
        this.f32710d = c3617n;
        this.f32709c = c3617n.f32732b;
        this.f32708b = listIterator;
    }

    public C3608e(C3610g c3610g, Iterator it) {
        this.f32710d = c3610g;
        this.f32708b = it;
    }

    public C3608e(C3609f c3609f) {
        this.f32710d = c3609f;
        this.f32708b = c3609f.f32713c.entrySet().iterator();
    }
}
