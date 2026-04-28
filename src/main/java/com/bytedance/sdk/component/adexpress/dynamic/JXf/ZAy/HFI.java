package com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class HFI implements View.OnTouchListener {
    private static int JXf = 10;
    private float ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18192pc;
    private com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ ys;

    public HFI(com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ) {
        this.ys = cjQ;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ZAy = motionEvent.getX();
            this.ed = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x3 = motionEvent.getX();
                float y10 = motionEvent.getY();
                if (Math.abs(x3 - this.ZAy) >= JXf || Math.abs(y10 - this.ed) >= JXf) {
                    this.f18192pc = true;
                }
            } else if (action == 3) {
                this.f18192pc = false;
            }
        } else {
            if (this.f18192pc) {
                this.f18192pc = false;
                return false;
            }
            float x7 = motionEvent.getX();
            float y11 = motionEvent.getY();
            if (Math.abs(x7 - this.ZAy) >= JXf || Math.abs(y11 - this.ed) >= JXf) {
                this.f18192pc = false;
            } else {
                com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ = this.ys;
                if (cjQ != null) {
                    cjQ.ZAy();
                }
            }
        }
        return true;
    }
}
