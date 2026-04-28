package com.bytedance.sdk.openadsdk.component.reward.view;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends com.bytedance.sdk.openadsdk.core.ys.JXf {
    private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ZAy;

    public JEb(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        super(zAy.bE);
        this.ZAy = zAy;
        if (zAy.Yh != null || Build.VERSION.SDK_INT < 35) {
            return;
        }
        setFitsSystemWindows(true);
    }

    public void ZAy(com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayoutCjQ;
        edVar.ZAy(this);
        if (this.ZAy.ZAy != 1 && (rFEndCardBackUpLayoutCjQ = edVar.CjQ()) != null) {
            addView(rFEndCardBackUpLayoutCjQ, new FrameLayout.LayoutParams(-1, -1));
        }
        ZAy(edVar.JEb(), this);
        ZAy(edVar.cMH(), this);
    }

    private void ZAy(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
