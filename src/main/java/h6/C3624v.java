package h6;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: h6.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3624v extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3626x f32773b;

    public /* synthetic */ C3624v(C3626x c3626x, int i7) {
        this.f32772a = i7;
        this.f32773b = c3626x;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f32772a) {
            case 0:
                this.f32773b.clear();
                break;
            default:
                this.f32773b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f32772a) {
            case 0:
                C3626x c3626x = this.f32773b;
                Map mapD = c3626x.d();
                if (mapD != null) {
                    return mapD.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iF = c3626x.f(entry.getKey());
                    if (iF != -1 && T8.a.i(c3626x.m()[iF], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f32773b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f32772a) {
            case 0:
                C3626x c3626x = this.f32773b;
                Map mapD = c3626x.d();
                return mapD != null ? mapD.entrySet().iterator() : new C3623u(c3626x, 1);
            default:
                C3626x c3626x2 = this.f32773b;
                Map mapD2 = c3626x2.d();
                return mapD2 != null ? mapD2.keySet().iterator() : new C3623u(c3626x2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f32772a) {
            case 0:
                C3626x c3626x = this.f32773b;
                Map mapD = c3626x.d();
                if (mapD != null) {
                    return mapD.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c3626x.i()) {
                        int iE = c3626x.e();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c3626x.f32783a;
                        Objects.requireNonNull(obj2);
                        int iM = AbstractC3622t.m(key, value, iE, obj2, c3626x.k(), c3626x.l(), c3626x.m());
                        if (iM != -1) {
                            c3626x.h(iM, iE);
                            c3626x.f32788f--;
                            c3626x.f32787e += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C3626x c3626x2 = this.f32773b;
                Map mapD2 = c3626x2.d();
                return mapD2 != null ? mapD2.keySet().remove(obj) : c3626x2.j(obj) != C3626x.j;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f32772a) {
        }
        return this.f32773b.size();
    }
}
