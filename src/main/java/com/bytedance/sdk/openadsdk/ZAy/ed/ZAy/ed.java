package com.bytedance.sdk.openadsdk.ZAy.ed.ZAy;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.CjQ.blP;
import com.bytedance.sdk.openadsdk.core.model.hjQ;

/* JADX INFO: loaded from: classes.dex */
public class ed extends JXf {
    public ed(Context context, hjQ hjq, AdSlot adSlot) {
        super(context, hjq, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf
    public void ZAy() {
        blP blp = new blP(((JXf) this).CjQ, this.ed, ((JXf) this).JEb, this.par, false);
        this.cMH = blp;
        this.ZAy.ZAy(blp.getVideoController());
        JXf();
    }

    public com.bytedance.sdk.openadsdk.multipro.ed.ZAy ed() {
        VN vn = this.cMH;
        if (vn != null) {
            return ((blP) vn).getVideoModel();
        }
        return null;
    }
}
