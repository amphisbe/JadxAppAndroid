package E4;

import com.example.shortsky.Config;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class T extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2208a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new T(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((T) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2208a;
        if (i7 == 0) {
            I4.d.u(obj);
            Config config = Config.INSTANCE;
            this.f2208a = 1;
            if (config.loadSetting(5L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return J9.A.f4453a;
    }
}
