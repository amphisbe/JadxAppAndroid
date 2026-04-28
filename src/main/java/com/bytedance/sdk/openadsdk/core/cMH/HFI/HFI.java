package com.bytedance.sdk.openadsdk.core.cMH.HFI;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.GEA;
import com.bytedance.adsdk.ugeno.core.NJ;
import com.bytedance.adsdk.ugeno.core.QgL;
import com.bytedance.adsdk.ugeno.core.par;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.model.gp;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends JXf {
    private com.bytedance.adsdk.ugeno.ed.JXf Vgq;
    private com.bytedance.sdk.openadsdk.core.widget.ys Ztl;
    private boolean lU;
    private com.bytedance.adsdk.ugeno.ed.JXf uH;

    public HFI(Context context, hjQ hjq, boolean z3, ZAy zAy, ViewGroup viewGroup) {
        super(context, hjq, z3, zAy, viewGroup);
        this.lU = false;
    }

    private void QgL() {
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.Vgq;
        if (jXf != null) {
            jXf.JXf(8);
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXf2 = this.uH;
        if (jXf2 != null) {
            jXf2.JXf(8);
        }
    }

    private void TH() {
        par parVar = new par();
        HashMap map = new HashMap();
        map.put("image_info", this.HFI.par());
        map.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_CACHE_DIR, this.HFI.bzE());
        parVar.ZAy(map);
        parVar.ZAy(this.ed);
        parVar.ZAy(this.f18507pc);
        parVar.ed(this.zJF);
        this.ZAy.ZAy("ad", parVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf
    public com.bytedance.adsdk.ugeno.ed.JXf CjQ() {
        com.bytedance.adsdk.ugeno.ed.JXf<View> jXf = this.JXf;
        if (jXf == null) {
            return null;
        }
        return jXf.ys("VideoV3");
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf
    public com.bytedance.adsdk.ugeno.ed.JXf JEb() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf
    public JSONObject ZAy() {
        JSONObject jSONObjectJXf = this.HFI.JXf();
        if (jSONObjectJXf != null) {
            return jSONObjectJXf.optJSONObject("xTemplate");
        }
        return null;
    }

    public void cMH() {
        QgL qgL = this.ZAy;
        if (qgL != null) {
            qgL.ZAy(this.JXf, "videoFail", new Object[0]);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf
    public JSONObject ed() {
        return this.HFI.JXf();
    }

    public void par() {
        QgL qgL = this.ZAy;
        if (qgL != null) {
            qgL.ZAy(this.JXf, "show", new Object[0]);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf
    public int pc() {
        TH();
        this.ZAy.ZAy((GEA) this);
        this.ZAy.ZAy((NJ) this);
        gp gpVarDE = this.ys.DE();
        try {
            if (gpVarDE != null) {
                this.JXf = this.ZAy.ZAy(this.f18507pc, this.zJF, gpVarDE.ys());
            } else {
                this.JXf = this.ZAy.ZAy(this.f18507pc, this.zJF, (JSONObject) null);
            }
            if (this.JXf != null) {
                if (TextUtils.equals(this.hjQ, "rewarded_video")) {
                    this.Vgq = this.JXf.ys("RVCountdown");
                    this.uH = this.JXf.ys("RVSkipView");
                } else {
                    this.Vgq = this.JXf.ys("FVCountdown");
                    this.uH = this.JXf.ys("FVSkipView");
                }
                QgL();
            }
            this.HFI.ms().ed();
            this.HFI.ms().JXf();
            return 0;
        } catch (NoClassDefFoundError unused) {
            return 140;
        } catch (UnsatisfiedLinkError unused2) {
            return 139;
        } catch (Throwable unused3) {
            return 141;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf
    public com.bytedance.adsdk.ugeno.ed.JXf qQ() {
        com.bytedance.adsdk.ugeno.ed.JXf<View> jXf = this.JXf;
        if (jXf == null) {
            return null;
        }
        return jXf.ys("Playable");
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf, com.bytedance.sdk.component.adexpress.dynamic.pc
    public void setSoundMute(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf, com.bytedance.sdk.component.adexpress.dynamic.pc
    public void setTime(CharSequence charSequence, int i7, int i9, boolean z3) {
        if (this.JXf == null) {
            return;
        }
        boolean z7 = i7 == 1;
        ZAy(charSequence, z7, i9, z3);
        ed(charSequence, z7, i9, z3);
    }

    private void ed(CharSequence charSequence, boolean z3, int i7, boolean z7) {
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.uH;
        if (jXf != null && (jXf instanceof com.bytedance.sdk.openadsdk.core.cMH.ed.HFI)) {
            int i9 = 0;
            if (!z3 && !z7) {
                i9 = 8;
            }
            jXf.JXf(i9);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf
    public void ZAy(com.bytedance.sdk.openadsdk.core.widget.ys ysVar) {
        this.Ztl = ysVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a2  */
    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf, com.bytedance.adsdk.ugeno.core.GEA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf r15, java.lang.String r16, com.bytedance.adsdk.ugeno.pc.HFI.ZAy r17) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI.ZAy(com.bytedance.adsdk.ugeno.ed.JXf, java.lang.String, com.bytedance.adsdk.ugeno.pc.HFI$ZAy):void");
    }

    private void ZAy(CharSequence charSequence, boolean z3, int i7, boolean z7) {
        int i9;
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.Vgq;
        if (jXf != null && (jXf instanceof com.bytedance.sdk.openadsdk.core.cMH.ed.ed)) {
            try {
                i9 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                VN.JXf("UGenRender", "parse duration exception", charSequence);
                i9 = 0;
            }
            if (!z7 && i9 > 0 && !this.lU) {
                this.Vgq.JXf(0);
                if (!z3 && this.HFI.ZAy() && com.bytedance.sdk.component.adexpress.pc.HFI.ed(this.HFI.pc())) {
                    ((com.bytedance.sdk.openadsdk.core.cMH.ed.ed) this.Vgq).par(String.valueOf(i7));
                    return;
                } else if (!"open_ad".equals(this.HFI.pc()) && this.HFI.ZAy()) {
                    this.lU = true;
                    this.Vgq.JXf(8);
                    return;
                } else {
                    ((com.bytedance.sdk.openadsdk.core.cMH.ed.ed) this.Vgq).par(String.valueOf(charSequence));
                    return;
                }
            }
            this.Vgq.JXf(8);
        }
    }

    private Context ZAy(View view) {
        Activity activityZAy = view != null ? com.bytedance.sdk.component.utils.ed.ZAy(view) : null;
        return activityZAy == null ? this.ed : activityZAy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf
    public void ZAy(long j, long j9) {
        super.ZAy(j, j9);
        QgL qgL = this.ZAy;
        if (qgL != null) {
            qgL.ZAy(this.JXf, "videoProgress", Long.valueOf(j), Long.valueOf(j9));
        }
    }
}
