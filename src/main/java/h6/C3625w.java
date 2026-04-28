package h6;

import java.util.Map;

/* JADX INFO: renamed from: h6.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3625w extends AbstractC3619p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3626x f32779c;

    public C3625w(C3626x c3626x, int i7) {
        this.f32779c = c3626x;
        Object obj = C3626x.j;
        this.f32777a = c3626x.l()[i7];
        this.f32778b = i7;
    }

    public final void a() {
        int i7 = this.f32778b;
        Object obj = this.f32777a;
        C3626x c3626x = this.f32779c;
        if (i7 != -1 && i7 < c3626x.size()) {
            if (T8.a.i(obj, c3626x.l()[this.f32778b])) {
                return;
            }
        }
        Object obj2 = C3626x.j;
        this.f32778b = c3626x.f(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f32777a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C3626x c3626x = this.f32779c;
        Map mapD = c3626x.d();
        if (mapD != null) {
            return mapD.get(this.f32777a);
        }
        a();
        int i7 = this.f32778b;
        if (i7 == -1) {
            return null;
        }
        return c3626x.m()[i7];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C3626x c3626x = this.f32779c;
        Map mapD = c3626x.d();
        Object obj2 = this.f32777a;
        if (mapD != null) {
            return mapD.put(obj2, obj);
        }
        a();
        int i7 = this.f32778b;
        if (i7 == -1) {
            c3626x.put(obj2, obj);
            return null;
        }
        Object obj3 = c3626x.m()[i7];
        c3626x.m()[this.f32778b] = obj;
        return obj3;
    }
}
