package o5;

import java.util.Collections;
import java.util.HashMap;
import r5.C4348g;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f35491a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f35492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f35493c;

    static {
        L6.a aVar = new L6.a(1);
        HashMap map = new HashMap();
        map.put(L6.d.class, aVar);
        f35492b = new I6.c("startMs", Collections.unmodifiableMap(new HashMap(map)));
        L6.a aVar2 = new L6.a(2);
        HashMap map2 = new HashMap();
        map2.put(L6.d.class, aVar2);
        f35493c = new I6.c("endMs", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        C4348g c4348g = (C4348g) obj;
        I6.e eVar = (I6.e) obj2;
        eVar.d(f35492b, c4348g.f36970a);
        eVar.d(f35493c, c4348g.f36971b);
    }
}
