package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1117r0 extends C1116q0 {
    public C1117r0(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        super(jSONObject, kVar);
    }

    public List d() {
        C1119s0 c1119s0A;
        JSONArray jSONArray = JsonUtils.getJSONArray(this.f15262b, "transitions", null);
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i7, (JSONObject) null);
            if (jSONObject != null && (c1119s0A = C1119s0.a(jSONObject, this.f15261a)) != null) {
                arrayList.add(c1119s0A);
            }
        }
        return arrayList;
    }

    public String e() {
        return b(PglCryptUtils.KEY_MESSAGE);
    }

    public String f() {
        return b(CampaignEx.JSON_KEY_TITLE);
    }

    @Override // com.applovin.impl.C1116q0
    public String toString() {
        return "ConsentFlowState{id=" + b() + ", type=" + c() + ", title=" + f() + ", message=" + e() + ", actions=" + d() + "}";
    }
}
