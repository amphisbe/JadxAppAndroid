package com.bytedance.adsdk.ed.ZAy.ed;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class pc extends qQ<Float> {
    public pc(List<com.bytedance.adsdk.ed.qQ.ZAy<Float>> list) {
        super(list);
    }

    public float JEb() {
        return JXf(JXf(), ys());
    }

    public float JXf(com.bytedance.adsdk.ed.qQ.ZAy<Float> zAy, float f5) {
        if (zAy.ZAy == null || zAy.ed == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.JXf == null) {
            return com.bytedance.adsdk.ed.HFI.ys.ZAy(zAy.HFI(), zAy.qQ(), f5);
        }
        zAy.qQ.getClass();
        pc();
        CjQ();
        throw null;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public Float ZAy(com.bytedance.adsdk.ed.qQ.ZAy<Float> zAy, float f5) {
        return Float.valueOf(JXf(zAy, f5));
    }
}
