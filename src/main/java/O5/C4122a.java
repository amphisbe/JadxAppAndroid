package o5;

import java.util.Collections;
import java.util.HashMap;
import r5.C4342a;

/* JADX INFO: renamed from: o5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4122a implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4122a f35474a = new C4122a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f35475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f35476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f35477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f35478e;

    static {
        L6.a aVar = new L6.a(1);
        HashMap map = new HashMap();
        map.put(L6.d.class, aVar);
        f35475b = new I6.c("window", Collections.unmodifiableMap(new HashMap(map)));
        L6.a aVar2 = new L6.a(2);
        HashMap map2 = new HashMap();
        map2.put(L6.d.class, aVar2);
        f35476c = new I6.c("logSourceMetrics", Collections.unmodifiableMap(new HashMap(map2)));
        L6.a aVar3 = new L6.a(3);
        HashMap map3 = new HashMap();
        map3.put(L6.d.class, aVar3);
        f35477d = new I6.c("globalMetrics", Collections.unmodifiableMap(new HashMap(map3)));
        L6.a aVar4 = new L6.a(4);
        HashMap map4 = new HashMap();
        map4.put(L6.d.class, aVar4);
        f35478e = new I6.c("appNamespace", Collections.unmodifiableMap(new HashMap(map4)));
    }

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        C4342a c4342a = (C4342a) obj;
        I6.e eVar = (I6.e) obj2;
        eVar.a(f35475b, c4342a.f36949a);
        eVar.a(f35476c, c4342a.f36950b);
        eVar.a(f35477d, c4342a.f36951c);
        eVar.a(f35478e, c4342a.f36952d);
    }
}
