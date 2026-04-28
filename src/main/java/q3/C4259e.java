package q3;

import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity;
import com.formal.shortsky.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4259e extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TransactionActivity f36203c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4259e(TransactionActivity transactionActivity, N9.d dVar) {
        super(2, dVar);
        this.f36203c = transactionActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C4259e c4259e = new C4259e(this.f36203c, dVar);
        c4259e.f36202b = obj;
        return c4259e;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4259e) create((HttpTransaction) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36201a;
        if (i7 == 0) {
            I4.d.u(obj);
            HttpTransaction httpTransaction = (HttpTransaction) this.f36202b;
            o3.k kVar = o3.k.f35395a;
            List listX = Yb.l.X(httpTransaction);
            TransactionActivity transactionActivity = this.f36203c;
            String string = transactionActivity.getString(R.string.chucker_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = transactionActivity.getString(R.string.chucker_version);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.f36201a = 1;
            obj = kVar.a(this, string, string2, listX);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return new o3.w((String) obj);
    }
}
