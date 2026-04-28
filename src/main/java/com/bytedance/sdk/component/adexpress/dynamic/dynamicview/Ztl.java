package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class Ztl extends HFI implements com.bytedance.sdk.component.adexpress.dynamic.JXf {
    private boolean ZAy;

    public Ztl(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        if (dynamicRootView.getRenderRequest() != null) {
            this.ZAy = dynamicRootView.getRenderRequest().TH();
        }
        this.qQ = this.CjQ;
        ImageView imageView = new ImageView(context);
        this.GEA = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.GEA, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().Vgq()) {
            return;
        }
        this.GEA.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        Drawable drawableJXf;
        super.JEb();
        ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable drawableZAy = com.bytedance.sdk.component.adexpress.pc.JXf.ZAy(getContext(), this.QgL);
        if (drawableZAy != null) {
            ((ImageView) this.GEA).setBackground(drawableZAy);
        }
        if (this.ZAy) {
            drawableJXf = com.bytedance.sdk.component.utils.hjQ.JXf(getContext(), "tt_close_btn");
        } else {
            drawableJXf = com.bytedance.sdk.component.utils.hjQ.JXf(getContext(), "tt_skip_btn");
            if (drawableJXf != null) {
                drawableJXf.setAutoMirrored(true);
            }
        }
        if (drawableJXf != null) {
            ((ImageView) this.GEA).setImageDrawable(drawableJXf);
        }
        setVisibility(8);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf
    public void ZAy(CharSequence charSequence, boolean z3, int i7, boolean z7) {
        int i9 = 0;
        if (!z3 && !z7) {
            i9 = 8;
        }
        setVisibility(i9);
    }
}
