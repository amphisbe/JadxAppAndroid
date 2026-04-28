package com.bytedance.sdk.component.ys.pc.JXf;

import android.content.Context;
import com.bytedance.sdk.component.ys.QgL;
import com.bytedance.sdk.component.ys.TH;
import com.bytedance.sdk.component.ys.VN;
import com.bytedance.sdk.component.ys.YF;
import com.bytedance.sdk.component.ys.nZD;
import com.bytedance.sdk.component.ys.uLe;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class ys implements TH {
    private VN CjQ;
    private com.bytedance.sdk.component.ys.JXf HFI;
    private nZD JEb;
    private com.bytedance.sdk.component.ys.pc JXf;
    private QgL ZAy;
    private boolean cMH;
    private ExecutorService ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private uLe f18285pc;
    private com.bytedance.sdk.component.ys.ed qQ;
    private YF ys;

    public static class ZAy {
        private VN CjQ;
        private com.bytedance.sdk.component.ys.JXf HFI;
        private nZD JEb;
        private com.bytedance.sdk.component.ys.pc JXf;
        private QgL ZAy;
        private boolean cMH;
        private ExecutorService ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private uLe f18286pc;
        private com.bytedance.sdk.component.ys.ed qQ;
        private YF ys;

        public ZAy ZAy(com.bytedance.sdk.component.ys.ed edVar) {
            this.qQ = edVar;
            return this;
        }

        public ZAy ZAy(nZD nzd) {
            this.JEb = nzd;
            return this;
        }

        public ZAy ZAy(VN vn) {
            this.CjQ = vn;
            return this;
        }

        public ZAy ZAy(com.bytedance.sdk.component.ys.pc pcVar) {
            this.JXf = pcVar;
            return this;
        }

        public ZAy ZAy(boolean z3) {
            this.cMH = z3;
            return this;
        }

        public ys ZAy() {
            return new ys(this);
        }
    }

    @Override // com.bytedance.sdk.component.ys.TH
    public com.bytedance.sdk.component.ys.ed CjQ() {
        return this.qQ;
    }

    @Override // com.bytedance.sdk.component.ys.TH
    public YF HFI() {
        return this.ys;
    }

    @Override // com.bytedance.sdk.component.ys.TH
    public nZD JEb() {
        return this.JEb;
    }

    @Override // com.bytedance.sdk.component.ys.TH
    public VN JXf() {
        return this.CjQ;
    }

    @Override // com.bytedance.sdk.component.ys.TH
    public QgL ZAy() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.ys.TH
    public boolean cMH() {
        return this.cMH;
    }

    @Override // com.bytedance.sdk.component.ys.TH
    public ExecutorService ed() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.ys.TH
    public com.bytedance.sdk.component.ys.pc pc() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.component.ys.TH
    public com.bytedance.sdk.component.ys.JXf qQ() {
        return this.HFI;
    }

    @Override // com.bytedance.sdk.component.ys.TH
    public uLe ys() {
        return this.f18285pc;
    }

    private ys(ZAy zAy) {
        this.ZAy = zAy.ZAy;
        this.ed = zAy.ed;
        this.JXf = zAy.JXf;
        this.f18285pc = zAy.f18286pc;
        this.ys = zAy.ys;
        this.HFI = zAy.HFI;
        this.qQ = zAy.qQ;
        this.CjQ = zAy.CjQ;
        this.JEb = zAy.JEb;
        this.cMH = zAy.cMH;
    }

    public static ys ZAy(Context context) {
        return new ZAy().ZAy();
    }
}
