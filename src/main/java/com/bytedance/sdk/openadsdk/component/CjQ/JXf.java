package com.bytedance.sdk.openadsdk.component.CjQ;

import Z1.a;
import android.content.Context;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.ed.ZAy;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.pc.ys.ed.GEA;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements ZAy.InterfaceC0128ZAy {
    private hjQ JXf;
    private Context ZAy;
    private FrameLayout ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ed f18395pc;
    private boolean ys = false;

    public JXf(Context context) {
        this.ZAy = context.getApplicationContext();
    }

    public void CjQ() {
        try {
            if (ys()) {
                this.f18395pc.ed();
            }
        } catch (Throwable th) {
            VN.JXf("TTAppOpenVideoManager", "open_ad", a.n(new StringBuilder("AppOpenVideoManager onPause throw Exception :"), th));
        }
    }

    public long GEA() {
        ed edVar = this.f18395pc;
        if (edVar == null) {
            return 0L;
        }
        return this.f18395pc.qQ() + edVar.JEb();
    }

    public boolean HFI() {
        ed edVar = this.f18395pc;
        return (edVar == null || edVar.par() == null || !this.f18395pc.par().qQ()) ? false : true;
    }

    public void JEb() {
        try {
            if (HFI()) {
                par();
            }
        } catch (Throwable th) {
            VN.JXf("TTAppOpenVideoManager", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public boolean JXf() {
        return this.ys;
    }

    public void QgL() {
        ed edVar = this.f18395pc;
        if (edVar == null) {
            return;
        }
        this.ZAy = null;
        edVar.pc();
        this.f18395pc = null;
    }

    public long TH() {
        ed edVar = this.f18395pc;
        if (edVar != null) {
            return edVar.HFI();
        }
        return 0L;
    }

    public void ZAy(FrameLayout frameLayout, hjQ hjq) {
        this.ed = frameLayout;
        this.JXf = hjq;
        this.f18395pc = new ed(this.ZAy, frameLayout, hjq);
    }

    public long bzE() {
        ed edVar = this.f18395pc;
        if (edVar != null) {
            return edVar.qQ();
        }
        return 0L;
    }

    public void cMH() {
        ed edVar = this.f18395pc;
        if (edVar == null) {
            return;
        }
        edVar.pc();
        this.f18395pc = null;
    }

    public ed ed() {
        return this.f18395pc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy.InterfaceC0128ZAy
    public long getVideoProgress() {
        return TH();
    }

    public void par() {
        ed edVar = this.f18395pc;
        if (edVar != null) {
            edVar.JXf();
        }
    }

    public boolean pc() {
        ed edVar = this.f18395pc;
        return (edVar == null || edVar.par() == null || !this.f18395pc.par().ed()) ? false : true;
    }

    public boolean qQ() {
        ed edVar = this.f18395pc;
        return edVar != null && edVar.bzE();
    }

    public boolean ys() {
        ed edVar = this.f18395pc;
        return (edVar == null || edVar.par() == null || !this.f18395pc.par().HFI()) ? false : true;
    }

    public boolean ZAy() {
        com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(0).ed(), this.JXf);
        edVarZAy.ed(this.JXf.dsM());
        edVarZAy.ed(this.ed.getWidth());
        edVarZAy.JXf(this.ed.getHeight());
        edVarZAy.JXf(this.JXf.ae());
        edVarZAy.ZAy(0L);
        edVarZAy.ZAy(true);
        return this.f18395pc.ZAy(edVarZAy);
    }

    public void ZAy(boolean z3) {
        this.ys = z3;
    }

    public void ZAy(JXf.ZAy zAy) {
        ed edVar = this.f18395pc;
        if (edVar != null) {
            edVar.ZAy(zAy);
        }
    }

    public boolean ZAy(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.ZAy zAy, hjQ hjq) {
        ZAy(frameLayout, hjq);
        ZAy(zAy);
        try {
            return ZAy();
        } catch (Throwable th) {
            VN.JXf("TTAppOpenVideoManager", "open_ad", a.n(new StringBuilder("ttAppOpenAd playVideo error: "), th));
            return false;
        }
    }

    public boolean ZAy(float f5) {
        try {
            ed edVar = this.f18395pc;
            if (edVar != null) {
                return edVar.ZAy(f5);
            }
            return false;
        } catch (Throwable th) {
            VN.JXf("TTAppOpenVideoManager", "open_ad", a.n(new StringBuilder("setPlaybackSpeed error: "), th));
            return false;
        }
    }

    public void ZAy(int i7) {
        if (this.f18395pc != null) {
            GEA.ZAy zAy = new GEA.ZAy();
            zAy.ed(TH());
            zAy.pc(GEA());
            zAy.JXf(bzE());
            zAy.JXf(i7);
            zAy.pc(this.f18395pc.CjQ());
            zAy.ZAy(this.f18395pc.uLe());
            this.f18395pc.ZAy(zAy);
        }
    }
}
