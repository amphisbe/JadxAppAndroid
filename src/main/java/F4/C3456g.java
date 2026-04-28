package f4;

import com.example.shortsky.modules.drama.DramaPlayActivity;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: f4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3456g extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31869b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3456g(DramaPlayActivity dramaPlayActivity, N9.d dVar) {
        super(2, dVar);
        this.f31869b = dramaPlayActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3456g(this.f31869b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3456g) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31868a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f31868a = 1;
            if (AbstractC4133C.k(3000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        DramaPlayActivity.s(this.f31869b, true);
        return J9.A.f4453a;
    }
}
