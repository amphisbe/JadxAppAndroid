package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class par {
    private com.bytedance.sdk.openadsdk.core.widget.CjQ JXf;
    protected View ZAy = ys();
    protected Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.widget.uLe f18391pc;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ ys;

    public par(Context context) {
        this.ed = context;
    }

    private View ys() {
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(this.ed);
        ysVar.setGravity(1);
        ysVar.setOrientation(1);
        com.bytedance.sdk.openadsdk.core.widget.uLe ule = new com.bytedance.sdk.openadsdk.core.widget.uLe(this.ed);
        this.f18391pc = ule;
        ule.setId(520093745);
        int iEd = DZJ.ed(this.ed, 64.0f);
        ysVar.addView(this.f18391pc, new LinearLayout.LayoutParams(iEd, iEd));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(this.ed);
        this.ys = cjQ;
        cjQ.setId(520093746);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DZJ.ed(this.ed, 219.0f), -2);
        layoutParams.topMargin = DZJ.ed(this.ed, 16.0f);
        this.ys.setLayoutParams(layoutParams);
        this.ys.setEllipsize(TextUtils.TruncateAt.END);
        this.ys.setGravity(17);
        this.ys.setMaxWidth(DZJ.ed(this.ed, 150.0f));
        this.ys.setMaxLines(2);
        this.ys.setTextColor(-1);
        this.ys.setTextSize(1, 16.0f);
        ysVar.addView(this.ys);
        this.JXf = new com.bytedance.sdk.openadsdk.core.widget.CjQ(this.ed);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(DZJ.ed(this.ed, 219.0f), DZJ.ed(this.ed, 6.0f));
        layoutParams2.topMargin = DZJ.ed(this.ed, 32.0f);
        ysVar.addView(this.JXf, layoutParams2);
        return ysVar;
    }

    public com.bytedance.sdk.openadsdk.core.ys.CjQ JXf() {
        return this.ys;
    }

    public View ZAy() {
        return this.ZAy;
    }

    public com.bytedance.sdk.openadsdk.core.widget.uLe ed() {
        return this.f18391pc;
    }

    public void pc() {
        this.ZAy = null;
        this.ed = null;
    }

    public void ZAy(int i7) {
        this.JXf.setProgress(i7);
    }
}
