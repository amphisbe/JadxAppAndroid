package com.bytedance.adsdk.ed.JXf.ZAy;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class bzE<V, O> implements TH<V, O> {
    final List<com.bytedance.adsdk.ed.qQ.ZAy<V>> ZAy;

    public bzE(List<com.bytedance.adsdk.ed.qQ.ZAy<V>> list) {
        this.ZAy = list;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.TH
    public List<com.bytedance.adsdk.ed.qQ.ZAy<V>> JXf() {
        return this.ZAy;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.TH
    public boolean ed() {
        return this.ZAy.isEmpty() || (this.ZAy.size() == 1 && this.ZAy.get(0).ys());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.ZAy.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.ZAy.toArray()));
        }
        return sb2.toString();
    }
}
