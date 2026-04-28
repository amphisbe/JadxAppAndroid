package k4;

import com.example.shortsky.modules.giftcard.GiftCardActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: k4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3765f extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GiftCardActivity f33805f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3765f(GiftCardActivity giftCardActivity, int i7) {
        super(0);
        this.f33804e = i7;
        this.f33805f = giftCardActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f33804e) {
            case 0:
                return this.f33805f.getViewModelStore();
            default:
                return this.f33805f.getDefaultViewModelCreationExtras();
        }
    }
}
