package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.pc.ys.ed.GEA;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf {
    private ZAy.InterfaceC0117ZAy CjQ;
    private final com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy JXf;
    private final ZAy ZAy;
    private final hjQ ed;
    private long qQ;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18419pc = true;
    private long ys = 0;
    private boolean HFI = false;

    public static class ZAy implements com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy {
        private long CjQ;
        private CountDownTimer HFI;
        private long JEb;
        private final com.bytedance.sdk.openadsdk.pc.qQ JXf;
        private final long ZAy;
        private final com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private long f18420pc;
        private JXf.ZAy qQ;
        private int ys = 0;

        public ZAy(long j, com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy, com.bytedance.sdk.openadsdk.pc.qQ qQVar) {
            this.ZAy = j;
            this.ed = zAy;
            this.JXf = qQVar;
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
        public boolean CjQ() {
            return this.ys == 0;
        }

        public int GEA() {
            return 0;
        }

        public long JEb() {
            return this.JEb;
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
        public boolean JXf() {
            return false;
        }

        public long NJ() {
            return this.ZAy;
        }

        public void QgL() {
            this.ys = 2;
            this.f18420pc = this.CjQ;
            CountDownTimer countDownTimer = this.HFI;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.HFI = null;
            }
        }

        public void TH() {
            this.ys = 0;
            CountDownTimer countDownTimer = this.HFI;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.HFI = null;
            }
            if (this.qQ != null) {
                this.qQ = null;
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
        public boolean ZAy() {
            return false;
        }

        public long bzE() {
            return 0L;
        }

        public void cMH() {
            this.CjQ = 0L;
            par();
        }

        public void par() {
            if (this.ys == 1) {
                return;
            }
            this.ys = 1;
            final long jNJ = NJ();
            if (this.f18420pc >= jNJ) {
                this.f18420pc = 0L;
            }
            final long j = jNJ - this.f18420pc;
            CountDownTimer countDownTimer = new CountDownTimer(j, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.JXf.ZAy.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    if (ZAy.this.qQ != null) {
                        JXf.ZAy zAy = ZAy.this.qQ;
                        long j9 = jNJ;
                        zAy.ZAy(j9, j9);
                    }
                    ZAy.this.ys = 4;
                    ZAy.this.CjQ = jNJ;
                    ZAy.this.f18420pc = jNJ;
                    if (ZAy.this.qQ != null) {
                        ZAy.this.qQ.ZAy(ZAy.this.uLe(), 100);
                    }
                    GEA.ZAy zAy2 = new GEA.ZAy();
                    zAy2.ed(jNJ);
                    zAy2.pc(jNJ);
                    zAy2.JXf(ZAy.this.bzE());
                    zAy2.pc(ZAy.this.GEA());
                    zAy2.ZAy(ZAy.this.JEb());
                    com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ed(ZAy.this.ed, zAy2, ZAy.this.JXf);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j9) {
                    long j10 = (j - j9) + ZAy.this.f18420pc;
                    ZAy.this.CjQ = j10;
                    if (ZAy.this.qQ != null) {
                        ZAy.this.qQ.ZAy(j10, jNJ);
                    }
                }
            };
            this.HFI = countDownTimer;
            countDownTimer.start();
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
        public int pc() {
            return 0;
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
        public boolean qQ() {
            return this.ys == 2;
        }

        public long uLe() {
            return this.CjQ;
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
        public int ys() {
            return 0;
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
        public boolean HFI() {
            return this.ys == 1;
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy
        public boolean ed() {
            return this.ys == 4;
        }

        public void ed(long j) {
            this.f18420pc = j;
        }

        public void ZAy(long j) {
            this.JEb = j;
        }

        public void ZAy(JXf.ZAy zAy) {
            this.qQ = zAy;
        }
    }

    public JXf(hjQ hjq, com.bytedance.sdk.openadsdk.pc.qQ qQVar) {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.JXf.1
        };
        this.JXf = zAy;
        this.ed = hjq;
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = hjq.JA();
        long j = 10;
        long jHFI = edVarJA != null ? (long) edVarJA.HFI() : 10L;
        if (jHFI <= 0) {
            edVarJA.ZAy(10.0d);
        } else {
            j = jHFI;
        }
        this.ZAy = new ZAy(j * 1000, zAy, qQVar);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public int CjQ() {
        return 0;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean GEA() {
        return false;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public long HFI() {
        return this.ZAy.uLe();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public long JEb() {
        return this.ZAy.NJ();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void JXf() {
        this.ZAy.par();
        GEA.ZAy zAy = new GEA.ZAy();
        zAy.ed(HFI());
        zAy.pc(JEb());
        zAy.JXf(qQ());
        com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ed(this.JXf, zAy);
        ZAy.InterfaceC0117ZAy interfaceC0117ZAy = this.CjQ;
        if (interfaceC0117ZAy != null) {
            interfaceC0117ZAy.ZAy(1);
        }
    }

    public long NJ() {
        return this.qQ;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed QgL() {
        return null;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean TH() {
        return this.ZAy.ed();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean ZAy(float f5) {
        return false;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean bzE() {
        return false;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public int cMH() {
        return com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(this.ZAy.CjQ, this.ZAy.ZAy);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ed() {
        this.ZAy.QgL();
        GEA.ZAy zAy = new GEA.ZAy();
        zAy.ed(HFI());
        zAy.pc(JEb());
        zAy.JXf(qQ());
        zAy.ZAy(NJ());
        com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(this.JXf, zAy);
        ZAy.InterfaceC0117ZAy interfaceC0117ZAy = this.CjQ;
        if (interfaceC0117ZAy != null) {
            interfaceC0117ZAy.ZAy(2);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy par() {
        return this.ZAy;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void pc() {
        this.ZAy.TH();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public long qQ() {
        return 0L;
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy uLe() {
        return this.JXf;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ys() {
        pc();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ZAy(long j) {
        this.qQ = j;
        ZAy zAy = this.ZAy;
        if (zAy != null) {
            zAy.ZAy(j);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ZAy(boolean z3, int i7) {
        pc();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        this.HFI = jXf.par();
        if (jXf.cMH() > 0) {
            this.ZAy.ed(jXf.cMH());
        }
        jXf.ed(com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("player_force_raw_url", 0) == 1);
        com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(this.ed, this.JXf, jXf);
        this.ZAy.par();
        ZAy.InterfaceC0117ZAy interfaceC0117ZAy = this.CjQ;
        if (interfaceC0117ZAy != null) {
            interfaceC0117ZAy.ZAy(1);
        }
        return true;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ZAy(boolean z3, String str) {
        this.HFI = z3;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ZAy(JXf.ZAy zAy) {
        this.ZAy.ZAy(zAy);
    }

    public void ZAy(ZAy.InterfaceC0117ZAy interfaceC0117ZAy) {
        this.CjQ = interfaceC0117ZAy;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ZAy() {
        this.ZAy.cMH();
    }
}
