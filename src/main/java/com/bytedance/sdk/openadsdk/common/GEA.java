package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.JXf.QgL;
import com.bytedance.sdk.openadsdk.JXf.cMH;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class GEA extends com.bytedance.sdk.openadsdk.core.ys.JXf implements cMH.ed {
    private boolean HFI;
    private ZAy JXf;
    private View ZAy;
    private hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Context f18384pc;
    private final com.bytedance.sdk.openadsdk.JXf.cMH qQ;
    private String ys;

    public interface ZAy {
        void ZAy(View view);

        void ZAy(FilterWord filterWord);

        void ed(View view);
    }

    public GEA(Context context, hjQ hjq) {
        this(context.getApplicationContext());
        this.ed = hjq;
        this.f18384pc = context;
        pc();
        ys();
    }

    private QgL.ZAy HFI() {
        return new QgL.ZAy() { // from class: com.bytedance.sdk.openadsdk.common.GEA.2
            @Override // com.bytedance.sdk.openadsdk.JXf.QgL.ZAy
            public void JXf() {
                GEA.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.JXf.QgL.ZAy
            public void ZAy() {
                GEA.this.setVisibility(8);
            }

            @Override // com.bytedance.sdk.openadsdk.JXf.QgL.ZAy
            public void ed() {
                GEA.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.JXf.QgL.ZAy
            public void ZAy(int i7, FilterWord filterWord, String str) {
                GEA.this.qQ.JXf(str);
                GEA.this.setVisibility(0);
            }
        };
    }

    private void pc() {
        this.qQ.ZAy(this.ed.ae());
        this.qQ.ZAy(this);
    }

    private void ys() {
        com.bytedance.sdk.openadsdk.JXf.cMH cmh;
        hjQ hjq = this.ed;
        if (hjq == null || (cmh = this.qQ) == null) {
            return;
        }
        cmh.ZAy(hjq.bZe());
    }

    public void JXf() {
        Context context = this.f18384pc;
        if (context instanceof Activity) {
            boolean zIsFinishing = ((Activity) context).isFinishing();
            com.bytedance.sdk.openadsdk.JXf.QgL qgL = new com.bytedance.sdk.openadsdk.JXf.QgL(this.f18384pc, this.qQ);
            qgL.ZAy(HFI());
            qgL.ZAy("", this.ed);
            if (zIsFinishing || qgL.isShowing()) {
                return;
            }
            qgL.show();
        }
    }

    public void ed() {
        setVisibility(8);
        this.HFI = false;
        ZAy zAy = this.JXf;
        if (zAy != null) {
            zAy.ed(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.sdk.openadsdk.JXf.cMH cmh = this.qQ;
        if (cmh != null) {
            cmh.ZAy();
        }
    }

    public void setCallback(ZAy zAy) {
        this.JXf = zAy;
    }

    public void setDislikeSource(String str) {
        this.ys = str;
        this.qQ.ed(str);
    }

    private void ZAy(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.GEA.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (GEA.this.qQ != null) {
                    GEA.this.qQ.ys();
                } else {
                    GEA.this.ed();
                }
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.ZAy = new com.bytedance.sdk.openadsdk.JXf.JEb(context, this.qQ);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = DZJ.ed(getContext(), 20.0f);
        layoutParams.rightMargin = DZJ.ed(getContext(), 20.0f);
        this.ZAy.setLayoutParams(layoutParams);
        this.ZAy.setClickable(true);
        ys();
    }

    public GEA(Context context) {
        this(context, (AttributeSet) null);
    }

    public GEA(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GEA(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.HFI = false;
        this.qQ = new com.bytedance.sdk.openadsdk.JXf.cMH();
        ZAy(context, attributeSet);
    }

    public void ZAy() {
        if (this.ZAy.getParent() == null) {
            addView(this.ZAy);
        }
        setVisibility(0);
        this.HFI = true;
        ZAy zAy = this.JXf;
        if (zAy != null) {
            zAy.ZAy(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.JXf.cMH.ed
    public void ZAy(int i7) {
        if (com.bytedance.sdk.openadsdk.JXf.cMH.ed == i7) {
            FilterWord filterWordEd = this.qQ.ed();
            if (filterWordEd == null || com.bytedance.sdk.openadsdk.JXf.cMH.ZAy.equals(filterWordEd)) {
                return;
            }
            ZAy zAy = this.JXf;
            if (zAy != null) {
                try {
                    zAy.ZAy(filterWordEd);
                } catch (Throwable unused) {
                }
            }
            ed();
            return;
        }
        if (com.bytedance.sdk.openadsdk.JXf.cMH.JXf == i7) {
            ed();
        } else if (com.bytedance.sdk.openadsdk.JXf.cMH.ys == i7) {
            JXf();
        }
    }
}
