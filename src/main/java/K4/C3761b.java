package k4;

import J9.A;
import android.content.Intent;
import android.view.View;
import b4.AbstractC0934q0;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.modules.coin.CoinDetailActivity;
import com.example.shortsky.modules.giftcard.GiftCardActivity;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3761b implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GiftCardActivity f33798b;

    public /* synthetic */ C3761b(GiftCardActivity giftCardActivity, int i7) {
        this.f33797a = i7;
        this.f33798b = giftCardActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        A a3 = A.f4453a;
        GiftCardActivity this$0 = this.f33798b;
        switch (this.f33797a) {
            case 0:
                int i7 = GiftCardActivity.f19290e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (!((List) obj).isEmpty()) {
                    StateLayout.g(((AbstractC0934q0) this$0.j()).f11481r);
                } else {
                    StateLayout.h(((AbstractC0934q0) this$0.j()).f11481r);
                }
                break;
            default:
                View it = (View) obj;
                int i9 = GiftCardActivity.f19290e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Intent intent = new Intent(this$0, (Class<?>) CoinDetailActivity.class);
                if (jVarArr.length != 0) {
                    com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                }
                if (this$0 == null) {
                    com.bumptech.glide.d.f0(intent);
                }
                this$0.startActivity(intent);
                break;
        }
        return a3;
    }
}
