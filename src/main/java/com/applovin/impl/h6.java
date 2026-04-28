package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h6 extends i6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t2 f14078g;

    public h6(t2 t2Var, com.applovin.impl.sdk.k kVar) {
        super("TaskValidateMaxReward", kVar);
        this.f14078g = t2Var;
    }

    @Override // com.applovin.impl.e6
    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.f14078g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.f14078g.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.f14078g.e());
        JsonUtils.putString(jSONObject, "ad_format", this.f14078g.getFormat().getLabel());
        String strL0 = this.f14078g.l0();
        if (!StringUtils.isValidString(strL0)) {
            strL0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", strL0);
        String strC = this.f14078g.C();
        if (!StringUtils.isValidString(strC)) {
            strC = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", strC);
    }

    @Override // com.applovin.impl.e6
    public String f() {
        return "2.0/mvr";
    }

    @Override // com.applovin.impl.i6
    public boolean h() {
        return this.f14078g.n0();
    }

    @Override // com.applovin.impl.i6
    public void a(b4 b4Var) {
        this.f14078g.a(b4Var);
    }

    @Override // com.applovin.impl.e6
    public void a(int i7) {
        String str;
        super.a(i7);
        if (i7 >= 400 && i7 < 500) {
            str = "rejected";
        } else {
            str = IVideoEventLogger.FEATURE_KEY_NETWORK_TIMEOUT;
        }
        this.f14078g.a(b4.a(str));
        this.f16225a.P().a(y1.f16328g0, this.f14078g, CollectionUtils.hashMap("error_message", str));
    }
}
