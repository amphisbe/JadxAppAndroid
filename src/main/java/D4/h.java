package D4;

import com.example.shortsky.modules.withdraw.WithdrawActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WithdrawActivity f1446f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(WithdrawActivity withdrawActivity, int i7) {
        super(0);
        this.f1445e = i7;
        this.f1446f = withdrawActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f1445e) {
            case 0:
                return this.f1446f.getViewModelStore();
            case 1:
                return this.f1446f.getDefaultViewModelCreationExtras();
            case 2:
                return this.f1446f.getViewModelStore();
            default:
                return this.f1446f.getDefaultViewModelCreationExtras();
        }
    }
}
