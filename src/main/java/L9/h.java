package L9;

import K9.AbstractC0523g;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends AbstractC0523g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f5397b;

    public h(g backing, int i7) {
        this.f5396a = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(backing, "backing");
                this.f5397b = backing;
                break;
            default:
                Intrinsics.checkNotNullParameter(backing, "backing");
                this.f5397b = backing;
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f5396a) {
            case 0:
                Map.Entry element = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(element, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        switch (this.f5396a) {
            case 0:
                Intrinsics.checkNotNullParameter(elements, "elements");
                throw new UnsupportedOperationException();
            default:
                Intrinsics.checkNotNullParameter(elements, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // K9.AbstractC0523g
    public final int b() {
        switch (this.f5396a) {
        }
        return this.f5397b.f5393i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f5396a) {
            case 0:
                this.f5397b.clear();
                break;
            default:
                this.f5397b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f5396a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry element = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(element, "element");
                Intrinsics.checkNotNullParameter(element, "element");
                return this.f5397b.i(element);
            default:
                return this.f5397b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        switch (this.f5396a) {
            case 0:
                Intrinsics.checkNotNullParameter(elements, "elements");
                return this.f5397b.h(elements);
            default:
                return super.containsAll(elements);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f5396a) {
        }
        return this.f5397b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f5396a) {
            case 0:
                g map = this.f5397b;
                map.getClass();
                Intrinsics.checkNotNullParameter(map, "map");
                return new d(map, 0);
            default:
                g map2 = this.f5397b;
                map2.getClass();
                Intrinsics.checkNotNullParameter(map2, "map");
                return new d(map2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f5396a) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Intrinsics.checkNotNullParameter(entry, "element");
                    g gVar = this.f5397b;
                    gVar.getClass();
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    gVar.e();
                    int iK = gVar.k(entry.getKey());
                    if (iK >= 0) {
                        Object[] objArr = gVar.f5386b;
                        Intrinsics.checkNotNull(objArr);
                        if (Intrinsics.areEqual(objArr[iK], entry.getValue())) {
                            gVar.o(iK);
                            break;
                        }
                    }
                }
                break;
            default:
                g gVar2 = this.f5397b;
                gVar2.e();
                int iK2 = gVar2.k(obj);
                if (iK2 >= 0) {
                    gVar2.o(iK2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        switch (this.f5396a) {
            case 0:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.f5397b.e();
                break;
            default:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.f5397b.e();
                break;
        }
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        switch (this.f5396a) {
            case 0:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.f5397b.e();
                break;
            default:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.f5397b.e();
                break;
        }
        return super.retainAll(elements);
    }
}
