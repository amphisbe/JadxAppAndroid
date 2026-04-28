package com.bytedance.adsdk.ugeno.pc.pc;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends JXf {
    public qQ(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.pc.JXf
    public boolean ZAy(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iZAy = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(String.valueOf(objArr[0]), 0);
            Map<String, String> map = this.ys;
            if (map == null || map.isEmpty() || iZAy == com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("type"), 0)) {
                this.ZAy.ZAy(this.ed, this.HFI, this.JXf.ed());
            }
        }
        return false;
    }
}
