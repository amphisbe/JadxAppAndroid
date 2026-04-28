package D4;

import com.example.shortsky.modules.withdraw.WithdrawActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WithdrawActivity f1444e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(WithdrawActivity withdrawActivity) {
        super(0);
        this.f1444e = withdrawActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f1444e.getDefaultViewModelProviderFactory();
    }
}
