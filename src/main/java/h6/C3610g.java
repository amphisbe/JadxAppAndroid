package h6;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: h6.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3610g extends y0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f32716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f32717c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3610g(h0 h0Var, Map map) {
        super(0);
        this.f32717c = h0Var;
        map.getClass();
        this.f32716b = map;
    }

    @Override // h6.y0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Iterator it = iterator();
        while (true) {
            C3608e c3608e = (C3608e) it;
            if (!c3608e.hasNext()) {
                return;
            }
            c3608e.next();
            c3608e.remove();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f32716b.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f32716b.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f32716b.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f32716b.keySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f32716b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C3608e(this, this.f32716b.entrySet().iterator());
    }

    @Override // h6.y0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int size;
        Collection collection = (Collection) this.f32716b.remove(obj);
        if (collection != null) {
            size = collection.size();
            collection.clear();
            this.f32717c.f32741e -= size;
        } else {
            size = 0;
        }
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f32716b.size();
    }
}
