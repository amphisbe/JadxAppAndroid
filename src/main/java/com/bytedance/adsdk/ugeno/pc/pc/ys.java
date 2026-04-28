package com.bytedance.adsdk.ugeno.pc.pc;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import com.bytedance.vodsetting.Module;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ys extends JXf {
    private int GEA;
    private AtomicBoolean NJ;
    private float QgL;
    private int TH;
    private com.bytedance.adsdk.ugeno.core.ed.ZAy YF;
    private int bzE;
    private float par;
    private String uLe;

    public ys(Context context) {
        super(context);
        this.TH = 0;
        this.bzE = Integer.MAX_VALUE;
        this.GEA = Integer.MAX_VALUE;
        this.NJ = new AtomicBoolean(true);
        this.uLe = "up";
    }

    private void JXf(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        if (this.bzE <= 0) {
            Log.d("GesThrough_UGSlideEvent", "frequency <= 0, no trigger slide");
            ed(jXf);
        } else {
            if (!this.NJ.get()) {
                Log.d("GesThrough_UGSlideEvent", "not in effective duration, no trigger slide");
                ed(jXf);
                return;
            }
            this.ZAy.ZAy(jXf, this.HFI, this.JXf.ed());
            int i7 = this.bzE;
            if (i7 != Integer.MAX_VALUE) {
                this.bzE = i7 - 1;
            }
        }
    }

    private void ed(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        if (this.YF != null) {
            Log.d("GesThrough_UGSlideEvent", "need gesture through, replayGestureMotions");
            this.YF.ZAy(jXf);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pc.pc.JXf
    public boolean ZAy(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, String> map = this.ys;
        if (map != null) {
            this.uLe = TextUtils.isEmpty(map.get("direction")) ? Module.ALL : this.ys.get("direction");
            this.TH = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("distance"), 0);
            if (this.bzE == Integer.MAX_VALUE) {
                this.bzE = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("frequency"), Integer.MAX_VALUE);
            }
            if (this.GEA == Integer.MAX_VALUE) {
                this.GEA = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("effectiveDuration"), Integer.MAX_VALUE);
            }
            Log.d("GesThrough_UGSlideEvent", "mFrequency: " + this.bzE + ", mEffectiveDuration: " + this.GEA + ", inEffectiveDuation: " + this.NJ.get());
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.ed;
        if (jXf != null && jXf.Al() && this.YF == null) {
            this.YF = new com.bytedance.adsdk.ugeno.core.ed.ZAy();
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        ZAy();
        return ZAy(this.ed, motionEvent);
    }

    private void ZAy() {
        if (this.GEA == Integer.MAX_VALUE || this.ed == null || System.currentTimeMillis() - this.ed.zJF() < this.GEA) {
            return;
        }
        this.NJ.set(false);
        Log.d("GesThrough_UGSlideEvent", "inEffectiveDuation -> false");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean ZAy(com.bytedance.adsdk.ugeno.ed.JXf r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.pc.pc.ys.ZAy(com.bytedance.adsdk.ugeno.ed.JXf, android.view.MotionEvent):boolean");
    }
}
