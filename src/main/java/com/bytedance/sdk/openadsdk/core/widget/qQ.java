package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Ztl;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends com.bytedance.sdk.openadsdk.core.ys.qQ {
    private boolean HFI;
    private CjQ JXf;
    private uLe ZAy;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.ys.CjQ f18610pc;
    private boolean ys;

    public qQ(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (ZAy()) {
            ed();
        }
    }

    public boolean ZAy() {
        return true;
    }

    public void ed() {
        if (this.ys) {
            return;
        }
        this.ys = true;
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        uLe ule = new uLe(context);
        this.ZAy = ule;
        ule.setId(520093745);
        int iEd = DZJ.ed(context, 64.0f);
        this.ZAy.setLayoutParams(new RelativeLayout.LayoutParams(iEd, iEd));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.ed = cjQ;
        cjQ.setId(520093746);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(DZJ.ed(context, 219.0f), -2);
        layoutParams2.topMargin = DZJ.ed(context, 16.0f);
        this.ed.setLayoutParams(layoutParams2);
        this.ed.setEllipsize(TextUtils.TruncateAt.END);
        this.ed.setGravity(17);
        this.ed.setMaxWidth(DZJ.ed(context, 150.0f));
        this.ed.setMaxLines(2);
        this.ed.setTextColor(-1);
        this.ed.setTextSize(1, 16.0f);
        CjQ cjQ2 = new CjQ(context);
        this.JXf = cjQ2;
        cjQ2.setId(520093748);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(DZJ.ed(context, 219.0f), DZJ.ed(context, 6.0f));
        layoutParams3.topMargin = DZJ.ed(context, 24.0f);
        this.JXf.setLayoutParams(layoutParams3);
        this.f18610pc = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(DZJ.ed(context, 138.0f), DZJ.ed(context, 42.0f));
        layoutParams4.topMargin = DZJ.ed(context, 48.0f);
        this.f18610pc.setLayoutParams(layoutParams4);
        this.f18610pc.setTextColor(-1);
        this.f18610pc.setTextSize(16.0f);
        this.f18610pc.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(2, -1);
        gradientDrawable.setCornerRadius(layoutParams4.height / 2);
        this.f18610pc.setBackground(gradientDrawable);
        linearLayout.addView(this.ZAy);
        linearLayout.addView(this.ed);
        linearLayout.addView(this.JXf);
        linearLayout.addView(this.f18610pc);
        addView(linearLayout);
    }

    public com.bytedance.sdk.openadsdk.core.ys.CjQ getDownloadButton() {
        return this.f18610pc;
    }

    public CjQ getLoadingProgressBar() {
        return this.JXf;
    }

    public void setProgress(int i7) {
        CjQ cjQ = this.JXf;
        if (cjQ != null) {
            cjQ.setProgress(i7);
        }
    }

    public void ZAy(hjQ hjq, int i7) {
        if (!this.ys || hjq == null || this.HFI) {
            return;
        }
        this.HFI = true;
        boolean zMr = hjq.Mr();
        if (zMr || hjq.DX() == null || TextUtils.isEmpty(hjq.DX().ZAy())) {
            this.ZAy.setVisibility(8);
        } else {
            try {
                com.bytedance.sdk.openadsdk.JEb.pc.ZAy(hjq.DX()).JXf(1).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(hjq, hjq.DX().ZAy(), new Ztl(this.ZAy)));
            } catch (Throwable unused) {
                this.ZAy.setVisibility(8);
            }
        }
        if (zMr) {
            this.ed.setText("Loading");
        } else if (TextUtils.isEmpty(hjq.BVN())) {
            this.ed.setVisibility(8);
        } else {
            this.ed.setText(hjq.BVN());
        }
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = this.f18610pc;
        if (cjQ != null) {
            cjQ.setText(hjq.sl());
        }
    }
}
