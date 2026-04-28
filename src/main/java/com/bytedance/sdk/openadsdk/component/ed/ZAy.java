package com.bytedance.sdk.openadsdk.component.ed;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.common.HFI;
import com.bytedance.sdk.openadsdk.core.CjQ;
import com.bytedance.sdk.openadsdk.core.VN;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.model.JXf;
import com.bytedance.sdk.openadsdk.core.model.Vgq;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.nZD;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.OB;
import com.bytedance.sdk.openadsdk.utils.ed;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static volatile ZAy ZAy;
    private final lw ed = uLe.JXf();

    private ZAy() {
    }

    public static ZAy ZAy() {
        if (ZAy == null) {
            synchronized (ZAy.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ZAy();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public void ZAy(final Context context, final AdSlot adSlot, final HFI hfi) {
        final OB obEd = OB.ed();
        if (ed.ZAy()) {
            this.ed.ZAy(adSlot, new Vgq(), 5, (VN) new nZD() { // from class: com.bytedance.sdk.openadsdk.component.ed.ZAy.1
                @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(int i7, String str) {
                    hfi.onError(i7, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, JXf jXf) {
                    ZAy.this.ZAy(zAy, jXf, context, adSlot, hfi, obEd);
                }
            });
        } else {
            this.ed.ZAy(adSlot, new Vgq(), 5, new lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.ed.ZAy.2
                @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(int i7, String str) {
                    hfi.onError(i7, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, JXf jXf) {
                    ZAy.this.ZAy(zAy, jXf, context, adSlot, hfi, obEd);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, JXf jXf, Context context, AdSlot adSlot, HFI hfi, OB ob2) {
        if (zAy.pc() != null && !zAy.pc().isEmpty()) {
            List<hjQ> listPc = zAy.pc();
            ArrayList arrayList = new ArrayList(listPc.size());
            for (hjQ hjq : listPc) {
                if (hjQ.ys(hjq) || (hjq != null && hjq.ojr())) {
                    PAGNativeAd pAGNativeAdZAy = ZAy(context, hjq, adSlot);
                    if (hfi instanceof PAGNativeAdLoadListener) {
                        arrayList.add(pAGNativeAdZAy);
                    }
                }
                if (hjQ.ys(hjq) && hjq.JA() != null && hjq.JA().par() != null) {
                    if (uLe.pc().pc(String.valueOf(hjq.mwh())) && uLe.pc().RW()) {
                        if (hjq.JA() != null) {
                            hjq.JA().HFI(1);
                        }
                        if (hjq.bC() != null) {
                            hjq.bC().HFI(1);
                        }
                        com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(hjq.DI()).JXf(), hjq);
                        edVarZAy.ZAy("material_meta", hjq);
                        edVarZAy.ZAy("ad_slot", adSlot);
                        com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(edVarZAy, null);
                    }
                    IPMiBroadcastReceiver.ZAy(context, hjq);
                }
            }
            boolean z3 = hfi instanceof PAGNativeAdLoadListener;
            if (z3 && !arrayList.isEmpty()) {
                if (adSlot != null && !TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(listPc.get(0), ob2.pc());
                }
                if (z3) {
                    ((PAGNativeAdLoadListener) hfi).onAdLoaded(arrayList.get(0));
                }
                if (jXf.ys() == null || jXf.ys().isEmpty()) {
                    return;
                }
                jXf.JXf(4);
                JXf.ZAy(jXf);
                return;
            }
            hfi.onError(-4, CjQ.ZAy(-4));
            jXf.ZAy(-4);
            jXf.JXf(4);
            JXf.ZAy(jXf);
            return;
        }
        hfi.onError(-3, CjQ.ZAy(-3));
        jXf.ZAy(-3);
        jXf.JXf(4);
        JXf.ZAy(jXf);
    }

    private PAGNativeAd ZAy(Context context, hjQ hjq, AdSlot adSlot) {
        if (hjq.zEM() != 2) {
            return new com.bytedance.sdk.openadsdk.ZAy.ed.ed(context, hjq, 5, adSlot);
        }
        if (hjq.JA() != null) {
            return new com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.ed(context, hjq, adSlot);
        }
        return new com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf(context, hjq, adSlot);
    }
}
