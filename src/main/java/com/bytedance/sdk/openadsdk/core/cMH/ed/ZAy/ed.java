package com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy;

import android.content.Context;
import com.bytedance.adsdk.ed.HFI;
import com.bytedance.adsdk.ugeno.pc;

/* JADX INFO: loaded from: classes.dex */
public class ed extends HFI {
    private pc ZAy;

    public ed(Context context) {
        super(context);
    }

    public void ZAy(pc pcVar) {
        this.ZAy = pcVar;
    }

    @Override // com.bytedance.adsdk.ed.HFI, android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.qQ();
        }
    }

    @Override // com.bytedance.adsdk.ed.HFI, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.CjQ();
        }
    }
}
