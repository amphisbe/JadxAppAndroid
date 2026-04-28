package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.pc.CjQ;
import com.bytedance.adsdk.ugeno.pc.cMH;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private static volatile ys ZAy;
    private com.bytedance.adsdk.ugeno.core.ed.pc HFI;
    private com.bytedance.adsdk.ugeno.core.JXf JXf;
    private List<com.bytedance.adsdk.ugeno.core.ed> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ZAy f17253pc;
    private com.bytedance.adsdk.ugeno.core.ZAy.ZAy qQ;
    private com.bytedance.adsdk.ugeno.JXf.ZAy ys;

    private ys() {
    }

    private void HFI() {
        ArrayList arrayList = new ArrayList();
        this.ed = arrayList;
        com.bytedance.adsdk.ugeno.core.JXf jXf = this.JXf;
        if (jXf != null) {
            arrayList.addAll(jXf.ZAy());
        }
        com.bytedance.adsdk.ugeno.core.pc.ZAy(this.ed);
    }

    public static ys ZAy() {
        if (ZAy == null) {
            synchronized (ys.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ys();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public com.bytedance.adsdk.ugeno.JXf.ZAy JXf() {
        return this.ys;
    }

    public ZAy ed() {
        return this.f17253pc;
    }

    public com.bytedance.adsdk.ugeno.core.ed.pc pc() {
        return this.HFI;
    }

    public com.bytedance.adsdk.ugeno.core.ZAy.ZAy ys() {
        return this.qQ;
    }

    public void ZAy(Context context, com.bytedance.adsdk.ugeno.core.JXf jXf, ZAy zAy) {
        this.JXf = jXf;
        this.f17253pc = zAy;
        HFI();
    }

    public void ZAy(com.bytedance.adsdk.ugeno.JXf.ZAy zAy) {
        this.ys = zAy;
    }

    public void ZAy(CjQ cjQ) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.pc.ZAy().ZAy());
        if (cjQ != null) {
            arrayList.addAll(cjQ.ZAy());
        }
        cMH.ZAy(arrayList);
    }

    public void ZAy(com.bytedance.adsdk.ugeno.pc.JXf jXf) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.pc.ys().ZAy());
        if (jXf != null) {
            arrayList.addAll(jXf.ZAy());
        }
        com.bytedance.adsdk.ugeno.pc.pc.ZAy(arrayList);
    }
}
