package com.bytedance.sdk.openadsdk.component.JEb;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.adexpress.ed.TH;
import com.bytedance.sdk.component.adexpress.ed.bzE;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.CjQ.GEA;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.CjQ.ycf;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed extends VN {
    private com.bytedance.sdk.openadsdk.component.CjQ.JXf CjQ;
    private final com.bytedance.sdk.openadsdk.component.HFI.ed HFI;
    int JXf;
    private FrameLayout RMZ;
    boolean ZAy;
    boolean ed;
    private JXf.ZAy gp;
    private com.bytedance.sdk.openadsdk.component.HFI.ZAy lU;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    float f18405pc;
    private final com.bytedance.sdk.openadsdk.component.CjQ.ZAy qQ;
    private final com.bytedance.sdk.openadsdk.component.ZAy ys;

    public ed(Context context, hjQ hjq, AdSlot adSlot, String str, com.bytedance.sdk.openadsdk.component.ZAy zAy, com.bytedance.sdk.openadsdk.component.HFI.ed edVar, com.bytedance.sdk.openadsdk.component.CjQ.ZAy zAy2) {
        super(context, hjq, adSlot, str, true, true);
        this.ZAy = true;
        this.ed = false;
        this.JXf = 0;
        this.f18405pc = 1.0f;
        this.ys = zAy;
        this.HFI = edVar;
        this.qQ = zAy2;
        if (hjq == null || hjq.lB() == null) {
            return;
        }
        this.JXf = hjq.lB().ed();
        this.f18405pc = hjq.lB().ZAy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf(bzE bze) {
        if (bze == null) {
            return;
        }
        if (bze.ZAy() != null) {
            if (this.ZAy) {
                bze.ZAy().setTag(com.bytedance.sdk.component.adexpress.dynamic.ZAy.HFI, 1);
                ((FrameLayout) bze.ZAy()).removeAllViews();
                FrameLayout frameLayout = (FrameLayout) bze.ZAy();
                this.RMZ = frameLayout;
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).gravity = 17;
                this.ZAy = false;
                return;
            }
            return;
        }
        double dYs = bze.ys();
        double dHFI = bze.HFI();
        double dQQ = bze.qQ();
        double dCjQ = bze.CjQ();
        int iEd = DZJ.ed(this.JEb, (float) dYs);
        int iEd2 = DZJ.ed(this.JEb, (float) dHFI);
        int iEd3 = DZJ.ed(this.JEb, (float) dQQ);
        int iEd4 = DZJ.ed(this.JEb, (float) dCjQ);
        if ((dCjQ != 0.0d && dQQ != 0.0d) || this.Ztl.JXf() == 7 || this.Ztl.JXf() == 10) {
            if ((this.Ztl.JXf() == 7 || this.Ztl.JXf() == 10) && (bze instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.ed)) {
                FrameLayout frameLayoutGEA = ((com.bytedance.sdk.openadsdk.core.cMH.HFI.ed) bze).GEA();
                if (frameLayoutGEA != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    frameLayoutGEA.addView(this.RMZ, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.RMZ.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iEd3, iEd4);
            }
            layoutParams2.width = iEd3;
            layoutParams2.height = iEd4;
            layoutParams2.topMargin = iEd2;
            layoutParams2.leftMargin = iEd;
            layoutParams2.setMarginStart(iEd);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.RMZ.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void HFI() {
        com.bytedance.sdk.openadsdk.component.HFI.ZAy zAy = this.lU;
        if (zAy != null) {
            zAy.ed(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy(int i7, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ed() {
        super.ed();
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public int getDynamicShowType() {
        if (this.Ztl == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.component.qQ.ZAy.ZAy(this.QgL, uLe.pc().HFI(String.valueOf(this.QgL.mwh())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.RMZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public long pc() {
        return this.qQ.JXf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public void qQ() {
        this.GEA = true;
        this.RMZ = new FrameLayout(this.JEb);
        if (!com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy(this.QgL) && !com.bytedance.sdk.openadsdk.core.cMH.pc.ed(this.QgL)) {
            addView(this.RMZ, new FrameLayout.LayoutParams(-1, -1));
        }
        super.qQ();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.QgL.qQ() { // from class: com.bytedance.sdk.openadsdk.component.JEb.ed.1
            @Override // com.bytedance.sdk.openadsdk.QgL.qQ
            public void ZAy(bzE bze) {
                ed.this.ZAy(bze);
            }
        });
    }

    public void setExpressVideoListenerProxy(JXf.ZAy zAy) {
        this.gp = zAy;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.HFI.ZAy zAy) {
        this.lU = zAy;
    }

    public void setVideoManager(com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf) {
        this.CjQ = jXf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public int ys() {
        com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf = this.CjQ;
        if (jXf != null && jXf.qQ()) {
            return 1;
        }
        com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf2 = this.CjQ;
        if (jXf2 != null && jXf2.HFI()) {
            return 3;
        }
        com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf3 = this.CjQ;
        if (jXf3 != null && jXf3.ys()) {
            return 2;
        }
        com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf4 = this.CjQ;
        if (jXf4 == null || !jXf4.JXf()) {
            com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf5 = this.CjQ;
            return (jXf5 == null || !jXf5.pc()) ? 3 : 5;
        }
        qQ(4);
        return 4;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.component.adexpress.ed.GEA
    public void ZAy(com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar, bzE bze) {
        this.Ztl = pcVar;
        if (pcVar instanceof ycf) {
            ycf ycfVar = (ycf) pcVar;
            if (ycfVar.NJ() != null) {
                ycfVar.NJ().ZAy((GEA) this);
            }
        }
        if (bze != null && bze.ed()) {
            ZAy(bze);
        }
        super.ZAy(pcVar, bze);
    }

    public void ZAy(final bzE bze) {
        if (bze == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.JEb.ed.2
            @Override // java.lang.Runnable
            public void run() {
                ed.this.JXf(bze);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy() {
        com.bytedance.sdk.openadsdk.component.HFI.ZAy zAy = this.lU;
        if (zAy != null) {
            zAy.ZAy(this);
        }
    }

    public void ZAy(long j, long j9) {
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) {
            ((com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) pcVar).ZAy(j, j9);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public boolean ZAy(JSONObject jSONObject) {
        hjQ hjq;
        if (jSONObject == null) {
            this.ed = false;
            return false;
        }
        int i7 = this.JXf;
        if (i7 != 1 && i7 != 2) {
            this.ed = false;
            return false;
        }
        int iOptInt = jSONObject.optInt("switch", 0);
        float fOptDouble = (float) jSONObject.optDouble("speed", 0.0d);
        this.f18405pc = fOptDouble;
        if (fOptDouble <= 0.0f && (hjq = this.QgL) != null && hjq.lB() != null) {
            this.f18405pc = this.QgL.lB().ZAy();
        }
        boolean z3 = iOptInt == 1;
        this.ed = z3;
        com.bytedance.sdk.openadsdk.component.HFI.ed edVar = this.HFI;
        if (edVar != null) {
            edVar.ZAy(this.JXf, this.f18405pc, z3);
            com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf = this.CjQ;
            if (jXf != null && jXf.ed() != null && this.qQ != null) {
                this.CjQ.ed().ZAy(this.qQ.ZAy());
                com.bytedance.sdk.component.utils.VN.ZAy("PAGAppOpenAdExpressView", "isAccelerate =" + this.ed + ",total duration = " + this.CjQ.ed().uLe());
            }
        }
        if (this.JXf == 1) {
            return true;
        }
        if (!this.ed) {
            this.f18405pc = 1.0f;
        }
        com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf2 = this.CjQ;
        if (jXf2 != null) {
            return jXf2.ZAy(this.f18405pc);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public long JXf() {
        return this.qQ.JXf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public void JXf(JSONObject jSONObject) {
        hjQ hjq = this.QgL;
        boolean z3 = hjq != null && hjq.ju() == 0;
        hjQ hjq2 = this.QgL;
        com.bytedance.sdk.openadsdk.component.qQ.ZAy.ZAy(jSONObject, hjq2 != null ? hjq2.mwh() : 0, z3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.openadsdk.core.CjQ.GEA
    public void ZAy(int i7) {
        com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf = this.CjQ;
        if (jXf == null) {
            return;
        }
        if (i7 != 1) {
            if (i7 == 2) {
                jXf.CjQ();
                this.HFI.pc();
                return;
            } else if (i7 == 3) {
                jXf.JEb();
                this.HFI.JXf();
                return;
            } else if (i7 == 4) {
                jXf.cMH();
                return;
            } else if (i7 != 5) {
                return;
            }
        }
        if (jXf.ys() || this.CjQ.HFI()) {
            return;
        }
        this.CjQ.ZAy(getVideoFrameLayout(), this.ys, this.QgL);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN, com.bytedance.sdk.component.adexpress.ed.CjQ
    public void ZAy(View view, int i7, com.bytedance.sdk.component.adexpress.JXf jXf) {
        if (i7 != -1 && jXf != null && i7 == 3) {
            HFI();
        } else {
            super.ZAy(view, i7, jXf);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.VN
    public void ZAy(TH.ZAy zAy) {
        zAy.ys(com.bytedance.sdk.openadsdk.component.qQ.ZAy.ZAy());
    }
}
