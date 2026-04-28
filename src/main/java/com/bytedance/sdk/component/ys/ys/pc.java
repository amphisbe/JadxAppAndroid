package com.bytedance.sdk.component.ys.ys;

/* JADX INFO: loaded from: classes.dex */
public class pc extends ZAy {
    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        com.bytedance.sdk.component.ys.ed edVarBlP = jXf.blP();
        if (edVarBlP != null) {
            if (edVarBlP.ys()) {
                jXf.ZAy(new cMH());
                return;
            } else if (edVarBlP.qQ()) {
                jXf.ZAy(new HFI());
                return;
            }
        }
        jXf.ZAy(new par());
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "cache_policy";
    }
}
