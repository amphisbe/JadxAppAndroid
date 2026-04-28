package com.bytedance.adsdk.ugeno.pc.pc;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.qQ.JEb;

/* JADX INFO: loaded from: classes.dex */
public class par extends JXf implements JEb.ZAy {
    private boolean QgL;
    private Handler TH;
    private int par;

    public par(Context context) {
        super(context);
        this.par = 500;
        this.TH = new com.bytedance.adsdk.ugeno.qQ.JEb(Looper.getMainLooper(), this);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.pc.JXf
    public boolean ZAy(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        this.par = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("delay"), 500);
        return ZAy(this.ed, motionEvent);
    }

    private boolean ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.pc.par parVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.TH.sendEmptyMessageDelayed(1102, this.par);
        } else {
            if (action == 1) {
                if (this.QgL && (parVar = this.ZAy) != null) {
                    parVar.ZAy(this.ed, this.HFI, this.JXf.ed());
                    this.QgL = false;
                    Handler handler = this.TH;
                    if (handler != null) {
                        handler.removeMessages(1102);
                    }
                    return true;
                }
                Handler handler2 = this.TH;
                if (handler2 != null) {
                    handler2.removeMessages(1102);
                }
                this.QgL = false;
                return false;
            }
            if (action == 3) {
                Handler handler3 = this.TH;
                if (handler3 != null) {
                    handler3.removeMessages(1102);
                }
                this.QgL = false;
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.qQ.JEb.ZAy
    public void ZAy(Message message) {
        if (message.what != 1102) {
            return;
        }
        this.QgL = true;
        Handler handler = this.TH;
        if (handler != null) {
            handler.removeMessages(1102);
        }
    }
}
