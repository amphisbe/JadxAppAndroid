package k4;

import com.example.shortsky.modules.giftcard.GiftCardDetailActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GiftCardDetailActivity f33811e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(GiftCardDetailActivity giftCardDetailActivity) {
        super(0);
        this.f33811e = giftCardDetailActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f33811e.getDefaultViewModelProviderFactory();
    }
}
