package Z6;

import J9.A;
import W9.p;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8873a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        d dVar2 = new d(2, dVar);
        dVar2.f8873a = obj;
        return dVar2;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((String) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        dVar.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        Log.e("SessionConfigFetcher", "Error failing to fetch the remote configs: " + ((String) this.f8873a));
        return A.f4453a;
    }
}
