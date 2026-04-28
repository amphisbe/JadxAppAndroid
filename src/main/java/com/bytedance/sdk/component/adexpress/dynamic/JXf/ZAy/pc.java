package com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class pc implements View.OnTouchListener {
    private boolean CjQ;
    private float HFI;
    private com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ JEb;
    private float JXf;
    private float ZAy;
    private int cMH;
    private float ed;
    private boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18196pc;
    private float qQ;
    private boolean ys = true;

    public pc(com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ, int i7, boolean z3) {
        this.JEb = cjQ;
        this.cMH = i7;
        this.par = z3;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ;
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ2;
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ3;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ZAy = motionEvent.getX();
            this.ed = motionEvent.getY();
            this.HFI = motionEvent.getY();
            this.ys = true;
        } else if (action != 1) {
            if (action == 2) {
                float y10 = motionEvent.getY();
                this.qQ = y10;
                if (Math.abs(y10 - this.HFI) > 10.0f) {
                    this.CjQ = true;
                }
                this.f18196pc = motionEvent.getX();
                this.JXf = motionEvent.getY();
                if (Math.abs(this.f18196pc - this.ZAy) > 8.0f || Math.abs(this.JXf - this.ed) > 8.0f) {
                    this.ys = false;
                }
            }
        } else {
            if (!this.CjQ && !this.ys) {
                return false;
            }
            if (this.par || (cjQ3 = this.JEb) == null) {
                int iEd = com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy(), Math.abs(this.qQ - this.HFI));
                if (this.qQ - this.HFI < 0.0f && iEd > this.cMH && (cjQ2 = this.JEb) != null) {
                    cjQ2.ZAy();
                } else if (this.ys && (cjQ = this.JEb) != null) {
                    cjQ.ZAy();
                }
            } else {
                cjQ3.ZAy();
            }
        }
        return true;
    }
}
