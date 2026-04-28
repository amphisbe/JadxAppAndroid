package com.bytedance.adsdk.ugeno.pc.pc;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.qQ.JEb;

/* JADX INFO: loaded from: classes.dex */
public class QgL extends JXf implements JEb.ZAy {
    private Handler QgL;
    private int par;

    public QgL(Context context) {
        super(context);
        this.par = 500;
        this.QgL = new com.bytedance.adsdk.ugeno.qQ.JEb(Looper.getMainLooper(), this);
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
        int action = motionEvent.getAction();
        if (action == 0) {
            this.QgL.sendEmptyMessageDelayed(1101, this.par);
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        this.QgL.removeMessages(1101);
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.qQ.JEb.ZAy
    public void ZAy(Message message) {
        if (message.what != 1101) {
            return;
        }
        com.bytedance.adsdk.ugeno.pc.par parVar = this.ZAy;
        if (parVar != null) {
            parVar.ZAy(this.ed, this.HFI, this.JXf.ed());
        }
        Handler handler = this.QgL;
        if (handler != null) {
            handler.removeMessages(1101);
        }
    }
}
