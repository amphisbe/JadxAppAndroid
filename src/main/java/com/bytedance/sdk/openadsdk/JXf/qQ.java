package com.bytedance.sdk.openadsdk.JXf;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends LinearLayout {
    private final cMH JXf;
    private final FilterWord ZAy;
    private CjQ ed;

    public qQ(Context context, FilterWord filterWord, cMH cmh) {
        super(context);
        setOrientation(1);
        this.ZAy = filterWord;
        this.JXf = cmh;
        ZAy();
    }

    private void JXf() {
        String name = this.ZAy.getName();
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = DZJ.ed(getContext(), 12.0f);
        layoutParams.gravity = 17;
        cjQ.setGravity(17);
        cjQ.setText(name);
        cjQ.setTextColor(Color.argb(85, 22, 24, 35));
        cjQ.setTextSize(this.JXf.JEb() ? 14 : 10);
        addView(cjQ, layoutParams);
    }

    private void ZAy() {
        JXf();
        ed();
    }

    private void ed() {
        this.ed = new CjQ(getContext(), this.JXf);
        new LinearLayout.LayoutParams(-1, -2);
        this.ed.ZAy(this.ZAy.getOptions());
        addView(this.ed);
    }
}
