package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.HFI.VN;
import com.bytedance.sdk.component.adexpress.HFI.blP;
import com.bytedance.sdk.component.adexpress.HFI.lw;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends uLe<com.bytedance.sdk.component.adexpress.HFI.HFI> {
    public HFI(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar, int i7, int i9, int i10, JSONObject jSONObject) {
        super(context, ysVar, qQVar);
        this.ed = context;
        this.f18200pc = qQVar;
        this.JXf = ysVar;
        ZAy(i7, i9, i10, jSONObject, qQVar);
    }

    private void ZAy(int i7, int i9, int i10, JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        this.ZAy = new com.bytedance.sdk.component.adexpress.HFI.HFI(this.ed, i7, i9, i10, jSONObject);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ed, 300.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ed, qQVar.yZ() > 0 ? qQVar.yZ() : com.bytedance.sdk.component.adexpress.pc.ed() ? 0 : 120);
        this.ZAy.setLayoutParams(layoutParams);
        this.ZAy.setClipChildren(false);
        this.ZAy.setSlideText(this.f18200pc.Al());
        lw lwVar = this.ZAy;
        if (lwVar instanceof com.bytedance.sdk.component.adexpress.HFI.HFI) {
            ((com.bytedance.sdk.component.adexpress.HFI.HFI) lwVar).setShakeText(this.f18200pc.qld());
            final VN shakeView = ((com.bytedance.sdk.component.adexpress.HFI.HFI) this.ZAy).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new blP.ZAy() { // from class: com.bytedance.sdk.component.adexpress.dynamic.JXf.HFI.1
                });
                shakeView.setOnClickListener((View.OnClickListener) this.JXf.getDynamicClickListener());
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.uLe
    public void pc() {
    }
}
