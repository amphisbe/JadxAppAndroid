package com.bytedance.sdk.openadsdk.pc.ys.ed;

import com.bytedance.sdk.openadsdk.core.model.hjQ;

/* JADX INFO: loaded from: classes2.dex */
public class GEA {
    private int JXf;
    private long ZAy;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf f18666pc;
    private hjQ ys;

    public static class ZAy {
        private int CjQ;
        private int HFI;
        private int JEb;
        private com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy QgL;
        private int cMH;
        private int qQ;
        private long ZAy = 0;
        private long ed = 0;
        private long JXf = 0;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private long f18667pc = 0;
        private boolean ys = false;
        private boolean par = false;

        private void bzE() {
            long j = this.JXf;
            if (j > 0) {
                long j9 = this.ZAy;
                if (j9 > j) {
                    long j10 = j9 % j;
                    this.ZAy = j10;
                    if (j10 == 0) {
                        this.ZAy = j;
                    }
                }
            }
        }

        public int CjQ() {
            return this.CjQ;
        }

        public int HFI() {
            return this.qQ;
        }

        public int JEb() {
            return this.JEb;
        }

        public long JXf() {
            return this.ed;
        }

        public boolean QgL() {
            return this.ys;
        }

        public com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy TH() {
            return this.QgL;
        }

        public long ZAy() {
            return this.f18667pc;
        }

        public int cMH() {
            return this.cMH;
        }

        public long ed() {
            return this.ZAy;
        }

        public boolean par() {
            return this.par;
        }

        public long pc() {
            return this.JXf;
        }

        public int qQ() {
            long j = this.JXf;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.ZAy * 100) / j), 100);
        }

        public int ys() {
            return this.HFI;
        }

        public void JXf(long j) {
            this.ed = j;
        }

        public void ZAy(long j) {
            this.f18667pc = j;
        }

        public void ed(long j) {
            this.ZAy = j;
            bzE();
        }

        public void pc(long j) {
            this.JXf = j;
            bzE();
        }

        public void JXf(int i7) {
            this.CjQ = i7;
        }

        public void ZAy(int i7) {
            this.HFI = i7;
        }

        public void ZAy(boolean z3) {
            this.ys = z3;
        }

        public void ed(int i7) {
            this.qQ = i7;
        }

        public void pc(int i7) {
            this.cMH = i7;
        }

        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy zAy) {
            this.QgL = zAy;
        }
    }

    public GEA(long j, String str, int i7, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, hjQ hjq) {
        this.ZAy = j;
        this.ed = str;
        this.JXf = i7;
        this.f18666pc = jXf;
        this.ys = hjq;
    }

    public int JXf() {
        return this.JXf;
    }

    public long ZAy() {
        return this.ZAy;
    }

    public String ed() {
        return this.ed;
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf pc() {
        return this.f18666pc;
    }

    public hjQ ys() {
        return this.ys;
    }
}
