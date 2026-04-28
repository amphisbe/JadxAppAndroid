package h6;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: h6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3606c implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f32697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f32698b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f32699c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f32700d = d0.f32705a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC3618o f32701e;

    public C3606c(AbstractC3618o abstractC3618o) {
        this.f32701e = abstractC3618o;
        this.f32697a = abstractC3618o.f32740d.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32697a.hasNext() || this.f32700d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f32700d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f32697a.next();
            this.f32698b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f32699c = collection;
            this.f32700d = collection.iterator();
        }
        return this.f32700d.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f32700d.remove();
        Collection collection = this.f32699c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f32697a.remove();
        }
        AbstractC3618o abstractC3618o = this.f32701e;
        abstractC3618o.f32741e--;
    }
}
