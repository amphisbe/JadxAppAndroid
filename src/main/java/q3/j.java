package q3;

import com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f36214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TransactionActivity f36215f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(TransactionActivity transactionActivity, int i7) {
        super(0);
        this.f36214e = i7;
        this.f36215f = transactionActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f36214e) {
            case 0:
                return this.f36215f.getViewModelStore();
            default:
                return this.f36215f.getDefaultViewModelCreationExtras();
        }
    }
}
