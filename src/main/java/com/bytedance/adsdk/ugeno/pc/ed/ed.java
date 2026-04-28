package com.bytedance.adsdk.ugeno.pc.ed;

import com.bytedance.adsdk.ugeno.pc.HFI;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ed extends ZAy {
    private List<com.bytedance.adsdk.ugeno.pc.ZAy.pc> JEb;

    public ed(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
        super(jXf, str, zAy);
        this.JEb = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ed.ZAy
    public void ZAy() {
        com.bytedance.adsdk.ugeno.pc.ZAy.JXf jXfZAy;
        Map<String, String> map = this.HFI;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.HFI.get("name");
        com.bytedance.adsdk.ugeno.pc.ZAy.ZAy zAyNK = this.JXf.NK();
        if (zAyNK == null || (jXfZAy = zAyNK.ZAy(str)) == null) {
            return;
        }
        jXfZAy.ZAy(str);
    }
}
