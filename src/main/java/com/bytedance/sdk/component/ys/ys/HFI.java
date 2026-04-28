package com.bytedance.sdk.component.ys.ys;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends ZAy {
    private byte[] ed(com.bytedance.sdk.component.ys.JXf.JXf jXf, String str) {
        com.bytedance.sdk.component.ys.JXf JXf = jXf.YF().JXf(jXf.blP());
        if (JXf == null) {
            return null;
        }
        return JXf.ZAy(str);
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        String strJEb = jXf.JEb();
        byte[] bArrZAy = (jXf.VN() || jXf.blP().JEb()) ? ZAy(jXf, strJEb) : ed(jXf, strJEb);
        if (bArrZAy == null) {
            jXf.ZAy(new par());
        } else {
            jXf.ZAy(new ed(bArrZAy, null));
            jXf.YF().ed(jXf.blP()).ZAy(strJEb, bArrZAy);
        }
    }

    private byte[] ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf, String str) {
        jXf.YF().JXf(jXf.blP());
        Collection<com.bytedance.sdk.component.ys.JXf> collectionJXf = jXf.YF().JXf();
        if (collectionJXf == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.ys.JXf> it = collectionJXf.iterator();
        while (it.hasNext()) {
            byte[] bArrZAy = it.next().ZAy(str);
            if (bArrZAy != null) {
                return bArrZAy;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "disk_cache";
    }
}
