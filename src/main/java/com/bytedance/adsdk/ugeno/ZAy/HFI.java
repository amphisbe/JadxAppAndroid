package com.bytedance.adsdk.ugeno.ZAy;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private Context JXf;
    private List<JXf> ZAy;
    private List<ZAy> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.adsdk.ugeno.ed.JXf f17212pc;

    public HFI(Context context, com.bytedance.adsdk.ugeno.ed.JXf jXf, List<JXf> list) {
        this.f17212pc = jXf;
        this.JXf = context;
        this.ZAy = list;
        pc();
    }

    private void pc() {
        this.ed = new ArrayList();
        List<JXf> list = this.ZAy;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i7 = 0; i7 < this.ZAy.size(); i7++) {
            JXf jXf = this.ZAy.get(i7);
            if (jXf != null) {
                this.ed.add(new ZAy(this.JXf, this.f17212pc, jXf));
            }
        }
    }

    public void JXf() {
        List<ZAy> list = this.ed;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ZAy zAy : this.ed) {
            if (zAy != null) {
                zAy.JXf();
            }
        }
    }

    public void ZAy() {
        List<ZAy> list = this.ed;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ZAy zAy : this.ed) {
            if (zAy != null) {
                zAy.pc();
            }
        }
    }

    public void ed() {
        List<ZAy> list = this.ed;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ZAy zAy : this.ed) {
            if (zAy != null) {
                zAy.ZAy();
            }
        }
    }

    public void ZAy(Canvas canvas) {
        List<ZAy> list = this.ed;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ZAy zAy : this.ed) {
            if (zAy != null) {
                zAy.ZAy(canvas);
            }
        }
    }

    public void ed(Canvas canvas) {
        List<ZAy> list = this.ed;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ZAy zAy : this.ed) {
            if (zAy != null) {
                zAy.ed(canvas);
            }
        }
    }

    public void ZAy(int i7, int i9) {
        List<ZAy> list = this.ed;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ZAy zAy : this.ed) {
            if (zAy != null) {
                zAy.ZAy(i7, i9);
            }
        }
    }

    public ZAy ZAy(String str) {
        List<ZAy> list = this.ed;
        if (list != null && !list.isEmpty()) {
            for (ZAy zAy : this.ed) {
                if (zAy != null && TextUtils.equals(zAy.ys(), str)) {
                    return zAy;
                }
            }
        }
        return null;
    }
}
