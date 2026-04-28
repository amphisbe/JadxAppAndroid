package com.bytedance.adsdk.ugeno.core.ed;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public String ZAy = "GesThrough_";
    private List<MotionEvent> ed = new ArrayList();
    private Set<String> JXf = Collections.synchronizedSet(new HashSet());

    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, MotionEvent motionEvent) {
        if (jXf == null || motionEvent == null || this.ed == null) {
            return;
        }
        this.ZAy = "GesThrough_" + jXf.uBq();
        int[] iArr = new int[2];
        jXf.par().getLocationInWindow(iArr);
        int i7 = iArr[0];
        int i9 = iArr[1];
        if (motionEvent.getAction() == 0) {
            this.ed.clear();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(i7, i9);
        this.ed.add(motionEventObtain);
    }

    public boolean ZAy(MotionEvent motionEvent) {
        if (motionEvent == null || this.JXf == null) {
            return false;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        return this.JXf.contains(motionEvent.getDownTime() + "_" + pointerId);
    }

    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        if (this.ed.isEmpty() || this.JXf == null || jXf == null || jXf.par() == null || jXf.par().getRootView() == null) {
            return;
        }
        final View rootView = jXf.par().getRootView();
        Log.d(this.ZAy, "Re-dispatch motionEvents.size(): " + this.ed.size());
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.ed.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                for (MotionEvent motionEvent : ZAy.this.ed) {
                    if (motionEvent != null) {
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        ZAy.this.JXf.add(motionEvent.getDownTime() + "_" + pointerId);
                        rootView.dispatchTouchEvent(motionEvent);
                        motionEvent.recycle();
                    }
                }
                ZAy.this.ed.clear();
            }
        }, 300L);
    }
}
