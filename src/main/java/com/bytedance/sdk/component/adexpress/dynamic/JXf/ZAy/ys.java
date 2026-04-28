package com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ys implements View.OnTouchListener {
    private boolean JXf;
    private float ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ f18198pc;
    private int ys;

    public ys(com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ, int i7) {
        this.f18198pc = cjQ;
        this.ys = i7;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ZAy = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y10 = motionEvent.getY();
                this.ed = y10;
                if (Math.abs(y10 - this.ZAy) > 10.0f) {
                    this.JXf = true;
                }
            }
        } else {
            if (!this.JXf) {
                return false;
            }
            int iEd = com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy(), Math.abs(this.ed - this.ZAy));
            if (this.ed - this.ZAy < 0.0f && iEd > this.ys && (cjQ = this.f18198pc) != null) {
                cjQ.ZAy();
                this.ZAy = 0.0f;
                this.ed = 0.0f;
                this.JXf = false;
            }
        }
        return true;
    }
}
