package k4;

import E4.b0;
import J9.A;
import android.view.View;
import com.example.shortsky.data.GiftCardDetailData;
import com.example.shortsky.modules.giftcard.GiftCardDetailActivity;
import com.just.agentweb.AgentWeb;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3766g implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GiftCardDetailActivity f33807b;

    public /* synthetic */ C3766g(GiftCardDetailActivity giftCardDetailActivity, int i7) {
        this.f33806a = i7;
        this.f33807b = giftCardDetailActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        A a3 = A.f4453a;
        GiftCardDetailActivity this$0 = this.f33807b;
        switch (this.f33806a) {
            case 0:
                GiftCardDetailData giftCardDetailData = (GiftCardDetailData) obj;
                N6.e eVar = GiftCardDetailActivity.f19292g;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (giftCardDetailData.getContent().length() > 0) {
                    AgentWeb agentWeb = this$0.f19296f;
                    if (agentWeb == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
                        agentWeb = null;
                    }
                    agentWeb.getUrlLoader().loadDataWithBaseURL(null, giftCardDetailData.getContent(), "text/html", "utf-8", null);
                }
                break;
            default:
                View it = (View) obj;
                N6.e eVar2 = GiftCardDetailActivity.f19292g;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                b0.p(new C4.i(this$0, 9));
                break;
        }
        return a3;
    }
}
