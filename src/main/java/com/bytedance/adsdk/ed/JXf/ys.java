package com.bytedance.adsdk.ed.JXf;

import com.bytedance.adsdk.ed.bzE;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private static final ys ZAy = new ys();
    private final bzE<String, com.bytedance.adsdk.ed.qQ> ed = new bzE<>(20);

    public static ys ZAy() {
        return ZAy;
    }

    public com.bytedance.adsdk.ed.qQ ZAy(String str) {
        if (str == null) {
            return null;
        }
        return this.ed.ZAy(str);
    }

    public void ZAy(String str, com.bytedance.adsdk.ed.qQ qQVar) {
        if (str == null) {
            return;
        }
        this.ed.ZAy(str, qQVar);
    }
}
