package com.bytedance.sdk.openadsdk.core.CjQ;

import com.bytedance.sdk.openadsdk.utils.Dvk;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TH implements com.bytedance.adsdk.ugeno.core.YF, com.bytedance.sdk.component.adexpress.ed.JEb {
    private final com.bytedance.sdk.openadsdk.core.model.hjQ JXf;
    private final com.bytedance.sdk.openadsdk.pc.pc.ys ZAy;
    private final String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final String f18466pc;
    private long ys;

    public TH(com.bytedance.sdk.openadsdk.pc.pc.ys ysVar, String str, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str2) {
        this.ZAy = ysVar;
        this.ed = str;
        this.f18466pc = str2;
        this.JXf = hjq;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void CjQ() {
        this.ZAy.bzE();
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void HFI(int i7) {
        final String str;
        System.currentTimeMillis();
        if (i7 == 3) {
            this.ZAy.qQ("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.ZAy.qQ("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.ZAy.ZAy(true);
        Dvk.ed(new com.bytedance.sdk.component.CjQ.CjQ("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.CjQ.TH.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.pc.JXf.ed(TH.this.JXf, TH.this.ed, str, (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void JEb() {
        this.ZAy.GEA();
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void JXf(int i7) {
        if (i7 == 3) {
            this.ZAy.pc("dynamic_sub_analysis2_end");
        } else {
            this.ZAy.pc("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void cMH() {
        this.ZAy.ed();
    }

    public void par() {
        this.ZAy.par();
        this.ZAy.QgL();
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void pc() {
        this.ZAy.ZAy();
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void qQ() {
        this.ZAy.ZAy(true);
        this.ZAy.TH();
        Dvk.ed(new com.bytedance.sdk.component.CjQ.CjQ("native_success") { // from class: com.bytedance.sdk.openadsdk.core.CjQ.TH.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.pc.JXf.ed(TH.this.JXf, TH.this.ed, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void ys() {
        this.ZAy.ed();
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void ZAy(boolean z3) {
        this.ZAy.ZAy(z3 ? 1 : 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void ed(int i7) {
        if (i7 == 3) {
            this.ZAy.pc("dynamic_sub_analysis2_start");
        } else {
            this.ZAy.pc("dynamic_sub_analysis_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void pc(int i7) {
        if (i7 == 3) {
            this.ZAy.pc("dynamic_sub_render2_start");
        } else {
            this.ZAy.pc("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void ys(int i7) {
        if (i7 == 3) {
            this.ZAy.pc("dynamic_sub_render2_end");
        } else {
            this.ZAy.pc("dynamic_sub_render_end");
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.YF
    public void JXf() {
        this.ZAy.ys("ugen_sub_render_start");
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void ZAy(int i7, String str) {
        this.ZAy.ZAy(i7, str);
        par.ZAy("Web", i7, str, this.ed, this.f18466pc, this.JXf);
    }

    @Override // com.bytedance.adsdk.ugeno.core.YF
    public void ed() {
        this.ZAy.ys("ugen_sub_analysis_end");
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void ZAy(int i7) {
        this.ys = System.currentTimeMillis();
        if (i7 == 3) {
            this.ZAy.JXf("dynamic_render2_start");
        } else {
            this.ZAy.JXf("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void HFI() {
        this.ZAy.JXf();
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.JEb
    public void ZAy(int i7, int i9, String str, boolean z3) {
        if (!z3) {
            this.ZAy.ZAy(true);
        }
        if (i7 == 3) {
            this.ZAy.ed(i9, "dynamic_render2_error");
        } else {
            this.ZAy.ed(i9, "dynamic_render_error");
        }
        par.ZAy("NDR", i9, str, this.ed, this.f18466pc, this.JXf);
    }

    @Override // com.bytedance.adsdk.ugeno.core.YF
    public void ZAy() {
        this.ZAy.ys("ugen_render_start");
        this.ZAy.ys("ugen_sub_analysis_start");
    }

    @Override // com.bytedance.adsdk.ugeno.core.YF
    public void ZAy(com.bytedance.adsdk.ugeno.core.uLe ule) {
        if (ule.ZAy() == 0) {
            this.ZAy.ys("ugen_sub_render_end");
            this.ZAy.HFI("ugen_render_success");
        } else {
            this.ZAy.JXf(ule.ZAy(), "ugen_render_error");
            par.ZAy("UGen", ule.ZAy(), ule.ed(), this.ed, this.f18466pc, this.JXf);
        }
        this.ZAy.ZAy(true);
    }
}
