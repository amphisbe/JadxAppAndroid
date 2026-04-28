package com.bytedance.sdk.openadsdk.JXf;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.JXf.cMH;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class ys extends com.bytedance.sdk.openadsdk.core.ys.ys implements View.OnClickListener, cMH.JXf {
    private StateListDrawable HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final cMH f18319pc;
    private final int qQ;
    private FilterWord ys;
    public static FilterWord ZAy = new FilterWord("100:1", "GOOD");
    public static FilterWord ed = new FilterWord("100:2", "NOT_BAD");
    public static FilterWord JXf = new FilterWord("100:3", "BAD");

    public ys(Context context, int i7, cMH cmh) {
        super(context);
        this.qQ = i7;
        this.f18319pc = cmh;
        if (cmh != null) {
            cmh.ZAy(this);
        }
        ZAy(i7);
        ZAy();
        ed();
    }

    private void ZAy(int i7) {
        if (i7 == 1) {
            this.ys = ZAy;
        } else if (i7 == 2) {
            this.ys = ed;
        } else {
            if (i7 != 3) {
                return;
            }
            this.ys = JXf;
        }
    }

    private void ed() {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(getContext());
        cjQ.setTextSize(this.f18319pc.JEb() ? 40 : 30);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.setMargins(0, DZJ.ed(getContext(), 12.0f), 0, DZJ.ed(getContext(), this.f18319pc.JEb() ? 8.0f : 4.0f));
        addView(cjQ, layoutParams);
        ZAy zAy = new ZAy(getContext());
        zAy.setTextSize(this.f18319pc.JEb() ? 17 : 12);
        zAy.setTextColor(-16777216);
        zAy.setMaxLines(1);
        zAy.setSingleLine();
        zAy.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.setMargins(0, 0, 0, DZJ.ed(getContext(), 12.0f));
        addView(zAy, layoutParams2);
        int i7 = this.qQ;
        if (i7 == 1) {
            cjQ.setText("😍");
            zAy.setText(hjQ.ZAy(getContext(), "tt_good"));
        } else if (i7 == 2) {
            zAy.setText(hjQ.ZAy(getContext(), "tt_not_bad"));
            cjQ.setText("😐");
        } else {
            if (i7 != 3) {
                return;
            }
            zAy.setText(hjQ.ZAy(getContext(), "tt_bad"));
            cjQ.setText("😡");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isSelected()) {
            this.f18319pc.ZAy(cMH.ZAy);
        } else {
            this.f18319pc.ZAy(this.ys);
        }
    }

    private void ZAy() {
        if (this.HFI == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(DZJ.ed(getContext(), 12.0f));
            gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setStroke(DZJ.ed(getContext(), 2.0f), Color.parseColor("#FE2C55"));
            gradientDrawable2.setCornerRadius(DZJ.ed(getContext(), 12.0f));
            gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.HFI = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable2);
            this.HFI.addState(new int[0], gradientDrawable);
        }
        setBackground(this.HFI);
        setSelected(false);
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setOnClickListener(this);
    }

    @Override // com.bytedance.sdk.openadsdk.JXf.cMH.JXf
    public void ZAy(FilterWord filterWord) {
        FilterWord filterWord2;
        if (filterWord == null || (filterWord2 = this.ys) == null) {
            return;
        }
        setSelected(filterWord.equals(filterWord2));
    }
}
