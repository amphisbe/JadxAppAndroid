package Ja;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class I implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4516a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f4517b;

    public I(Iterator it) {
        it.getClass();
        this.f4517b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4516a) {
        }
        return this.f4517b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4516a) {
            case 0:
                return (String) this.f4517b.next();
            default:
                return ((Map.Entry) this.f4517b.next()).getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4516a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                this.f4517b.remove();
                return;
        }
    }

    public I(J j) {
        this.f4517b = j.f4518a.iterator();
    }
}
