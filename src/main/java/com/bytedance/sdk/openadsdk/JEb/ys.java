package com.bytedance.sdk.openadsdk.JEb;

import com.bytedance.sdk.component.ys.JEb;
import com.bytedance.sdk.component.ys.blP;

/* JADX INFO: loaded from: classes.dex */
public class ys implements blP {
    private static int ZAy;
    private long JXf;
    private long ed = 0;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18312pc;
    private final String ys;

    public ys() {
        ZAy++;
        this.ys = "image_request_" + ZAy;
    }

    private String JXf(String str, JEb jEb) {
        return str;
    }

    @Override // com.bytedance.sdk.component.ys.blP
    public void ZAy(String str, JEb jEb) {
        if (!this.f18312pc) {
            jEb.ZAy();
            jEb.ed();
            jEb.JXf();
            this.f18312pc = true;
        }
        this.ed = System.currentTimeMillis();
        JXf(str, jEb);
    }

    @Override // com.bytedance.sdk.component.ys.blP
    public void ed(String str, JEb jEb) {
        this.JXf += System.currentTimeMillis() - this.ed;
        JXf(str, jEb);
    }
}
