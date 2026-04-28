package com.bytedance.sdk.openadsdk.uLe;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.bzE;

/* JADX INFO: loaded from: classes2.dex */
class ys implements pc {
    private int JXf;
    long ZAy = System.currentTimeMillis();
    private pc ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18677pc;
    private int ys;

    public ys(pc pcVar, int i7, int i9, int i10) {
        this.ed = pcVar;
        this.JXf = i7;
        this.f18677pc = i9;
        this.ys = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.uLe.pc
    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
        com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyGeneratorModel = this.ed.generatorModel();
        zAyGeneratorModel.ZAy(BuildConfig.VERSION_NAME);
        zAyGeneratorModel.ZAy(this.JXf);
        zAyGeneratorModel.ed(this.f18677pc);
        zAyGeneratorModel.JXf(this.ys);
        zAyGeneratorModel.ed(this.ZAy);
        zAyGeneratorModel.HFI(JEb.ed().qQ());
        zAyGeneratorModel.pc(bzE.pc());
        return zAyGeneratorModel;
    }
}
