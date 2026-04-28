package r;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36540b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f36542d;

    public c(e eVar) {
        this.f36542d = eVar;
        this.f36539a = eVar.f36573c - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f36541c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i7 = this.f36540b;
        e eVar = this.f36542d;
        Object objI = eVar.i(i7);
        if (key != objI && (key == null || !key.equals(objI))) {
            return false;
        }
        Object value = entry.getValue();
        Object objM = eVar.m(this.f36540b);
        return value == objM || (value != null && value.equals(objM));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f36541c) {
            return this.f36542d.i(this.f36540b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f36541c) {
            return this.f36542d.m(this.f36540b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f36540b < this.f36539a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f36541c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i7 = this.f36540b;
        e eVar = this.f36542d;
        Object objI = eVar.i(i7);
        Object objM = eVar.m(this.f36540b);
        return (objI == null ? 0 : objI.hashCode()) ^ (objM != null ? objM.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f36540b++;
        this.f36541c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f36541c) {
            throw new IllegalStateException();
        }
        this.f36542d.k(this.f36540b);
        this.f36540b--;
        this.f36539a--;
        this.f36541c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f36541c) {
            return this.f36542d.l(this.f36540b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
