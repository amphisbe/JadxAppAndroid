package com.bytedance.sdk.component.ZAy;

import android.text.TextUtils;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes.dex */
public class NJ {
    public final String CjQ;
    public final String HFI;
    public final String JXf;
    public final int ZAy;
    public final String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public final String f18150pc;
    public final String qQ;
    public final String ys;

    public static final class ZAy {
        private String HFI;
        private String JXf;
        private String ZAy;
        private String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private String f18151pc;
        private String qQ;
        private String ys;

        private ZAy() {
        }

        public ZAy HFI(String str) {
            this.HFI = str;
            return this;
        }

        public ZAy JXf(String str) {
            this.JXf = str;
            return this;
        }

        public ZAy ZAy(String str) {
            this.ZAy = str;
            return this;
        }

        public ZAy ed(String str) {
            this.ed = str;
            return this;
        }

        public ZAy pc(String str) {
            this.f18151pc = str;
            return this;
        }

        public ZAy qQ(String str) {
            this.qQ = str;
            return this;
        }

        public ZAy ys(String str) {
            this.ys = str;
            return this;
        }

        public NJ ZAy() {
            return new NJ(this);
        }
    }

    public static ZAy ZAy() {
        return new ZAy();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("methodName: ");
        sb2.append(this.f18150pc);
        sb2.append(", params: ");
        sb2.append(this.ys);
        sb2.append(", callbackId: ");
        sb2.append(this.HFI);
        sb2.append(", type: ");
        sb2.append(this.JXf);
        sb2.append(", version: ");
        return e.i(sb2, this.ed, ", ");
    }

    private NJ(String str, int i7) {
        this.ed = null;
        this.JXf = null;
        this.f18150pc = null;
        this.ys = null;
        this.HFI = str;
        this.qQ = null;
        this.ZAy = i7;
        this.CjQ = null;
    }

    public static NJ ZAy(String str, int i7) {
        return new NJ(str, i7);
    }

    public static boolean ZAy(NJ nj) {
        return nj == null || nj.ZAy != 1 || TextUtils.isEmpty(nj.f18150pc) || TextUtils.isEmpty(nj.ys);
    }

    private NJ(ZAy zAy) {
        this.ed = zAy.ZAy;
        this.JXf = zAy.ed;
        this.f18150pc = zAy.JXf;
        this.ys = zAy.f18151pc;
        this.HFI = zAy.ys;
        this.qQ = zAy.HFI;
        this.ZAy = 1;
        this.CjQ = zAy.qQ;
    }
}
