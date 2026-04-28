package com.bytedance.sdk.component.ys.ys;

import com.bytedance.sdk.component.ys.NJ;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TH<T> extends ZAy {
    private boolean JXf;
    private T ZAy;
    private com.bytedance.sdk.component.ys.HFI ed;

    public TH(T t10, com.bytedance.sdk.component.ys.HFI hfi, boolean z3) {
        this.ZAy = t10;
        this.ed = hfi;
        this.JXf = z3;
    }

    private Map<String, String> ed() {
        com.bytedance.sdk.component.ys.HFI hfi = this.ed;
        if (hfi != null) {
            return hfi.ys();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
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

    private void ed(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        NJ njCjQ = jXf.CjQ();
        if (njCjQ != null) {
            njCjQ.ZAy(new com.bytedance.sdk.component.ys.JXf.pc().ZAy(jXf, this.ZAy, ed(), this.JXf));
        }
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "success";
    }
}
