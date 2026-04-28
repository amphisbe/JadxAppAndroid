package k4;

import com.example.shortsky.modules.giftcard.GiftCardActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: k4.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3764e extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GiftCardActivity f33803e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3764e(GiftCardActivity giftCardActivity) {
        super(0);
        this.f33803e = giftCardActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f33803e.getDefaultViewModelProviderFactory();
    }
}
