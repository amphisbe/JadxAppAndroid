package h6;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 extends y0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Set f32781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f32782d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w0(Set set, Set set2, int i7) {
        super(1);
        this.f32780b = i7;
        this.f32781c = set;
        this.f32782d = set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f32780b) {
            case 0:
                return this.f32781c.contains(obj) || this.f32782d.contains(obj);
            default:
                return ((W) this.f32781c).contains(obj) && ((W) this.f32782d).contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f32780b) {
            case 1:
                return ((W) this.f32781c).containsAll(collection) && ((W) this.f32782d).containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f32780b) {
            case 0:
                return this.f32781c.isEmpty() && this.f32782d.isEmpty();
            default:
                return Collections.disjoint((W) this.f32782d, (W) this.f32781c);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f32780b) {
            case 0:
                return new v0(this);
            default:
                return new x0(this);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f32780b) {
            case 0:
                Set set = this.f32781c;
                int size = set.size();
                Iterator it = this.f32782d.iterator();
                while (it.hasNext()) {
                    if (!set.contains(it.next())) {
                        size++;
                    }
                }
                return size;
            default:
                Iterator it2 = ((W) this.f32781c).iterator();
                int i7 = 0;
                while (it2.hasNext()) {
                    if (((W) this.f32782d).contains(it2.next())) {
                        i7++;
                    }
                }
                return i7;
        }
    }
}
