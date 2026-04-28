package com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements View.OnTouchListener {
    private boolean CjQ;
    private com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ HFI;
    private boolean JEb;
    private float JXf;
    private float ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18193pc;
    private int qQ;
    private boolean ys;

    public JXf(com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ) {
        this(cjQ, 5);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ;
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ2;
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ3;
        if (this.JEb) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ZAy = motionEvent.getX();
            this.ed = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                this.f18193pc = motionEvent.getX();
                this.JXf = motionEvent.getY();
                if (Math.abs(this.f18193pc - this.ZAy) > 10.0f) {
                    this.ys = true;
                }
                if (Math.abs(this.f18193pc - this.ZAy) > 8.0f || Math.abs(this.JXf - this.ed) > 8.0f) {
                    this.CjQ = false;
                }
                int iEd = com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy(), Math.abs(this.f18193pc - this.ZAy));
                if (this.f18193pc > this.ZAy && iEd > this.qQ && (cjQ3 = this.HFI) != null) {
                    cjQ3.ZAy();
                    this.JEb = true;
                }
            }
        } else {
            if (!this.ys && !this.CjQ) {
                return false;
            }
            float x3 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int iEd2 = com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy(), Math.abs(this.f18193pc - this.ZAy));
            if (this.f18193pc > this.ZAy && iEd2 > this.qQ && (cjQ2 = this.HFI) != null) {
                cjQ2.ZAy();
                this.JEb = true;
            }
            float fAbs = Math.abs(x3 - this.ZAy);
            float fAbs2 = Math.abs(y10 - this.ed);
            if ((fAbs < 8.0f || fAbs2 < 8.0f) && (cjQ = this.HFI) != null) {
                cjQ.ed();
                this.JEb = true;
            }
        }
        return true;
    }

    public JXf(com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ, int i7) {
        this.qQ = 5;
        this.CjQ = true;
        this.HFI = cjQ;
        if (i7 > 0) {
            this.qQ = i7;
        }
    }
}
