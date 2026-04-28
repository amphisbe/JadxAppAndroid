package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b6 extends c6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t2 f13692g;

    public b6(t2 t2Var, com.applovin.impl.sdk.k kVar) {
        super("TaskReportMaxReward", kVar);
        this.f13692g = t2Var;
    }

    @Override // com.applovin.impl.e6
    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.f13692g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.f13692g.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.f13692g.e());
        String strL0 = this.f13692g.l0();
        if (!StringUtils.isValidString(strL0)) {
            strL0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", strL0);
        String strC = this.f13692g.C();
        if (!StringUtils.isValidString(strC)) {
            strC = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", strC);
    }

    @Override // com.applovin.impl.c6
    public void b(JSONObject jSONObject) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Reported reward successfully for mediated ad: " + this.f13692g);
        }
    }

    @Override // com.applovin.impl.e6
    public String f() {
        return "2.0/mcr";
    }

    @Override // com.applovin.impl.c6
    public b4 h() {
        return this.f13692g.h0();
    }

    @Override // com.applovin.impl.c6
    public void i() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.b(this.f16226b, "No reward result was found for mediated ad: " + this.f13692g);
        }
    }

    @Override // com.applovin.impl.e6
    public void a(int i7) {
        super.a(i7);
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Failed to report reward for mediated ad: " + this.f13692g + " - error code: " + i7);
        }
        this.f16225a.P().a(y1.f16326f0, this.f13692g);
    }
}
