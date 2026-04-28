package o5;

import java.util.Collections;
import java.util.HashMap;
import r5.C4346e;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f35484a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f35485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f35486c;

    static {
        L6.a aVar = new L6.a(1);
        HashMap map = new HashMap();
        map.put(L6.d.class, aVar);
        f35485b = new I6.c("logSource", Collections.unmodifiableMap(new HashMap(map)));
        L6.a aVar2 = new L6.a(2);
        HashMap map2 = new HashMap();
        map2.put(L6.d.class, aVar2);
        f35486c = new I6.c("logEventDropped", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        C4346e c4346e = (C4346e) obj;
        I6.e eVar = (I6.e) obj2;
        eVar.a(f35485b, c4346e.f36966a);
        eVar.a(f35486c, c4346e.f36967b);
    }
}
