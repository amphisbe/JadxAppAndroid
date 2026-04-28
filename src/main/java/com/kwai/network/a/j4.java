package com.kwai.network.a;

import android.app.Activity;
import com.kwai.network.feature.reward.kwai.KwaiRewardFragment;
import com.kwai.network.framework.adCommon.activity.AllianceEmptyShellActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import l8.InterfaceC3851a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/kwai/network/feature/reward/ad/AllianceRewardAd;", "Ll8/a;", "Lcom/kwai/network/feature/reward/model/KwaiRewardData;", "rewardData", "<init>", "(Lcom/kwai/network/feature/reward/model/KwaiRewardData;)V", "", "isReady", "()Z", "", "getPrice", "()Ljava/lang/String;", "Lp8/d;", "getBidController", "()Lp8/d;", "Landroid/app/Activity;", "activity", "LJ9/A;", "show", "(Landroid/app/Activity;)V", "alreadyShowed", "Z", "Lcom/kwai/network/feature/reward/bid/RewardBidController;", "rewardBidController$delegate", "LJ9/g;", "getRewardBidController", "()Lcom/kwai/network/feature/reward/bid/RewardBidController;", "rewardBidController", "Lcom/kwai/network/feature/reward/model/KwaiRewardData;", "Companion", "reward_release"}, k = 1, mv = {1, 4, 1})
public final class j4 implements InterfaceC3851a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J9.g f22410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b5 f22411c;

    public static final class a extends Lambda implements W9.a {
        public a() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            return new k4(j4.this.f22411c);
        }
    }

    public j4(b5 rewardData) {
        Intrinsics.checkNotNullParameter(rewardData, "rewardData");
        this.f22411c = rewardData;
        this.f22410b = C8.a.l(new a());
    }

    public p8.d getBidController() {
        return (k4) this.f22410b.getValue();
    }

    public String getPrice() {
        String str = this.f22411c.f21775d.price;
        return str != null ? str : "";
    }

    @Override // o8.InterfaceC4127b
    public boolean isReady() {
        boolean zA = C3139f.a("alliance_reward", (b3) this.f22411c.f21774c.getValue());
        String str = this.f22411c.f21773b;
        a5.f21715a.b(str, "reward riaid = " + zA + " showed = " + this.f22409a);
        return zA && !this.f22409a;
    }

    @Override // o8.InterfaceC4127b
    public void show(Activity activity) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.f22409a) {
            this.f22411c.f21772a = true;
        }
        this.f22409a = true;
        String str = this.f22411c.f21773b;
        a5.f21715a.b(str, "showRewardAd");
        long j = this.f22411c.f21775d.creativeId;
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put("track_id", str);
        }
        jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, j);
        if (activity != null) {
            jSONObject.put("activity_orientation", C3139f.a(activity));
            jSONObject.put("display_rotation", C3139f.b(activity));
        }
        ((d9) c9.f21862b).a("alliance_page_show_start", jSONObject);
        e5.a(this.f22411c);
        Class cls = AllianceEmptyShellActivity.f23943b;
        P4.f.d(activity, KwaiRewardFragment.class, K9.F.B(new J9.j("key_reward_data", String.valueOf(this.f22411c.hashCode()))));
    }
}
