package com.bytedance.sdk.component.HFI.ZAy;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private boolean CjQ;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy HFI;
    private ys JEb;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy JXf;
    private int QgL;
    private long TH;
    private com.bytedance.sdk.component.HFI.ZAy.ZAy.ys ZAy;
    private boolean cMH;
    private com.bytedance.sdk.component.HFI.ZAy.ed.JXf ed;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy f18125pc;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy qQ;
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy ys;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.HFI.ZAy.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0073ZAy {
        private com.bytedance.sdk.component.HFI.ZAy.ZAy.ys CjQ;
        private boolean HFI;
        private boolean JEb;
        private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy JXf;
        private long QgL;
        private com.bytedance.sdk.component.HFI.ZAy.ed.JXf ZAy;
        private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy f18126pc;
        private ys qQ;
        private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy ys;
        private int cMH = 5000;
        private int par = 10;

        public C0073ZAy JXf(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
            this.f18126pc = zAy;
            return this;
        }

        public C0073ZAy ZAy(long j) {
            this.QgL = j;
            return this;
        }

        public C0073ZAy ed(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
            this.JXf = zAy;
            return this;
        }

        public C0073ZAy ZAy(com.bytedance.sdk.component.HFI.ZAy.ZAy.ys ysVar) {
            this.CjQ = ysVar;
            return this;
        }

        public C0073ZAy ed(int i7) {
            this.par = i7;
            return this;
        }

        public C0073ZAy ZAy(ys ysVar) {
            this.qQ = ysVar;
            return this;
        }

        public C0073ZAy ZAy(boolean z3) {
            this.HFI = z3;
            return this;
        }

        public C0073ZAy ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
            this.ed = zAy;
            return this;
        }

        public C0073ZAy ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.JXf jXf) {
            this.ZAy = jXf;
            return this;
        }

        public C0073ZAy ZAy(int i7) {
            this.cMH = i7;
            return this;
        }

        public ZAy ZAy() {
            ZAy zAy = new ZAy();
            zAy.ed = this.ZAy;
            zAy.JXf = this.ed;
            zAy.f18125pc = this.JXf;
            zAy.ys = this.f18126pc;
            zAy.HFI = this.ys;
            zAy.CjQ = this.HFI;
            zAy.JEb = this.qQ;
            zAy.ZAy = this.CjQ;
            zAy.cMH = this.JEb;
            zAy.QgL = this.par;
            zAy.par = this.cMH;
            zAy.TH = this.QgL;
            return zAy;
        }
    }

    public com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy CjQ() {
        return this.f18125pc;
    }

    public com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy HFI() {
        return this.qQ;
    }

    public com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy JEb() {
        return this.ys;
    }

    public int QgL() {
        return this.par;
    }

    public int TH() {
        return this.QgL;
    }

    public com.bytedance.sdk.component.HFI.ZAy.ed.JXf cMH() {
        return this.ed;
    }

    public boolean par() {
        return this.CjQ;
    }

    public com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy qQ() {
        return this.JXf;
    }

    public long ys() {
        return this.TH;
    }

    private ZAy() {
        this.par = 200;
        this.QgL = 10;
    }

    public boolean JXf() {
        return this.cMH;
    }

    public ys pc() {
        return this.JEb;
    }

    public com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy ed() {
        return this.HFI;
    }

    public com.bytedance.sdk.component.HFI.ZAy.ZAy.ys ZAy() {
        return this.ZAy;
    }
}
