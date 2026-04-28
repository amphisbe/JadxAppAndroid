package h6;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: h6.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3620q extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32748b;

    public /* synthetic */ C3620q(int i7, Serializable serializable) {
        this.f32747a = i7;
        this.f32748b = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f32747a) {
            case 0:
                ((AbstractC3618o) this.f32748b).d();
                break;
            case 1:
                ((C3626x) this.f32748b).clear();
                break;
            default:
                ((C3609f) this.f32748b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f32747a) {
            case 0:
                return ((AbstractC3618o) this.f32748b).b(obj);
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((C3609f) this.f32748b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f32747a) {
            case 2:
                return ((C3609f) this.f32748b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f32747a) {
            case 0:
                return new C3606c((AbstractC3618o) this.f32748b);
            case 1:
                C3626x c3626x = (C3626x) this.f32748b;
                Map mapD = c3626x.d();
                return mapD != null ? mapD.values().iterator() : new C3623u(c3626x, 2);
            default:
                return new Ja.I(((C3609f) this.f32748b).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f32747a) {
            case 2:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    C3609f c3609f = (C3609f) this.f32748b;
                    for (Map.Entry entry : c3609f.entrySet()) {
                        if (T8.a.i(obj, entry.getValue())) {
                            c3609f.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f32747a) {
            case 2:
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    C3609f c3609f = (C3609f) this.f32748b;
                    for (Map.Entry entry : c3609f.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c3609f.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f32747a) {
            case 2:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    C3609f c3609f = (C3609f) this.f32748b;
                    for (Map.Entry entry : c3609f.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c3609f.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f32747a) {
            case 0:
                return ((AbstractC3618o) this.f32748b).f32741e;
            case 1:
                return ((C3626x) this.f32748b).size();
            default:
                return ((C3609f) this.f32748b).f32713c.size();
        }
    }

    public C3620q(C3609f c3609f) {
        this.f32747a = 2;
        this.f32748b = c3609f;
    }
}
