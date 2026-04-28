package k4;

import com.example.shortsky.modules.giftcard.GiftCardDetailActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GiftCardDetailActivity f33813f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(GiftCardDetailActivity giftCardDetailActivity, int i7) {
        super(0);
        this.f33812e = i7;
        this.f33813f = giftCardDetailActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f33812e) {
            case 0:
                return this.f33813f.getViewModelStore();
            default:
                return this.f33813f.getDefaultViewModelCreationExtras();
        }
    }
}
