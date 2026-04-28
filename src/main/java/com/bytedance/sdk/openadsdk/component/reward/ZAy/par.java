package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.R;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.pc;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.ed.ZAy;
import com.bytedance.sdk.openadsdk.core.model.QgL;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class par {
    private final com.bytedance.sdk.openadsdk.core.ed.ys JXf;
    private final ZAy ZAy;
    private final com.bytedance.sdk.openadsdk.core.ed.ed ed;

    public par(ZAy zAy) {
        this.ZAy = zAy;
        this.JXf = ZAy(zAy, zAy.ed);
        this.ed = new com.bytedance.sdk.openadsdk.core.ed.ed(zAy.DZJ, zAy.ed, zAy.ys, zAy.f18437pc ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.par.1
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed, com.bytedance.sdk.openadsdk.core.ed.JXf
            public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
                try {
                    par.this.ZAy(view, f5, f10, f11, f12, sparseArray, this.lU, this.uH, this.Ztl);
                } catch (Exception e2) {
                    VN.JXf("TTAD.RFReportManager", "onClickReport error :" + e2.getMessage());
                }
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(par.this.ZAy.ed, 9);
                par.this.ZAy.hjQ.NK();
            }
        };
    }

    private boolean CjQ() {
        hjQ hjq = this.ZAy.ed;
        return hjq != null && hjq.tnr() == 1;
    }

    private JSONObject JEb() {
        try {
            long jLw = this.ZAy.hjQ.lw();
            int iHjQ = this.ZAy.hjQ.hjQ();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", jLw);
                jSONObject.put("percent", iHjQ);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public void HFI() {
        JSONObject jSONObject = new JSONObject();
        if (Ztl.uLe(this.ZAy.ed)) {
            this.ZAy.zJF.ZAy(jSONObject);
        }
        try {
            if (this.ZAy.cMH.get()) {
                jSONObject.put("endcard_content", this.ZAy.ms.JXf() ? 1 : this.ZAy.uBq.pc() ? 3 : this.ZAy.ms.pc() ? 2 : 0);
            } else {
                jSONObject.put("endCardNotShow", 1);
            }
        } catch (JSONException unused) {
        }
        ZAy zAy = this.ZAy;
        com.bytedance.sdk.openadsdk.pc.JXf.ed(zAy.ed, zAy.ys, "click_close", jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.ed.ys JXf() {
        this.JXf.ZAy(this.ZAy.DZJ.findViewById(R.id.content));
        this.JXf.ed(this.ZAy.pOH.findViewById(520093713));
        if (this.ZAy.ycf.JXf() != null) {
            this.JXf.ZAy(this.ZAy.ycf.JXf());
        }
        this.ZAy.zJF.ZAy(this.JXf);
        this.JXf.ZAy(new ZAy.InterfaceC0128ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.par.3
            @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy.InterfaceC0128ZAy
            public long getVideoProgress() {
                return par.this.ZAy.hjQ.QgL();
            }
        });
        com.bytedance.sdk.openadsdk.component.reward.view.QgL qgL = this.ZAy.OB;
        com.bytedance.sdk.openadsdk.core.ed.ys ysVar = this.JXf;
        qgL.ZAy(ysVar, ysVar, this.ed);
        this.ZAy.Dvk.ZAy(this.JXf);
        return this.JXf;
    }

    public void ed() {
        boolean z3;
        com.bytedance.sdk.openadsdk.component.reward.view.cMH cmh;
        if (this.ZAy.TH.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ = this.ZAy.Yh;
        if (cjQ != null && cjQ.pOH().nZD()) {
            ZAy zAy = this.ZAy;
            if (!zAy.RW && !zAy.Yh.uk()) {
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.ZAy.ed.ys() || (cmh = this.ZAy.Vgq) == null) {
                z3 = false;
            } else {
                jSONObject.put("dynamic_show_type", cmh.cMH());
                this.ZAy.Vgq.ZAy(jSONObject);
                z3 = true;
            }
            hjQ hjq = this.ZAy.ed;
            ZAy(jSONObject);
            View viewFindViewById = this.ZAy.DZJ.findViewById(R.id.content);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("width", viewFindViewById.getWidth());
                jSONObject2.put("height", viewFindViewById.getHeight());
                jSONObject2.put(TextureRenderKeys.KEY_IS_ALPHA, viewFindViewById.getAlpha());
            } catch (Throwable unused) {
            }
            jSONObject.put("root_view", jSONObject2.toString());
            if (this.ZAy.TH.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, this.ZAy.ys, jSONObject);
                this.ZAy.NK.JEb();
                ys.ZAy zAy2 = new ys.ZAy(z3 ? this.ZAy.Vgq.cMH() : -1);
                ZAy(zAy2);
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this.ZAy.DZJ.findViewById(R.id.content), hjq, zAy2);
                com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(hjq);
            }
        } catch (JSONException e2) {
            VN.ZAy("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", e2);
        }
    }

    public com.bytedance.sdk.openadsdk.core.ed.ed pc() {
        return this.ed;
    }

    public void qQ() {
        JSONObject jSONObject = new JSONObject();
        ZAy(jSONObject);
        ZAy zAy = this.ZAy;
        com.bytedance.sdk.openadsdk.pc.JXf.ys(zAy.ed, zAy.ys, jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.ed.ys ys() {
        return this.JXf;
    }

    public void ZAy() {
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        if (this.ZAy.TH.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ = this.ZAy.Yh;
        if (cjQ != null && cjQ.pOH().nZD()) {
            ZAy zAy = this.ZAy;
            if (!zAy.RW && !zAy.Yh.uk()) {
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        hjQ hjq = this.ZAy.ed;
        ZAy(jSONObject);
        if (this.ZAy.TH.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, this.ZAy.ys, jSONObject);
            this.ZAy.NK.JEb();
            ys.ZAy zAy2 = new ys.ZAy(-1);
            ZAy(zAy2);
            com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this.ZAy.DZJ.findViewById(R.id.content), hjq, zAy2);
            com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(hjq);
            com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = hjq.AM();
            if (pcVarAM == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
                return;
            }
            pcVarZAy.ZAy(0L);
        }
    }

    public void JXf(boolean z3) {
        ZAy zAy = this.ZAy;
        if (zAy != null && z3 && zAy.ed.xt() && !this.ZAy.ed.lw()) {
            this.ZAy.ed.HFI(true);
            ZAy zAy2 = this.ZAy;
            hjQ hjq = zAy2.ed;
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, zAy2.ys, hjq.axB());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        ZAy zAy = this.ZAy;
        if (!zAy.ju || (cjQ = zAy.Yh) == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(cjQ.QgL + 1, jSONObject);
        } catch (Throwable unused) {
        }
    }

    public void ed(boolean z3) {
        ZAy zAy = this.ZAy;
        if (zAy == null) {
            return;
        }
        if (!z3 && zAy.TH.get() && this.ZAy.zEM > 0) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.ZAy.zEM);
            ZAy zAy2 = this.ZAy;
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(strValueOf, zAy2.ed, zAy2.ys, zAy2.hjQ.ys());
            this.ZAy.zEM = 0L;
        } else {
            this.ZAy.zEM = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this.ZAy.ed, z3 ? 4 : 8);
        com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(this.ZAy.ed, z3 ? 4 : 8);
    }

    public void ZAy(final Map<String, Object> map) {
        if (this.ZAy.TH.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ = this.ZAy.Yh;
        if (cjQ != null && cjQ.pOH().nZD()) {
            ZAy zAy = this.ZAy;
            if (!zAy.RW && !zAy.Yh.uk()) {
                return;
            }
        }
        this.ZAy.TH.set(true);
        final View viewFindViewById = this.ZAy.DZJ.findViewById(R.id.content);
        if (viewFindViewById == null) {
            viewFindViewById = this.ZAy.DZJ.getWindow().getDecorView();
        }
        viewFindViewById.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.par.2
            @Override // java.lang.Runnable
            public void run() {
                Map map2;
                hjQ hjq = par.this.ZAy.ed;
                JSONObject jSONObject = null;
                try {
                    jSONObject = map != null ? new JSONObject(map) : new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("width", viewFindViewById.getWidth());
                    jSONObject2.put("height", viewFindViewById.getHeight());
                    jSONObject2.put(TextureRenderKeys.KEY_IS_ALPHA, viewFindViewById.getAlpha());
                    jSONObject.put("root_view", jSONObject2.toString());
                    par.this.ZAy(jSONObject);
                } catch (Throwable th) {
                    VN.ZAy("TTAD.RFReportManager", "run: ", th);
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, par.this.ZAy.ys, jSONObject);
                par.this.ZAy.NK.JEb();
                ys.ZAy zAy2 = new ys.ZAy(par.this.ZAy.Vgq != null && (map2 = map) != null && map2.containsKey("dynamic_show_type") ? par.this.ZAy.Vgq.cMH() : -1);
                par.this.ZAy(zAy2);
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(par.this.ZAy.DZJ.findViewById(R.id.content), hjq, zAy2);
                com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(hjq);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(ys.ZAy zAy) {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        ZAy zAy2 = this.ZAy;
        if (!zAy2.ju || (cjQ = zAy2.Yh) == null) {
            return;
        }
        zAy.ed = cjQ.QgL;
    }

    private void ed(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, int i7, int i9, int i10) {
        if (!CjQ() || this.ZAy.ed == null || view == null) {
            return;
        }
        int id = view.getId();
        if (id == com.bytedance.sdk.openadsdk.utils.NJ.ys || id == com.bytedance.sdk.openadsdk.utils.NJ.f18685pc || id == com.bytedance.sdk.openadsdk.utils.NJ.JXf || id == com.bytedance.sdk.openadsdk.utils.NJ.ed || id == com.bytedance.sdk.openadsdk.utils.NJ.QgL || id == com.bytedance.sdk.openadsdk.utils.NJ.gMv || id == com.bytedance.sdk.openadsdk.utils.NJ.uLe || id == 520093705 || id == com.bytedance.sdk.openadsdk.utils.NJ.par || id == 520093707 || id == com.bytedance.sdk.openadsdk.utils.NJ.qQ) {
            int iCMH = DZJ.cMH(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
            com.bytedance.sdk.openadsdk.core.model.QgL qgLZAy = new QgL.ZAy().HFI(f5).ys(f10).pc(f11).JXf(f12).ed(System.currentTimeMillis()).ZAy(0L).ed(DZJ.ZAy(this.ZAy.OB.par())).ZAy(DZJ.ZAy((View) null)).JXf(DZJ.JXf(this.ZAy.OB.par())).pc(DZJ.JXf((View) null)).pc(i9).ys(i10).HFI(i7).ZAy(sparseArray).ed(com.bytedance.sdk.openadsdk.core.JEb.ed().ZAy() ? 1 : 2).JXf(iCMH).ZAy(DZJ.CjQ(com.bytedance.sdk.openadsdk.core.uLe.ZAy())).ed(DZJ.JEb(com.bytedance.sdk.openadsdk.core.uLe.ZAy())).ZAy();
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(this.ZAy.hjQ.QgL()));
            ZAy zAy = this.ZAy;
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy("click_other", zAy.ed, qgLZAy, zAy.ys, true, (Map<String, Object>) map, -1);
        }
    }

    public void ZAy(boolean z3) {
        hjQ hjq = this.ZAy.ed;
        if (hjq == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.GEA.ZAy.pc pcVarYs = com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy(z3 ? 7 : 8).JXf(String.valueOf(hjq.mwh())).ys(this.ZAy.ed.Ud());
        pcVarYs.ed(this.ZAy.ms.hjQ()).HFI(this.ZAy.ms.ycf());
        pcVarYs.qQ(this.ZAy.ed.ae()).pc(this.ZAy.ed.dsM());
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ed(pcVarYs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, int i7, int i9, int i10) {
        if (view == null) {
            return;
        }
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.NJ.ys) {
            ZAy("click_play_star_level", (JSONObject) null);
        } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.NJ.f18685pc && view.getId() != com.bytedance.sdk.openadsdk.utils.NJ.qQ) {
            if (view.getId() == com.bytedance.sdk.openadsdk.utils.NJ.JXf) {
                ZAy("click_play_source", (JSONObject) null);
            } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.NJ.ed) {
                ZAy("click_play_logo", (JSONObject) null);
            } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.NJ.QgL && view.getId() != com.bytedance.sdk.openadsdk.utils.NJ.gMv && view.getId() != com.bytedance.sdk.openadsdk.utils.NJ.uLe) {
                if (view.getId() == 520093705) {
                    ZAy("click_start_play", JEb());
                } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.NJ.par) {
                    ZAy("click_video", JEb());
                } else if (view.getId() == 520093707 || view.getId() == com.bytedance.sdk.openadsdk.utils.NJ.CjQ) {
                    ZAy("fallback_endcard_click", JEb());
                }
            } else {
                ZAy("click_start_play_bar", JEb());
            }
        } else {
            ZAy("click_play_star_nums", (JSONObject) null);
        }
        ed(view, f5, f10, f11, f12, sparseArray, i7, i9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str, JSONObject jSONObject) {
        ZAy zAy = this.ZAy;
        hjQ hjq = zAy.ed;
        String str2 = zAy.ys;
        if (!zAy.f18437pc) {
            jSONObject = null;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str2, str, jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.ed.ys ZAy(final ZAy zAy, final hjQ hjq) {
        return new com.bytedance.sdk.openadsdk.core.ed.ys(zAy.DZJ, hjq, zAy.ys, zAy.f18437pc ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.par.4
            @Override // com.bytedance.sdk.openadsdk.core.ed.ys
            public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, int i7, int i9, int i10, boolean z3) {
                if (hjq.EuA() && view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        ZAy((String) tag);
                    }
                }
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(zAy.hjQ.QgL()));
                if (zAy.cMH.get()) {
                    map.put("click_scence", 2);
                } else if (Ztl.uLe(hjq)) {
                    map.put("click_scence", 3);
                } else {
                    map.put("click_scence", 1);
                }
                com.bytedance.sdk.openadsdk.activity.CjQ cjQ = zAy.Yh;
                if (cjQ != null) {
                    cjQ.ZAy(map, f5, f10);
                }
                ZAy(map);
                zAy.NK.e_();
                if (view.getId() == com.bytedance.sdk.openadsdk.utils.NJ.wiN && Ztl.uLe(hjq)) {
                    JSONObject jSONObject = new JSONObject();
                    if (hjq.JA() != null) {
                        try {
                            jSONObject.put("playable_url", hjq.JA().QgL());
                        } catch (JSONException e2) {
                            VN.ZAy("TTAD.RFReportManager", "onRewardBarClick json error", e2);
                        }
                    }
                    com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, zAy.ys, "click_playable_download_button_loading", jSONObject);
                }
                zAy.ycf.ZAy(view, f5, f10, f11, f12, sparseArray, i7, i9, i10, new pc.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.par.4.1
                    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.pc.ZAy
                    public void ZAy(String str, JSONObject jSONObject2) {
                        par.this.ZAy(str, jSONObject2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.pc.ZAy
                    public void ZAy(View view2, float f13, float f14, float f15, float f16, SparseArray<JXf.ZAy> sparseArray2, int i11, int i12, int i13) {
                        par.this.ZAy(view2, f13, f14, f15, f16, sparseArray2, i11, i12, i13);
                    }
                });
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(hjq, 9);
                zAy.hjQ.NK();
            }
        };
    }
}
