package com.bytedance.sdk.openadsdk.core.QgL.ys;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.ed.ZAy.qQ;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.pc.ys.ed.JEb;
import com.bytedance.sdk.openadsdk.pc.ys.ed.QgL;
import com.bytedance.sdk.openadsdk.pc.ys.ed.cMH;
import com.bytedance.sdk.openadsdk.pc.ys.ed.par;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static final com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy ZAy = new com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ed.ZAy();

    /* JADX INFO: Access modifiers changed from: private */
    public static void JXf(JXf jXf, hjQ hjq, AdSlot adSlot) {
        if (ZAy(jXf)) {
            com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ed((com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy<JEb>) new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjq, pOH.JXf(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(hjq, (String) null, -1, jXf), new JEb(jXf.NJ(), jXf.HFI())));
        }
    }

    private static boolean ZAy(JXf jXf) {
        return true;
    }

    private static void ed(JXf jXf, hjQ hjq, AdSlot adSlot) {
        if (ZAy(jXf)) {
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("load_video_start", new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjq, pOH.JXf(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(hjq, (String) null, -1, jXf), new par(jXf.NJ(), jXf.TH() ? jXf.QgL() : jXf.HFI())));
        }
    }

    public static void ZAy(final JXf jXf, final ZAy.InterfaceC0046ZAy interfaceC0046ZAy) {
        hjQ hjq;
        AdSlot adSlot;
        if ((jXf.HFI() > 0 || jXf.TH()) && jXf.YF() != -2) {
            if (jXf.YF() != 1) {
                jXf.ys(6000);
                jXf.HFI(6000);
                jXf.qQ(6000);
                boolean z3 = jXf.ys("material_meta") != null && (jXf.ys("material_meta") instanceof hjQ);
                boolean z7 = jXf.ys("ad_slot") != null && (jXf.ys("ad_slot") instanceof AdSlot);
                if (z3 && z7) {
                    hjq = (hjQ) jXf.ys("material_meta");
                    AdSlot adSlot2 = (AdSlot) jXf.ys("ad_slot");
                    ed(jXf, hjq, adSlot2);
                    adSlot = adSlot2;
                } else {
                    hjq = null;
                    adSlot = null;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final hjQ hjq2 = hjq;
                final AdSlot adSlot3 = adSlot;
                final ZAy.InterfaceC0046ZAy interfaceC0046ZAy2 = new ZAy.InterfaceC0046ZAy() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.1
                    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                    public void ZAy(JXf jXf2, int i7) {
                        ZAy.InterfaceC0046ZAy interfaceC0046ZAy3 = interfaceC0046ZAy;
                        if (interfaceC0046ZAy3 != null) {
                            interfaceC0046ZAy3.ZAy(jXf2, i7);
                        }
                        if (hjq2 == null || adSlot3 == null) {
                            return;
                        }
                        ZAy.ed(jXf, hjq2, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime);
                    }

                    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                    public void ed(JXf jXf2, int i7) {
                        AdSlot adSlot4;
                        ZAy.InterfaceC0046ZAy interfaceC0046ZAy3 = interfaceC0046ZAy;
                        if (interfaceC0046ZAy3 != null) {
                            interfaceC0046ZAy3.ZAy(jXf2, i7);
                        }
                        hjQ hjq3 = hjq2;
                        if (hjq3 != null && (adSlot4 = adSlot3) != null) {
                            ZAy.JXf(jXf, hjq3, adSlot4);
                        }
                        jXf.uLe();
                    }

                    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                    public void ZAy(JXf jXf2, int i7, String str) {
                        ZAy.InterfaceC0046ZAy interfaceC0046ZAy3 = interfaceC0046ZAy;
                        if (interfaceC0046ZAy3 != null) {
                            interfaceC0046ZAy3.ZAy(jXf2, i7, str);
                        }
                        if (hjq2 == null || adSlot3 == null) {
                            return;
                        }
                        ZAy.ed(jXf, hjq2, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime, i7, str);
                    }
                };
                if (!ZAy(jXf.NJ())) {
                    if (interfaceC0046ZAy != null) {
                        interfaceC0046ZAy.ZAy(jXf, 404, "unexpected url: " + jXf.NJ());
                    }
                    ed(jXf, hjq, adSlot, SystemClock.elapsedRealtime() - jElapsedRealtime, -1, "video url is invalid");
                    return;
                }
                CjQ cjQ = new CjQ("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ZAy.ZAy.ZAy(uLe.ZAy(), jXf, interfaceC0046ZAy2);
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                };
                if (Dvk.HFI()) {
                    Dvk.ed(cjQ);
                    return;
                } else {
                    cjQ.run();
                    return;
                }
            }
        }
        if (interfaceC0046ZAy != null) {
            interfaceC0046ZAy.ZAy(jXf, 100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(JXf jXf, hjQ hjq, AdSlot adSlot, long j, int i7, String str) {
        if (ZAy(jXf)) {
            String strJXf = pOH.JXf(adSlot.getDurationSlotType());
            JSONObject jSONObjectZAy = com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(hjq, (String) null, -1, jXf);
            cMH cmh = new cMH();
            cmh.ZAy(jXf.NJ());
            cmh.ZAy(jXf.HFI());
            cmh.ed(j);
            cmh.ZAy(i7);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            cmh.ed(str);
            cmh.JXf("");
            com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy((com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy<cMH>) new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjq, strJXf, jSONObjectZAy, cmh));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(JXf jXf, hjQ hjq, AdSlot adSlot, long j) {
        if (ZAy(jXf)) {
            String strJXf = pOH.JXf(adSlot.getDurationSlotType());
            JSONObject jSONObjectZAy = com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(hjq, (String) null, -1, jXf);
            QgL qgL = new QgL();
            qgL.ZAy(jXf.NJ());
            qgL.ZAy(jXf.HFI());
            qgL.ed(j);
            if (jXf.lw() == 1) {
                qgL.JXf(1L);
            } else {
                qgL.JXf(0L);
            }
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("load_video_success", new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjq, strJXf, jSONObjectZAy, qgL));
        }
    }

    public static boolean ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str = "https:" + str.substring(4);
        }
        return qQ.JXf(str) != null;
    }
}
