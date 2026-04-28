package com.bytedance.adsdk.ed.ZAy.ed;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends qQ<Integer> {
    public HFI(List<com.bytedance.adsdk.ed.qQ.ZAy<Integer>> list) {
        super(list);
    }

    public int JEb() {
        return JXf(JXf(), ys());
    }

    public int JXf(com.bytedance.adsdk.ed.qQ.ZAy<Integer> zAy, float f5) {
        if (zAy.ZAy == null || zAy.ed == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.JXf == null) {
            return com.bytedance.adsdk.ed.HFI.ys.ZAy(zAy.CjQ(), zAy.JEb(), f5);
        }
        zAy.qQ.getClass();
        pc();
        CjQ();
        throw null;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public Integer ZAy(com.bytedance.adsdk.ed.qQ.ZAy<Integer> zAy, float f5) {
        return Integer.valueOf(JXf(zAy, f5));
    }
}
