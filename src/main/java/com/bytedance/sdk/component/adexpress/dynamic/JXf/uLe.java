package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.HFI.lw;

/* JADX INFO: loaded from: classes.dex */
public class uLe<E extends lw> implements qQ<E> {
    protected com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys JXf;
    protected lw ZAy;
    protected Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected com.bytedance.sdk.component.adexpress.dynamic.pc.qQ f18200pc;
    protected int ys;

    public uLe(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar, int i7) {
        this.ys = i7;
        this.ed = context;
        this.JXf = ysVar;
        this.f18200pc = qQVar;
        pc();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ZAy() {
        this.ZAy.ZAy();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ed() {
        this.ZAy.ed();
    }

    public void pc() {
        this.ZAy = new lw(this.ed, this.f18200pc.bE());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ed, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ed, 100 - this.ys);
        this.ZAy.setLayoutParams(layoutParams);
        try {
            this.ZAy.setGuideText(this.f18200pc.Al());
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    /* JADX INFO: renamed from: ys, reason: merged with bridge method [inline-methods] */
    public E JXf() {
        return (E) this.ZAy;
    }

    public uLe(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        this(context, ysVar, qQVar, 0);
    }
}
