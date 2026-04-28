package com.bytedance.sdk.component.ys.ys;

/* JADX INFO: loaded from: classes.dex */
public class QgL extends ZAy {
    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        byte[] bArrZAy = jXf.YF().ed(jXf.blP()).ZAy(jXf.JEb());
        if (bArrZAy == null) {
            jXf.ZAy(new HFI());
        } else {
            jXf.ZAy(new ed(bArrZAy, null));
        }
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "raw_cache";
    }
}
