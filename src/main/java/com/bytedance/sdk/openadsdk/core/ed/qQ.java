package com.bytedance.sdk.openadsdk.core.ed;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class qQ extends JXf {
    private JXf JXf;
    private final String ZAy;
    private final com.bytedance.sdk.openadsdk.core.par.ZAy ed;

    public qQ(String str, com.bytedance.sdk.openadsdk.core.par.ZAy zAy) {
        this(str, zAy, null);
    }

    public void ZAy(JXf jXf) {
        this.JXf = jXf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.JXf, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }

    public qQ(String str, com.bytedance.sdk.openadsdk.core.par.ZAy zAy, JXf jXf) {
        this.ZAy = str;
        this.ed = zAy;
        this.JXf = jXf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.JXf
    public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
        com.bytedance.sdk.openadsdk.core.par.ZAy zAy = this.ed;
        if (zAy != null) {
            zAy.ys(this.ZAy);
        }
        if (view != null) {
            if (view.getId() == NJ.JXf) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == NJ.qQ) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.ZAy);
            }
        }
        JXf jXf = this.JXf;
        if (jXf != null) {
            jXf.zJF = this.zJF;
            jXf.Vgq = this.Vgq;
            jXf.uH = this.uH;
            int i7 = this.uH;
            jXf.Ztl = i7;
            jXf.lU = i7;
            jXf.ZAy(view, f5, f10, f11, f12, sparseArray, z3);
        }
    }
}
