package com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.JXf.JEb;

/* JADX INFO: loaded from: classes.dex */
public class ed implements View.OnTouchListener {
    private com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ HFI;
    private long JXf;
    private float ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18195pc;
    private JEb ys;

    public ed(JEb jEb, com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ) {
        this.ys = jEb;
        this.HFI = cjQ;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.JXf = System.currentTimeMillis();
            this.ZAy = motionEvent.getX();
            this.ed = motionEvent.getY();
            this.ys.ys();
        } else if (action != 1) {
            if (action == 2) {
                float x3 = motionEvent.getX();
                float y10 = motionEvent.getY();
                if (Math.abs(x3 - this.ZAy) >= com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), 10.0f) || Math.abs(y10 - this.ed) >= com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), 10.0f)) {
                    this.f18195pc = true;
                    this.ys.HFI();
                }
            }
        } else {
            if (this.f18195pc) {
                return false;
            }
            if (System.currentTimeMillis() - this.JXf >= 1500) {
                com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ = this.HFI;
                if (cjQ != null) {
                    cjQ.ZAy();
                }
            } else {
                this.ys.HFI();
            }
        }
        return true;
    }
}
