package com.bytedance.sdk.component.JEb;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public abstract class JXf implements View.OnTouchListener {
    private ViewConfiguration ZAy;
    private int ed = -1;

    public abstract void ZAy(View.OnTouchListener onTouchListener);

    public boolean ZAy(float f5, float f10, float f11, float f12, Context context) {
        if (this.ZAy == null) {
            this.ZAy = ViewConfiguration.get(context);
        }
        if (this.ed == -1) {
            this.ed = this.ZAy.getScaledTouchSlop();
        }
        return Math.abs(f5 - f11) <= ((float) this.ed) && Math.abs(f10 - f12) <= ((float) this.ed);
    }
}
