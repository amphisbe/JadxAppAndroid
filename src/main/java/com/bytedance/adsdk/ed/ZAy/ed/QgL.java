package com.bytedance.adsdk.ed.ZAy.ed;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class QgL extends qQ<com.bytedance.adsdk.ed.qQ.JXf> {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.qQ.JXf f17178pc;

    public QgL(List<com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.qQ.JXf>> list) {
        super(list);
        this.f17178pc = new com.bytedance.adsdk.ed.qQ.JXf();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ed.qQ.JXf ZAy(com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.qQ.JXf> zAy, float f5) {
        com.bytedance.adsdk.ed.qQ.JXf jXf;
        com.bytedance.adsdk.ed.qQ.JXf jXf2 = zAy.ZAy;
        if (jXf2 == null || (jXf = zAy.ed) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.bytedance.adsdk.ed.qQ.JXf jXf3 = jXf2;
        com.bytedance.adsdk.ed.qQ.JXf jXf4 = jXf;
        if (this.JXf == null) {
            this.f17178pc.ZAy(com.bytedance.adsdk.ed.HFI.ys.ZAy(jXf3.ZAy(), jXf4.ZAy(), f5), com.bytedance.adsdk.ed.HFI.ys.ZAy(jXf3.ed(), jXf4.ed(), f5));
            return this.f17178pc;
        }
        zAy.qQ.getClass();
        pc();
        CjQ();
        throw null;
    }
}
