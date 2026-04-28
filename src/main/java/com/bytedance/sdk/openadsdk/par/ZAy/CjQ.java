package com.bytedance.sdk.openadsdk.par.ZAy;

import com.bytedance.sdk.component.ZAy.uLe;
import com.bytedance.sdk.openadsdk.core.ms;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends com.bytedance.sdk.component.ZAy.ys<JSONObject, JSONObject> {
    private final ms ZAy;
    private final String ed;

    public CjQ(ms msVar, String str) {
        this.ZAy = msVar;
        this.ed = str;
    }

    public static void ZAy(uLe ule, ms msVar) {
        ule.ZAy("endcardDynamicCreatives", new CjQ(msVar, "endcardDynamicCreatives"));
        ule.ZAy("multiOpenCovert", new CjQ(msVar, "multiOpenCovert"));
        ule.ZAy("skipToNextAd", new CjQ(msVar, "skipToNextAd"));
        ule.ZAy("speedVideoOrTimer", new CjQ(msVar, "speedVideoOrTimer"));
        ule.ZAy("openPlayable", new CjQ(msVar, "openPlayable"));
    }

    @Override // com.bytedance.sdk.component.ZAy.ys
    public JSONObject ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        if ("endcardDynamicCreatives".equals(this.ed)) {
            return this.ZAy.JEb(jSONObject);
        }
        if ("multiOpenCovert".equals(this.ed)) {
            this.ZAy.cMH(jSONObject);
            return null;
        }
        if ("skipToNextAd".equals(this.ed)) {
            this.ZAy.ZAy(jSONObject, this.ed);
            return null;
        }
        if ("speedVideoOrTimer".equals(this.ed)) {
            return this.ZAy.CjQ(jSONObject);
        }
        if ("openPlayable".equals(this.ed)) {
            return this.ZAy.qQ(jSONObject);
        }
        return null;
    }
}
