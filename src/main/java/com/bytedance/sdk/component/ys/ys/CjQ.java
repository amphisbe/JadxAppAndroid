package com.bytedance.sdk.component.ys.ys;

import com.bytedance.sdk.component.ys.NJ;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends ZAy {
    private String JXf;
    private Throwable ZAy;
    private int ed;

    public CjQ(int i7, String str, Throwable th) {
        this.ed = i7;
        this.JXf = str;
        this.ZAy = th;
    }

    private void ed(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        NJ njCjQ = jXf.CjQ();
        if (njCjQ != null) {
            njCjQ.ZAy(this.ed, this.JXf, this.ZAy);
        }
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        jXf.ZAy(new com.bytedance.sdk.component.ys.JXf.ZAy(this.ed, this.JXf, this.ZAy));
        String strLw = jXf.lw();
        Map<String, List<com.bytedance.sdk.component.ys.JXf.JXf>> mapCjQ = jXf.YF().CjQ();
        List<com.bytedance.sdk.component.ys.JXf.JXf> list = mapCjQ.get(strLw);
        if (list == null) {
            ed(jXf);
            return;
        }
        synchronized (list) {
            try {
                Iterator<com.bytedance.sdk.component.ys.JXf.JXf> it = list.iterator();
                while (it.hasNext()) {
                    ed(it.next());
                }
                list.clear();
                mapCjQ.remove(strLw);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "failed";
    }
}
