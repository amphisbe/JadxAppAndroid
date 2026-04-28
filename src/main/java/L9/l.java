package L9;

import K9.AbstractC0523g;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends AbstractC0523g implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f5402b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f5403a;

    static {
        g gVar = g.f5384n;
        f5402b = new l(g.f5384n);
    }

    public l(g backing) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        this.f5403a = backing;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f5403a.f5395m) {
            return new j(this, 1);
        }
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f5403a.a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f5403a.e();
        return super.addAll(elements);
    }

    @Override // K9.AbstractC0523g
    public final int b() {
        return this.f5403a.f5393i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f5403a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f5403a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f5403a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        g map = this.f5403a;
        map.getClass();
        Intrinsics.checkNotNullParameter(map, "map");
        return new d(map, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        g gVar = this.f5403a;
        gVar.e();
        int iK = gVar.k(obj);
        if (iK < 0) {
            return false;
        }
        gVar.o(iK);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f5403a.e();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f5403a.e();
        return super.retainAll(elements);
    }

    public l() {
        this(new g());
    }
}
