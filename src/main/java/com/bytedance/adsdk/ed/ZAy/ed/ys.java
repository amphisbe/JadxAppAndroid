package com.bytedance.adsdk.ed.ZAy.ed;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ys extends qQ<com.bytedance.adsdk.ed.JXf.ed.pc> {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.ed.pc f17185pc;

    public ys(List<com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc>> list) {
        super(list);
        com.bytedance.adsdk.ed.JXf.ed.pc pcVar = list.get(0).ZAy;
        int iJXf = pcVar != null ? pcVar.JXf() : 0;
        this.f17185pc = new com.bytedance.adsdk.ed.JXf.ed.pc(new float[iJXf], new int[iJXf]);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ed.JXf.ed.pc ZAy(com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc> zAy, float f5) {
        this.f17185pc.ZAy(zAy.ZAy, zAy.ed, f5);
        return this.f17185pc;
    }
}
