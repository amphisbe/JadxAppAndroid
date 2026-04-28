package com.bytedance.sdk.openadsdk.core.cMH.ed.ed;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.adsdk.ugeno.JEb.ed.ZAy {
    private final com.bytedance.adsdk.ugeno.JEb.ed.ZAy ZAy;

    public ZAy(Context context) {
        super(context);
        com.bytedance.adsdk.ugeno.JEb.ed.ZAy zAy = new com.bytedance.adsdk.ugeno.JEb.ed.ZAy(context);
        this.ZAy = zAy;
        addView(zAy, new FrameLayout.LayoutParams(-1, -1));
    }

    public com.bytedance.adsdk.ugeno.JEb.ed.ZAy getPlayableView() {
        return this.ZAy;
    }
}
