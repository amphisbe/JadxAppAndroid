package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class PAGLogoView extends LinearLayout {
    protected int containerHeight;
    private com.bytedance.sdk.openadsdk.core.ys.pc mAdLogo;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ mAdText;

    public PAGLogoView(Context context) {
        this(context, null);
    }

    public static PAGLogoView createPAGLogoViewByMaterial(Context context, hjQ hjq) {
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        pAGLogoView.initData(hjq);
        return pAGLogoView;
    }

    private void initView(Context context) {
        int iEd = DZJ.ed(context, 2.0f);
        this.containerHeight = DZJ.ed(getContext(), 12.0f);
        this.mAdLogo = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DZJ.ed(context, 14.0f), DZJ.ed(context, 6.0f));
        layoutParams.leftMargin = iEd;
        this.mAdLogo.setLayoutParams(layoutParams);
        this.mAdLogo.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.mAdText = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, this.containerHeight);
        layoutParams2.leftMargin = iEd;
        layoutParams2.rightMargin = iEd;
        this.mAdText.setLayoutParams(layoutParams2);
        this.mAdText.setTextSize(1, 8.0f);
        this.mAdText.setGravity(17);
        this.mAdText.setTextColor(Color.parseColor("#BFFFFFFF"));
        addView(this.mAdLogo);
        addView(this.mAdText);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#26000000"));
        gradientDrawable.setCornerRadius(iEd);
        setBackground(gradientDrawable);
        setGravity(16);
    }

    public void initData(hjQ hjq) {
        if (hjq == null) {
            return;
        }
        initData(hjq.jQ());
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.height = this.containerHeight;
        super.setLayoutParams(com.bytedance.sdk.openadsdk.core.ys.JEb.ZAy(this, layoutParams));
    }

    public PAGLogoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void initData(com.bytedance.sdk.openadsdk.core.model.ed edVar) {
        if (edVar == null) {
            return;
        }
        if (edVar.ys()) {
            this.mAdLogo.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), "tt_ad_logo"));
        } else {
            String strZAy = edVar.ZAy();
            if (TextUtils.isEmpty(strZAy)) {
                this.mAdLogo.setVisibility(8);
            } else {
                if (strZAy.contains("logo")) {
                    this.mAdLogo.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), "tt_ad_logo"));
                } else {
                    com.bytedance.sdk.openadsdk.JEb.pc.ZAy(strZAy).JXf(1).ZAy(this.mAdLogo);
                }
                this.mAdLogo.setVisibility(0);
            }
        }
        String strEd = edVar.ed();
        if (edVar.ys()) {
            this.mAdText.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), "tt_logo_en"));
        } else if (TextUtils.isEmpty(strEd)) {
            this.mAdText.setVisibility(8);
        } else {
            this.mAdText.setText(strEd);
            this.mAdText.setVisibility(0);
        }
    }

    public PAGLogoView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        initView(context);
    }

    public PAGLogoView(Context context, AttributeSet attributeSet, int i7, int i9) {
        super(context, attributeSet, i7, i9);
        initView(context);
    }
}
