package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.QgL;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class hjQ extends GestureDetector {
    private final ZAy ZAy;
    private final com.bytedance.sdk.openadsdk.core.ed.HFI ed;

    public static class ZAy extends GestureDetector.SimpleOnGestureListener {
        boolean ZAy = false;

        public void ZAy() {
            this.ZAy = false;
        }

        public boolean ed() {
            return this.ZAy;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.ZAy = true;
            return super.onSingleTapUp(motionEvent);
        }
    }

    public hjQ(Context context) {
        this(context, new ZAy());
    }

    public void ZAy() {
        this.ZAy.ZAy();
    }

    public boolean ed() {
        return this.ZAy.ed();
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.ed.ZAy(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public hjQ(Context context, ZAy zAy) {
        super(context, zAy);
        this.ZAy = zAy;
        this.ed = new com.bytedance.sdk.openadsdk.core.ed.HFI();
        setIsLongpressEnabled(false);
    }

    public com.bytedance.sdk.openadsdk.core.model.QgL ZAy(Context context, View view, View view2) {
        if (this.ed == null) {
            return new QgL.ZAy().ZAy();
        }
        return new QgL.ZAy().HFI(this.ed.ZAy).ys(this.ed.ed).pc(this.ed.JXf).JXf(this.ed.f18525pc).ed(this.ed.ys).ZAy(this.ed.HFI).ed(DZJ.ZAy(view)).ZAy(DZJ.ZAy(view2)).JXf(DZJ.JXf(view)).pc(DZJ.JXf(view2)).pc(this.ed.qQ).ys(this.ed.CjQ).HFI(this.ed.JEb).ZAy(this.ed.QgL).ed(com.bytedance.sdk.openadsdk.core.JEb.ed().ZAy() ? 1 : 2).ZAy("vessel").ZAy(DZJ.CjQ(context)).JXf(DZJ.cMH(context)).ed(DZJ.JEb(context)).ZAy();
    }
}
