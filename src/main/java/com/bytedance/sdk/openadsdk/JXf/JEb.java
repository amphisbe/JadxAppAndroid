package com.bytedance.sdk.openadsdk.JXf;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.JXf.cMH;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends com.bytedance.sdk.openadsdk.core.ys.JXf implements cMH.JXf, cMH.ZAy, cMH.ed, cMH.pc {
    private View CjQ;
    private TextView HFI;
    private View JEb;
    private int JXf;
    private int QgL;
    private int TH;
    HFI ZAy;
    private FilterWord bzE;
    private com.bytedance.sdk.openadsdk.core.ys.pc cMH;
    private int ed;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final cMH f18313pc;
    private par qQ;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ ys;

    public JEb(Context context, cMH cmh) {
        this(context, cmh, null);
    }

    private void JXf() {
        if (this.QgL > 0) {
            return;
        }
        this.QgL = DZJ.JXf(getContext());
        int iYs = DZJ.ys(getContext());
        this.TH = iYs;
        this.f18313pc.ZAy(this.QgL, iYs);
    }

    private com.bytedance.sdk.openadsdk.core.ys.CjQ ed(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = pc() ? this.ed : DZJ.ed(context, 12.0f);
        layoutParams.gravity = 80;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.JXf);
        int iRgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(iRgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(this.JXf);
        gradientDrawable2.setColor(iRgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        int i7 = this.JXf;
        cjQ.setPadding(0, i7, 0, i7);
        cjQ.setGravity(17);
        cjQ.setBackground(stateListDrawable);
        cjQ.setTextColor(-1);
        cjQ.setTextSize(16.0f);
        cjQ.setText(hjQ.ZAy(context, "tt_suggestion_commit"));
        cjQ.setEnabled(false);
        cjQ.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.JXf.JEb.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JEb.this.f18313pc.pc();
            }
        });
        cjQ.setLayoutParams(layoutParams);
        return cjQ;
    }

    private boolean pc() {
        if (this.QgL == 0) {
            JXf();
        }
        return this.QgL < this.TH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ys.JXf, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams != null) {
            if (this.QgL == 0) {
                JXf();
            }
            layoutParams.width = Math.min(this.QgL, this.TH) - (DZJ.ed(getContext(), 16.0f) * 2);
        }
    }

    public JEb(Context context, cMH cmh, List<FilterWord> list) {
        super(context);
        this.f18313pc = cmh;
        cmh.ZAy((cMH.JXf) this);
        cmh.ZAy((cMH.ed) this);
        cmh.ZAy((cMH.pc) this);
        cmh.ZAy((cMH.ZAy) this);
        JXf();
        ZAy(context);
        if (list == null || list.isEmpty()) {
            return;
        }
        ed(list);
    }

    private void ZAy(Context context) {
        this.JXf = DZJ.ed(context, 8.0f);
        this.ed = DZJ.ed(context, 20.0f);
        int iEd = DZJ.ed(context, 56.0f);
        int iEd2 = DZJ.ed(context, 30.0f);
        int iEd3 = DZJ.ed(context, 12.0f);
        if (pc()) {
            iEd3 = this.ed;
        }
        if (!pc()) {
            iEd = iEd2;
        }
        View view = new View(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, DZJ.ed(getContext(), 98.0f));
        view.setBackground(hjQ.JXf(context, "tt_ad_bg_header_gradient"));
        addView(view, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.JXf);
        gradientDrawable.setColor(-1);
        setBackground(gradientDrawable);
        setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        int iEd4 = DZJ.ed(context, 24.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iEd4, iEd4);
        layoutParams3.setMargins(0, iEd3, iEd3, 0);
        layoutParams3.gravity = 8388661;
        pcVar.setImageDrawable(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_titlebar_close_seletor"));
        addView(pcVar, layoutParams3);
        pcVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.JXf.JEb.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                JEb.this.f18313pc.ys();
            }
        });
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        this.cMH = pcVar2;
        pcVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.JXf.JEb.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                JEb.this.ed();
            }
        });
        this.cMH.setVisibility(8);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iEd4, iEd4);
        layoutParams4.setMargins(iEd3, iEd3, 0, 0);
        layoutParams4.gravity = 8388659;
        Drawable drawableZAy = com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_leftbackicon_selector");
        drawableZAy.setAutoMirrored(true);
        this.cMH.setImageDrawable(drawableZAy);
        addView(this.cMH, layoutParams4);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(iEd3, iEd, iEd3, iEd3);
        ysVar.setOrientation(1);
        addView(ysVar, layoutParams5);
        View viewJXf = JXf(context);
        this.CjQ = viewJXf;
        ysVar.addView(viewJXf);
        View viewPc = pc(context);
        this.JEb = viewPc;
        ysVar.addView(viewPc);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQEd = ed(context);
        this.ys = cjQEd;
        ysVar.addView(cjQEd);
    }

    private View pc(Context context) {
        int iEd;
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setOrientation(1);
        if (!pc()) {
            iEd = DZJ.ed(context, 200.0f);
        } else {
            iEd = DZJ.ed(context, 358.0f);
        }
        ysVar.setLayoutParams(new LinearLayout.LayoutParams(-1, iEd));
        TextView textView = new TextView(context);
        textView.setText(hjQ.ZAy(context, "tt_select_reason"));
        textView.setTextSize(pc() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = DZJ.ed(context, pc() ? 24.0f : 4.0f);
        ysVar.addView(textView, layoutParams);
        HFI hfi = new HFI(context, this.f18313pc);
        this.ZAy = hfi;
        ysVar.addView(hfi);
        if (TH.JA().Bc()) {
            com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
            this.par = cjQ;
            cjQ.setId(NJ.jE);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = pc() ? this.ed : DZJ.ed(context, 6.0f);
            layoutParams2.gravity = 17;
            this.par.setLayoutParams(layoutParams2);
            this.par.setFocusable(false);
            this.par.setHint(hjQ.ZAy(context, "tt_add_bad_reason"));
            this.par.setHintTextColor(Color.parseColor("#57000000"));
            this.par.setTextColor(Color.rgb(22, 24, 35));
            this.par.setTextSize(15.0f);
            this.par.setGravity(8388615);
            this.par.setVisibility(0);
            this.par.setPadding(0, DZJ.ed(context, 15.0f), 0, DZJ.ed(context, 14.0f));
            this.par.setEllipsize(TextUtils.TruncateAt.END);
            this.par.setSingleLine();
            this.par.setMaxLines(1);
            this.par.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.JXf.JEb.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JEb.this.f18313pc.HFI();
                }
            });
            ysVar.addView(this.par, layoutParams2);
            ysVar.addView(new par(context, Color.argb(128, 0, 0, 0)));
        }
        ysVar.setVisibility(8);
        return ysVar;
    }

    private View JXf(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ysVar.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setText(hjQ.ZAy(context, "tt_like_this_ad"));
        textView.setTextSize(pc() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        ysVar.addView(textView, layoutParams);
        TextView textView2 = new TextView(context);
        textView2.setText(hjQ.ZAy(context, "tt_feel_hint"));
        textView2.setTextSize(pc() ? 14 : 10);
        textView2.setAlpha(0.5f);
        textView2.setTextColor(Color.parseColor("#161823"));
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        if (pc()) {
            layoutParams2.topMargin = DZJ.ed(context, 4.0f);
        }
        ysVar.addView(textView2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        int iEd = DZJ.ed(context, 16.0f);
        int iEd2 = DZJ.ed(context, 12.0f);
        int iEd3 = DZJ.ed(context, 8.0f);
        if (pc()) {
            layoutParams3.topMargin = iEd;
            layoutParams3.bottomMargin = iEd;
        } else {
            layoutParams3.topMargin = iEd2;
            layoutParams3.bottomMargin = iEd3;
        }
        ysVar.addView(ysVar2, layoutParams3);
        ysVar2.addView(new ys(context, 1, this.f18313pc));
        ys ysVar3 = new ys(context, 2, this.f18313pc);
        ViewGroup.LayoutParams layoutParams4 = ysVar3.getLayoutParams();
        boolean z3 = layoutParams4 instanceof LinearLayout.LayoutParams;
        ViewGroup.LayoutParams layoutParams5 = layoutParams4;
        if (!z3) {
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
            layoutParams6.weight = 1.0f;
            layoutParams5 = layoutParams6;
        }
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams7.leftMargin = iEd;
        layoutParams7.rightMargin = iEd;
        ysVar2.addView(ysVar3, layoutParams5);
        ysVar2.addView(new ys(context, 3, this.f18313pc));
        par parVar = new par(context);
        this.qQ = parVar;
        ysVar.addView(parVar);
        this.HFI = new TextView(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        if (!pc()) {
            iEd = iEd3;
        }
        layoutParams8.topMargin = iEd;
        this.HFI.setTextColor(-16777216);
        this.HFI.setPadding(iEd2, iEd3, iEd2, iEd3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(iEd3);
        gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
        this.HFI.setBackground(gradientDrawable);
        this.HFI.setText(hjQ.ZAy(context, "tt_report_this_ad"));
        this.HFI.setTextSize(pc() ? 14 : 12);
        Drawable drawableJXf = hjQ.JXf(context, "tt_report_ad_arrow");
        drawableJXf.setBounds(0, 0, iEd2, iEd2);
        this.HFI.setCompoundDrawables(null, null, drawableJXf, null);
        this.HFI.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.JXf.JEb.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JEb.this.ZAy();
            }
        });
        ysVar.addView(this.HFI, layoutParams8);
        return ysVar;
    }

    private void ed(List<FilterWord> list) {
        this.ZAy.ZAy(list);
    }

    public void ed() {
        View view = this.JEb;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.CjQ;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = this.cMH;
        if (pcVar != null) {
            pcVar.setVisibility(8);
        }
        cMH cmh = this.f18313pc;
        if (cmh != null) {
            FilterWord filterWord = this.bzE;
            if (filterWord != null) {
                cmh.ZAy(filterWord);
            } else {
                cmh.ZAy(cMH.ZAy);
            }
            this.f18313pc.JXf(null);
        }
    }

    public void ZAy() {
        View view = this.JEb;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.CjQ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = this.cMH;
        if (pcVar != null) {
            pcVar.setVisibility(0);
        }
        cMH cmh = this.f18313pc;
        if (cmh == null || !cmh.JXf()) {
            return;
        }
        this.bzE = this.f18313pc.ed();
    }

    @Override // com.bytedance.sdk.openadsdk.JXf.cMH.JXf
    public void ZAy(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.ys != null && TextUtils.isEmpty(this.f18313pc.qQ())) {
            this.ys.setEnabled(!cMH.ZAy.equals(filterWord));
        }
        if (ys.ZAy.equals(filterWord) || ys.ed.equals(filterWord)) {
            this.HFI.setVisibility(8);
            this.qQ.setVisibility(8);
        }
        if (ys.JXf.equals(filterWord) || cMH.ZAy.equals(filterWord)) {
            this.HFI.setVisibility(0);
            this.qQ.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.JXf.cMH.ed
    public void ZAy(int i7) {
        if (cMH.JXf == i7) {
            this.bzE = null;
            ed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.JXf.cMH.pc
    public void ZAy(String str) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ;
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = this.par;
        if (cjQ2 != null) {
            cjQ2.setText(str);
        }
        if (TextUtils.isEmpty(str)) {
            cMH cmh = this.f18313pc;
            if (cmh == null || (cjQ = this.ys) == null) {
                return;
            }
            cjQ.setEnabled(cmh.JXf());
            return;
        }
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = this.ys;
        if (cjQ3 != null) {
            cjQ3.setEnabled(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.JXf.cMH.ZAy
    public void ZAy(List<FilterWord> list) {
        ed(list);
    }
}
