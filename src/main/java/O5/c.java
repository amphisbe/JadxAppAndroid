package o5;

import java.util.Collections;
import java.util.HashMap;
import r5.C4345d;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f35481a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f35482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f35483c;

    static {
        L6.a aVar = new L6.a(1);
        HashMap map = new HashMap();
        map.put(L6.d.class, aVar);
        f35482b = new I6.c("eventsDroppedCount", Collections.unmodifiableMap(new HashMap(map)));
        L6.a aVar2 = new L6.a(3);
        HashMap map2 = new HashMap();
        map2.put(L6.d.class, aVar2);
        f35483c = new I6.c("reason", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        C4345d c4345d = (C4345d) obj;
        I6.e eVar = (I6.e) obj2;
        eVar.d(f35482b, c4345d.f36963a);
        eVar.a(f35483c, c4345d.f36964b);
    }
}
