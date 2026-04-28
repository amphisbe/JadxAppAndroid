package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class uLe extends ZAy {
    private VN TH;
    private FrameLayout ZAy;
    private FrameLayout bzE;

    public uLe(Context context) {
        super(context);
        this.ed = context;
    }

    private void JXf() {
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(this.ed);
        this.ZAy = jXf;
        addView(jXf, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf2 = new com.bytedance.sdk.openadsdk.core.ys.JXf(this.ed);
        this.bzE = jXf2;
        this.ZAy.addView(jXf2, new FrameLayout.LayoutParams(-1, -1));
        this.bzE.removeAllViews();
    }

    private void ed() {
        this.qQ = DZJ.ed(this.ed, this.TH.getExpectExpressWidth());
        this.CjQ = DZJ.ed(this.ed, this.TH.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.qQ, this.CjQ);
        }
        layoutParams.width = this.qQ;
        layoutParams.height = this.CjQ;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        this.JXf.TGa();
        JXf();
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, VN vn, ViewGroup viewGroup) {
        if (hjq == null) {
            return;
        }
        setBackgroundColor(-1);
        this.JXf = hjq;
        this.TH = vn;
        if (hjq.GQ() == 7) {
            this.HFI = "rewarded_video";
        } else {
            this.HFI = "fullscreen_interstitial_ad";
        }
        ed();
        if (com.bytedance.sdk.openadsdk.core.model.VN.JXf(hjq)) {
            this.TH.addView(this, new ViewGroup.LayoutParams(-1, -1));
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.TH.addView(this, layoutParams);
        }
        int i7 = com.bytedance.sdk.openadsdk.utils.NJ.Xs;
        View viewFindViewById = viewGroup.findViewById(i7);
        if (viewFindViewById != null) {
            Object tag = viewFindViewById.getTag(i7);
            if (tag instanceof String) {
                String str = (String) tag;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(str, viewFindViewById);
            }
        }
    }

    public View getBackupContainerBackgroundView() {
        return this.ZAy;
    }

    public FrameLayout getVideoContainer() {
        return this.bzE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.ZAy
    public void ZAy(View view, int i7, com.bytedance.sdk.openadsdk.core.model.NJ nj) {
        VN vn = this.TH;
        if (vn != null) {
            vn.ZAy(view, i7, nj);
        }
    }
}
