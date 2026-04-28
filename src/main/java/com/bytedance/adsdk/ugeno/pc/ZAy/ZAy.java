package com.bytedance.adsdk.ugeno.pc.ZAy;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private volatile Map<String, JXf> ZAy = new HashMap();

    public JXf ZAy(String str) {
        if (this.ZAy.containsKey(str) && this.ZAy.get(str) != null) {
            return this.ZAy.get(str);
        }
        ed edVar = new ed();
        this.ZAy.put(str, edVar);
        return edVar;
    }

    public void ZAy(String str, JXf jXf) {
        if (!this.ZAy.containsKey(str) || this.ZAy.get(str) == null) {
            this.ZAy.put(str, jXf);
        }
    }
}
