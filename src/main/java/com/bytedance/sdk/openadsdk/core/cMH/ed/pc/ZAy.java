package com.bytedance.sdk.openadsdk.core.cMH.ed.pc;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.adsdk.ugeno.JEb.ed.ZAy {
    private final com.bytedance.adsdk.ugeno.JEb.ed.ZAy ZAy;
    private final com.bytedance.adsdk.ugeno.JEb.ed.ZAy ed;

    public ZAy(Context context) {
        super(context);
        com.bytedance.adsdk.ugeno.JEb.ed.ZAy zAy = new com.bytedance.adsdk.ugeno.JEb.ed.ZAy(context);
        this.ZAy = zAy;
        addView(zAy, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.adsdk.ugeno.JEb.ed.ZAy zAy2 = new com.bytedance.adsdk.ugeno.JEb.ed.ZAy(context);
        this.ed = zAy2;
        zAy2.setBackgroundColor(0);
        addView(zAy2, new FrameLayout.LayoutParams(-1, -1));
    }

    public com.bytedance.adsdk.ugeno.JEb.ed.ZAy getVideoView() {
        return this.ZAy;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.ed.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.ed.setOnTouchListener(onTouchListener);
    }
}
