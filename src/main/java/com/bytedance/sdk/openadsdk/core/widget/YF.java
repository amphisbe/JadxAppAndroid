package com.bytedance.sdk.openadsdk.core.widget;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class YF {
    private int HFI;
    private final ZAy ZAy;
    private boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18599pc;
    private int qQ;
    private float ys;
    private final boolean ed = false;
    private boolean JXf = false;
    private boolean CjQ = true;
    private boolean JEb = false;
    private final View.OnTouchListener cMH = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.YF.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (YF.this.ZAy.hjQ()) {
                return !YF.this.JXf;
            }
            float x3 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                YF yf = YF.this;
                yf.par = yf.ZAy(motionEvent);
                YF.this.f18599pc = x3;
                YF.this.ys = y10;
                YF.this.HFI = (int) x3;
                YF.this.qQ = (int) y10;
                YF.this.CjQ = true;
                if (YF.this.ZAy != null && YF.this.JXf) {
                    YF.this.ZAy.ZAy(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x3 - YF.this.HFI) > 20.0f || Math.abs(y10 - YF.this.qQ) > 20.0f) {
                    YF.this.CjQ = false;
                }
                YF.this.CjQ = true;
                YF.this.JEb = false;
                YF.this.f18599pc = 0.0f;
                YF.this.ys = 0.0f;
                YF.this.HFI = 0;
                if (YF.this.ZAy != null) {
                    YF.this.ZAy.ZAy(view, YF.this.CjQ);
                }
                YF.this.par = false;
            } else if (action == 3) {
                YF.this.par = false;
            }
            return !YF.this.JXf;
        }
    };

    public interface ZAy {
        void ZAy(View view, boolean z3);

        boolean hjQ();
    }

    public YF(ZAy zAy) {
        this.ZAy = zAy;
    }

    public void ZAy(View view) {
        if (view != null) {
            view.setOnTouchListener(this.cMH);
        }
    }

    public void ZAy(boolean z3) {
        this.JXf = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ZAy(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int iJXf = DZJ.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy().getApplicationContext());
        int iYs = DZJ.ys(com.bytedance.sdk.openadsdk.core.uLe.ZAy().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f5 = iJXf;
        if (rawX <= f5 * 0.01f || rawX >= f5 * 0.99f) {
            return true;
        }
        float f10 = iYs;
        return rawY <= 0.01f * f10 || rawY >= f10 * 0.99f;
    }
}
