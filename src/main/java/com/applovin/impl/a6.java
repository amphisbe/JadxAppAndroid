package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a6 extends c6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.ad.b f13529g;

    public a6(com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.k kVar) {
        super("TaskReportAppLovinReward", kVar);
        this.f13529g = bVar;
    }

    @Override // com.applovin.impl.e6
    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "zone_id", this.f13529g.getAdZone().e());
        JsonUtils.putInt(jSONObject, "fire_percent", this.f13529g.Z());
        String clCode = this.f13529g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.c6
    public void b(JSONObject jSONObject) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Reported reward successfully for ad: " + this.f13529g);
        }
    }

    @Override // com.applovin.impl.e6
    public String f() {
        return "2.0/cr";
    }

    @Override // com.applovin.impl.c6
    public b4 h() {
        return this.f13529g.i();
    }

    @Override // com.applovin.impl.c6
    public void i() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.b(this.f16226b, "No reward result was found for ad: " + this.f13529g);
        }
    }

    @Override // com.applovin.impl.e6
    public void a(int i7) {
        super.a(i7);
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.b(this.f16226b, "Failed to report reward for ad: " + this.f13529g + " - error code: " + i7);
        }
        this.f16225a.g().a(y1.f16352u, this.f13529g);
    }
}
