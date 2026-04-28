package com.bytedance.adsdk.ugeno.core.ed;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bytedance.adsdk.ugeno.core.GEA;
import com.bytedance.adsdk.ugeno.core.TH;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private TH CjQ;
    private String JEb;
    private boolean QgL;
    private ZAy TH;
    private Context cMH;
    private boolean par;
    private TH qQ;
    private float ZAy = Float.MIN_VALUE;
    private float ed = Float.MIN_VALUE;
    private int JXf = 0;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f17230pc = Integer.MAX_VALUE;
    private int ys = Integer.MAX_VALUE;
    private AtomicBoolean HFI = new AtomicBoolean(true);

    public ys(Context context, TH th, boolean z3, boolean z7) {
        this.cMH = context;
        this.qQ = th;
        this.par = z3;
        this.QgL = z7;
        JXf();
    }

    private void JXf() {
        if (this.QgL) {
            this.TH = new ZAy();
        }
        TH th = this.qQ;
        if (th == null) {
            return;
        }
        this.JXf = th.JXf().optInt("slideThreshold");
        this.JEb = this.qQ.JXf().optString("slideDirection");
        this.f17230pc = this.qQ.JXf().optInt("frequency", Integer.MAX_VALUE);
        this.ys = this.qQ.JXf().optInt("effectiveDuration", Integer.MAX_VALUE);
        Log.d("GesThrough_UGSREvent", "mFrequency: " + this.f17230pc + ", mEffectiveDuration: " + this.ys + ", inEffectiveDuation: " + this.HFI.get());
    }

    public void ed() {
        this.ZAy = Float.MIN_VALUE;
        this.ed = Float.MIN_VALUE;
    }

    public void ZAy() {
        if (this.ys == Integer.MAX_VALUE) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.ed.ys.1
            @Override // java.lang.Runnable
            public void run() {
                ys.this.HFI.set(false);
                Log.d("GesThrough_UGSREvent", "inEffectiveDuation -> false");
            }
        }, this.ys);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ZAy(com.bytedance.adsdk.ugeno.core.GEA r8, com.bytedance.adsdk.ugeno.ed.JXf r9, android.view.MotionEvent r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.core.ed.ys.ZAy(com.bytedance.adsdk.ugeno.core.GEA, com.bytedance.adsdk.ugeno.ed.JXf, android.view.MotionEvent, boolean):boolean");
    }

    public ys(Context context, TH th, TH th2, boolean z3, boolean z7) {
        this.cMH = context;
        this.qQ = th;
        this.CjQ = th2;
        this.par = z3;
        this.QgL = z7;
        JXf();
    }

    private void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        if (this.TH != null) {
            Log.d("GesThrough_UGSREvent", "need gesture through, replayGestureMotions");
            this.TH.ZAy(jXf);
        }
    }

    private void ZAy(GEA gea, TH th, com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        if (this.f17230pc <= 0) {
            Log.d("GesThrough_UGSREvent", "frequency <= 0, no trigger slide");
            ZAy(jXf);
        } else {
            if (!this.HFI.get()) {
                Log.d("GesThrough_UGSREvent", "not in effective duration, no trigger slide");
                ZAy(jXf);
                return;
            }
            gea.ZAy(th, jXf, jXf);
            int i7 = this.f17230pc;
            if (i7 != Integer.MAX_VALUE) {
                this.f17230pc = i7 - 1;
            }
        }
    }
}
