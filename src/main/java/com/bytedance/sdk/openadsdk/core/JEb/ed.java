package com.bytedance.sdk.openadsdk.core.JEb;

import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static com.bytedance.sdk.openadsdk.core.JEb.ZAy ZAy;
    private String ed;

    public static class ZAy {
        private static final ed ZAy = new ed();
    }

    public long HFI() {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy = ZAy;
        if (zAy != null) {
            return zAy.HFI();
        }
        return 0L;
    }

    public boolean JXf() {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy = ZAy;
        if (zAy == null) {
            return false;
        }
        return zAy.ed();
    }

    public void ZAy(String str) {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy;
        if (TextUtils.isEmpty(str) || (zAy = ZAy) == null) {
            return;
        }
        zAy.ZAy(str);
    }

    public void ed(String str) {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy;
        if (TextUtils.isEmpty(str) || (zAy = ZAy) == null) {
            return;
        }
        zAy.ed(str);
    }

    public String pc() {
        String strPc;
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy = ZAy;
        return (zAy == null || (strPc = zAy.pc()) == null) ? "" : strPc;
    }

    public int qQ() {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy = ZAy;
        if (zAy != null) {
            return zAy.qQ();
        }
        return 1;
    }

    public String ys() {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy = ZAy;
        return zAy != null ? zAy.ys() : "";
    }

    private ed() {
        this.ed = null;
        ZAy = new com.bytedance.sdk.openadsdk.core.JEb.ZAy();
    }

    public static ed ed() {
        return ZAy.ZAy;
    }

    public void ZAy(Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy = ZAy;
        if (zAy != null) {
            zAy.ZAy(map);
        }
    }

    public void ZAy() {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy = ZAy;
        if (zAy != null) {
            zAy.JXf();
        }
    }

    public void ZAy(String str, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy = ZAy;
        if (zAy != null) {
            zAy.ZAy(str, map);
        }
    }

    public Map<String, String> ZAy(String str, byte[] bArr) {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy = ZAy;
        if (zAy != null) {
            return zAy.ZAy(str, bArr);
        }
        return new HashMap();
    }

    public void ZAy(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.JEb.ZAy zAy = ZAy;
        if (zAy != null) {
            zAy.ZAy(motionEvent);
        }
    }
}
