package com.bytedance.adsdk.ed.HFI;

import android.view.Choreographer;
import com.bytedance.adsdk.ed.qQ;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ZAy implements Choreographer.FrameCallback {
    private qQ cMH;
    private float ed = 1.0f;
    private boolean JXf = false;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f17130pc = 0;
    private float ys = 0.0f;
    private float HFI = 0.0f;
    private int qQ = 0;
    private float CjQ = -2.14748365E9f;
    private float JEb = 2.14748365E9f;
    protected boolean ZAy = false;
    private boolean par = false;

    private boolean VN() {
        return cMH() < 0.0f;
    }

    private float blP() {
        qQ qQVar = this.cMH;
        if (qQVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / qQVar.QgL()) / Math.abs(this.ed);
    }

    private void nZD() {
        if (this.cMH == null) {
            return;
        }
        float f5 = this.HFI;
        if (f5 < this.CjQ || f5 > this.JEb) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.CjQ), Float.valueOf(this.JEb), Float.valueOf(this.HFI)));
        }
    }

    public void CjQ() {
        this.cMH = null;
        this.CjQ = -2.14748365E9f;
        this.JEb = 2.14748365E9f;
    }

    public float GEA() {
        qQ qQVar = this.cMH;
        if (qQVar == null) {
            return 0.0f;
        }
        float f5 = this.CjQ;
        return f5 == -2.14748365E9f ? qQVar.HFI() : f5;
    }

    public float HFI() {
        qQ qQVar = this.cMH;
        if (qQVar == null) {
            return 0.0f;
        }
        return (this.HFI - qQVar.HFI()) / (this.cMH.qQ() - this.cMH.HFI());
    }

    public void JEb() {
        JXf(-cMH());
    }

    public void JXf(boolean z3) {
        this.par = z3;
    }

    public float NJ() {
        qQ qQVar = this.cMH;
        if (qQVar == null) {
            return 0.0f;
        }
        float f5 = this.JEb;
        return f5 == 2.14748365E9f ? qQVar.qQ() : f5;
    }

    public void QgL() {
        YF();
        ed(VN());
    }

    public void TH() {
        YF();
        pc();
    }

    public void YF() {
        pc(true);
    }

    public void ZAy(qQ qQVar) {
        boolean z3 = this.cMH == null;
        this.cMH = qQVar;
        if (z3) {
            ZAy(Math.max(this.CjQ, qQVar.HFI()), Math.min(this.JEb, qQVar.qQ()));
        } else {
            ZAy((int) qQVar.HFI(), (int) qQVar.qQ());
        }
        float f5 = this.HFI;
        this.HFI = 0.0f;
        this.ys = 0.0f;
        ZAy((int) f5);
        JXf();
    }

    public void bzE() {
        this.ZAy = true;
        uLe();
        this.f17130pc = 0L;
        if (VN() && qQ() == GEA()) {
            ZAy(NJ());
        } else if (!VN() && qQ() == NJ()) {
            ZAy(GEA());
        }
        ys();
    }

    public float cMH() {
        return this.ed;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        ed();
        YF();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        uLe();
        if (this.cMH == null || !isRunning()) {
            return;
        }
        com.bytedance.adsdk.ed.ys.ZAy("LottieValueAnimator#doFrame");
        float fBlP = (this.f17130pc != 0 ? j - r1 : 0L) / blP();
        float f5 = this.ys;
        if (VN()) {
            fBlP = -fBlP;
        }
        float f10 = f5 + fBlP;
        boolean zJXf = ys.JXf(f10, GEA(), NJ());
        float f11 = this.ys;
        float fEd = ys.ed(f10, GEA(), NJ());
        this.ys = fEd;
        if (this.par) {
            fEd = (float) Math.floor(fEd);
        }
        this.HFI = fEd;
        this.f17130pc = j;
        if (!this.par || this.ys != f11) {
            JXf();
        }
        if (!zJXf) {
            if (getRepeatCount() == -1 || this.qQ < getRepeatCount()) {
                ZAy();
                this.qQ++;
                if (getRepeatMode() == 2) {
                    this.JXf = !this.JXf;
                    JEb();
                } else {
                    float fNJ = VN() ? NJ() : GEA();
                    this.ys = fNJ;
                    this.HFI = fNJ;
                }
                this.f17130pc = j;
            } else {
                float fGEA = this.ed < 0.0f ? GEA() : NJ();
                this.ys = fGEA;
                this.HFI = fGEA;
                YF();
                ed(VN());
            }
        }
        nZD();
        com.bytedance.adsdk.ed.ys.ed("LottieValueAnimator#doFrame");
    }

    public void ed(float f5) {
        ZAy(this.CjQ, f5);
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fGEA;
        float fNJ;
        float fGEA2;
        if (this.cMH == null) {
            return 0.0f;
        }
        if (VN()) {
            fGEA = NJ() - this.HFI;
            fNJ = NJ();
            fGEA2 = GEA();
        } else {
            fGEA = this.HFI - GEA();
            fNJ = NJ();
            fGEA2 = GEA();
        }
        return fGEA / (fNJ - fGEA2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(HFI());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        qQ qQVar = this.cMH;
        if (qQVar == null) {
            return 0L;
        }
        return (long) qQVar.ys();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.ZAy;
    }

    public void par() {
        this.ZAy = true;
        ZAy(VN());
        ZAy((int) (VN() ? NJ() : GEA()));
        this.f17130pc = 0L;
        this.qQ = 0;
        uLe();
    }

    public void pc(boolean z3) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z3) {
            this.ZAy = false;
        }
    }

    public float qQ() {
        return this.HFI;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i7) {
        super.setRepeatMode(i7);
        if (i7 == 2 || !this.JXf) {
            return;
        }
        this.JXf = false;
        JEb();
    }

    public void uLe() {
        if (isRunning()) {
            pc(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public void JXf(float f5) {
        this.ed = f5;
    }

    @Override // com.bytedance.adsdk.ed.HFI.ZAy
    public void ed() {
        super.ed();
        ed(VN());
    }

    public void ZAy(float f5) {
        if (this.ys == f5) {
            return;
        }
        float fEd = ys.ed(f5, GEA(), NJ());
        this.ys = fEd;
        if (this.par) {
            fEd = (float) Math.floor(fEd);
        }
        this.HFI = fEd;
        this.f17130pc = 0L;
        JXf();
    }

    public void ZAy(int i7) {
        ZAy(i7, (int) this.JEb);
    }

    public void ZAy(float f5, float f10) {
        if (f5 <= f10) {
            qQ qQVar = this.cMH;
            float fHFI = qQVar == null ? -3.4028235E38f : qQVar.HFI();
            qQ qQVar2 = this.cMH;
            float fQQ = qQVar2 == null ? Float.MAX_VALUE : qQVar2.qQ();
            float fEd = ys.ed(f5, fHFI, fQQ);
            float fEd2 = ys.ed(f10, fHFI, fQQ);
            if (fEd == this.CjQ && fEd2 == this.JEb) {
                return;
            }
            this.CjQ = fEd;
            this.JEb = fEd2;
            ZAy((int) ys.ed(this.HFI, fEd, fEd2));
            return;
        }
        throw new IllegalArgumentException("minFrame (" + f5 + ") must be <= maxFrame (" + f10 + ")");
    }
}
