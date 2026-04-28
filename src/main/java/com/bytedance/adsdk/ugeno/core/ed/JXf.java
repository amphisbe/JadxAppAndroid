package com.bytedance.adsdk.ugeno.core.ed;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.adsdk.ugeno.core.GEA;
import com.bytedance.adsdk.ugeno.core.TH;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private final int HFI;
    private TH JXf;
    private float ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Context f17228pc;
    private boolean ys;

    public JXf(Context context, TH th) {
        this.f17228pc = context;
        this.JXf = th;
        this.HFI = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public boolean ZAy(GEA gea, com.bytedance.adsdk.ugeno.ed.JXf jXf, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ZAy = motionEvent.getX();
            this.ed = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x3 = motionEvent.getX();
                float y10 = motionEvent.getY();
                if (Math.abs(x3 - this.ZAy) >= this.HFI || Math.abs(y10 - this.ed) >= this.HFI) {
                    this.ys = true;
                }
            } else if (action == 3) {
                this.ys = false;
            }
        } else {
            if (this.ys) {
                this.ys = false;
                return false;
            }
            float x7 = motionEvent.getX();
            float y11 = motionEvent.getY();
            if (Math.abs(x7 - this.ZAy) >= this.HFI || Math.abs(y11 - this.ed) >= this.HFI) {
                this.ys = false;
            } else if (gea != null) {
                gea.ZAy(this.JXf, jXf, jXf);
                return true;
            }
        }
        return true;
    }
}
