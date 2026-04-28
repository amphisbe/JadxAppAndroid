package com.kwai.network.a;

import android.app.Activity;
import com.kwai.network.feature.interstitial.kwai.KwaiInterstitialFragment;
import com.kwai.network.framework.adCommon.activity.AllianceEmptyShellActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import j8.InterfaceC3710a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\r\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/kwai/network/feature/interstitial/ad/AllianceInterstitialAd;", "Lj8/a;", "Lcom/kwai/network/feature/interstitial/model/KwaiInterstitialData;", "interstitialData", "<init>", "(Lcom/kwai/network/feature/interstitial/model/KwaiInterstitialData;)V", "", "isReady", "()Z", "", "getPrice", "()Ljava/lang/String;", "Lp8/d;", "getBidController", "()Lp8/d;", "Landroid/app/Activity;", "activity", "LJ9/A;", "show", "(Landroid/app/Activity;)V", "alreadyShowed", "Z", "Lcom/kwai/network/feature/interstitial/bid/InterstitialBidController;", "bidController$delegate", "LJ9/g;", "()Lcom/kwai/network/feature/interstitial/bid/InterstitialBidController;", "bidController", "Lcom/kwai/network/feature/interstitial/model/KwaiInterstitialData;", "Companion", "interstitial_release"}, k = 1, mv = {1, 4, 1})
public final class p3 implements InterfaceC3710a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J9.g f22977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h4 f22978c;

    public static final class a extends Lambda implements W9.a {
        public a() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            return new q3(p3.this.f22978c);
        }
    }

    public p3(h4 interstitialData) {
        Intrinsics.checkNotNullParameter(interstitialData, "interstitialData");
        this.f22978c = interstitialData;
        this.f22977b = C8.a.l(new a());
    }

    public p8.d getBidController() {
        return (q3) this.f22977b.getValue();
    }

    public String getPrice() {
        String str = this.f22978c.f22244d.price;
        return str != null ? str : "";
    }

    @Override // o8.InterfaceC4127b
    public boolean isReady() {
        return C3139f.a("alliance_interstitial", (b3) this.f22978c.f22243c.getValue()) && !this.f22976a;
    }

    @Override // o8.InterfaceC4127b
    public void show(Activity activity) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.f22976a) {
            this.f22978c.f22241a = true;
        }
        this.f22976a = true;
        g4.f22139a.b(this.f22978c.f22242b, "show");
        h4 h4Var = this.f22978c;
        String str = h4Var.f22242b;
        Long lValueOf = Long.valueOf(h4Var.f22244d.creativeId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str);
        jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, lValueOf);
        jSONObject.put("activity_orientation", C3139f.a(activity));
        jSONObject.put("display_rotation", C3139f.b(activity));
        ((d9) c9.f21863c).a("alliance_page_show_start", jSONObject);
        e5.a(this.f22978c);
        Class cls = AllianceEmptyShellActivity.f23943b;
        P4.f.d(activity, KwaiInterstitialFragment.class, K9.F.B(new J9.j("key_interstitial_data", String.valueOf(this.f22978c.hashCode()))));
    }
}
