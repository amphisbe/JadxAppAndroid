package com.bytedance.sdk.openadsdk.core.par;

import com.bytedance.sdk.openadsdk.core.par.JXf.ZAy;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed extends JXf {
    private long cMH;
    private long par;

    public ed(int i7, int i9, long j, long j9, ZAy.EnumC0133ZAy enumC0133ZAy, ZAy.ed edVar, String str, List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list, List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list2, String str2) {
        super(i7, i9, enumC0133ZAy, edVar, str, list, list2, str2);
        this.cMH = j;
        this.par = j9;
        this.JEb = "icon_click";
    }

    @Override // com.bytedance.sdk.openadsdk.core.par.JXf
    public JSONObject ZAy() throws JSONException {
        JSONObject jSONObjectZAy = super.ZAy();
        if (jSONObjectZAy != null) {
            jSONObjectZAy.put("offset", this.cMH);
            jSONObjectZAy.put("duration", this.par);
        }
        return jSONObjectZAy;
    }

    public static ed ZAy(JSONObject jSONObject) {
        JXf jXfEd = JXf.ed(jSONObject);
        if (jXfEd == null) {
            return null;
        }
        return new ed(jXfEd.ZAy, jXfEd.ed, jSONObject.optLong("offset", -1L), jSONObject.optLong("duration", -1L), jXfEd.JXf, jXfEd.f18567pc, jXfEd.ys, jXfEd.HFI, jXfEd.qQ, jXfEd.CjQ);
    }
}
