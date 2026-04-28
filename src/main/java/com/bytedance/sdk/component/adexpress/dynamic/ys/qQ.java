package com.bytedance.sdk.component.adexpress.dynamic.ys;

import com.bytedance.sdk.component.adexpress.ed.TH;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ implements CjQ {
    private com.bytedance.sdk.component.adexpress.dynamic.HFI.ed ZAy;

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(TH th) {
        try {
            JSONObject jSONObjectJXf = th.JXf();
            JSONObject jSONObject = new JSONObject(jSONObjectJXf.optString("template_Plugin"));
            JSONObject jSONObjectOptJSONObject = jSONObjectJXf.optJSONObject("creative");
            com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQZAy = new HFI(jSONObject, jSONObjectOptJSONObject, jSONObjectJXf.optJSONObject("AdSize"), new JSONObject(jSONObjectJXf.optString("diff_template_Plugin"))).ZAy(th.ed(), th.cMH(), jSONObjectOptJSONObject.optDouble("score_exact_i18n"), jSONObjectOptJSONObject.optString("comment_num_i18n"), th);
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObjectOptJSONObject.optString("dynamic_creative"));
                cjQZAy.ZAy(jSONObject2.optString(TtmlNode.ATTR_TTS_COLOR));
                cjQZAy.ZAy(jSONObject2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.ZAy.ZAy(cjQZAy);
        } catch (Exception unused2) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ys.CjQ
    public void ZAy(com.bytedance.sdk.component.adexpress.dynamic.HFI.ed edVar) {
        this.ZAy = edVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ys.CjQ
    public void ZAy(final TH th) {
        if (th.QgL() == 1) {
            ed(th);
        } else {
            com.bytedance.sdk.component.adexpress.pc.pc.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("dynamicparse") { // from class: com.bytedance.sdk.component.adexpress.dynamic.ys.qQ.1
                @Override // java.lang.Runnable
                public void run() {
                    qQ.this.ed(th);
                }
            }, 5);
        }
    }
}
