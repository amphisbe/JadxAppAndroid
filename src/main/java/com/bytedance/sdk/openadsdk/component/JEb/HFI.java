package com.bytedance.sdk.openadsdk.component.JEb;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.NJ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.par;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends JXf {
    private final com.bytedance.sdk.openadsdk.core.ys.ys TH;
    private final NJ bzE;

    public HFI(Context context, hjQ hjq) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#EDFCFF"), Color.parseColor("#FFF6FD")}));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        this.TH = ysVar;
        ysVar.setId(520093758);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = DZJ.ed(context, 24.0f);
        layoutParams.topMargin = DZJ.ed(context, 56.0f);
        ysVar.setLayoutParams(layoutParams);
        ysVar.setClickable(false);
        ysVar.setGravity(16);
        ysVar.setOrientation(0);
        uLe ule = new uLe(context);
        this.HFI = ule;
        ule.setId(520093759);
        this.HFI.setLayoutParams(new LinearLayout.LayoutParams(DZJ.ed(context, 24.0f), DZJ.ed(context, 24.0f)));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.qQ = cjQ;
        cjQ.setId(520093761);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = DZJ.ed(context, 8.0f);
        this.qQ.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = this.qQ;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ2.setEllipsize(truncateAt);
        this.qQ.setMaxLines(2);
        this.qQ.setTextColor(Color.parseColor("#161823"));
        this.qQ.setTextSize(12.0f);
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(DZJ.ed(context, 327.0f), -2);
        layoutParams3.addRule(13);
        layoutParams3.leftMargin = DZJ.ed(context, 24.0f);
        layoutParams3.rightMargin = DZJ.ed(context, 24.0f);
        qQVar.setLayoutParams(layoutParams3);
        uLe ule2 = new uLe(context);
        this.JEb = ule2;
        int i7 = com.bytedance.sdk.openadsdk.utils.NJ.ag;
        ule2.setId(i7);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(DZJ.ed(context, 80.0f), DZJ.ed(context, 80.0f));
        layoutParams4.addRule(14);
        this.JEb.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.cMH = cjQ3;
        int i9 = com.bytedance.sdk.openadsdk.utils.NJ.sDZ;
        cjQ3.setId(i9);
        this.cMH.setTextSize(24.0f);
        this.cMH.setTextColor(Color.parseColor("#161823"));
        this.cMH.setGravity(17);
        this.cMH.setMaxLines(1);
        this.cMH.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, i7);
        layoutParams5.topMargin = DZJ.ed(context, 12.0f);
        layoutParams5.addRule(14);
        this.cMH.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ4 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.par = cjQ4;
        int i10 = com.bytedance.sdk.openadsdk.utils.NJ.EuA;
        cjQ4.setId(i10);
        this.par.setTextSize(16.0f);
        this.par.setTextColor(Color.parseColor("#80161823"));
        this.par.setGravity(17);
        this.par.setMaxLines(2);
        this.par.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, i9);
        layoutParams6.topMargin = DZJ.ed(context, 4.0f);
        layoutParams6.addRule(14);
        this.par.setLayoutParams(layoutParams6);
        NJ nj = new NJ(context);
        this.bzE = nj;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(14);
        layoutParams7.topMargin = DZJ.ed(context, 12.0f);
        nj.setLayoutParams(layoutParams7);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ5 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.ys = cjQ5;
        cjQ5.setId(520093717);
        this.ys.setBackground(par.ZAy(context, "tt_reward_full_video_backup_btn_bg"));
        this.ys.setEllipsize(truncateAt);
        this.ys.setLines(1);
        this.ys.setGravity(17);
        this.ys.setTextColor(-1);
        this.ys.setTextSize(16.0f);
        this.ys.setTag("open_ad_click_button_tag");
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, DZJ.ed(context, 44.0f));
        layoutParams8.addRule(3, i10);
        layoutParams8.topMargin = DZJ.ed(context, 54.0f);
        layoutParams8.addRule(14);
        this.ys.setLayoutParams(layoutParams8);
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, hjq);
        this.f18404pc = pAGLogoViewCreatePAGLogoViewByMaterial;
        pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093757);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, DZJ.ed(context, 14.0f));
        layoutParams9.leftMargin = DZJ.ed(context, 16.0f);
        layoutParams9.bottomMargin = DZJ.ed(context, 24.0f);
        layoutParams9.addRule(12);
        this.f18404pc.setLayoutParams(layoutParams9);
        addView(this.CjQ);
        ysVar.addView(this.HFI);
        ysVar.addView(this.qQ);
        addView(ysVar);
        qQVar.addView(this.JEb);
        qQVar.addView(this.cMH);
        qQVar.addView(this.par);
        qQVar.addView(nj);
        qQVar.addView(this.ys);
        addView(qQVar);
        addView(this.f18404pc);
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
        return this.bzE;
    }

    @Override // com.bytedance.sdk.openadsdk.component.JEb.JXf
    public View getUserInfo() {
        return this.TH;
    }
}
