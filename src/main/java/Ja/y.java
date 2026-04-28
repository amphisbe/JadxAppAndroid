package Ja;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f4576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f4577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4578c;

    public y(z zVar) {
        x xVar = new x(zVar);
        this.f4576a = xVar;
        this.f4577b = new t(xVar.next());
        this.f4578c = zVar.f4580b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4578c > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f4577b.hasNext()) {
            this.f4577b = new t(this.f4576a.next());
        }
        this.f4578c--;
        return Byte.valueOf(this.f4577b.nextByte());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
