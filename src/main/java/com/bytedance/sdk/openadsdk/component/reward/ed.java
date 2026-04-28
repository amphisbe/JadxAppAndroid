package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bytedance.sdk.component.CjQ.CjQ {
    private final List<? extends com.bytedance.sdk.component.CjQ.CjQ> ZAy;

    public ed(String str, List<? extends com.bytedance.sdk.component.CjQ.CjQ> list) {
        super(str);
        this.ZAy = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<? extends com.bytedance.sdk.component.CjQ.CjQ> list;
        if (YF.JXf(uLe.ZAy()) != 0 && (list = this.ZAy) != null) {
            Iterator<? extends com.bytedance.sdk.component.CjQ.CjQ> it = list.iterator();
            while (it.hasNext()) {
                Dvk.ZAy(it.next(), 1);
                it.remove();
            }
        }
        try {
            com.bytedance.sdk.component.utils.JEb.ZAy().removeCallbacks(this);
        } catch (Exception unused) {
        }
    }
}
