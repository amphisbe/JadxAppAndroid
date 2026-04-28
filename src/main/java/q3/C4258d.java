package q3;

import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4258d extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TransactionActivity f36200b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4258d(TransactionActivity transactionActivity, N9.d dVar) {
        super(2, dVar);
        this.f36200b = transactionActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C4258d c4258d = new C4258d(this.f36200b, dVar);
        c4258d.f36199a = obj;
        return c4258d;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4258d) create((HttpTransaction) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        HttpTransaction httpTransaction = (HttpTransaction) this.f36199a;
        int i7 = TransactionActivity.f19141c;
        T value = this.f36200b.i().f36187b.getValue();
        Intrinsics.checkNotNull(value);
        return new o3.x(httpTransaction, ((Boolean) value).booleanValue());
    }
}
