package k4;

import J9.A;
import com.example.shortsky.modules.giftcard.GiftCardActivity;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: k4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3763d extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GiftCardActivity f33802b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3763d(GiftCardActivity giftCardActivity, N9.d dVar) {
        super(2, dVar);
        this.f33802b = giftCardActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3763d(this.f33802b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3763d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f33801a;
        if (i7 == 0) {
            I4.d.u(obj);
            y yVar = (y) this.f33802b.f19291d.getValue();
            this.f33801a = 1;
            if (yVar.d(this) == aVar) {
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
