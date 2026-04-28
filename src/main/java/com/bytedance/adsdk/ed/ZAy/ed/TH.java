package com.bytedance.adsdk.ed.ZAy.ed;

import android.graphics.Path;
import com.bytedance.adsdk.ed.ZAy.ZAy.blP;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TH extends ZAy<com.bytedance.adsdk.ed.JXf.ed.bzE, Path> {
    private List<blP> HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JXf.ed.bzE f17179pc;
    private final Path ys;

    public TH(List<com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.JXf.ed.bzE>> list) {
        super(list);
        this.f17179pc = new com.bytedance.adsdk.ed.JXf.ed.bzE();
        this.ys = new Path();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public Path ZAy(com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.JXf.ed.bzE> zAy, float f5) {
        this.f17179pc.ZAy(zAy.ZAy, zAy.ed, f5);
        com.bytedance.adsdk.ed.JXf.ed.bzE bzeZAy = this.f17179pc;
        List<blP> list = this.HFI;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                bzeZAy = this.HFI.get(size).ZAy(bzeZAy);
            }
        }
        com.bytedance.adsdk.ed.HFI.ys.ZAy(bzeZAy, this.ys);
        return this.ys;
    }

    public void ZAy(List<blP> list) {
        this.HFI = list;
    }
}
