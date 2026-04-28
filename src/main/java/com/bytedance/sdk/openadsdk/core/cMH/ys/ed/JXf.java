package com.bytedance.sdk.openadsdk.core.cMH.ys.ed;

import android.content.Context;
import com.bytedance.adsdk.ugeno.pc.par;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends com.bytedance.adsdk.ugeno.pc.pc.JXf {
    private boolean par;

    public JXf(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.pc.JXf
    public boolean ZAy(Object... objArr) {
        Map<String, String> map = this.ys;
        if (map == null || map.isEmpty()) {
            return false;
        }
        long jLongValue = ((Long) objArr[0]).longValue() / 1000;
        long jLongValue2 = ((Long) objArr[1]).longValue() / 1000;
        if (jLongValue <= 0) {
            this.par = false;
        }
        if (this.ys.containsKey("percent")) {
            float fZAy = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("percent"), -1.0f);
            if (fZAy >= 0.0f && jLongValue >= (fZAy / 100.0f) * jLongValue2 && !this.par) {
                this.par = true;
                par parVar = this.ZAy;
                if (parVar != null) {
                    parVar.ZAy(this.ed, this.HFI, this.JXf.ed());
                }
            }
        } else if (jLongValue >= com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("interval"), -1) && !this.par) {
            this.par = true;
            par parVar2 = this.ZAy;
            if (parVar2 != null) {
                parVar2.ZAy(this.ed, this.HFI, this.JXf.ed());
            }
        }
        return true;
    }
}
