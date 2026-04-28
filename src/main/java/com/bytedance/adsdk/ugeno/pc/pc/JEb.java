package com.bytedance.adsdk.ugeno.pc.pc;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends JXf {
    private float QgL;
    private boolean TH;
    private com.bytedance.adsdk.ugeno.core.ed.ZAy bzE;
    private float par;

    public JEb(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.pc.JXf
    public boolean ZAy(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.ed;
        if (jXf != null && jXf.Al() && this.bzE == null) {
            this.bzE = new com.bytedance.adsdk.ugeno.core.ed.ZAy();
        }
        return ZAy(this.ed, (MotionEvent) objArr[0]);
    }

    public boolean ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.core.ed.ZAy zAy = this.bzE;
        if (zAy != null) {
            if (zAy.ZAy(motionEvent)) {
                Log.d("GesThrough_UGTapEvent", "mockEvent，skip");
                return false;
            }
            this.bzE.ZAy(jXf, motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.par = motionEvent.getRawX();
            this.QgL = motionEvent.getRawY();
        } else if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (Math.abs(rawX - this.par) >= 15.0f || Math.abs(rawY - this.QgL) >= 15.0f) {
                    this.TH = true;
                }
            } else if (action == 3) {
                this.TH = false;
            }
        } else {
            if (this.TH) {
                this.TH = false;
                this.par = 0.0f;
                this.QgL = 0.0f;
                if (this.bzE != null) {
                    Log.d("GesThrough_UGTapEvent", "Non-tap event, need gesture through");
                    this.bzE.ZAy(jXf);
                }
                return false;
            }
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.par) < 15.0f && Math.abs(rawY2 - this.QgL) < 15.0f) {
                Log.d("GesThrough_UGTapEvent", "Tap event, direct handling");
                com.bytedance.adsdk.ugeno.pc.par parVar = this.ZAy;
                if (parVar != null) {
                    parVar.ZAy(jXf, this.HFI, this.JXf.ed());
                    this.par = 0.0f;
                    this.QgL = 0.0f;
                    return true;
                }
            } else {
                this.TH = false;
                if (this.bzE != null) {
                    Log.d("GesThrough_UGTapEvent", "Non-tap event, need gesture through");
                    this.bzE.ZAy(jXf);
                }
            }
        }
        return true;
    }
}
