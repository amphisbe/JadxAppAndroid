package com.bytedance.sdk.component.ys.ys;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ZAy {
    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        if (TextUtils.isEmpty(jXf.cMH())) {
            com.bytedance.sdk.component.ys.QgL qgLHFI = jXf.YF().HFI();
            jXf.ed(qgLHFI.ZAy(jXf));
            jXf.ZAy(qgLHFI.ed(jXf));
        }
        jXf.ZAy(new qQ());
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "generate_key";
    }
}
