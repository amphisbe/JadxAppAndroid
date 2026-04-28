package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g6 extends i6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.ad.b f14010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppLovinAdRewardListener f14011h;

    public g6(com.applovin.impl.sdk.ad.b bVar, AppLovinAdRewardListener appLovinAdRewardListener, com.applovin.impl.sdk.k kVar) {
        super("TaskValidateAppLovinReward", kVar);
        this.f14010g = bVar;
        this.f14011h = appLovinAdRewardListener;
    }

    @Override // com.applovin.impl.e6
    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "zone_id", this.f14010g.getAdZone().e());
        String clCode = this.f14010g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.e6
    public String f() {
        return "2.0/vr";
    }

    @Override // com.applovin.impl.i6
    public boolean h() {
        return this.f14010g.W0();
    }

    @Override // com.applovin.impl.i6
    public void a(b4 b4Var) {
        this.f14010g.a(b4Var);
        String strB = b4Var.b();
        Map<String, String> mapA = b4Var.a();
        if (strB.equals("accepted")) {
            this.f14011h.userRewardVerified(this.f14010g, mapA);
            return;
        }
        if (strB.equals("quota_exceeded")) {
            this.f14011h.userOverQuota(this.f14010g, mapA);
        } else if (strB.equals("rejected")) {
            this.f14011h.userRewardRejected(this.f14010g, mapA);
        } else {
            this.f14011h.validationRequestFailed(this.f14010g, AppLovinErrorCodes.INCENTIVIZED_UNKNOWN_SERVER_ERROR);
        }
    }

    @Override // com.applovin.impl.e6
    public void a(int i7) {
        String str;
        super.a(i7);
        if (i7 >= 400 && i7 < 500) {
            this.f14011h.userRewardRejected(this.f14010g, Collections.emptyMap());
            str = "rejected";
        } else {
            this.f14011h.validationRequestFailed(this.f14010g, i7);
            str = IVideoEventLogger.FEATURE_KEY_NETWORK_TIMEOUT;
        }
        this.f14010g.a(b4.a(str));
    }
}
