package q3;

import android.content.Intent;
import com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: q3.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4263i extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3.p f36212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TransactionActivity f36213c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4263i(o3.p pVar, TransactionActivity transactionActivity, N9.d dVar) {
        super(2, dVar);
        this.f36212b = pVar;
        this.f36213c = transactionActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4263i(this.f36212b, this.f36213c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4263i) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36211a;
        TransactionActivity transactionActivity = this.f36213c;
        if (i7 == 0) {
            I4.d.u(obj);
            String string = transactionActivity.getString(R.string.chucker_share_transaction_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = transactionActivity.getString(R.string.chucker_share_transaction_subject);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.f36211a = 1;
            obj = com.bumptech.glide.c.u(this.f36212b, transactionActivity, string, string2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        transactionActivity.startActivity((Intent) obj);
        return J9.A.f4453a;
    }
}
