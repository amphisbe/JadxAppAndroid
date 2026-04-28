package com.bytedance.adsdk.ugeno.pc.pc;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bytedance.adsdk.ugeno.qQ.JEb;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends JXf implements JEb.ZAy {
    private int QgL;
    private Handler TH;
    private int bzE;
    private int par;

    public cMH(Context context) {
        super(context);
        this.QgL = 0;
        this.TH = new com.bytedance.adsdk.ugeno.qQ.JEb(Looper.getMainLooper(), this);
        this.bzE = 0;
    }

    @Override // com.bytedance.adsdk.ugeno.pc.pc.JXf
    public boolean ZAy(Object... objArr) {
        Map<String, String> map = this.ys;
        if (map != null) {
            int iZAy = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(map.get("loop"), 0);
            this.par = iZAy;
            if (iZAy <= 0) {
                this.bzE = -1;
            } else {
                this.bzE = iZAy;
            }
            this.QgL = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("duration"), 0);
        }
        this.TH.sendEmptyMessageDelayed(1001, this.QgL);
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.qQ.JEb.ZAy
    public void ZAy(Message message) {
        int i7;
        int i9;
        if (message.what != 1001) {
            return;
        }
        Log.d("UGBaseEventMonitor", "handleMsg: execute timer event" + this.bzE);
        this.ZAy.ZAy(this.ed, this.HFI, this.JXf.ed());
        int i10 = this.bzE + (-1);
        this.bzE = i10;
        if (i10 < 0 && (i9 = this.QgL) != 0) {
            this.TH.sendEmptyMessageDelayed(1001, i9);
        } else if (i10 > 0 && (i7 = this.QgL) != 0) {
            this.TH.sendEmptyMessageDelayed(1001, i7);
        } else {
            this.TH.removeMessages(1001);
        }
    }
}
