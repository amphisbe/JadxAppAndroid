package com.bytedance.adsdk.ed.ZAy.ed;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private final List<com.bytedance.adsdk.ed.JXf.ed.CjQ> JXf;
    private final List<ZAy<com.bytedance.adsdk.ed.JXf.ed.bzE, Path>> ZAy;
    private final List<ZAy<Integer, Integer>> ed;

    public CjQ(List<com.bytedance.adsdk.ed.JXf.ed.CjQ> list) {
        this.JXf = list;
        this.ZAy = new ArrayList(list.size());
        this.ed = new ArrayList(list.size());
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.ZAy.add(list.get(i7).ed().ZAy());
            this.ed.add(list.get(i7).JXf().ZAy());
        }
    }

    public List<ZAy<Integer, Integer>> JXf() {
        return this.ed;
    }

    public List<com.bytedance.adsdk.ed.JXf.ed.CjQ> ZAy() {
        return this.JXf;
    }

    public List<ZAy<com.bytedance.adsdk.ed.JXf.ed.bzE, Path>> ed() {
        return this.ZAy;
    }
}
