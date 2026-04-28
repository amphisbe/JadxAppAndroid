package com.bytedance.adsdk.ugeno.pc;

import com.bytedance.adsdk.ugeno.pc.HFI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ys implements JXf {
    @Override // com.bytedance.adsdk.ugeno.pc.JXf
    public List<ed> ZAy() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ed("update") { // from class: com.bytedance.adsdk.ugeno.pc.ys.1
            @Override // com.bytedance.adsdk.ugeno.pc.ed
            public com.bytedance.adsdk.ugeno.pc.ed.ZAy ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
                return new com.bytedance.adsdk.ugeno.pc.ed.ys(jXf, str, zAy);
            }
        });
        arrayList.add(new ed("emit") { // from class: com.bytedance.adsdk.ugeno.pc.ys.2
            @Override // com.bytedance.adsdk.ugeno.pc.ed
            public com.bytedance.adsdk.ugeno.pc.ed.ZAy ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
                return new com.bytedance.adsdk.ugeno.pc.ed.ed(jXf, str, zAy);
            }
        });
        arrayList.add(new ed("startAnimate") { // from class: com.bytedance.adsdk.ugeno.pc.ys.3
            @Override // com.bytedance.adsdk.ugeno.pc.ed
            public com.bytedance.adsdk.ugeno.pc.ed.ZAy ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
                return new com.bytedance.adsdk.ugeno.pc.ed.pc(jXf, str, zAy);
            }
        });
        return arrayList;
    }
}
