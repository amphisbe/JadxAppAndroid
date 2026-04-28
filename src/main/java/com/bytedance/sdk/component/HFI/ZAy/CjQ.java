package com.bytedance.sdk.component.HFI.ZAy;

import android.content.Context;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private static CjQ TH;
    private static volatile com.bytedance.sdk.component.HFI.ZAy.ys.ZAy cMH;
    private volatile boolean CjQ;
    private long GEA;
    private volatile com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy HFI;
    private volatile ys JEb;
    private volatile com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy JXf;
    private volatile Map<Integer, com.bytedance.sdk.component.HFI.ZAy.ed.JXf> QgL;
    private volatile Context ZAy;
    private final AtomicBoolean bzE = new AtomicBoolean(false);
    private volatile com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy ed;
    private volatile com.bytedance.sdk.component.HFI.ZAy.ed.JXf par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private volatile com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy f18120pc;
    private volatile com.bytedance.sdk.component.HFI.ZAy.ZAy.ys qQ;
    private volatile com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy ys;

    private CjQ() {
    }

    public static synchronized CjQ qQ() {
        try {
            if (TH == null) {
                TH = new CjQ();
            }
        } catch (Throwable th) {
            throw th;
        }
        return TH;
    }

    public static com.bytedance.sdk.component.HFI.ZAy.ys.ZAy ys() {
        if (cMH == null) {
            synchronized (CjQ.class) {
                try {
                    if (cMH == null) {
                        cMH = new com.bytedance.sdk.component.HFI.ZAy.ys.ed();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cMH;
    }

    public com.bytedance.sdk.component.HFI.ZAy.ed.JXf CjQ() {
        return this.par;
    }

    public com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy GEA() {
        return this.ys;
    }

    public Context HFI() {
        return this.ZAy;
    }

    public void JEb() {
        com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy.ed();
    }

    public Map<Integer, com.bytedance.sdk.component.HFI.ZAy.ed.JXf> JXf() {
        return this.QgL;
    }

    public ys NJ() {
        return this.JEb;
    }

    public com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy QgL() {
        return this.ed;
    }

    public com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy TH() {
        return this.JXf;
    }

    public boolean ZAy() {
        return this.bzE.get();
    }

    public com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy bzE() {
        return this.f18120pc;
    }

    public com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy cMH() {
        return this.HFI;
    }

    public boolean ed() {
        return this.CjQ;
    }

    public void par() {
        com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy.JXf();
    }

    public com.bytedance.sdk.component.HFI.ZAy.ZAy.ys pc() {
        return this.qQ;
    }

    public long uLe() {
        return this.GEA * SignalManager.TWENTY_FOUR_HOURS_MILLIS;
    }

    public void JXf(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
        this.JXf = zAy;
    }

    public void ZAy(boolean z3) {
        this.bzE.set(z3);
    }

    public void ed(boolean z3) {
        this.CjQ = z3;
    }

    public void pc(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
        this.f18120pc = zAy;
    }

    public void ZAy(com.bytedance.sdk.component.HFI.ZAy.ZAy.ys ysVar) {
        this.qQ = ysVar;
    }

    public void ed(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
        this.ed = zAy;
    }

    public void ZAy(Context context) {
        this.ZAy = context;
    }

    public void ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.JXf jXf) {
        this.par = jXf;
    }

    public void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
        this.HFI = zAy;
    }

    public void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy) {
        if (zAy == null) {
            return;
        }
        zAy.ZAy(System.currentTimeMillis());
        com.bytedance.sdk.component.HFI.ZAy.ed.pc.ZAy.ZAy(zAy, zAy.pc());
    }

    public void ys(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
        this.ys = zAy;
    }

    public void ZAy(String str, boolean z3) {
        com.bytedance.sdk.component.HFI.ZAy.HFI.ZAy.ZAy().ZAy(str, z3);
    }

    public void ZAy(String str, List<String> list, boolean z3, Map<String, String> map, int i7, String str2) {
        com.bytedance.sdk.component.HFI.ZAy.HFI.ZAy.ZAy().ZAy(str, list, z3, map, i7, str2);
    }

    public void ZAy(ys ysVar) {
        this.JEb = ysVar;
    }

    public void ZAy(long j) {
        this.GEA = j;
    }
}
