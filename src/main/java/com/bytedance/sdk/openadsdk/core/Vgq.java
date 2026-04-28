package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class Vgq {
    public static ConcurrentHashMap<Integer, Vgq> ZAy = new ConcurrentHashMap<>();
    private String HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18502pc;
    private int ys;
    private String ed = "";
    private String JXf = "";

    private void HFI() {
        this.ed = "";
        this.JXf = "";
        this.f18502pc = 0;
        this.ys = 0;
    }

    public String JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.HFI;
    }

    public String ed() {
        return this.ed;
    }

    public int pc() {
        return this.f18502pc;
    }

    public int ys() {
        return this.ys;
    }

    public static void JXf(int i7) {
        Vgq vgq;
        if (i7 == 0) {
            return;
        }
        if (ZAy == null) {
            ZAy = new ConcurrentHashMap<>();
        }
        if (!ZAy.containsKey(Integer.valueOf(i7)) || (vgq = ZAy.get(Integer.valueOf(i7))) == null) {
            return;
        }
        vgq.ed(1);
    }

    public void ZAy(int i7) {
        this.f18502pc = i7;
    }

    public void ed(int i7) {
        this.ys = i7;
    }

    public static void ed(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (hjq == null || TextUtils.isEmpty(hjq.ae())) {
            return;
        }
        int iMwh = hjq.mwh();
        Integer numValueOf = Integer.valueOf(iMwh);
        if (iMwh == 0) {
            return;
        }
        if (ZAy == null) {
            ZAy = new ConcurrentHashMap<>();
        }
        Vgq vgq = ZAy.containsKey(numValueOf) ? ZAy.get(numValueOf) : null;
        if (vgq == null) {
            vgq = new Vgq();
        }
        String strUd = hjq.Ud();
        if (TextUtils.isEmpty(strUd) || !strUd.equals(vgq.ZAy())) {
            vgq.HFI();
            vgq.ZAy(hjq);
            ZAy.put(numValueOf, vgq);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (hjq != null) {
            String strUd = hjq.Ud();
            if (!TextUtils.isEmpty(strUd)) {
                this.HFI = strUd;
            }
            String strQOE = hjq.qOE();
            if (TextUtils.isEmpty(strQOE) && hjq.EuA()) {
                strQOE = hjq.RaE().JEb();
            }
            if (!TextUtils.isEmpty(strQOE)) {
                String[] strArrSplit = strQOE.split("/");
                if (strArrSplit.length >= 3) {
                    this.ed = strArrSplit[2];
                }
            }
            if (hjq.VR() == null || TextUtils.isEmpty(hjq.VR().JXf())) {
                return;
            }
            this.JXf = hjq.VR().JXf();
        }
    }

    public static void JXf(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        Vgq vgq;
        if (hjq == null) {
            return;
        }
        int iMwh = hjq.mwh();
        Integer numValueOf = Integer.valueOf(iMwh);
        if (iMwh == 0) {
            return;
        }
        if (ZAy == null) {
            ZAy = new ConcurrentHashMap<>();
        }
        if (!ZAy.containsKey(numValueOf) || (vgq = ZAy.get(numValueOf)) == null) {
            return;
        }
        vgq.ZAy(1);
    }
}
