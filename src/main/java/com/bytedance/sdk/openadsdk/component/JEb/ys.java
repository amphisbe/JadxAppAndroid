package com.bytedance.sdk.openadsdk.component.JEb;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.CjQ.ys;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.NJ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class ys extends JXf {
    ZAy TH;

    public interface ZAy {
        void ZAy(View view, int i7);
    }

    public ys(Context context, hjQ hjq) {
        super(context);
        ZAy(context, hjq);
    }

    private void ZAy(Context context, hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.CjQ.ys ysVar = new com.bytedance.sdk.openadsdk.core.CjQ.ys(context);
        com.bytedance.sdk.openadsdk.core.CjQ.pc.ZAy().JXf(ysVar);
        ysVar.ZAy(hjq, new ys.ed() { // from class: com.bytedance.sdk.openadsdk.component.JEb.ys.1
            @Override // com.bytedance.sdk.openadsdk.core.CjQ.ys.ed
            public void ZAy(int i7, int i9) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.ys.ed
            public View ed() {
                return ys.this;
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.ys.ed
            public void k_() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.ys.ed
            public View ZAy() {
                qQ qQVar = ys.this.CjQ;
                if (qQVar != null) {
                    return qQVar.getTopDislike();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.ys.ed
            public void ZAy(View view, int i7) {
                ZAy zAy = ys.this.TH;
                if (zAy != null) {
                    zAy.ZAy(view, i7);
                }
            }
        }, "open_ad");
        addView(ysVar, new ViewGroup.LayoutParams(-1, -1));
        ysVar.VN();
        int iEd = DZJ.ed(context, 9.0f);
        int iEd2 = DZJ.ed(context, 10.0f);
        this.f18404pc = PAGLogoView.createPAGLogoViewByMaterial(context, hjq);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, DZJ.ed(context, 14.0f));
        layoutParams.leftMargin = iEd2;
        layoutParams.bottomMargin = iEd2;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        addView(this.f18404pc, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.JXf jXf = new com.bytedance.sdk.openadsdk.core.widget.JXf(context);
        this.QgL = jXf;
        jXf.setPadding(iEd, 0, iEd, 0);
        this.QgL.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(DZJ.ed(context, 32.0f), DZJ.ed(context, 14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, iEd2, iEd2);
        addView(this.QgL, layoutParams2);
        View view = this.CjQ;
        if (view != null) {
            addView(view);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.JEb.JXf
    public com.bytedance.sdk.openadsdk.core.ys.pc getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.JEb.JXf
    public com.bytedance.sdk.openadsdk.core.ys.CjQ getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.JEb.JXf
    public NJ getScoreBar() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.JEb.JXf
    public View getUserInfo() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.TH = null;
    }

    public void setRenderListener(ZAy zAy) {
        this.TH = zAy;
    }
}
