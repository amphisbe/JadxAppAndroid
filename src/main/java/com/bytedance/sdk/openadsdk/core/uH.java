package com.bytedance.sdk.openadsdk.core;

import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class uH {
    private static uH ZAy;
    private com.bytedance.sdk.openadsdk.ZAy.pc.ed HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.ZAy.ys.ZAy f18594pc;
    private com.bytedance.sdk.openadsdk.ZAy.JXf.ed ys;
    private int ed = 0;
    private Map<Integer, com.bytedance.sdk.openadsdk.core.model.ZAy> JXf = new ConcurrentHashMap();
    private final Map<String, ZAy> qQ = new HashMap();

    public interface ZAy {
        void ZAy();
    }

    private uH() {
    }

    public static uH ZAy() {
        if (ZAy == null) {
            ZAy = new uH();
        }
        return ZAy;
    }

    public com.bytedance.sdk.openadsdk.ZAy.JXf.ed JXf() {
        return this.ys;
    }

    public com.bytedance.sdk.openadsdk.ZAy.ys.ZAy ed() {
        return this.f18594pc;
    }

    public com.bytedance.sdk.openadsdk.ZAy.pc.ed pc() {
        return this.HFI;
    }

    public void ys() {
        this.f18594pc = null;
        this.ys = null;
        this.HFI = null;
    }

    private static String pc(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (hjq == null) {
            return null;
        }
        String strUd = hjq.Ud();
        return TextUtils.isEmpty(strUd) ? String.valueOf(hjq.hashCode()) : strUd;
    }

    public void JXf(int i7) {
        this.JXf.remove(Integer.valueOf(i7));
    }

    public com.bytedance.sdk.openadsdk.core.model.ZAy ed(int i7) {
        return this.JXf.remove(Integer.valueOf(i7));
    }

    public void JXf(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        String strPc = pc(hjq);
        if (TextUtils.isEmpty(strPc)) {
            return;
        }
        this.qQ.remove(strPc);
    }

    public void ed(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        ZAy zAy;
        if (hjq == null) {
            return;
        }
        String strPc = pc(hjq);
        if (TextUtils.isEmpty(strPc) || (zAy = this.qQ.get(strPc)) == null) {
            return;
        }
        zAy.ZAy();
    }

    public com.bytedance.sdk.openadsdk.core.model.hjQ ZAy(int i7) {
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyRemove = this.JXf.remove(Integer.valueOf(i7));
        if (zAyRemove != null) {
            return zAyRemove.GEA();
        }
        return null;
    }

    public int ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.model.ZAy zAy = new com.bytedance.sdk.openadsdk.core.model.ZAy();
        zAy.ed(hjq);
        return ZAy(zAy);
    }

    public void ZAy(com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVar) {
        this.ys = edVar;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy) {
        this.f18594pc = zAy;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.ZAy.pc.ed edVar) {
        this.HFI = edVar;
    }

    public int ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        int i7 = this.ed + 1;
        this.ed = i7;
        this.JXf.put(Integer.valueOf(i7), zAy);
        return this.ed;
    }

    public static int ZAy(Intent intent) {
        if (intent != null) {
            return intent.getIntExtra("meta_index", -1);
        }
        return -1;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, ZAy zAy) {
        if (hjq == null || zAy == null) {
            return;
        }
        String strPc = pc(hjq);
        if (TextUtils.isEmpty(strPc)) {
            return;
        }
        this.qQ.put(strPc, zAy);
    }
}
