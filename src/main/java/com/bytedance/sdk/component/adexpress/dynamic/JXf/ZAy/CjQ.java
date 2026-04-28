package com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class CjQ implements View.OnTouchListener {
    private float HFI;
    private final int JXf = 10;
    private final com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ ZAy;
    private final boolean ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18191pc;
    private float qQ;
    private float ys;

    public CjQ(com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ, boolean z3) {
        this.ZAy = cjQ;
        this.ed = z3;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ;
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f18191pc = motionEvent.getX();
            this.ys = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.ys);
        } else if (action == 1) {
            this.HFI = motionEvent.getX();
            this.qQ = motionEvent.getY();
            new StringBuilder(", mEndY: ").append(this.qQ);
            if (this.ed || (cjQ2 = this.ZAy) == null) {
                float f5 = this.HFI - this.f18191pc;
                float f10 = this.qQ - this.ys;
                if (com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy(), Math.abs((float) Math.sqrt((f10 * f10) + (f5 * f5)))) > 10.0f && (cjQ = this.ZAy) != null) {
                    cjQ.ZAy();
                }
            } else {
                cjQ2.ZAy();
            }
        }
        return true;
    }
}
