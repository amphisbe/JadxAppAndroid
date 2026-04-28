package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class par extends FrameLayout {
    private String CjQ;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ HFI;
    private com.bytedance.sdk.openadsdk.core.ed.ZAy JEb;
    private TextView JXf;
    private boolean ZAy;
    private uLe ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private NJ f18609pc;
    private hjQ qQ;
    private PAGLogoView ys;

    public par(Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.NJ.pf);
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.ed.ZAy zAy) {
        this.JEb = zAy;
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        if (i7 == 0) {
            ZAy();
        }
    }

    private void ed() {
        Context context = getContext();
        boolean z3 = this.qQ.lAz() == 1;
        setBackgroundColor(-16777216);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setGravity(1);
        ysVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z3 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(DZJ.ed(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int iEd = DZJ.ed(context, 24.0f);
        layoutParams.rightMargin = iEd;
        layoutParams.leftMargin = iEd;
        addView(ysVar, layoutParams);
        uLe ule = new uLe(context);
        this.ed = ule;
        ule.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(DZJ.ed(context, 80.0f), DZJ.ed(context, 80.0f));
        layoutParams2.bottomMargin = DZJ.ed(context, 12.0f);
        ysVar.addView(this.ed, layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.JXf = cjQ;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ.setEllipsize(truncateAt);
        this.JXf.setGravity(17);
        this.JXf.setMaxLines(2);
        this.JXf.setMaxWidth(DZJ.ed(context, 180.0f));
        this.JXf.setTextColor(-1);
        this.JXf.setTextSize(2, 24.0f);
        ysVar.addView(this.JXf, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.HFI = cjQ2;
        cjQ2.setEllipsize(truncateAt);
        this.HFI.setGravity(17);
        this.HFI.setMaxLines(2);
        this.HFI.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.HFI.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = DZJ.ed(context, 8.0f);
        ysVar.addView(this.HFI, layoutParams3);
        this.f18609pc = new NJ(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, DZJ.ed(context, 16.0f));
        layoutParams4.topMargin = DZJ.ed(context, 12.0f);
        this.f18609pc.setVisibility(8);
        ysVar.addView(this.f18609pc, layoutParams4);
        this.ys = PAGLogoView.createPAGLogoViewByMaterial(context, this.qQ);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, DZJ.ed(context, 14.0f));
        layoutParams5.gravity = 8388691;
        layoutParams5.leftMargin = DZJ.ed(context, 18.0f);
        if (z3) {
            layoutParams5.bottomMargin = DZJ.ed(context, 61.0f);
        } else {
            layoutParams5.bottomMargin = DZJ.ed(context, 24.0f);
        }
        addView(this.ys, layoutParams5);
    }

    public void ZAy(hjQ hjq, String str, com.bytedance.sdk.openadsdk.core.ed.ZAy zAy) {
        this.qQ = hjq;
        this.CjQ = str;
        this.JEb = zAy;
    }

    private void ZAy() {
        if (this.ZAy) {
            return;
        }
        this.ZAy = true;
        ed();
        if (this.ed != null && this.qQ.DX() != null && !TextUtils.isEmpty(this.qQ.DX().ZAy())) {
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.qQ.DX(), this.ed, this.qQ);
        }
        NJ nj = this.f18609pc;
        if (nj != null) {
            DZJ.ZAy((TextView) null, nj, this.qQ);
            if (this.qQ.VR() != null) {
                this.f18609pc.setVisibility(0);
            }
        }
        if (this.JXf != null) {
            if (this.qQ.VR() != null && !TextUtils.isEmpty(this.qQ.VR().ed())) {
                this.JXf.setText(this.qQ.VR().ed());
            } else if (!TextUtils.isEmpty(this.qQ.gK())) {
                this.JXf.setText(this.qQ.gK());
            } else {
                this.JXf.setVisibility(8);
            }
        }
        if (this.HFI != null) {
            String strBVN = this.qQ.BVN();
            if (!TextUtils.isEmpty(strBVN)) {
                this.HFI.setText(strBVN);
            } else {
                this.HFI.setVisibility(8);
            }
        }
        this.ys.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.par.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.ZAy(par.this.getContext(), par.this.qQ, par.this.CjQ);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
