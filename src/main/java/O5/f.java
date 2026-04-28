package o5;

import java.util.Collections;
import java.util.HashMap;
import r5.C4347f;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f35488a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f35489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f35490c;

    static {
        L6.a aVar = new L6.a(1);
        HashMap map = new HashMap();
        map.put(L6.d.class, aVar);
        f35489b = new I6.c("currentCacheSizeBytes", Collections.unmodifiableMap(new HashMap(map)));
        L6.a aVar2 = new L6.a(2);
        HashMap map2 = new HashMap();
        map2.put(L6.d.class, aVar2);
        f35490c = new I6.c("maxCacheSizeBytes", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        C4347f c4347f = (C4347f) obj;
        I6.e eVar = (I6.e) obj2;
        eVar.d(f35489b, c4347f.f36968a);
        eVar.d(f35490c, c4347f.f36969b);
    }
}
