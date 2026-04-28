package com.bytedance.adsdk.ugeno.pc.ed;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.pc.HFI;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pc extends ZAy {
    public pc(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
        super(jXf, str, zAy);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ed.ZAy
    public void ZAy() {
        com.bytedance.adsdk.ugeno.ed.JXf jXf;
        com.bytedance.adsdk.ugeno.ed.JXf jXfEd;
        com.bytedance.adsdk.ugeno.ZAy.ZAy zAyCMH;
        Map<String, String> map = this.HFI;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.HFI.get("name");
        if (TextUtils.isEmpty(str) || (jXfEd = (jXf = this.JXf).ed(jXf)) == null || (zAyCMH = jXfEd.HFI(str).cMH(str)) == null) {
            return;
        }
        zAyCMH.ed();
        zAyCMH.ZAy(new com.bytedance.adsdk.ugeno.ZAy.ed() { // from class: com.bytedance.adsdk.ugeno.pc.ed.pc.1
            @Override // com.bytedance.adsdk.ugeno.ZAy.ed
            public void ZAy() {
            }

            @Override // com.bytedance.adsdk.ugeno.ZAy.ed
            public void ed() {
                pc.this.JXf();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ed.ZAy
    public void ed() {
    }
}
