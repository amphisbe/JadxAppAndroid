package com.bytedance.sdk.openadsdk.pc.ZAy;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TH implements com.bytedance.sdk.openadsdk.GEA.ed {
    private final com.bytedance.sdk.component.HFI.ZAy.HFI.pc ZAy;
    private final boolean ed;

    public TH(boolean z3, com.bytedance.sdk.component.HFI.ZAy.HFI.pc pcVar) {
        this.ZAy = pcVar;
        this.ed = z3;
    }

    @Override // com.bytedance.sdk.openadsdk.GEA.ed
    @Nullable
    public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
        if (this.ZAy == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", this.ed);
        jSONObject.put("url", this.ZAy.ed());
        int iPc = this.ZAy.pc();
        if (iPc <= 0) {
            iPc = 0;
        }
        jSONObject.put("retry_times", iPc);
        jSONObject.put("ad_id", this.ZAy.HFI());
        jSONObject.put("track_type", this.ZAy.ys());
        jSONObject.put("upload_scene", this.ed ? this.ZAy.cMH() ? 3 : this.ZAy.pc() <= 0 ? 1 : 2 : 4);
        String strQQ = this.ZAy.qQ();
        if (!TextUtils.isEmpty(strQQ)) {
            JSONArray jSONArray = new JSONArray();
            for (String str : strQQ.split(",")) {
                jSONArray.put(str);
            }
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, jSONArray);
        }
        String strJEb = this.ZAy.JEb();
        if (!TextUtils.isEmpty(strJEb)) {
            JSONArray jSONArray2 = new JSONArray();
            for (String str2 : strJEb.split(",")) {
                jSONArray2.put(str2);
            }
            jSONObject.put("error_msg", jSONArray2);
        }
        return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("track_link_result").ed(jSONObject.toString());
    }
}
