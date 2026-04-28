package e4;

import E4.b0;
import J9.A;
import com.example.shortsky.modules.coin.CoinDetailActivity;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: e4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3354b extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CoinDetailActivity f31415b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3354b(CoinDetailActivity coinDetailActivity, N9.d dVar) {
        super(2, dVar);
        this.f31415b = coinDetailActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3354b(this.f31415b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3354b) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31414a;
        if (i7 == 0) {
            I4.d.u(obj);
            b0 b0Var = b0.f2232a;
            this.f31414a = 1;
            if (b0Var.s(this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        N6.e eVar = CoinDetailActivity.f19259f;
        this.f31415b.s();
        return A.f4453a;
    }
}
