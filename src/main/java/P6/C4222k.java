package p6;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import k6.AbstractC3777b;

/* JADX INFO: renamed from: p6.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4222k implements M6.b, M6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f36068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f36069b;

    public C4222k() {
        q6.k kVar = q6.k.f36383a;
        this.f36068a = new HashMap();
        this.f36069b = new ArrayDeque();
    }

    public final synchronized void a(X2.f fVar, N6.e eVar) {
        try {
            if (!this.f36068a.containsKey(AbstractC3777b.class)) {
                this.f36068a.put(AbstractC3777b.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f36068a.get(AbstractC3777b.class)).put(eVar, fVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
