package X6;

import android.util.Log;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes3.dex */
public final class P extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8379b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(String str, N9.d dVar) {
        super(2, dVar);
        this.f8379b = str;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new P(this.f8379b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((P) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f8378a;
        if (i7 == 0) {
            I4.d.u(obj);
            Y6.c cVar = Y6.c.f8651a;
            this.f8378a = 1;
            obj = cVar.b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        Collection<v6.i> collectionValues = ((Map) obj).values();
        String str = this.f8379b;
        for (v6.i iVar : collectionValues) {
            Y6.e eVar = new Y6.e(str);
            iVar.getClass();
            String str2 = "App Quality Sessions session changed: " + eVar;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
            v6.h hVar = iVar.f38230b;
            synchronized (hVar) {
                if (!Objects.equals(hVar.f38228c, str)) {
                    v6.h.a(hVar.f38226a, hVar.f38227b, str);
                    hVar.f38228c = str;
                }
            }
            Log.d("SessionLifecycleClient", "Notified " + Y6.d.f8653a + " of new session " + str);
        }
        return J9.A.f4453a;
    }
}
