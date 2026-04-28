package A4;

import J9.A;
import com.just.agentweb.AgentWebConfig;
import f2.C3427a;
import h2.C3588b;
import h2.C3592f;
import h2.C3594h;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f162a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new m(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f162a;
        if (i7 == 0) {
            I4.d.u(obj);
            C3594h c3594h = (C3594h) C3427a.a(com.example.shortsky.b.a()).f31769d.getValue();
            if (c3594h != null) {
                C3592f c3592f = c3594h.f32619b;
                synchronized (c3592f) {
                    try {
                        c3592f.h();
                        for (C3588b c3588b : (C3588b[]) c3592f.f32608f.values().toArray(new C3588b[0])) {
                            c3592f.p(c3588b);
                        }
                        c3592f.f32614n = false;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            AgentWebConfig.clearDiskCache(com.example.shortsky.b.a());
            this.f162a = 1;
            if (AbstractC4133C.k(500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return A.f4453a;
    }
}
