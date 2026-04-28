package q3;

import com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: q3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4261g extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3.p f36204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TransactionActivity f36205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f36206c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4261g(o3.p pVar, TransactionActivity transactionActivity, String str, N9.d dVar) {
        super(2, dVar);
        this.f36204a = pVar;
        this.f36205b = transactionActivity;
        this.f36206c = str;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4261g(this.f36204a, this.f36205b, this.f36206c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4261g) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        TransactionActivity transactionActivity = this.f36205b;
        String string = transactionActivity.getString(R.string.chucker_share_transaction_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.f36205b.getString(R.string.chucker_share_transaction_subject);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return com.bumptech.glide.c.t(this.f36204a, transactionActivity, this.f36206c, string, string2, "transaction");
    }
}
