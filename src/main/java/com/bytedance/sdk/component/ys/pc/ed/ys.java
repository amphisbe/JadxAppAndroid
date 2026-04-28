package com.bytedance.sdk.component.ys.pc.ed;

import com.bytedance.sdk.component.ys.blP;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ys implements HFI {
    @Override // com.bytedance.sdk.component.ys.pc.ed.HFI
    public boolean ZAy(com.bytedance.sdk.component.ys.pc.JXf.JXf jXf, blP blp, com.bytedance.sdk.component.ys.pc.JXf.ZAy zAy) {
        List<com.bytedance.sdk.component.ys.pc.JXf.JXf> copyOnWriteArrayList;
        String strVN = jXf.VN();
        Map<String, List<com.bytedance.sdk.component.ys.pc.JXf.JXf>> mapJEb = jXf.uLe().JEb();
        jXf.QgL();
        jXf.ZAy();
        synchronized (mapJEb) {
            try {
                copyOnWriteArrayList = mapJEb.get(strVN);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    mapJEb.put(strVN, copyOnWriteArrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(jXf);
            if (copyOnWriteArrayList.size() <= 1) {
                return true;
            }
            jXf.QgL();
            jXf.ZAy();
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.ys.pc.ed.HFI
    public String ZAy() {
        return "check_duplicate";
    }
}
