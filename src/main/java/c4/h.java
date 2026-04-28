package C4;

import J9.A;
import android.os.SystemClock;
import com.example.shortsky.Config;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f884b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, N9.d dVar) {
        super(2, dVar);
        this.f884b = kVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new h(this.f884b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f883a;
        if (i7 != 0 && i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        I4.d.u(obj);
        do {
            long vipBuyExpirationTime = Config.INSTANCE.getVipBuyExpirationTime() - (SystemClock.elapsedRealtime() / ((long) 1000));
            k kVar = this.f884b;
            if (vipBuyExpirationTime <= 0) {
                k.v(kVar, 0L);
                kVar.c();
                return A.f4453a;
            }
            k.v(kVar, vipBuyExpirationTime);
            this.f883a = 1;
        } while (AbstractC4133C.k(1000L, this) != aVar);
        return aVar;
    }
}
