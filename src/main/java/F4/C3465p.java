package f4;

import com.example.shortsky.modules.drama.DramaPlayActivity;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: f4.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3465p extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31890b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3465p(DramaPlayActivity dramaPlayActivity, N9.d dVar) {
        super(2, dVar);
        this.f31890b = dramaPlayActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3465p(this.f31890b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3465p) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31889a;
        if (i7 == 0) {
            I4.d.u(obj);
            DramaPlayActivity dramaPlayActivity = this.f31890b;
            C3444J c3444jL = dramaPlayActivity.l();
            long jT = DramaPlayActivity.t(dramaPlayActivity);
            this.f31889a = 1;
            if (c3444jL.g(jT, this) == aVar) {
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
