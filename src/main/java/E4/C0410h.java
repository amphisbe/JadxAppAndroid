package E4;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientKotlinKt;
import com.android.billingclient.api.QueryProductDetailsParams;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: E4.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0410h extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QueryProductDetailsParams.Builder f2259b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0410h(QueryProductDetailsParams.Builder builder, N9.d dVar) {
        super(2, dVar);
        this.f2259b = builder;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C0410h(this.f2259b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0410h) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2258a;
        if (i7 == 0) {
            I4.d.u(obj);
            C0413k c0413k = C0413k.f2275a;
            BillingClient billingClientB = C0413k.b();
            QueryProductDetailsParams queryProductDetailsParamsBuild = this.f2259b.build();
            Intrinsics.checkNotNullExpressionValue(queryProductDetailsParamsBuild, "build(...)");
            this.f2258a = 1;
            obj = BillingClientKotlinKt.queryProductDetails(billingClientB, queryProductDetailsParamsBuild, this);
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
