package com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes.dex */
public class qQ implements View.OnTouchListener {
    private static int JXf = 10;
    private float ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ f18197pc;
    private int ys;
    private RectF HFI = new RectF();
    private long qQ = 0;
    private final int CjQ = 200;
    private final int JEb = 3;
    private SoftReference<View> cMH = new SoftReference<>(null);

    public qQ(com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ, int i7, final ViewGroup viewGroup) {
        this.ys = JXf;
        this.f18197pc = cjQ;
        if (i7 > 0) {
            this.ys = i7;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.qQ.1
                @Override // java.lang.Runnable
                public void run() {
                    View viewFindViewById = viewGroup.findViewById(2097610746);
                    qQ.this.cMH = new SoftReference(viewFindViewById);
                }
            });
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ;
        com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ cjQ2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.HFI = ZAy(this.cMH.get());
            this.ZAy = motionEvent.getRawX();
            this.ed = motionEvent.getRawY();
            this.qQ = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.HFI;
            if (rectF != null && !rectF.contains(this.ZAy, this.ed)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float fAbs = Math.abs(rawX - this.ZAy);
            float fAbs2 = Math.abs(rawY - this.ed);
            int iEd = com.bytedance.sdk.component.adexpress.pc.qQ.ed(com.bytedance.sdk.component.adexpress.pc.ZAy(), Math.abs(rawX - this.ZAy));
            int i7 = JXf;
            if (fAbs < i7 || fAbs2 < i7) {
                if ((System.currentTimeMillis() - this.qQ < 200 || (fAbs < 3.0f && fAbs2 < 3.0f)) && (cjQ = this.f18197pc) != null) {
                    cjQ.ZAy();
                }
            } else if (rawX > this.ZAy && iEd > this.ys && (cjQ2 = this.f18197pc) != null) {
                cjQ2.ZAy();
            }
        }
        return true;
    }

    private RectF ZAy(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], view.getWidth() + r2, view.getHeight() + iArr[1]);
    }
}
