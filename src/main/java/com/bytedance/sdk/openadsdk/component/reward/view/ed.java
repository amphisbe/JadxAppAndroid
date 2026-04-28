package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bytedance.sdk.openadsdk.core.ys.JXf {
    private com.bytedance.sdk.openadsdk.activity.CjQ HFI;
    private com.bytedance.sdk.openadsdk.core.ys.JXf JXf;
    private final boolean ZAy;
    private final boolean ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18448pc;
    private boolean qQ;
    private float ys;

    public ed(Context context, boolean z3, boolean z7, final int i7) {
        super(context);
        this.ZAy = z3;
        this.ed = z7;
        if (z3) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ed.2
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i7);
                }
            });
            setClipToOutline(true);
            return;
        }
        this.JXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.JXf, layoutParams);
        this.JXf.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ed.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i7);
            }
        });
        this.JXf.setClipToOutline(true);
    }

    public void ZAy(JEb jEb, FrameLayout.LayoutParams layoutParams) {
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = this.JXf;
        if (jXf != null) {
            jXf.addView(jEb, layoutParams);
        } else {
            addView(jEb, layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAyVgq;
        super.onAttachedToWindow();
        if (this.qQ || (cjQ = this.HFI) == null || (zAyVgq = cjQ.Vgq()) == null) {
            return;
        }
        zAyVgq.Ztl.ed(true);
        this.qQ = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAyVgq;
        super.onDetachedFromWindow();
        if (!this.qQ || (cjQ = this.HFI) == null || (zAyVgq = cjQ.Vgq()) == null) {
            return;
        }
        zAyVgq.Ztl.ed(false);
        this.qQ = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ys.JXf, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(i9);
        if (this.ed) {
            float f5 = this.f18448pc;
            if (f5 > 0.0f) {
                int iMax = Math.max(0, (size - ((int) (size2 * f5))) / 2);
                setPadding(iMax, 0, iMax, 0);
            } else {
                float f10 = this.ys;
                if (f10 > 0.0f) {
                    int iMax2 = Math.max(0, (size - ((int) (size * f10))) / 2);
                    setPadding(iMax2, 0, iMax2, 0);
                }
            }
        } else if (this.ZAy) {
            float f11 = this.f18448pc;
            if (f11 > 0.0f) {
                i9 = View.MeasureSpec.makeMeasureSpec((int) (size / f11), 1073741824);
            } else {
                float f12 = this.ys;
                if (f12 > 0.0f) {
                    i9 = View.MeasureSpec.makeMeasureSpec((int) (size2 * f12), 1073741824);
                }
            }
        } else {
            float f13 = this.f18448pc;
            if (f13 > 0.0f) {
                int iMax3 = Math.max(0, (size - ((int) (size2 * f13))) / 2);
                setPadding(iMax3, 0, iMax3, 0);
            } else {
                float f14 = this.ys;
                if (f14 > 0.0f) {
                    int iMax4 = Math.max(0, (size - ((int) (size * f14))) / 2);
                    setPadding(iMax4, 0, iMax4, 0);
                }
            }
        }
        super.onMeasure(i7, i9);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAyVgq;
        super.onWindowFocusChanged(z3);
        if (this.qQ == z3 || (cjQ = this.HFI) == null || (zAyVgq = cjQ.Vgq()) == null) {
            return;
        }
        zAyVgq.Ztl.ed(z3);
    }

    public void setScene(com.bytedance.sdk.openadsdk.activity.CjQ cjQ) {
        this.HFI = cjQ;
    }

    public void setWidthAndHeightRatio(float f5) {
        this.f18448pc = f5;
    }

    public void setWidthOrHeightInParentRatio(float f5) {
        this.ys = f5;
    }

    public void ZAy() {
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = this.JXf;
        if (jXf != null) {
            jXf.removeAllViews();
        } else {
            removeAllViews();
        }
    }
}
