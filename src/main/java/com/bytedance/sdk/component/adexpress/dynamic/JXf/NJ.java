package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.HFI.nZD;

/* JADX INFO: loaded from: classes.dex */
public class NJ implements qQ {
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys JXf;
    private nZD ZAy;
    private Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.pc.qQ f18190pc;

    public NJ(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        this.ed = context;
        this.JXf = ysVar;
        this.f18190pc = qQVar;
        pc();
    }

    private void pc() {
        this.ZAy = new nZD(this.ed);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ed, 120.0f));
        layoutParams.gravity = 17;
        this.ZAy.setLayoutParams(layoutParams);
        this.ZAy.setClipChildren(false);
        this.ZAy.setGuideText(this.f18190pc.Al());
        com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar = this.JXf;
        if (ysVar != null) {
            this.ZAy.setOnClickListener((View.OnClickListener) ysVar.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public ViewGroup JXf() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ZAy() {
        nZD nzd = this.ZAy;
        if (nzd != null) {
            nzd.ZAy();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ed() {
        nZD nzd = this.ZAy;
        if (nzd != null) {
            nzd.ed();
        }
    }
}
