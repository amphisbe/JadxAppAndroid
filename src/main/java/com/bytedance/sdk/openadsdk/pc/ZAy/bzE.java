package com.bytedance.sdk.openadsdk.pc.ZAy;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class bzE {
    public static bzE ZAy = new bzE();
    private final Map<String, ZAy> JXf = new HashMap();
    private ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private volatile boolean f18657pc;

    public static class ZAy {
        private final int ZAy;
        private final int ed;

        public ZAy(int i7, int i9) {
            this.ZAy = (i7 < 0 || i7 > 5) ? 3 : i7;
            this.ed = i9 < 10 ? 30 : i9;
        }

        public int ZAy() {
            return this.ZAy;
        }

        public int ed() {
            return this.ed;
        }
    }

    private int JXf() {
        ZAy zAy = this.ed;
        if (zAy != null) {
            return zAy.ed();
        }
        return 30;
    }

    private int ed() {
        ZAy zAy = this.ed;
        if (zAy != null) {
            return zAy.ZAy();
        }
        return 3;
    }

    public void ZAy(ZAy zAy) {
        this.ed = zAy;
    }

    public void ZAy(String str, ZAy zAy) {
        if (TextUtils.isEmpty(str) || zAy == null) {
            return;
        }
        this.JXf.put(str, zAy);
    }

    public int ed(String str) {
        ZAy zAy = this.JXf.get(str);
        if (zAy == null) {
            return JXf();
        }
        return zAy.ed();
    }

    public int ZAy(String str) {
        if (!ZAy()) {
            return 4;
        }
        ZAy zAy = this.JXf.get(str);
        if (zAy == null) {
            return ed();
        }
        return zAy.ZAy();
    }

    public boolean ZAy() {
        return this.f18657pc;
    }

    public void ZAy(boolean z3) {
        this.f18657pc = z3;
    }
}
