package com.bytedance.sdk.openadsdk.pc.ys.ZAy;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.pc.qQ;
import com.bytedance.sdk.openadsdk.pc.ys.ed.CjQ;
import com.bytedance.sdk.openadsdk.pc.ys.ed.GEA;
import com.bytedance.sdk.openadsdk.pc.ys.ed.HFI;
import com.bytedance.sdk.openadsdk.pc.ys.ed.JEb;
import com.bytedance.sdk.openadsdk.pc.ys.ed.TH;
import com.bytedance.sdk.openadsdk.pc.ys.ed.bzE;
import com.bytedance.sdk.openadsdk.pc.ys.ed.cMH;
import com.bytedance.sdk.openadsdk.pc.ys.ed.ed;
import com.bytedance.sdk.openadsdk.pc.ys.ed.pc;
import com.bytedance.sdk.openadsdk.pc.ys.ed.ys;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy {
    private static final Map<com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy, GEA> ZAy = Collections.synchronizedMap(new WeakHashMap());

    public static void JXf(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy, GEA.ZAy zAy2) {
        GEA gea;
        if (zAy == null || zAy2 == null || (gea = ZAy.get(zAy)) == null) {
            return;
        }
        JXf jXfPc = gea.pc();
        hjQ hjqYs = gea.ys();
        if (jXfPc == null || hjqYs == null) {
            return;
        }
        long jEd = zAy2.ed();
        long jPc = zAy2.pc();
        bzE bze = new bzE(zAy2.TH());
        bze.ZAy(zAy2.JXf());
        bze.ed(jPc);
        JSONObject jSONObjectZAy = ZAy(hjqYs, gea.ed(), gea.JXf(), jXfPc);
        int i7 = jXfPc.ys;
        if (i7 > 0) {
            try {
                jSONObjectZAy.put("play_time", i7);
            } catch (JSONException e2) {
                VN.ZAy("TTAD.VideoEventManager", "", e2);
            }
        }
        com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy3 = new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjqYs, pOH.ZAy(hjqYs), jSONObjectZAy, bze);
        zAy3.ZAy(zAy2.par());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jEd);
            jSONObject.put("percent", zAy2.qQ());
            ZAy(zAy3, "play_error", jSONObject);
        } catch (JSONException e10) {
            VN.ZAy("TTAD.VideoEventManager", "", e10);
        }
    }

    public static void pc(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy, GEA.ZAy zAy2) {
        GEA gea;
        if (zAy == null || zAy2 == null || (gea = ZAy.get(zAy)) == null) {
            return;
        }
        JXf jXfPc = gea.pc();
        hjQ hjqYs = gea.ys();
        if (jXfPc == null || hjqYs == null) {
            return;
        }
        long jEd = zAy2.ed();
        long jPc = zAy2.pc();
        ed edVar = new ed();
        edVar.ZAy(zAy2.JXf());
        edVar.ed(jPc);
        edVar.ZAy(zAy2.ys());
        edVar.ed(zAy2.HFI());
        com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy3 = new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjqYs, pOH.ZAy(hjqYs), ZAy(hjqYs, gea.ed(), gea.JXf(), jXfPc), edVar);
        zAy3.ZAy(zAy2.par());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jEd);
            jSONObject.put("percent", zAy2.qQ());
            ZAy(zAy3, "endcard_skip", jSONObject);
        } catch (JSONException e2) {
            VN.ZAy("TTAD.VideoEventManager", "", e2);
        }
        ZAy.remove(zAy);
    }

    public static void ys(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy, GEA.ZAy zAy2) {
        GEA gea;
        if (zAy == null || zAy2 == null || zAy2.cMH() <= 0 || (gea = ZAy.get(zAy)) == null) {
            return;
        }
        JXf jXfPc = gea.pc();
        hjQ hjqYs = gea.ys();
        if (jXfPc == null || hjqYs == null) {
            return;
        }
        long jPc = zAy2.pc();
        TH th = new TH();
        th.ZAy(zAy2.JXf());
        th.ed(jPc);
        th.ZAy(zAy2.cMH());
        JSONObject jSONObjectZAy = ZAy(hjqYs, gea.ed(), gea.JXf(), jXfPc);
        int i7 = jXfPc.ys;
        if (i7 > 0) {
            try {
                jSONObjectZAy.put("play_time", i7);
            } catch (JSONException e2) {
                VN.ZAy("TTAD.VideoEventManager", "", e2);
            }
        }
        com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy3 = new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjqYs, pOH.ZAy(hjqYs), jSONObjectZAy, th);
        zAy3.ZAy(zAy2.par());
        ZAy(zAy3, "play_buffer");
    }

    public static JSONObject ZAy(hjQ hjq, String str, int i7, JXf jXf) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("session_id", str);
            }
            if (i7 > 0) {
                jSONObject.put("play_type", String.valueOf(i7));
            }
            if (hjq != null) {
                com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = hjq.JA();
                if (edVarJA != null) {
                    jSONObject.put("video_resolution", edVarJA.JEb());
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Long.valueOf(edVarJA.ys()));
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, edVarJA.par());
                    jSONObject.put("player_type", jXf.YF());
                    jSONObject.put("video_encode_type", jXf.bzE() ? 1 : 0);
                }
                if (jXf.ZAy()) {
                    jSONObject.put("pag_json_data", new JSONObject(jXf.JXf().toString()).toString());
                }
                jSONObject.put("dp_creative_type", hjq.vi());
            }
        } catch (JSONException e2) {
            VN.ZAy("TTAD.VideoEventManager", "", e2);
        }
        return jSONObject;
    }

    public static void ed(com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy<JEb> zAy) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("load_video_cancel", zAy);
    }

    public static void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy, GEA.ZAy zAy2) {
        GEA gea;
        if (zAy == null || zAy2 == null || (gea = ZAy.get(zAy)) == null) {
            return;
        }
        JXf jXfPc = gea.pc();
        hjQ hjqYs = gea.ys();
        if (jXfPc == null || hjqYs == null) {
            return;
        }
        long jEd = zAy2.ed();
        long jPc = zAy2.pc();
        if (jPc <= 0 || jEd <= 0) {
            return;
        }
        ys ysVar = new ys();
        ysVar.ZAy(zAy2.JXf());
        ysVar.ed(jPc);
        JSONObject jSONObjectZAy = ZAy(hjqYs, gea.ed(), gea.JXf(), jXfPc);
        int i7 = jXfPc.ys;
        if (i7 > 0) {
            try {
                jSONObjectZAy.put("play_time", i7);
            } catch (JSONException e2) {
                VN.ZAy("TTAD.VideoEventManager", "", e2);
            }
        }
        com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy3 = new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjqYs, pOH.ZAy(hjqYs), jSONObjectZAy, ysVar);
        zAy3.ZAy(zAy2.par());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jEd);
            jSONObject.put("percent", zAy2.qQ());
            ZAy(zAy3, "feed_continue", jSONObject);
        } catch (JSONException e10) {
            VN.ZAy("TTAD.VideoEventManager", "", e10);
        }
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy<cMH> zAy) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("load_video_error", zAy);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:6|(1:8)(2:10|(10:12|14|29|15|(1:17)|20|23|(1:26)|27|28)(1:13))|9|14|29|15|(0)|20|23|(0)|27|28) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        com.bytedance.sdk.component.utils.VN.ZAy("TTAD.VideoEventManager", "", r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[Catch: JSONException -> 0x004e, TryCatch #0 {JSONException -> 0x004e, blocks: (B:15:0x0044, B:17:0x0048, B:20:0x0050), top: B:29:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ r11, com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy r12, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf r13) {
        /*
            if (r11 == 0) goto L78
            if (r12 == 0) goto L78
            if (r13 != 0) goto L8
            goto L78
        L8:
            java.lang.String r7 = com.bytedance.sdk.openadsdk.utils.zJF.ZAy()
            boolean r0 = r13.zJF()
            r8 = 1
            if (r0 == 0) goto L16
            r0 = 3
        L14:
            r9 = r0
            goto L28
        L16:
            int r0 = r11.DI()
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            boolean r0 = r0.ZAy(r13)
            if (r0 == 0) goto L26
            r9 = r8
            goto L28
        L26:
            r0 = 2
            goto L14
        L28:
            com.bytedance.sdk.openadsdk.pc.ys.ed.GEA r10 = new com.bytedance.sdk.openadsdk.pc.ys.ed.GEA
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0 = r10
            r3 = r7
            r4 = r9
            r5 = r13
            r6 = r11
            r0.<init>(r1, r3, r4, r5, r6)
            java.util.Map<com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy, com.bytedance.sdk.openadsdk.pc.ys.ed.GEA> r0 = com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy
            r0.put(r12, r10)
            org.json.JSONObject r12 = ZAy(r11, r7, r9, r13)
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.pOH.ZAy(r11)
            r1 = 0
            int r2 = r13.ys     // Catch: org.json.JSONException -> L4e
            if (r2 <= 0) goto L50
            java.lang.String r3 = "play_time"
            r12.put(r3, r2)     // Catch: org.json.JSONException -> L4e
            goto L50
        L4e:
            r2 = move-exception
            goto L5a
        L50:
            java.lang.String r2 = "is_mute"
            boolean r3 = r13.par()     // Catch: org.json.JSONException -> L4e
            r12.put(r2, r3)     // Catch: org.json.JSONException -> L4e
            goto L61
        L5a:
            java.lang.String r3 = "TTAD.VideoEventManager"
            java.lang.String r4 = ""
            com.bytedance.sdk.component.utils.VN.ZAy(r3, r4, r2)
        L61:
            com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy r2 = new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy
            r3 = 0
            r2.<init>(r11, r0, r12, r3)
            int r11 = r13.YF()
            r12 = -1
            if (r11 != r12) goto L6f
            goto L70
        L6f:
            r8 = r1
        L70:
            r2.ZAy(r8)
            java.lang.String r11 = "play_start"
            ZAy(r2, r11)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ, com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long JXf(JXf jXf) {
        if (jXf == null) {
            return 0L;
        }
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarYcf = jXf.bzE() ? jXf.ycf() : jXf.hjQ();
        if (edVarYcf != null) {
            return Double.valueOf(edVarYcf.HFI() * 1000.0d).longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String pc(JXf jXf) {
        return new File(jXf.ys(), jXf.uLe()).getAbsolutePath();
    }

    public static void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy, GEA.ZAy zAy2, qQ qQVar) {
        if (zAy == null || zAy2 == null) {
            return;
        }
        ys(zAy, zAy2);
        GEA gea = ZAy.get(zAy);
        if (gea == null) {
            return;
        }
        JXf jXfPc = gea.pc();
        hjQ hjqYs = gea.ys();
        if (jXfPc == null || hjqYs == null) {
            return;
        }
        long jEd = zAy2.ed();
        long jPc = zAy2.pc();
        HFI hfi = new HFI();
        hfi.ed(zAy2.JXf());
        hfi.ZAy(jPc);
        hfi.ZAy(zAy2.JEb());
        JSONObject jSONObjectZAy = ZAy(hjqYs, gea.ed(), gea.JXf(), jXfPc);
        int i7 = jXfPc.ys;
        if (i7 > 0) {
            try {
                jSONObjectZAy.put("play_time", i7);
            } catch (JSONException e2) {
                VN.ZAy("TTAD.VideoEventManager", "", e2);
            }
        }
        ZAy(zAy2, hjqYs, jSONObjectZAy);
        com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy3 = new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjqYs, pOH.ZAy(hjqYs), jSONObjectZAy, hfi);
        zAy3.ZAy(zAy2.par());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jEd);
            jSONObject.put("percent", zAy2.qQ());
            ZAy(zAy3, "feed_over", jSONObject, qQVar);
        } catch (JSONException e10) {
            VN.ZAy("TTAD.VideoEventManager", "", e10);
        }
        ZAy.remove(zAy);
    }

    public static void ZAy(Context context, com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy, GEA.ZAy zAy2, qQ qQVar) {
        GEA gea;
        if (context == null || zAy == null || zAy2 == null || (gea = ZAy.get(zAy)) == null) {
            return;
        }
        JXf jXfPc = gea.pc();
        hjQ hjqYs = gea.ys();
        if (jXfPc == null || hjqYs == null) {
            return;
        }
        if (!zAy2.par()) {
            ZAy(hjqYs, jXfPc, zAy2);
        }
        CjQ cjQ = new CjQ();
        cjQ.ZAy(zAy2.QgL() ? 1 : 0);
        cjQ.ed(CacheDirFactory.getICacheDir(hjqYs.DI()).ed(jXfPc));
        cjQ.ZAy(SystemClock.elapsedRealtime() - gea.ZAy());
        JSONObject jSONObjectZAy = ZAy(hjqYs, gea.ed(), gea.JXf(), jXfPc);
        int i7 = jXfPc.ys;
        if (i7 > 0) {
            try {
                jSONObjectZAy.put("play_time", i7);
            } catch (JSONException e2) {
                VN.ZAy("TTAD.VideoEventManager", "", e2);
            }
        }
        com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy3 = new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjqYs, pOH.ZAy(hjqYs), jSONObjectZAy, cjQ);
        zAy3.ZAy(zAy2.par());
        ZAy(zAy3, "feed_play", qQVar);
    }

    public static void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy, GEA.ZAy zAy2) {
        GEA gea;
        if (zAy == null || zAy2 == null || (gea = ZAy.get(zAy)) == null) {
            return;
        }
        JXf jXfPc = gea.pc();
        hjQ hjqYs = gea.ys();
        if (jXfPc == null || hjqYs == null) {
            return;
        }
        long jEd = zAy2.ed();
        long jPc = zAy2.pc();
        if (jPc <= 0 || jEd <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.ys.ed.qQ qQVar = new com.bytedance.sdk.openadsdk.pc.ys.ed.qQ();
        qQVar.ZAy(zAy2.JXf());
        qQVar.ed(jPc);
        JSONObject jSONObjectZAy = ZAy(hjqYs, gea.ed(), gea.JXf(), jXfPc);
        int i7 = jXfPc.ys;
        if (i7 > 0) {
            try {
                jSONObjectZAy.put("play_time", i7);
            } catch (Throwable th) {
                VN.ZAy("TTAD.VideoEventManager", "", th);
            }
        }
        ZAy(zAy2, hjqYs, jSONObjectZAy);
        com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy3 = new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjqYs, pOH.ZAy(hjqYs), jSONObjectZAy, qQVar);
        zAy3.ZAy(zAy2.par());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jEd);
            jSONObject.put("percent", zAy2.qQ());
            ZAy(zAy3, "feed_pause", jSONObject);
        } catch (JSONException e2) {
            VN.ZAy("TTAD.VideoEventManager", "", e2);
        }
    }

    private static void ZAy(GEA.ZAy zAy, hjQ hjq, JSONObject jSONObject) {
        if (hjq != null) {
            try {
                if (hjq.lB() != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("speed_type", hjq.lB().ed());
                    jSONObject2.put("speed", hjq.lB().ZAy());
                    jSONObject2.put("speed_duration", zAy.ZAy());
                    jSONObject.put("pag_json_data", jSONObject2.toString());
                }
            } catch (Throwable th) {
                VN.ZAy("TTAD.VideoEventManager", "", th);
            }
        }
    }

    public static void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy, GEA.ZAy zAy2, qQ qQVar) {
        if (zAy == null || zAy2 == null) {
            return;
        }
        ys(zAy, zAy2);
        GEA gea = ZAy.get(zAy);
        if (gea == null) {
            return;
        }
        JXf jXfPc = gea.pc();
        hjQ hjqYs = gea.ys();
        if (jXfPc == null || hjqYs == null) {
            return;
        }
        long jEd = zAy2.ed();
        long jPc = zAy2.pc();
        pc pcVar = new pc();
        pcVar.ed(zAy2.JXf());
        pcVar.ZAy(jPc);
        pcVar.ZAy(zAy2.CjQ());
        pcVar.ed(zAy2.JEb());
        JSONObject jSONObjectZAy = ZAy(hjqYs, gea.ed(), gea.JXf(), jXfPc);
        int i7 = jXfPc.ys;
        if (i7 > 0) {
            try {
                jSONObjectZAy.put("play_time", i7);
            } catch (JSONException e2) {
                VN.ZAy("TTAD.VideoEventManager", "", e2);
            }
        }
        ZAy(zAy2, hjqYs, jSONObjectZAy);
        com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy3 = new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjqYs, pOH.ZAy(hjqYs), jSONObjectZAy, pcVar);
        zAy3.ZAy(zAy2.par());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jEd);
            jSONObject.put("percent", zAy2.qQ());
            ZAy(zAy3, "feed_break", jSONObject, qQVar);
        } catch (JSONException e10) {
            VN.ZAy("TTAD.VideoEventManager", "", e10);
        }
    }

    public static void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed.ZAy zAy, boolean z3, String str) {
        GEA gea;
        if (zAy == null || (gea = ZAy.get(zAy)) == null) {
            return;
        }
        JXf jXfPc = gea.pc();
        hjQ hjqYs = gea.ys();
        if (jXfPc == null || hjqYs == null) {
            return;
        }
        JSONObject jSONObjectZAy = ZAy(hjqYs, gea.ed(), gea.JXf(), jXfPc);
        try {
            int i7 = jXfPc.ys;
            if (i7 > 0) {
                jSONObjectZAy.put("play_time", i7);
            }
            jSONObjectZAy.put("is_mute", z3 ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IPortraitService.FROM, str);
            jSONObjectZAy.put("pag_json_data", jSONObject);
        } catch (JSONException e2) {
            VN.ZAy("TTAD.VideoEventManager", "", e2);
        }
        ZAy(new com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy(hjqYs, pOH.ZAy(hjqYs), jSONObjectZAy, null), "mute_state_change");
    }

    private static void ZAy(com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy, String str) {
        ZAy(zAy, str, (JSONObject) null, (qQ) null);
    }

    private static void ZAy(com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy, String str, JSONObject jSONObject) {
        ZAy(zAy, str, jSONObject, (qQ) null);
    }

    private static void ZAy(com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy, String str, qQ qQVar) {
        ZAy(zAy, str, (JSONObject) null, qQVar);
    }

    private static void ZAy(final com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy, String str, final JSONObject jSONObject, final qQ qQVar) {
        if (zAy == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (zAy.ys() && !TextUtils.isEmpty(zAy.ed())) {
            String strEd = zAy.ed();
            strEd.getClass();
            if (strEd.equals("stream") || strEd.equals("embeded_ad")) {
                str = "customer_".concat(String.valueOf(str));
            }
        }
        final String str2 = str;
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), zAy.ZAy(), zAy.ed(), str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.1
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                qQ qQVar2;
                try {
                    JSONObject jSONObjectJXf = zAy.JXf();
                    if (zAy.pc() != null) {
                        zAy.pc().ZAy(jSONObjectJXf);
                    }
                    if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (qQVar2 = qQVar) != null) {
                        qQVar2.ZAy(jSONObjectJXf);
                    }
                    jSONObject.put("ad_extra_data", jSONObjectJXf.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    private static void ZAy(final hjQ hjq, final JXf jXf, final GEA.ZAy zAy) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy();
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("pangle_video_play_state", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.2
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", ZAy.JXf(jXf));
                jSONObject.put("player_duration", zAy.pc());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", jXf.NJ());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, ZAy.pc(jXf));
                jSONObject.put("player_type", jXf.YF());
                com.bytedance.sdk.openadsdk.GEA.ZAy.pc pcVarZAy = com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("pangle_video_play_state");
                hjQ hjq2 = hjq;
                return pcVarZAy.ZAy(hjq2 != null ? hjq2.GQ() : 0).ed(jSONObject.toString());
            }
        });
    }
}
