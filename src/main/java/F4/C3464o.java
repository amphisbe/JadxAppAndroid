package f4;

import com.example.shortsky.modules.drama.DramaPlayActivity;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: f4.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3464o extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31888b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3464o(DramaPlayActivity dramaPlayActivity, N9.d dVar) {
        super(2, dVar);
        this.f31888b = dramaPlayActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3464o(this.f31888b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3464o) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31887a;
        DramaPlayActivity dramaPlayActivity = this.f31888b;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f31887a = 1;
            if (AbstractC4133C.k(200L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
                Z5.e eVar = DramaPlayActivity.f19263w;
                dramaPlayActivity.z();
                return J9.A.f4453a;
            }
            I4.d.u(obj);
        }
        C3444J c3444jL = dramaPlayActivity.l();
        long jT = DramaPlayActivity.t(dramaPlayActivity);
        this.f31887a = 2;
        if (c3444jL.g(jT, this) == aVar) {
            return aVar;
        }
        Z5.e eVar2 = DramaPlayActivity.f19263w;
        dramaPlayActivity.z();
        return J9.A.f4453a;
    }
}
