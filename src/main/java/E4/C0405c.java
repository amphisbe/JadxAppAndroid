package E4;

import T3.C0626b;
import android.util.SparseArray;
import c4.C1042G;
import com.android.billingclient.api.BillingClient;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.model.InviteExtraRewardsModel;
import com.example.shortsky.model.VideoRewardModel;
import com.example.shortsky.modules.coin.CoinDetailActivity;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.facebook.internal.C3002i;
import com.formal.shortsky.R;
import com.hjq.gson.factory.GsonFactory;
import e4.C3360h;
import e4.C3366n;
import f4.C3440F;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import r6.C4350b;
import r8.C4352a;

/* JADX INFO: renamed from: E4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0405c implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2236a;

    public /* synthetic */ C0405c(int i7) {
        this.f2236a = i7;
    }

    @Override // W9.a
    public final Object invoke() {
        J9.A a3 = J9.A.f4453a;
        switch (this.f2236a) {
            case 0:
                return BillingClient.newBuilder(com.example.shortsky.b.a()).setListener(C0413k.f2277c).enablePendingPurchases().build();
            case 1:
                return new C3002i();
            case 2:
                return new C0419q();
            case 3:
                return new C0626b(com.example.shortsky.b.b(), 500);
            case 4:
                return new SparseArray(1);
            case 5:
                return new C4352a();
            case 6:
                return new C4352a();
            case 7:
                return AbstractC0416n.f2299a;
            case 8:
                com.google.gson.o singletonGson = GsonFactory.getSingletonGson();
                if (singletonGson != null) {
                    return new nc.a(singletonGson);
                }
                throw new NullPointerException("gson == null");
            case 9:
                return Integer.valueOf(R.drawable.pop_icon_btn_ad);
            case 10:
                return Integer.valueOf(R.drawable.pop_icon_btn_news);
            case 11:
                return Integer.valueOf(JinbiInfoData.getBtnIcon$lambda$2());
            case 12:
                return JinbiInfoData.getBtnText$lambda$5();
            case 13:
                return JinbiInfoData.getTips$lambda$6();
            case 14:
                return JinbiInfoData.getTips$lambda$7();
            case 15:
                return JinbiInfoData.getTips$lambda$8();
            case 16:
                return new C0626b(com.example.shortsky.b.b(), 200);
            case 17:
                new C1042G(null, 2).q();
                Intrinsics.checkNotNullParameter("invite_reward", "taskKey");
                AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new N("invite_reward", null), 3);
                return a3;
            case 18:
                return AbstractC4133C.d();
            case 19:
                return InviteExtraRewardsModel.btnShapeModel$lambda$0();
            case 20:
                return InviteExtraRewardsModel.btnShapeModel$lambda$1();
            case 21:
                return InviteExtraRewardsModel.btnShapeModel$lambda$2();
            case 22:
                N6.e eVar = CoinDetailActivity.f19259f;
                return new C3360h();
            case 23:
                N6.e eVar2 = CoinDetailActivity.f19259f;
                return new C3366n();
            case 24:
                Z5.e eVar3 = DramaPlayActivity.f19263w;
                return new C0626b(com.example.shortsky.b.b(), 200);
            case 25:
                Z5.e eVar4 = DramaPlayActivity.f19263w;
                return a3;
            case 26:
                C4350b c4350b = C3440F.f31802S;
                return new C0419q();
            case 27:
                return new C0419q();
            case 28:
                return new VideoRewardModel(false, 0.0f, 0.0f, false, 15, null);
            default:
                return J9.A.f4453a;
        }
    }
}
