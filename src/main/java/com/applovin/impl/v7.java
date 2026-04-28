package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class v7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m2 f16201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p3 f16202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f16203c;

    public v7(JSONObject jSONObject, MaxAdFormat maxAdFormat, v2 v2Var, com.applovin.impl.sdk.k kVar) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "bidder_placement", (JSONObject) null);
        if (jSONObject2 != null) {
            this.f16202b = new p3(jSONObject2, kVar);
        } else {
            this.f16202b = null;
        }
        this.f16201a = new m2(JsonUtils.getString(jSONObject, "name", ""), JsonUtils.getString(jSONObject, "display_name", ""), jSONObject2 != null, v2Var);
        JSONArray jSONArrayU = Z1.a.u("placements", jSONObject);
        this.f16203c = new ArrayList(jSONArrayU.length());
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArrayU, i7, (JSONObject) null);
            if (jSONObject3 != null) {
                this.f16203c.add(new p3(jSONObject3, kVar));
            }
        }
    }

    public p3 a() {
        return this.f16202b;
    }

    public m2 b() {
        return this.f16201a;
    }

    public List c() {
        return this.f16203c;
    }

    public boolean d() {
        return this.f16202b != null;
    }
}
