package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class bzE {
    private volatile long CjQ;
    private volatile long HFI;
    private String JEb;
    private FrameLayout JXf;
    private com.bytedance.adsdk.ugeno.ed.JXf TH;
    final hjQ ZAy;
    private com.bytedance.adsdk.ugeno.ed.JXf bzE;
    private final ZAy ed;
    private volatile long qQ;
    private boolean uLe;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final AtomicBoolean f18438pc = new AtomicBoolean(false);
    private final AtomicBoolean ys = new AtomicBoolean(false);
    private final AtomicBoolean cMH = new AtomicBoolean(false);
    private long par = 0;
    private long QgL = 0;
    private String GEA = null;
    private boolean NJ = false;

    public bzE(ZAy zAy) {
        this.ed = zAy;
        this.ZAy = zAy.ed;
        this.JEb = zAy.ys;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bzE() {
        com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy zAyLU;
        hjQ hjq = this.ZAy;
        if (hjq == null || (zAyLU = hjq.lU()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.cMH.pc.ed edVar = new com.bytedance.sdk.openadsdk.core.cMH.pc.ed(this.ed.DZJ, this.ZAy, zAyLU, this.JEb, new com.bytedance.sdk.openadsdk.core.cMH.qQ.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.bzE.3
            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.ed
            public void ZAy() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf
            public void ed(String str) {
                bzE bze = bzE.this;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(bze.ZAy, true, bze.JEb, "success", SystemClock.elapsedRealtime() - bzE.this.QgL, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf
            public void ZAy(String str) {
                bzE.this.QgL = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf
            public void ZAy(int i7, String str, String str2) {
                bzE.this.ys.set(false);
                bzE bze = bzE.this;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(bze.ZAy, true, bze.JEb, "fail", SystemClock.elapsedRealtime() - bzE.this.QgL, str2, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, i7, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.ed
            public void ZAy(int i7, String str) {
                bzE.this.ys.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.ed
            public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf<View> jXf) {
                bzE.this.bzE = jXf;
                bzE.this.ys.set(true);
            }
        });
        edVar.ZAy(new com.bytedance.sdk.openadsdk.core.cMH.qQ.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.bzE.4
            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.ZAy
            public String ZAy() {
                return "overlay";
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.ZAy
            public void ed() {
                bzE.this.NJ = true;
                bzE.this.ed.OB.cMH().performClick();
            }
        });
        edVar.ZAy();
        edVar.ZAy(this.ed.OB.cMH());
    }

    public boolean QgL() {
        return this.f18438pc.get();
    }

    public boolean TH() {
        return this.ys.get();
    }

    public void cMH() {
        com.bytedance.sdk.openadsdk.pc.JXf.JXf(this.ZAy, this.JEb);
    }

    public void par() {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(SystemClock.elapsedRealtime() - this.CjQ, this.ZAy, this.JEb);
    }

    public void CjQ() {
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.bzE;
        if (jXf != null) {
            this.JXf.addView(jXf.par(), new FrameLayout.LayoutParams(this.bzE.Dvk(), this.bzE.OB()));
        }
    }

    public void HFI() {
        this.CjQ = SystemClock.elapsedRealtime();
    }

    public void JEb() {
        if (this.CjQ <= 0 || this.qQ <= 0 || this.cMH.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.qQ - this.CjQ, this.ZAy, this.JEb, this.GEA);
    }

    public boolean pc() {
        return this.NJ;
    }

    public void qQ() {
        cMH();
        JEb();
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.TH;
        if (jXf != null) {
            this.JXf.addView(jXf.par(), new FrameLayout.LayoutParams(this.TH.Dvk(), this.TH.OB()));
        }
    }

    public void ys() {
        this.HFI = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.ZAy, this.JEb);
    }

    public void JXf() {
        com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy zAyZtl;
        hjQ hjq = this.ZAy;
        if (hjq == null || (zAyZtl = hjq.Ztl()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.cMH.pc.ed edVar = new com.bytedance.sdk.openadsdk.core.cMH.pc.ed(this.ed.DZJ, this.ZAy, zAyZtl, this.JEb, new com.bytedance.sdk.openadsdk.core.cMH.qQ.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.bzE.1
            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf
            public void ZAy(String str) {
                bzE.this.par = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf
            public void ed(String str) {
                bzE.this.GEA = str;
                bzE bze = bzE.this;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(bze.ZAy, false, bze.JEb, "success", SystemClock.elapsedRealtime() - bzE.this.par, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.JXf
            public void ZAy(int i7, String str, String str2) {
                bzE.this.GEA = str2;
                bzE.this.f18438pc.set(false);
                bzE bze = bzE.this;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(bze.ZAy, false, bze.JEb, "fail", SystemClock.elapsedRealtime() - bzE.this.par, str2, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, i7, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.ed
            public void ZAy() {
                bzE.this.ys();
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.ed
            public void ZAy(int i7, String str) {
                bzE.this.f18438pc.set(false);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                bzE bze = bzE.this;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(bze.ZAy, bze.JEb, jElapsedRealtime - bzE.this.HFI, i7, str, (String) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.ed
            public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf<View> jXf) {
                bzE.this.TH = jXf;
                bzE.this.f18438pc.set(true);
                bzE.this.qQ = SystemClock.elapsedRealtime();
                if (bzE.this.ed.ms.Vgq()) {
                    View viewCMH = bzE.this.ed.OB.cMH();
                    if (viewCMH instanceof com.bytedance.sdk.openadsdk.core.ys.pc) {
                        ((com.bytedance.sdk.openadsdk.core.ys.pc) viewCMH).setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(bzE.this.ed.bE, "tt_skip_btn"));
                    }
                }
                bzE.this.bzE();
                bzE.this.JEb();
                bzE bze = bzE.this;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(bze.ZAy, bze.JEb, bzE.this.qQ - bzE.this.HFI);
            }
        });
        if (this.ZAy.lU() != null) {
            edVar.ZAy(new com.bytedance.sdk.openadsdk.core.cMH.qQ.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.bzE.2
                @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.ZAy
                public String ZAy() {
                    return "normal";
                }

                @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.ZAy
                public void ed() {
                }
            });
        }
        edVar.ZAy();
        edVar.ZAy(this.ed.OB.cMH());
    }

    public void ed() {
        this.JXf = (FrameLayout) this.ed.pOH.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.GEA);
    }

    public void ZAy() {
        if (this.uLe) {
            return;
        }
        this.uLe = true;
        ed();
    }

    public void ZAy(int i7) {
        DZJ.ZAy((View) this.JXf, i7);
    }
}
