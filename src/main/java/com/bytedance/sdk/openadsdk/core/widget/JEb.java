package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends FrameLayout {
    private hjQ CjQ;
    private PAGLogoView HFI;
    private String JEb;
    private TextView JXf;
    private boolean ZAy;
    private boolean cMH;
    private uLe ed;
    private com.bytedance.sdk.openadsdk.core.ed.ZAy par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private NJ f18597pc;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ qQ;
    private TextView ys;

    public JEb(Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.NJ.MG);
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.ed.ZAy zAy) {
        this.par = zAy;
        TextView textView = this.ys;
        if (textView != null) {
            textView.setOnClickListener(zAy);
            this.ys.setOnTouchListener(this.par);
        }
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
        boolean z3 = this.CjQ.lAz() == 1;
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
        this.qQ = cjQ2;
        cjQ2.setEllipsize(truncateAt);
        this.qQ.setGravity(17);
        this.qQ.setMaxLines(2);
        this.qQ.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.qQ.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = DZJ.ed(context, 8.0f);
        ysVar.addView(this.qQ, layoutParams3);
        this.f18597pc = new NJ(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, DZJ.ed(context, 16.0f));
        layoutParams4.topMargin = DZJ.ed(context, 12.0f);
        this.f18597pc.setVisibility(8);
        ysVar.addView(this.f18597pc, layoutParams4);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.ys = cjQ3;
        cjQ3.setId(520093707);
        this.ys.setGravity(17);
        this.ys.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(context, "tt_video_download_apk"));
        this.ys.setTextColor(-1);
        this.ys.setTextSize(2, 16.0f);
        this.ys.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, DZJ.ed(context, 44.0f));
        layoutParams5.topMargin = DZJ.ed(context, 54.0f);
        ysVar.addView(this.ys, layoutParams5);
        if (!this.cMH && this.CjQ.jBV() && Ztl.JXf(this.CjQ)) {
            this.ys.setVisibility(8);
        }
        this.HFI = PAGLogoView.createPAGLogoViewByMaterial(context, this.CjQ);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, DZJ.ed(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = DZJ.ed(context, 18.0f);
        if (z3) {
            layoutParams6.bottomMargin = DZJ.ed(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = DZJ.ed(context, 24.0f);
        }
        addView(this.HFI, layoutParams6);
    }

    public void ZAy(hjQ hjq, String str, com.bytedance.sdk.openadsdk.core.ed.ZAy zAy, boolean z3) {
        this.CjQ = hjq;
        this.JEb = str;
        this.cMH = z3;
        this.par = zAy;
    }

    private void ZAy() {
        if (this.ZAy) {
            return;
        }
        this.ZAy = true;
        ed();
        this.ys.setOnClickListener(this.par);
        this.ys.setOnTouchListener(this.par);
        String strSl = this.CjQ.sl();
        if (!TextUtils.isEmpty(strSl)) {
            this.ys.setText(strSl);
        }
        if (this.ed != null && this.CjQ.DX() != null && !TextUtils.isEmpty(this.CjQ.DX().ZAy())) {
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.CjQ.DX(), this.ed, this.CjQ);
        }
        NJ nj = this.f18597pc;
        if (nj != null) {
            DZJ.ZAy((TextView) null, nj, this.CjQ);
            if (this.CjQ.VR() != null) {
                this.f18597pc.setVisibility(0);
            }
        }
        if (this.JXf != null) {
            if (this.CjQ.VR() != null && !TextUtils.isEmpty(this.CjQ.VR().ed())) {
                this.JXf.setText(this.CjQ.VR().ed());
            } else if (!TextUtils.isEmpty(this.CjQ.gK())) {
                this.JXf.setText(this.CjQ.gK());
            } else {
                this.JXf.setVisibility(8);
            }
        }
        if (this.qQ != null) {
            String strBVN = this.CjQ.BVN();
            if (!TextUtils.isEmpty(strBVN)) {
                this.qQ.setText(strBVN);
            } else {
                this.qQ.setVisibility(8);
            }
        }
        this.HFI.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.JEb.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.ZAy(JEb.this.getContext(), JEb.this.CjQ, JEb.this.JEb);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
