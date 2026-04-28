package com.bytedance.adsdk.ugeno.pc.pc;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ed extends JXf implements com.bytedance.adsdk.ugeno.ZAy.ed {
    private String par;

    public ed(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.pc.JXf
    public boolean ZAy(Object... objArr) {
        com.bytedance.adsdk.ugeno.ed.JXf jXf;
        com.bytedance.adsdk.ugeno.ed.JXf jXfEd;
        com.bytedance.adsdk.ugeno.ZAy.ZAy zAyCMH;
        Map<String, String> map = this.ys;
        if (map != null && map.size() > 0) {
            String str = this.ys.get("name");
            this.par = this.ys.get("state");
            if (!TextUtils.isEmpty(str) && (jXfEd = (jXf = this.ed).ed(jXf)) != null && (zAyCMH = jXfEd.HFI(str).cMH(str)) != null) {
                zAyCMH.ZAy(this);
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed
    public void ed() {
        com.bytedance.adsdk.ugeno.pc.par parVar;
        if ((TextUtils.equals(this.par, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) || TextUtils.isEmpty(this.par)) && (parVar = this.ZAy) != null) {
            parVar.ZAy(this.ed, this.HFI, this.JXf.ed());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed
    public void ZAy() {
        com.bytedance.adsdk.ugeno.pc.par parVar;
        if ((TextUtils.equals(this.par, "start") || TextUtils.isEmpty(this.par)) && (parVar = this.ZAy) != null) {
            parVar.ZAy(this.ed, this.HFI, this.JXf.ed());
        }
    }
}
