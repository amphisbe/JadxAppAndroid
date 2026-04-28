package r;

import Ja.G;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class e extends k implements Map {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public G f36544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C4298b f36545i;
    public d j;

    public e(int i7) {
        if (i7 == 0) {
            this.f36571a = h.f36559a;
            this.f36572b = h.f36561c;
        } else {
            a(i7);
        }
        this.f36573c = 0;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        G g10 = this.f36544h;
        if (g10 != null) {
            return g10;
        }
        G g11 = new G(this, 2);
        this.f36544h = g11;
        return g11;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C4298b c4298b = this.f36545i;
        if (c4298b != null) {
            return c4298b;
        }
        C4298b c4298b2 = new C4298b(this);
        this.f36545i = c4298b2;
        return c4298b2;
    }

    public final boolean n(Collection collection) {
        int i7 = this.f36573c;
        for (int i9 = i7 - 1; i9 >= 0; i9--) {
            if (!collection.contains(i(i9))) {
                k(i9);
            }
        }
        return i7 != this.f36573c;
    }

    public final Object[] o(int i7, Object[] objArr) {
        int i9 = this.f36573c;
        if (objArr.length < i9) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i9);
        }
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = this.f36572b[(i10 << 1) + i7];
        }
        if (objArr.length > i9) {
            objArr[i9] = null;
        }
        return objArr;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f36573c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        d dVar = this.j;
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d(this);
        this.j = dVar2;
        return dVar2;
    }
}
