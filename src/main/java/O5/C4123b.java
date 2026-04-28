package o5;

import java.util.Collections;
import java.util.HashMap;
import r5.C4343b;

/* JADX INFO: renamed from: o5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4123b implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4123b f35479a = new C4123b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f35480b;

    static {
        L6.a aVar = new L6.a(1);
        HashMap map = new HashMap();
        map.put(L6.d.class, aVar);
        f35480b = new I6.c("storageMetrics", Collections.unmodifiableMap(new HashMap(map)));
    }

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        ((I6.e) obj2).a(f35480b, ((C4343b) obj).f36953a);
    }
}
