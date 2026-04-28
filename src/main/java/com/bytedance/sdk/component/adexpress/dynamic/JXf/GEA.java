package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.HFI.blP;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GEA implements qQ<com.bytedance.sdk.component.adexpress.HFI.blP> {
    private int CjQ;
    private int HFI;
    private JSONObject JEb;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys JXf;
    private com.bytedance.sdk.component.adexpress.HFI.blP ZAy;
    private Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.pc.qQ f18188pc;
    private int qQ;
    private String ys;

    public GEA(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar, String str, int i7, int i9, int i10, JSONObject jSONObject) {
        this.ed = context;
        this.JXf = ysVar;
        this.f18188pc = qQVar;
        this.ys = str;
        this.HFI = i7;
        this.qQ = i9;
        this.CjQ = i10;
        this.JEb = jSONObject;
        ys();
    }

    private void ys() {
        final com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy dynamicClickListener = this.JXf.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 1);
        } catch (Throwable unused) {
        }
        if ("16".equals(this.ys)) {
            Context context = this.ed;
            com.bytedance.sdk.component.adexpress.HFI.blP blp = new com.bytedance.sdk.component.adexpress.HFI.blP(context, com.bytedance.sdk.component.adexpress.JXf.ZAy.CjQ(context), this.HFI, this.qQ, this.CjQ, this.JEb);
            this.ZAy = blp;
            if (blp.getShakeLayout() != null) {
                this.ZAy.getShakeLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
        } else {
            Context context2 = this.ed;
            this.ZAy = new com.bytedance.sdk.component.adexpress.HFI.blP(context2, com.bytedance.sdk.component.adexpress.JXf.ZAy.qQ(context2), this.HFI, this.qQ, this.CjQ, this.JEb);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.ZAy.setGravity(17);
        layoutParams.gravity = 17;
        this.ZAy.setLayoutParams(layoutParams);
        this.ZAy.setTranslationY(com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ed, this.f18188pc.cA()));
        this.ZAy.setShakeText(this.f18188pc.Al());
        this.ZAy.setClipChildren(false);
        this.ZAy.setOnShakeViewListener(new blP.ZAy() { // from class: com.bytedance.sdk.component.adexpress.dynamic.JXf.GEA.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ZAy() {
        this.ZAy.ZAy();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ed() {
        this.ZAy.clearAnimation();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    /* JADX INFO: renamed from: pc, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.HFI.blP JXf() {
        return this.ZAy;
    }
}
