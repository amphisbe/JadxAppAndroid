package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.ed.ed;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private final ZAy ZAy;

    public HFI(ZAy zAy) {
        this.ZAy = zAy;
    }

    public void ZAy(float[] fArr, final com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar, final com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar2) {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        com.bytedance.sdk.openadsdk.component.reward.view.cMH cmh;
        Arrays.toString(fArr);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(String.valueOf(this.ZAy.ed.mwh())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build();
        ZAy zAy = this.ZAy;
        zAy.Vgq.ZAy(adSlotBuild, zAy.OB.GEA);
        ZAy zAy2 = this.ZAy;
        TH th = zAy2.SEt;
        if (th != null && (cmh = zAy2.Vgq) != null) {
            th.ZAy(cmh.ZAy());
        }
        this.ZAy.Vgq.ZAy(new com.bytedance.sdk.openadsdk.core.CjQ.GEA() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.HFI.1
            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public void HFI() {
                HFI.this.ZAy.RMZ.ZAy(edVar2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public long JXf() {
                return HFI.this.ZAy.hjQ.TH();
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public void ZAy(boolean z3, String str) {
                if (HFI.this.ZAy.yZ != z3) {
                    HFI.this.ZAy.SEt.ZAy(str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public boolean ed(JSONObject jSONObject) {
                return com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy(HFI.this.ZAy);
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public long pc() {
                return HFI.this.ZAy.hjQ.ZAy();
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public int ys() {
                if (HFI.this.ZAy.Vgq.JXf()) {
                    return 4;
                }
                if (HFI.this.ZAy.Vgq.pc()) {
                    return 5;
                }
                if (HFI.this.ZAy.hjQ.cMH()) {
                    return 1;
                }
                if (HFI.this.ZAy.hjQ.HFI()) {
                    return 2;
                }
                HFI.this.ZAy.hjQ.JEb();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public void ed() {
                if (HFI.this.ZAy.OB == null || HFI.this.ZAy.OB.cMH() == null) {
                    return;
                }
                HFI.this.ZAy.OB.cMH().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public void ZAy() {
                HFI.this.ZAy.SEt.pc();
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public void ZAy(String str, JSONObject jSONObject) {
                if (HFI.this.ZAy == null || HFI.this.ZAy.NK == null) {
                    return;
                }
                HFI.this.ZAy.NK.ZAy(str, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public void ed(int i7) {
                HFI.this.ZAy.uk = i7;
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public boolean ZAy(JSONObject jSONObject) {
                if (HFI.this.ZAy == null || HFI.this.ZAy.hjQ == null) {
                    return false;
                }
                return HFI.this.ZAy.hjQ.ZAy(jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public void ZAy(int i7) {
                if (i7 != 1) {
                    if (i7 == 2) {
                        HFI.this.ZAy.hjQ.uBq();
                        return;
                    }
                    if (i7 == 3) {
                        HFI.this.ZAy.hjQ.ZAy(edVar);
                        return;
                    } else if (i7 == 4) {
                        HFI.this.ZAy.hjQ.YF();
                        return;
                    } else if (i7 != 5) {
                        return;
                    }
                }
                if (HFI.this.ZAy.hjQ.HFI() || HFI.this.ZAy.hjQ.JEb()) {
                    return;
                }
                edVar.ZAy(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public void ZAy(int i7, String str) {
                HFI.this.ZAy.hjQ.ZAy(i7, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.CjQ.GEA
            public void ZAy(int i7, com.bytedance.sdk.component.adexpress.ed.bzE bze) {
                HFI.this.ZAy.OB.ZAy(i7, bze);
            }
        });
        this.ZAy.Vgq.ZAy(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.HFI.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
                if (HFI.this.ZAy == null || HFI.this.ZAy.ed == null || !HFI.this.ZAy.ed.Jk()) {
                    return;
                }
                edVar.e_();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i7) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i7) {
                if (!HFI.this.ZAy.ed.RU()) {
                    HFI.this.ZAy.ms.ZAy(true);
                    HFI.this.ZAy.ms.ys();
                }
                HFI.this.ZAy.Vgq.ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.HFI.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        edVar2.ZAy(false, false, false, 90);
                    }
                });
                HFI.this.ZAy.OB.TH();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f5, float f10) {
                VN vn;
                if (Ztl.uLe(HFI.this.ZAy.ed)) {
                    return;
                }
                if (!HFI.this.ZAy.ed.RU()) {
                    if (HFI.this.ZAy.Vgq.JEb()) {
                        edVar2.ZAy(true);
                        HFI.this.ZAy.hjQ.pc(false);
                    } else {
                        HFI.this.ZAy.hjQ.pc(true);
                    }
                    HFI.this.ZAy.OB.ZAy(8);
                    HFI.this.ZAy.ms.ZAy(true);
                    HFI.this.ZAy.ms.ys();
                    if (HFI.this.ZAy.Vgq.JEb()) {
                        HFI.this.ZAy.Vgq.ed().setBackgroundColor(-16777216);
                        edVar2.ZAy(HFI.this.ZAy.OB.HFI());
                    } else if (HFI.this.ZAy.ed.JA() != null && edVar2.ZAy()) {
                        HFI.this.ZAy.Dh = true;
                    }
                }
                edVar2.Vgq();
                if (VN.JXf(HFI.this.ZAy.ed) && (vn = HFI.this.ZAy.OB.GEA) != null) {
                    vn.JXf();
                }
                HFI.this.ZAy.OB.TH();
            }
        });
        ZAy zAy3 = this.ZAy;
        Activity activity = zAy3.DZJ;
        hjQ hjq = zAy3.ed;
        String str = zAy3.ys;
        com.bytedance.sdk.openadsdk.core.CjQ.JEb jEb = new com.bytedance.sdk.openadsdk.core.CjQ.JEb(activity, hjq, str, pOH.ZAy(str)) { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.HFI.3
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed, com.bytedance.sdk.openadsdk.core.ed.JXf
            public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
                super.ZAy(view, f5, f10, f11, f12, sparseArray, z3);
            }
        };
        jEb.ZAy(new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.HFI.4
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed.ZAy
            public void ZAy(View view, int i7) {
                edVar.e_();
            }
        });
        HashMap map = new HashMap();
        if (Ztl.uLe(this.ZAy.ed)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 1);
        }
        ZAy zAy4 = this.ZAy;
        if (zAy4.ju && (cjQ = zAy4.Yh) != null) {
            int i7 = cjQ.QgL + 1;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i7);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
        }
        jEb.ZAy(map);
        ZAy zAy5 = this.ZAy;
        Activity activity2 = zAy5.DZJ;
        hjQ hjq2 = zAy5.ed;
        String str2 = zAy5.ys;
        com.bytedance.sdk.openadsdk.core.CjQ.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.CjQ.CjQ(activity2, hjq2, str2, pOH.ZAy(str2)) { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.HFI.5
            @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy, com.bytedance.sdk.openadsdk.core.ed.ed, com.bytedance.sdk.openadsdk.core.ed.JXf
            public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
                HashMap map2 = new HashMap();
                map2.put("duration", Long.valueOf(HFI.this.ZAy.hjQ.QgL()));
                if (HFI.this.ZAy.Yh != null) {
                    HFI.this.ZAy.Yh.ZAy(map2, f5, f10);
                }
                ZAy(map2);
                super.ZAy(view, f5, f10, f11, f12, sparseArray, z3);
            }
        };
        cjQ2.ZAy(new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.HFI.6
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed.ZAy
            public void ZAy(View view, int i9) {
                edVar.e_();
            }
        });
        HashMap map2 = new HashMap();
        if (Ztl.uLe(this.ZAy.ed)) {
            map2.put("click_scence", 3);
        } else {
            map2.put("click_scence", 1);
        }
        cjQ2.ZAy(map2);
        this.ZAy.Vgq.ZAy(jEb, cjQ2);
        FrameLayout.LayoutParams layoutParams = (this.ZAy.ed.RU() || com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy(this.ZAy.ed.ju()) || VN.JXf(this.ZAy.ed)) ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.ZAy.OB.HFI().addView(this.ZAy.Vgq.ZAy(), layoutParams);
        if (!this.ZAy.Vgq.JEb()) {
            edVar2.ZAy(false);
        }
        this.ZAy.Vgq.TH();
    }
}
