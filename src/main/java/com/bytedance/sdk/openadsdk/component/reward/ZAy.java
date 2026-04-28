package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.SEt;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.core.uLe;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static void ZAy(final hjQ hjq, final boolean z3, final boolean z7) {
        com.bytedance.sdk.openadsdk.core.bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                hjQ hjq2 = hjq;
                if (hjq2 == null || hjq2.PU()) {
                    return;
                }
                try {
                    Context contextZAy = uLe.ZAy();
                    AdSlot adSlotQzz = hjq.qzz();
                    if (adSlotQzz != null) {
                        int iEd = ys.ed();
                        if (iEd == 0 || iEd == 2) {
                            if (z7) {
                                TH.ZAy(contextZAy).ZAy(adSlotQzz.getCodeId(), hjq);
                            } else {
                                ys.ZAy(contextZAy).ZAy(adSlotQzz.getCodeId(), hjq);
                            }
                        }
                        if (z3) {
                            if (z7) {
                                TH.ZAy(contextZAy).ZAy(adSlotQzz);
                            } else {
                                ys.ZAy(contextZAy).ZAy(adSlotQzz);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static boolean ZAy(final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        com.bytedance.sdk.openadsdk.activity.ed edVarPOH;
        int iZJF = 0;
        if (zAy == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ = zAy.Yh;
        if (cjQ == null || cjQ.pOH() == null) {
            edVarPOH = null;
        } else {
            edVarPOH = zAy.Yh.pOH();
            if (edVarPOH != null) {
                iZJF = edVarPOH.zJF();
            }
        }
        boolean zZAy = SEt.ZAy(zAy.DZJ, zAy.ed, zAy.ys, zAy.f18437pc ? 7 : 5, iZJF);
        if (zZAy) {
            if (zAy.ed != null) {
                uH.ZAy().ZAy(zAy.ed, new uH.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.2
                    @Override // com.bytedance.sdk.openadsdk.core.uH.ZAy
                    public void ZAy() {
                        com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar;
                        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = zAy;
                        if (zAy2 == null || (edVar = zAy2.NK) == null) {
                            return;
                        }
                        edVar.HFI();
                    }
                });
            }
            if (edVarPOH != null && edVarPOH.nZD()) {
                edVarPOH.ycf();
            }
        }
        return zZAy;
    }
}
