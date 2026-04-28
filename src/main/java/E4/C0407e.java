package E4;

import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientKotlinKt;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: E4.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0407e extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AcknowledgePurchaseParams f2246b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0407e(AcknowledgePurchaseParams acknowledgePurchaseParams, N9.d dVar) {
        super(2, dVar);
        this.f2246b = acknowledgePurchaseParams;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C0407e(this.f2246b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0407e) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2245a;
        if (i7 == 0) {
            I4.d.u(obj);
            C0413k c0413k = C0413k.f2275a;
            BillingClient billingClientB = C0413k.b();
            this.f2245a = 1;
            obj = BillingClientKotlinKt.acknowledgePurchase(billingClientB, this.f2246b, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return obj;
    }
}
