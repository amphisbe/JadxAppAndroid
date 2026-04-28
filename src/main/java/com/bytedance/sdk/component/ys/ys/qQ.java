package com.bytedance.sdk.component.ys.ys;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends ZAy {
    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        List<com.bytedance.sdk.component.ys.JXf.JXf> linkedList;
        String strLw = jXf.lw();
        Map<String, List<com.bytedance.sdk.component.ys.JXf.JXf>> mapCjQ = jXf.YF().CjQ();
        synchronized (mapCjQ) {
            try {
                linkedList = mapCjQ.get(strLw);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (linkedList) {
            try {
                linkedList.add(jXf);
                mapCjQ.put(strLw, linkedList);
                if (linkedList.size() <= 1) {
                    jXf.ZAy(new pc());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "check_duplicate";
    }
}
