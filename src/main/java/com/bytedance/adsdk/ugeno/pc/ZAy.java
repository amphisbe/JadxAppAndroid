package com.bytedance.adsdk.ugeno.pc;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements CjQ {
    @Override // com.bytedance.adsdk.ugeno.pc.CjQ
    public List<qQ> ZAy() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new qQ("slide") { // from class: com.bytedance.adsdk.ugeno.pc.ZAy.1
            @Override // com.bytedance.adsdk.ugeno.pc.qQ
            public com.bytedance.adsdk.ugeno.pc.pc.JXf ZAy(Context context) {
                return new com.bytedance.adsdk.ugeno.pc.pc.ys(context);
            }
        });
        arrayList.add(new qQ("tap") { // from class: com.bytedance.adsdk.ugeno.pc.ZAy.2
            @Override // com.bytedance.adsdk.ugeno.pc.qQ
            public com.bytedance.adsdk.ugeno.pc.pc.JXf ZAy(Context context) {
                return new com.bytedance.adsdk.ugeno.pc.pc.JEb(context);
            }
        });
        arrayList.add(new qQ("timer") { // from class: com.bytedance.adsdk.ugeno.pc.ZAy.3
            @Override // com.bytedance.adsdk.ugeno.pc.qQ
            public com.bytedance.adsdk.ugeno.pc.pc.JXf ZAy(Context context) {
                return new com.bytedance.adsdk.ugeno.pc.pc.cMH(context);
            }
        });
        arrayList.add(new qQ("touchStart") { // from class: com.bytedance.adsdk.ugeno.pc.ZAy.4
            @Override // com.bytedance.adsdk.ugeno.pc.qQ
            public com.bytedance.adsdk.ugeno.pc.pc.JXf ZAy(Context context) {
                return new com.bytedance.adsdk.ugeno.pc.pc.QgL(context);
            }
        });
        arrayList.add(new qQ("touchEnd") { // from class: com.bytedance.adsdk.ugeno.pc.ZAy.5
            @Override // com.bytedance.adsdk.ugeno.pc.qQ
            public com.bytedance.adsdk.ugeno.pc.pc.JXf ZAy(Context context) {
                return new com.bytedance.adsdk.ugeno.pc.pc.par(context);
            }
        });
        arrayList.add(new qQ("animateState") { // from class: com.bytedance.adsdk.ugeno.pc.ZAy.6
            @Override // com.bytedance.adsdk.ugeno.pc.qQ
            public com.bytedance.adsdk.ugeno.pc.pc.JXf ZAy(Context context) {
                return new com.bytedance.adsdk.ugeno.pc.pc.ed(context);
            }
        });
        return arrayList;
    }
}
