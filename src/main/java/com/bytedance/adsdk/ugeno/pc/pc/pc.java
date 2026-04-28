package com.bytedance.adsdk.ugeno.pc.pc;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class pc extends JXf implements com.bytedance.adsdk.ugeno.pc.ZAy.pc {
    private com.bytedance.adsdk.ugeno.pc.ZAy.JXf par;

    public pc(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.pc.JXf
    public boolean ZAy(Object... objArr) {
        com.bytedance.adsdk.ugeno.pc.ZAy.ZAy zAyNK = this.ed.NK();
        if (zAyNK == null) {
            return false;
        }
        com.bytedance.adsdk.ugeno.pc.ZAy.JXf jXfZAy = zAyNK.ZAy(this.HFI);
        this.par = jXfZAy;
        if (jXfZAy != null) {
            jXfZAy.ZAy(this);
            return false;
        }
        zAyNK.ZAy(this.HFI, new com.bytedance.adsdk.ugeno.pc.ZAy.ed());
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ZAy.pc
    public void ZAy(String str) {
        Log.d("UGBaseEventMonitor", "receive: ");
        this.ZAy.ZAy(this.ed, this.HFI, this.JXf.ed());
    }
}
