package com.bytedance.sdk.component.ys.pc.ed;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.NJ;
import com.bytedance.sdk.component.ys.blP;

/* JADX INFO: loaded from: classes.dex */
public class ed implements HFI {
    @Override // com.bytedance.sdk.component.ys.pc.ed.HFI
    public boolean ZAy(com.bytedance.sdk.component.ys.pc.JXf.JXf jXf, blP blp, com.bytedance.sdk.component.ys.pc.JXf.ZAy zAy) {
        if (TextUtils.isEmpty(jXf.cMH())) {
            String strZAy = ZAy(jXf);
            jXf.ed(strZAy);
            jXf.ZAy(strZAy);
        }
        jXf.ZAy();
        return true;
    }

    @Override // com.bytedance.sdk.component.ys.pc.ed.HFI
    public String ZAy() {
        return "generate_key";
    }

    private String ZAy(com.bytedance.sdk.component.ys.pc.JXf.JXf jXf) {
        return NJ.ZAy(jXf.ZAy());
    }
}
