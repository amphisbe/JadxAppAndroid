package com.bytedance.adsdk.ugeno.pc.ed;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.pc.HFI;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ys extends ZAy {
    public ys(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
        super(jXf, str, zAy);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ed.ZAy
    public void ZAy() {
        Map<String, String> map = this.HFI;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.HFI.get("id");
        if (TextUtils.isEmpty(str)) {
            ZAy(this.JXf);
            return;
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.JXf;
        com.bytedance.adsdk.ugeno.ed.JXf jXfEd = jXf.ed(jXf);
        if (jXfEd == null) {
            return;
        }
        ZAy(jXfEd.pc(str));
    }

    private void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        if (jXf == null) {
            return;
        }
        for (String str : this.HFI.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id")) {
                jXf.ZAy(str, this.HFI.get(str));
            }
        }
        jXf.ZAy(this.HFI.containsKey("width"), this.HFI.containsKey("height"));
        jXf.ed();
    }
}
