package k4;

import J9.A;
import com.example.shortsky.modules.giftcard.GiftCardDetailActivity;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GiftCardDetailActivity f33810b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(GiftCardDetailActivity giftCardDetailActivity, N9.d dVar) {
        super(2, dVar);
        this.f33810b = giftCardDetailActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new i(this.f33810b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f33809a;
        if (i7 == 0) {
            I4.d.u(obj);
            GiftCardDetailActivity giftCardDetailActivity = this.f33810b;
            w wVarL = giftCardDetailActivity.l();
            int iS = giftCardDetailActivity.s();
            this.f33809a = 1;
            if (wVarL.g(iS, this) == aVar) {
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
