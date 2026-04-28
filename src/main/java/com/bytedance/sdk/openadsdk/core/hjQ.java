package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import com.applovin.impl.N;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.OB;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.vodsetting.Module;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class hjQ implements lw<com.bytedance.sdk.openadsdk.pc.ZAy> {
    private final Context ZAy;

    public static class ZAy {
        public final com.bytedance.sdk.openadsdk.core.model.ZAy CjQ;
        final int HFI;
        final String JEb;
        final long JXf;
        final int ZAy;
        final ArrayList<Integer> cMH;
        final long ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        final int f18532pc;
        final String qQ;
        final String ys;

        private ZAy(String str, int i7, int i9, String str2, int i10, String str3, com.bytedance.sdk.openadsdk.core.model.ZAy zAy, long j, long j9, ArrayList<Integer> arrayList) {
            this.ZAy = i7;
            this.f18532pc = i9;
            this.ys = str2;
            this.qQ = str3;
            this.CjQ = zAy;
            this.JEb = str;
            this.HFI = i10;
            this.ed = j;
            this.JXf = j9;
            this.cMH = arrayList;
        }

        public static ZAy ZAy(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Vgq vgq) {
            String strOptString = jSONObject.optString(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID);
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString(CampaignEx.JSON_KEY_DESC);
            String strOptString3 = jSONObject.optString("request_id");
            int iOptInt3 = jSONObject.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.ZAy, ArrayList<Integer>> pairZAy = com.bytedance.sdk.openadsdk.core.ed.ZAy(jSONObject, adSlot, vgq);
            return pairZAy == null ? new ZAy(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, null, jOptLong, jOptLong2, null) : new ZAy(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, (com.bytedance.sdk.openadsdk.core.model.ZAy) pairZAy.first, jOptLong, jOptLong2, (ArrayList) pairZAy.second);
        }
    }

    public static class ed {
        public final com.bytedance.sdk.openadsdk.core.model.ms JXf;
        public final int ZAy;
        public final boolean ed;

        private ed(int i7, boolean z3, com.bytedance.sdk.openadsdk.core.model.ms msVar) {
            this.ZAy = i7;
            this.ed = z3;
            this.JXf = msVar;
        }

        public static ed ZAy(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt(Module.ResponseKey.Code);
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.model.ms msVar = new com.bytedance.sdk.openadsdk.core.model.ms();
            if (jSONObjectOptJSONObject != null) {
                try {
                    msVar.ZAy(jSONObjectOptJSONObject.optInt("reason"));
                    msVar.ed(jSONObjectOptJSONObject.optInt("corp_type"));
                    msVar.JXf(jSONObjectOptJSONObject.optInt(CampaignEx.JSON_KEY_REWARD_AMOUNT));
                    msVar.ZAy(jSONObjectOptJSONObject.optString(CampaignEx.JSON_KEY_REWARD_NAME));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", th.getMessage());
                }
            }
            return new ed(iOptInt, zOptBoolean, msVar);
        }
    }

    public hjQ(Context context) {
        this.ZAy = context;
    }

    @DungeonFlag
    private void HFI(JSONObject jSONObject) {
        try {
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, pOH.HFI());
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, pOH.qQ());
            jSONObject.put("version", pOH.CjQ());
        } catch (Exception unused) {
        }
    }

    private boolean JXf(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.bytedance.sdk.openadsdk.core.hjQ] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.bytedance.sdk.openadsdk.core.hjQ] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map] */
    public void ed(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.Vgq vgq, final int i7, final lw.ZAy zAy) {
        Object obj;
        Object edVar;
        com.bytedance.sdk.openadsdk.core.model.ZAy zAy2;
        ?? r12 = this;
        if (!uLe.pc().JJJ()) {
            zAy.ZAy(40060, CjQ.ZAy(40060));
            return;
        }
        boolean zJXf = com.bytedance.sdk.openadsdk.nZD.ZAy.JXf();
        if (!zJXf) {
            bzE.HFI();
        }
        final com.bytedance.sdk.openadsdk.core.model.JXf jXf = new com.bytedance.sdk.openadsdk.core.model.JXf();
        jXf.ZAy(adSlot);
        if (!com.bytedance.sdk.openadsdk.core.settings.JEb.ZAy()) {
            if (zAy != null) {
                zAy.ZAy(1000, "Ad request is temporarily paused, Please contact your AM");
                jXf.ZAy(1000);
                com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
                return;
            }
            return;
        }
        if (!uLe.pc().pOH()) {
            if (zAy != null) {
                zAy.ZAy(-16, CjQ.ZAy(-16));
                jXf.ZAy(1001);
                com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
                return;
            }
            return;
        }
        if (zAy == null) {
            return;
        }
        if (r12.pc(adSlot.getCodeId())) {
            zAy.ZAy(-8, CjQ.ZAy(-8));
            return;
        }
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) && !vgq.HFI) {
            jXf.ed(2);
            jXf.ZAy(adSlot.getBidAdm());
            if (com.bytedance.sdk.component.utils.GEA.pc()) {
                com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ.ed.ZAy(adSlot.getBidAdm());
            }
            if (uLe.pc().XC() && RMZ.ZAy().pc() == 1) {
                pOH.ZAy("Pangle_Debug_Mode", adSlot.getBidAdm(), r12.ZAy);
            }
            try {
                JSONObject jSONObjectZAy = r12.ZAy(new JSONObject(adSlot.getBidAdm()));
                if (jSONObjectZAy == null) {
                    jXf.JXf(12);
                    r12.ZAy(zAy, jXf);
                    return;
                }
                ZAy ZAy2 = ZAy.ZAy(jSONObjectZAy, adSlot, vgq);
                jXf.ZAy(ZAy2.cMH);
                QgL.ZAy(ZAy2.JEb);
                int i9 = ZAy2.f18532pc;
                if (i9 != 20000) {
                    zAy.ZAy(i9, ZAy2.ys);
                    jXf.ZAy(ZAy2.f18532pc);
                    jXf.JXf(9);
                    com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.ZAy zAy3 = ZAy2.CjQ;
                if (zAy3 == null) {
                    jXf.JXf(13);
                    r12.ZAy(zAy, jXf);
                    return;
                }
                if (zAy3.pc() != null && !ZAy2.CjQ.pc().isEmpty()) {
                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(ZAy2.CjQ.pc().get(0));
                }
                r12.ZAy(ZAy2.CjQ);
                if (r12.ZAy(ZAy2.CjQ, zAy)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.par.JXf.pc.ZAy(ZAy2.CjQ);
                zAy.ZAy(ZAy2.CjQ, jXf);
                Map<String, com.bytedance.sdk.openadsdk.core.model.hjQ> mapZAy = com.bytedance.sdk.openadsdk.core.model.ZAy.ZAy(ZAy2.CjQ);
                if (mapZAy != null) {
                    com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(mapZAy);
                }
                r12.ed(ZAy2.CjQ);
                com.bytedance.sdk.openadsdk.core.pc.ZAy.ZAy().ZAy(ZAy2.CjQ);
                return;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.ZAy("NetApiImpl", "get ad error: ", th);
                jXf.JXf(14);
                jXf.ed(th.getMessage());
                r12.ZAy(zAy, jXf);
                return;
            }
        }
        if (vgq != null && !TextUtils.isEmpty(vgq.QgL)) {
            try {
                JSONObject jSONObjectZAy2 = r12.ZAy(new JSONObject(vgq.QgL));
                if (jSONObjectZAy2 != null) {
                    ZAy ZAy3 = ZAy.ZAy(jSONObjectZAy2, adSlot, vgq);
                    VN vn = vgq.TH;
                    if (vn != null && (zAy2 = ZAy3.CjQ) != null && vn.ZAy(zAy2)) {
                        com.bytedance.sdk.openadsdk.core.par.JXf.pc.ZAy(zAy2);
                        zAy.ZAy(zAy2, jXf);
                        return;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObjectZAy3 = ZAy(adSlot, vgq, i7);
        if (jSONObjectZAy3 == null) {
            zAy.ZAy(-9, CjQ.ZAy(-9));
            jXf.ZAy(-9);
            com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
            return;
        }
        if (uLe.pc().XC() && RMZ.ZAy().pc() == 1) {
            pOH.ZAy("Pangle_Debug_Mode", jSONObjectZAy3.toString(), r12.ZAy);
        }
        String strZAy = pOH.ZAy("/api/ad/union/sdk/get_ads/", true, false);
        final com.bytedance.sdk.component.qQ.ed.pc pcVarEd = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().ed();
        try {
            pcVarEd.ed(com.bytedance.sdk.openadsdk.CjQ.pc.ZAy(pcVarEd, strZAy));
        } catch (Exception unused2) {
        }
        pcVarEd.ZAy(jSONObjectZAy3.toString(), uLe.pc().GEA());
        Map<String, String> mapZAy2 = com.bytedance.sdk.openadsdk.core.JEb.JXf.ZAy(strZAy, jSONObjectZAy3.toString());
        if (mapZAy2 != null && mapZAy2.size() > 0) {
            for (String str : mapZAy2.keySet()) {
                try {
                    pcVarEd.ed(str, mapZAy2.get(str));
                } catch (Exception e2) {
                    com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", e2.getMessage());
                }
            }
        }
        try {
            pcVarEd.ed(Command.HTTP_HEADER_USER_AGENT, pOH.pc());
            r12.ZAy(pcVarEd, jSONObjectZAy3);
        } catch (Exception unused3) {
        }
        final OB obEd = OB.ed();
        final Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
        boolean z3 = JEb.ed().uLe() && requestExtraMap != null;
        if (z3) {
            requestExtraMap.put("pgad_start", obEd);
        }
        pcVarEd.ZAy(10);
        pcVarEd.ZAy("get_ad");
        com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.8
            @Override // com.bytedance.sdk.openadsdk.uLe.pc
            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyE = N.e("get_ad");
                zAyE.JXf(adSlot.getCodeId());
                zAyE.pc(pOH.JXf(adSlot.getDurationSlotType()));
                return zAyE;
            }
        });
        if (com.bytedance.sdk.component.utils.GEA.pc()) {
            Thread.currentThread().getName();
        }
        if (zJXf) {
            try {
                com.bytedance.sdk.component.qQ.ed edVarZAy = pcVarEd.ZAy();
                if (edVarZAy == null) {
                    edVar = new com.bytedance.sdk.component.qQ.ed(false, 5001, "response is null, content type is not support!!", null, "REQUEST_BODY_NULL", 1L, 1L);
                }
                com.bytedance.sdk.component.qQ.ed edVar2 = edVarZAy;
                try {
                    if (edVar2.HFI()) {
                        edVar = requestExtraMap;
                        r12 = 0;
                        ZAy(pcVarEd, edVar2, z3, requestExtraMap, obEd, adSlot, jXf, zAy, vgq, i7);
                    } else {
                        Map<String, Object> map = requestExtraMap;
                        r12 = 0;
                        ZAy(pcVarEd, new IOException(edVar2.ed()), edVar2, adSlot, z3, map, zAy, jXf);
                        com.bytedance.sdk.openadsdk.utils.nZD.ZAy(pcVarEd.pc());
                        edVar = map;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r12 = r12;
                    obj = edVar;
                    ZAy(pcVarEd, new IOException(th.getMessage()), new com.bytedance.sdk.component.qQ.ed(false, 5002, "execute method throw exception", null, "REQUEST_BODY_EXCEPTION", 1L, 1L), adSlot, z3, obj, zAy, jXf);
                }
            } catch (Throwable th3) {
                th = th3;
                obj = requestExtraMap;
                r12 = 0;
            }
        } else {
            final boolean z7 = z3;
            pcVarEd.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ed() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.9
                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf2, com.bytedance.sdk.component.qQ.ed edVar3) {
                    hjQ.this.ZAy(jXf2, edVar3, z7, (Map<String, Object>) requestExtraMap, obEd, adSlot, jXf, zAy, vgq, i7);
                }

                @Override // com.bytedance.sdk.component.qQ.ZAy.ed
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf2, IOException iOException, com.bytedance.sdk.component.qQ.ed edVar3) {
                    hjQ.this.ZAy(pcVarEd, iOException, edVar3, adSlot, z7, (Map<String, Object>) requestExtraMap, zAy, jXf);
                    if (jXf2 != null) {
                        com.bytedance.sdk.openadsdk.utils.nZD.ZAy(jXf2.pc());
                    }
                }
            });
            r12 = 0;
        }
        com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(r12);
    }

    private boolean pc(String str) {
        if (com.bytedance.sdk.openadsdk.core.qQ.ed.ZAy()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.qQ.ed.ZAy(str)) {
            return false;
        }
        String strEd = com.bytedance.sdk.openadsdk.core.qQ.ed.ed();
        if (!TextUtils.isEmpty(strEd)) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(strEd, System.currentTimeMillis());
        }
        return true;
    }

    private boolean ys(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString(PglCryptUtils.KEY_MESSAGE).equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    @DungeonFlag
    private JSONObject JXf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", JEb.ed().pc());
            jSONObject.put("name", JEb.ed().CjQ());
            HFI(jSONObject);
            Context contextZAy = uLe.ZAy();
            String packageResourcePath = "";
            if (contextZAy != null) {
                try {
                    packageResourcePath = contextZAy.getPackageResourcePath();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());
                }
            }
            jSONObject.put("package_install_path", packageResourcePath);
            int i7 = 0;
            jSONObject.put("is_paid_app", false);
            jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.ed.qQ());
            jSONObject.put("app_running_time", (System.currentTimeMillis() - bzE.ZAy()) / 1000);
            jSONObject.put("fmwname", DeviceUtils.cMH());
            jSONObject.put("is_init", bzE.ys() ? 1 : 0);
            if (contextZAy != null) {
                int rotation = ((WindowManager) contextZAy.getSystemService("window")).getDefaultDisplay().getRotation();
                if (rotation == 0) {
                    i7 = 1;
                } else if (rotation == 1) {
                    i7 = 3;
                } else if (rotation == 2) {
                    i7 = 2;
                } else if (rotation == 3) {
                    i7 = 4;
                }
                jSONObject.put("orientation_support", new JSONArray().put(i7));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private byte[] ys(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            gZIPOutputStream2.write(str.getBytes("utf-8"));
                            try {
                                gZIPOutputStream2.close();
                            } catch (IOException e2) {
                                com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", e2.toString());
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                        } catch (IOException e10) {
                            e = e10;
                            gZIPOutputStream = gZIPOutputStream2;
                            com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", e.toString());
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e11) {
                                    com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", e11.toString());
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        } catch (Throwable th) {
                            th = th;
                            gZIPOutputStream = gZIPOutputStream2;
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e12) {
                                    com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", e12.toString());
                                }
                            }
                            if (byteArrayOutputStream == null) {
                                throw th;
                            }
                            byteArrayOutputStream.toByteArray();
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (IOException e13) {
                                com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", e13.toString());
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e14) {
                    e = e14;
                }
            } catch (IOException e15) {
                e = e15;
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        } catch (IOException e16) {
            com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", e16.toString());
        }
        return byteArray;
    }

    @DungeonFlag
    private JSONObject ZAy(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Vgq vgq, int i7) {
        int i9;
        int i10;
        int i11;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String strYs = (vgq == null || TextUtils.isEmpty(vgq.ZAy)) ? pOH.ys() : vgq.ZAy;
            if (i7 == 7) {
                if (vgq != null && (i11 = vgq.ed) > 0) {
                    jSONObject2.put("req_type", i11);
                }
            } else if (i7 == 8) {
                if (vgq != null && (i10 = vgq.JXf) > 0) {
                    jSONObject2.put("req_type", i10);
                }
            } else if (i7 == 3 && vgq != null && (i9 = vgq.f18545pc) > 0) {
                jSONObject2.put("req_type", i9);
            }
            try {
                String strJEb = uLe.pc().JEb();
                String strYF = uLe.pc().YF();
                if (strJEb != null && strYF != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("version", strJEb);
                    jSONObject3.put("param", strYF);
                    jSONObject2.put("abtest", jSONObject3);
                }
            } catch (Throwable unused) {
            }
            jSONObject2.put("request_id", strYs);
            pOH.ZAy(jSONObject2);
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("js_render_ver", com.bytedance.sdk.openadsdk.core.CjQ.QgL.ed());
            jSONObject2.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.CjQ.QgL.JXf());
            jSONObject2.put(ITTVideoEngineEventSource.KEY_SOURCE_TYPE, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
            jSONObject2.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, JXf());
            jSONObject2.put("device", DeviceUtils.ZAy(this.ZAy, true));
            jSONObject2.put("user", ZAy(adSlot));
            jSONObject2.put("ua", pOH.pc());
            jSONObject2.put("channel", "main");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(ZAy(adSlot, i7, vgq));
            jSONObject2.put("adslots", jSONArray);
            ZAy(jSONObject2, vgq);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject2.put(CampaignEx.JSON_KEY_ST_TS, jCurrentTimeMillis);
            String strConcat = "";
            if (adSlot.getCodeId() != null && strYs != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(adSlot.getCodeId()).concat(strYs);
            }
            jSONObject2.put("req_sign", com.bytedance.sdk.component.utils.ys.ZAy(strConcat));
            if (com.bytedance.sdk.openadsdk.core.JEb.JXf.ys() != 0) {
                jSONObject2.put("pglx", String.valueOf(com.bytedance.sdk.openadsdk.core.JEb.JXf.ys()));
            }
            jSONObject2.put("adx_id", JEb.ed().ycf());
            com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy(jSONObject2);
            jSONObject = ZAy(PangleEncryptConstant.CryptDataScene.GET_ADS, jSONObject2);
            if (jSONObject != null) {
                jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
                jSONObject.put("oversea_version_type", 1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("body data exception", th);
        }
        return jSONObject;
    }

    private Map<String, String> pc(JSONObject jSONObject) {
        HashMap mapQ = N.q(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/json; charset=utf-8");
        if (JXf(jSONObject)) {
            mapQ.put("Content-Encoding", "union_sdk_encode");
        }
        return mapQ;
    }

    public static JSONArray JXf(String str) {
        try {
            Set<com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy> setZAy = com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy(str);
            if (setZAy != null && setZAy.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.cMH.ZAy.ZAy zAy : setZAy) {
                    if (zAy != null && !TextUtils.isEmpty(zAy.ys())) {
                        JSONObject jSONObject = new JSONObject();
                        String[] strArrSplit = zAy.ZAy().split("_");
                        if (strArrSplit.length == 2) {
                            jSONObject.put("id", strArrSplit[1]);
                            jSONObject.put("md5", zAy.ed());
                            jSONArray.put(jSONObject);
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.ZAy("NetApiImpl", "getUgenParentTplIds: ", e2);
            return null;
        }
    }

    private void ZAy(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.Vgq vgq) {
        JSONArray jSONArray;
        if (vgq == null || (jSONArray = vgq.ys) == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw
    public void ZAy(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Vgq vgq, int i7, VN vn) {
        if (!vgq.HFI && TextUtils.isEmpty(adSlot.getBidAdm())) {
            if (!ZAy(vgq) && vn != null) {
                String strZAy = vn.ZAy();
                if (!TextUtils.isEmpty(strZAy)) {
                    vgq.QgL = strZAy;
                    vgq.TH = vn;
                }
            }
            ZAy(adSlot, vgq, i7, (lw.ZAy) vn);
            return;
        }
        ZAy(adSlot, vgq, i7, (lw.ZAy) vn);
    }

    private boolean ZAy(com.bytedance.sdk.openadsdk.core.model.Vgq vgq) {
        if (vgq != null) {
            return vgq.ed == 2 || vgq.JXf == 2 || vgq.f18545pc == 2;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw
    public void ZAy(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.Vgq vgq, final int i7, lw.ZAy zAy) {
        if (vgq != null && (vgq.ed == 2 || vgq.JXf == 2 || vgq.f18545pc == 2)) {
            adSlot.setPreload(true);
        }
        final com.bytedance.sdk.openadsdk.core.ZAy.ZAy zAy2 = new com.bytedance.sdk.openadsdk.core.ZAy.ZAy(zAy, adSlot, (adSlot.isPreload() || vgq == null || vgq.HFI) ? false : true);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            bzE.ed().post(new com.bytedance.sdk.component.CjQ.CjQ("getAd") { // from class: com.bytedance.sdk.openadsdk.core.hjQ.1
                @Override // java.lang.Runnable
                public void run() {
                    hjQ.this.ed(adSlot, vgq, i7, zAy2);
                }
            });
        } else {
            ed(adSlot, vgq, i7, zAy2);
        }
        if (com.bytedance.sdk.openadsdk.nZD.ZAy.JXf()) {
            bzE.qQ();
        }
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjqHFI;
        if (zAy == null || (hjqHFI = zAy.HFI()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.settings.TH.lU(hjqHFI.INq());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.component.qQ.ed.pc pcVar, IOException iOException, com.bytedance.sdk.component.qQ.ed edVar, final AdSlot adSlot, boolean z3, Map<String, Object> map, lw.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
        String message;
        int iZAy;
        com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.10
            @Override // com.bytedance.sdk.openadsdk.uLe.pc
            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyE = N.e("get_ad");
                zAyE.JXf(adSlot.getCodeId());
                zAyE.pc(pOH.JXf(adSlot.getDurationSlotType()));
                zAyE.ZAy(BuildConfig.VERSION_NAME);
                return zAyE;
            }
        });
        if (edVar != null) {
            message = edVar.ed();
        } else if (iOException != null) {
            message = iOException.getMessage();
        } else {
            message = "";
        }
        OB obEd = OB.ed();
        if (z3) {
            map.put("pgad_end", Long.valueOf(obEd.ZAy));
        }
        if (uLe.pc().XC() && RMZ.ZAy().pc() == 1) {
            pOH.ZAy("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, this.ZAy);
        }
        if (edVar != null) {
            iZAy = edVar.ZAy();
        } else {
            iZAy = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? 601 : 602;
        }
        if (zAy != null) {
            zAy.ZAy(iZAy, message);
        }
        jXf.ZAy(iZAy);
        jXf.JXf(10);
        jXf.ed(message);
        com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
        com.bytedance.sdk.openadsdk.pc.ZAy.HFI.JXf.incrementAndGet();
        com.bytedance.sdk.openadsdk.pc.ZAy.HFI.ZAy.incrementAndGet();
        com.bytedance.sdk.openadsdk.pc.ZAy.HFI.qQ.incrementAndGet();
        com.bytedance.sdk.openadsdk.pc.ZAy.HFI.ys();
        com.bytedance.sdk.openadsdk.pc.ZAy.HFI.ZAy(iZAy, message);
        com.bytedance.sdk.openadsdk.pc.ZAy.HFI.JXf();
        com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("get_ad", pcVar.pc(), iZAy, message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar, boolean z3, Map<String, Object> map, OB ob2, final AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.JXf jXf2, lw.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.Vgq vgq, int i7) {
        String str;
        lw.ZAy zAy2;
        com.bytedance.sdk.openadsdk.core.model.JXf jXf3;
        com.bytedance.sdk.openadsdk.core.model.RMZ rmz;
        if (z3) {
            map.put("pgad_end", ob2);
        }
        if (edVar == null) {
            return;
        }
        if (edVar.HFI()) {
            com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.11
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyE = N.e("get_ad");
                    zAyE.JXf(adSlot.getCodeId());
                    zAyE.pc(pOH.JXf(adSlot.getDurationSlotType()));
                    zAyE.ZAy(BuildConfig.VERSION_NAME);
                    return zAyE;
                }
            });
            com.bytedance.sdk.openadsdk.pc.ZAy.HFI.ed.incrementAndGet();
            com.bytedance.sdk.openadsdk.pc.ZAy.HFI.ZAy.incrementAndGet();
            try {
                OB obEd = OB.ed();
                String strPc = edVar.pc();
                jXf2.ZAy(strPc);
                JSONObject jSONObject = new JSONObject(strPc);
                if (uLe.pc().XC() && RMZ.ZAy().pc() == 1) {
                    pOH.ZAy("Pangle_Debug_Mode", jSONObject.toString(), this.ZAy);
                }
                JSONObject jSONObjectZAy = ZAy(jSONObject);
                if (jSONObjectZAy == null) {
                    jXf2.JXf(12);
                    ZAy(zAy, jXf2);
                    com.bytedance.sdk.openadsdk.pc.ZAy.HFI.HFI.incrementAndGet();
                    com.bytedance.sdk.openadsdk.pc.ZAy.HFI.JXf();
                    return;
                }
                ZAy ZAy2 = ZAy.ZAy(jSONObjectZAy, adSlot, vgq);
                jXf2.ZAy(ZAy2.cMH);
                QgL.ZAy(ZAy2.JEb);
                int i9 = ZAy2.f18532pc;
                if (i9 != 20000) {
                    jXf2.ZAy(i9);
                    if (!uLe.pc().uH() && ZAy2.f18532pc == 40029) {
                        zAy.ZAy(-100, CjQ.ZAy(-100));
                    } else {
                        zAy.ZAy(ZAy2.f18532pc, ZAy2.ys);
                    }
                    jXf2.JXf(9);
                    com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf2);
                    com.bytedance.sdk.openadsdk.pc.ZAy.HFI.HFI.incrementAndGet();
                    com.bytedance.sdk.openadsdk.pc.ZAy.HFI.JXf();
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.ZAy zAy3 = ZAy2.CjQ;
                if (zAy3 == null) {
                    jXf2.JXf(13);
                    ZAy(zAy, jXf2);
                    com.bytedance.sdk.openadsdk.pc.ZAy.HFI.ys.incrementAndGet();
                    com.bytedance.sdk.openadsdk.pc.ZAy.HFI.JXf();
                    return;
                }
                if (ZAy(zAy3, zAy)) {
                    return;
                }
                ZAy2.CjQ.JXf(strPc);
                OB obEd2 = OB.ed();
                if (vgq != null && (rmz = vgq.par) != null) {
                    rmz.ZAy(ob2, obEd, ZAy2.ZAy, obEd2);
                }
                byte b8 = com.bytedance.sdk.openadsdk.nZD.ZAy.pc() && i7 == 1;
                if (b8 != false && ZAy2.CjQ.pc() != null && !ZAy2.CjQ.pc().isEmpty()) {
                    com.bytedance.sdk.openadsdk.core.model.hjQ hjq = ZAy2.CjQ.pc().get(0);
                    String strJXf = pOH.JXf(i7);
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    long jZAy = 0;
                    if (vgq != null) {
                        try {
                            OB ob3 = vgq.cMH;
                            if (ob3.ZAy > 0) {
                                jZAy = obEd2.ZAy(ob3);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    long j = jZAy;
                    if (hjq != null) {
                        boolean zNsT = hjq.nsT();
                        jSONObject3.put("is_new_engine", zNsT ? 1 : 0);
                        jSONObject3.put("webview_cache_size", zNsT ? com.bytedance.sdk.component.adexpress.ys.ys.ZAy().pc() : com.bytedance.sdk.component.adexpress.ys.ys.ZAy().JXf());
                    }
                    ZAy(edVar.qQ(), vgq, ob2, obEd, ZAy2.ZAy, obEd2, hjq, strJXf, jSONObject3, true);
                    jSONObject2.put("duration", j);
                    jSONObject2.put("extra_data", jSONObject3);
                    jSONObject2.put(ITTVideoEngineEventSource.KEY_TAG, strJXf);
                    jSONObject2.put("callback_start", obEd2.ZAy());
                    ZAy2.CjQ.ZAy(jSONObject2);
                }
                com.bytedance.sdk.openadsdk.core.par.JXf.pc.ZAy(ZAy2.CjQ);
                zAy.ZAy(ZAy2.CjQ, jXf2);
                ed(ZAy2.CjQ);
                com.bytedance.sdk.openadsdk.core.pc.ZAy.ZAy().ZAy(ZAy2.CjQ);
                Map<String, com.bytedance.sdk.openadsdk.core.model.hjQ> mapZAy = com.bytedance.sdk.openadsdk.core.model.ZAy.ZAy(ZAy2.CjQ);
                if (mapZAy != null) {
                    com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(mapZAy);
                }
                if (ZAy2.CjQ.pc() == null || ZAy2.CjQ.pc().isEmpty()) {
                    str = "get_ad";
                    zAy2 = zAy;
                    jXf3 = jXf2;
                } else {
                    if (b8 == true) {
                        str = "get_ad";
                        zAy2 = zAy;
                        jXf3 = jXf2;
                    } else {
                        str = "get_ad";
                        zAy2 = zAy;
                        jXf3 = jXf2;
                        try {
                            ZAy(edVar.qQ(), vgq, ob2, obEd, ZAy2.ZAy, obEd2, ZAy2.CjQ.pc().get(0), pOH.JXf(i7));
                        } catch (Throwable th) {
                            th = th;
                            com.bytedance.sdk.component.utils.VN.ZAy("NetApiImpl", "get ad error: ", th);
                            jXf3.ed(th.getMessage());
                            jXf3.JXf(14);
                            ZAy(zAy2, jXf3);
                            com.bytedance.sdk.openadsdk.pc.ZAy.HFI.ys.incrementAndGet();
                            com.bytedance.sdk.openadsdk.pc.ZAy.HFI.JXf();
                            com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy(str, jXf.pc(), -9, th.getMessage());
                            ApmHelper.reportCustomError("", "parse_error", th);
                            return;
                        }
                    }
                    com.bytedance.sdk.openadsdk.pc.ZAy.HFI.f18654pc.incrementAndGet();
                }
                com.bytedance.sdk.openadsdk.pc.ZAy.HFI.JXf();
            } catch (Throwable th2) {
                th = th2;
                str = "get_ad";
                zAy2 = zAy;
                jXf3 = jXf2;
            }
        } else {
            com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.12
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyE = N.e("get_ad");
                    zAyE.JXf(adSlot.getCodeId());
                    zAyE.pc(pOH.JXf(adSlot.getDurationSlotType()));
                    zAyE.ZAy(BuildConfig.VERSION_NAME);
                    return zAyE;
                }
            });
            int iZAy = edVar.ZAy();
            String strEd = edVar.ed();
            zAy.ZAy(iZAy, strEd);
            jXf2.ZAy(iZAy);
            jXf2.JXf(11);
            jXf2.ed(strEd);
            com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf2);
            com.bytedance.sdk.openadsdk.pc.ZAy.HFI.CjQ.incrementAndGet();
            com.bytedance.sdk.openadsdk.pc.ZAy.HFI.JXf.incrementAndGet();
            com.bytedance.sdk.openadsdk.pc.ZAy.HFI.ZAy.incrementAndGet();
            com.bytedance.sdk.openadsdk.pc.ZAy.HFI.ys();
            com.bytedance.sdk.openadsdk.pc.ZAy.HFI.ZAy(iZAy, strEd);
            com.bytedance.sdk.openadsdk.pc.ZAy.HFI.JXf();
            com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("get_ad", jXf.pc(), iZAy, strEd);
        }
    }

    private void ed(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        List<com.bytedance.sdk.openadsdk.core.model.hjQ> listPc = zAy.pc();
        if (listPc == null || listPc.size() == 0) {
            return;
        }
        for (int i7 = 0; i7 < listPc.size(); i7++) {
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq = listPc.get(i7);
            if (hjq != null && hjq.yZ() == null) {
                ZAy("", 0, 0, hjq.DX(), hjq);
                ZAy("", 0, 0, hjq.Wml(), hjq);
                List<com.bytedance.sdk.openadsdk.core.model.YF> listSSc = hjq.sSc();
                if (listSSc != null && listSSc.size() > 0) {
                    for (int i9 = 0; i9 < listSSc.size(); i9++) {
                        ZAy(hjq, listSSc.get(i9));
                    }
                }
                if (hjq.JA() != null) {
                    ZAy(hjq.JA().cMH(), hjq.JA().JXf(), hjq.JA().ed(), (com.bytedance.sdk.openadsdk.core.model.YF) null, hjq);
                }
            }
        }
    }

    @DungeonFlag
    private JSONObject ed(String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(CampaignEx.JSON_KEY_TIMESTAMP, System.currentTimeMillis());
            jSONObject3.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            JSONObject jSONObject4 = new JSONObject(str);
            jSONObject4.put("gaid", com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ed());
            jSONObject3.put(GearStrategyConsts.EV_EXTRA_INFO, jSONObject4.toString());
            jSONObject3.put("filter_words", ZAy(list));
            jSONObject3.put("dislike_source", str3);
            if (com.bytedance.sdk.openadsdk.core.settings.TH.JA().Bc() && jSONObject != null && !TextUtils.isEmpty(str2)) {
                jSONObject3.put("creative_info", com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObject).toString());
                jSONObject3.put("feedback_type", 1);
                jSONObject3.put("user_description", str2);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject3);
            jSONObject2.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject2;
    }

    private Map<String, String> ed() {
        return N.q(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/octet-stream;tt-data=a");
    }

    private static String ed(AdSlot adSlot) {
        String strTH = JEb.ed().TH();
        if (adSlot == null) {
            return TextUtils.isEmpty(strTH) ? "" : strTH;
        }
        String userData = adSlot.getUserData();
        if (TextUtils.isEmpty(strTH)) {
            return userData;
        }
        if (TextUtils.isEmpty(userData)) {
            return strTH;
        }
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(userData);
            int length = jSONArray.length();
            for (int i7 = 0; i7 < length; i7++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i7);
                if (jSONObject != null) {
                    hashSet.add(jSONObject.optString("name", null));
                }
            }
            try {
                JSONArray jSONArray2 = new JSONArray(strTH);
                int length2 = jSONArray2.length();
                for (int i9 = 0; i9 < length2; i9++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i9);
                    if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", null))) {
                        jSONArray.put(jSONObject2);
                    }
                }
                return jSONArray.toString();
            } catch (Throwable unused) {
                return userData;
            }
        } catch (Throwable unused2) {
            return strTH;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String ed(int i7, String str) {
        Object obj;
        if (i7 == 3) {
            return com.bytedance.sdk.component.utils.ZAy.JXf(str);
        }
        if (i7 == 4) {
            Pair<Integer, String> pairDecryptType4 = PangleEncryptManager.decryptType4(str);
            if (pairDecryptType4 != null && (obj = pairDecryptType4.second) != null) {
                String str2 = (String) obj;
                zJF.ZAy(true);
                return str2;
            }
            zJF.ZAy(false);
            zJF.ZAy(2, PangleEncryptConstant.CryptDataScene.GET_ADS, pairDecryptType4 != null ? ((Integer) pairDecryptType4.first).intValue() : 0);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw
    public com.bytedance.sdk.openadsdk.pc.ys ed(JSONObject jSONObject) {
        int i7;
        boolean z3;
        boolean z7;
        String strEd = "error unknown";
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!com.bytedance.sdk.openadsdk.core.settings.JEb.ZAy() || !uLe.pc().JJJ() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        com.bytedance.sdk.component.qQ.ed.pc pcVarEd = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().ed();
        boolean z10 = false;
        int iZAy = 0;
        try {
            JSONObject jSONObjectZAy = ZAy(PangleEncryptConstant.CryptDataScene.STATS_LOG, jSONObject);
            pcVarEd.ZAy(jSONObjectZAy.toString(), uLe.pc().GEA());
            pcVarEd.ed(pOH.pc("/api/ad/union/sdk/stats/batch/"));
            ZAy(pcVarEd, jSONObjectZAy);
            pcVarEd.ed(Command.HTTP_HEADER_USER_AGENT, pOH.pc());
            if (com.bytedance.sdk.openadsdk.core.settings.TH.JA().cA()) {
                pcVarEd.ed("_disable_retry", "1");
            }
            com.bytedance.sdk.component.qQ.ed edVarZAy = pcVarEd.ZAy();
            try {
            } catch (Throwable unused) {
                i7 = 0;
                z3 = false;
            }
            if (edVarZAy == null) {
                return new com.bytedance.sdk.openadsdk.pc.ys(false, 0, "error unknown", false);
            }
            if (!edVarZAy.HFI() || TextUtils.isEmpty(edVarZAy.pc())) {
                z7 = false;
                z3 = false;
            } else {
                JSONObject jSONObject2 = new JSONObject(edVarZAy.pc());
                int iOptInt = jSONObject2.optInt(Module.ResponseKey.Code, -1);
                strEd = jSONObject2.optString("data", "");
                z3 = true;
                z7 = iOptInt == 20000;
                if (iOptInt != 60005) {
                    z3 = false;
                }
            }
            try {
                iZAy = edVarZAy.ZAy();
                if (!edVarZAy.HFI()) {
                    strEd = edVarZAy.ed();
                    com.bytedance.sdk.openadsdk.utils.nZD.ZAy(pcVarEd.pc());
                }
            } catch (Throwable unused2) {
                i7 = iZAy;
                z10 = z7;
                z7 = z10;
                iZAy = i7;
            }
            com.bytedance.sdk.openadsdk.pc.ZAy.ZAy.ZAy(com.bytedance.sdk.openadsdk.pc.ZAy.ZAy.ed, z7, iZAy, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.pc.ys(z7, iZAy, strEd, z3);
        } catch (Throwable unused3) {
            com.bytedance.sdk.openadsdk.pc.ZAy.ZAy.ZAy(com.bytedance.sdk.openadsdk.pc.ZAy.ZAy.ed, false, 0, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.pc.ys(false, 0, "error unknown", false);
        }
    }

    private boolean ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, lw.ZAy zAy2) {
        if (zAy == null) {
            zAy2.ZAy(40053, CjQ.ZAy(40053));
            return true;
        }
        List<com.bytedance.sdk.openadsdk.core.model.hjQ> listPc = zAy.pc();
        if (listPc.isEmpty()) {
            return false;
        }
        for (final com.bytedance.sdk.openadsdk.core.model.hjQ hjq : listPc) {
            if (TextUtils.isEmpty(hjq.jQ().ed()) || TextUtils.isEmpty(hjq.jQ().JXf())) {
                zAy2.ZAy(40053, CjQ.ZAy(40053));
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, pOH.ZAy(hjq), "material_error", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.13
                    @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                    public JSONObject ZAy() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("ad_label", hjq.jQ().HFI());
                            jSONObject2.put("pag_json_data", jSONObject3.toString());
                            jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                        } catch (Exception e2) {
                            e2.getMessage();
                        }
                        return jSONObject;
                    }
                });
                return true;
            }
        }
        return false;
    }

    public static JSONArray ed(String str) {
        try {
            Set<String> setEd = com.bytedance.sdk.component.adexpress.ZAy.ed.ed.ed(str);
            if (setEd != null && setEd.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = setEd.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.adexpress.ZAy.JXf.ed edVarZAy = com.bytedance.sdk.component.adexpress.ZAy.ed.ed.ZAy(it.next());
                    if (edVarZAy != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", edVarZAy.ed());
                        jSONObject.put("md5", edVarZAy.JXf());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.ZAy("NetApiImpl", "getParentTplIds: ", e2);
            return null;
        }
    }

    private void ZAy(String str, int i7, int i9, com.bytedance.sdk.openadsdk.core.model.YF yf, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.JEb.pc.ZAy(str).ZAy(i7).ed(i9).ys(DZJ.ys(uLe.ZAy())).pc(DZJ.JXf(uLe.ZAy())).JXf(1).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(hjq, str, null), 4);
        } else {
            if (yf == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.JEb.pc.ZAy(yf).JXf(1).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(hjq, yf.ZAy(), null), 4);
        }
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, com.bytedance.sdk.openadsdk.core.model.YF yf) {
        if (yf == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.JEb.pc.ZAy(yf).JXf(1).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(hjq, yf.ZAy(), new com.bytedance.sdk.component.ys.NJ() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.14
            @Override // com.bytedance.sdk.component.ys.NJ
            public void ZAy(int i7, String str, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.ys.NJ
            public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
            }
        }), 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(com.bytedance.sdk.component.ed.ZAy.cMH r14, com.bytedance.sdk.openadsdk.core.model.Vgq r15, com.bytedance.sdk.openadsdk.utils.OB r16, com.bytedance.sdk.openadsdk.utils.OB r17, int r18, com.bytedance.sdk.openadsdk.utils.OB r19, com.bytedance.sdk.openadsdk.core.model.hjQ r20, java.lang.String r21) {
        /*
            r13 = this;
            r1 = r15
            com.bytedance.sdk.openadsdk.core.settings.HFI r0 = com.bytedance.sdk.openadsdk.core.uLe.pc()
            boolean r0 = r0.yZ()
            if (r0 != 0) goto Lc
            return
        Lc:
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            r2 = 0
            if (r1 == 0) goto L25
            com.bytedance.sdk.openadsdk.utils.OB r0 = r1.cMH     // Catch: java.lang.Exception -> L4a
            long r4 = r0.ZAy     // Catch: java.lang.Exception -> L4a
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 <= 0) goto L25
            r5 = r19
            long r2 = r5.ZAy(r0)     // Catch: java.lang.Exception -> L4a
        L23:
            r11 = r2
            goto L28
        L25:
            r5 = r19
            goto L23
        L28:
            r9 = 0
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r10
            ZAy(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L4a
            java.lang.String r0 = "load_ad_time"
            r14 = r20
            r15 = r21
            r16 = r0
            r17 = r11
            r19 = r10
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(r14, r15, r16, r17, r19)     // Catch: java.lang.Exception -> L4a
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.hjQ.ZAy(com.bytedance.sdk.component.ed.ZAy.cMH, com.bytedance.sdk.openadsdk.core.model.Vgq, com.bytedance.sdk.openadsdk.utils.OB, com.bytedance.sdk.openadsdk.utils.OB, int, com.bytedance.sdk.openadsdk.utils.OB, com.bytedance.sdk.openadsdk.core.model.hjQ, java.lang.String):void");
    }

    private static void ZAy(com.bytedance.sdk.component.ed.ZAy.cMH cmh, com.bytedance.sdk.openadsdk.core.model.Vgq vgq, OB ob2, OB ob3, int i7, OB ob4, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str, JSONObject jSONObject, boolean z3) throws JSONException {
        if (vgq != null) {
            OB ob5 = vgq.cMH;
            if (ob5.ZAy > 0) {
                jSONObject.put("client_start_time", ob2.ZAy(ob5));
            }
        }
        jSONObject.put("network_time", ob3.ZAy(ob2));
        jSONObject.put("sever_time", i7);
        jSONObject.put("client_end_time", ob4.ZAy(ob3));
        if (str.equals("open_ad")) {
            jSONObject.put("is_icon_only", hjq.zJF() ? 1 : 0);
        }
        if (hjq != null) {
            jSONObject.put("render_control_type", hjq.zEM());
        }
        jSONObject.put("webview_cache_size", com.bytedance.sdk.component.adexpress.ys.ys.ZAy().JXf());
        jSONObject.put("sync_barrier_open", z3 ? 1 : 0);
        long j = cmh.ed;
        if (j > 0) {
            jSONObject.put("enqueue_2_run_ts", cmh.JXf - j);
            jSONObject.put("run_2_connect_end_ts", cmh.ys - cmh.ed);
            jSONObject.put("connect_end_2_response_end_ts", cmh.HFI - cmh.ys);
            jSONObject.put("response_end_2_callback_end_ts", SystemClock.elapsedRealtime() - cmh.HFI);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw
    @DungeonFlag
    public com.bytedance.sdk.openadsdk.pc.ys ZAy(JSONObject jSONObject, String str, boolean z3) {
        Object obj;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArrEncryptV3 = null;
            if (!com.bytedance.sdk.openadsdk.core.settings.JEb.ZAy()) {
                return null;
            }
            com.bytedance.sdk.component.qQ.ed.pc pcVarEd = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().ed();
            pcVarEd.ed(str);
            if (com.bytedance.sdk.openadsdk.core.settings.TH.JA().nEt()) {
                pcVarEd.ed("_disable_retry", "1");
            }
            boolean z7 = true;
            if (z3) {
                com.bytedance.sdk.openadsdk.core.settings.HFI hfiJA = com.bytedance.sdk.openadsdk.core.settings.TH.JA();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean zZAy = hfiJA.ZAy(cryptDataScene);
                byte[] bArrYs = ys(jSONObject.toString());
                if (zZAy) {
                    Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(bArrYs);
                    if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                        bArrEncryptV3 = (byte[]) obj;
                        zJF.ed(true);
                    } else {
                        int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                        zJF.ed(false);
                        zJF.ZAy(1, cryptDataScene, iIntValue);
                    }
                }
                if (bArrEncryptV3 != null) {
                    pcVarEd.ed("Content-Encoding", "union_sdk_encode");
                    pcVarEd.ed("x-pgli18n", "4");
                    pcVarEd.ZAy("application/octet-stream;tt-data=a", bArrEncryptV3);
                } else {
                    bArrEncryptV3 = PangleEncryptManager.encryptV3(bArrYs);
                    if (bArrEncryptV3 != null) {
                        ZAy(ed(), pcVarEd);
                        pcVarEd.ZAy("application/octet-stream;tt-data=a", bArrEncryptV3);
                    }
                }
            }
            if (bArrEncryptV3 == null) {
                try {
                    JSONObject jSONObjectZAy = com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObject);
                    if (!JXf(jSONObjectZAy)) {
                        jSONObjectZAy = jSONObject;
                    }
                    ZAy(pc(jSONObjectZAy), pcVarEd);
                    pcVarEd.ZAy(jSONObjectZAy.toString(), uLe.pc().GEA());
                } catch (OutOfMemoryError e2) {
                    com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", e2.toString());
                    return new com.bytedance.sdk.openadsdk.pc.ys(false, -2, "encrypt_error", false);
                }
            }
            com.bytedance.sdk.component.qQ.ed edVarZAy = pcVarEd.ZAy();
            boolean zYs = (edVarZAy == null || !edVarZAy.HFI() || TextUtils.isEmpty(edVarZAy.pc())) ? false : ys(new JSONObject(edVarZAy.pc()));
            String strEd = "error unknown";
            int iZAy = edVarZAy != null ? edVarZAy.ZAy() : 0;
            if (!zYs && iZAy == 200) {
                strEd = "server say not success";
            } else {
                if (edVarZAy != null && edVarZAy.ed() != null) {
                    strEd = edVarZAy.ed();
                }
                z7 = false;
            }
            if (edVarZAy == null) {
                com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("applog", str, -1, "response is null");
            } else if (!edVarZAy.HFI()) {
                com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("applog", str, iZAy, edVarZAy.ed());
            }
            ZAy(jSONObject, z3);
            com.bytedance.sdk.openadsdk.pc.ZAy.ZAy.ZAy(com.bytedance.sdk.openadsdk.pc.ZAy.ZAy.ZAy, zYs, iZAy, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.pc.ys(zYs, iZAy, strEd, z7);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.ZAy("NetApiImpl", "uploadEvent error", th);
            return new com.bytedance.sdk.openadsdk.pc.ys(false, 509, "service_busy", false);
        }
    }

    private void ZAy(Map<String, String> map, com.bytedance.sdk.component.qQ.ed.pc pcVar) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    pcVar.ed(entry.getKey(), entry.getValue());
                } catch (Exception e2) {
                    com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", "ADD header exceptopn", e2.getMessage());
                }
            }
        }
        try {
            pcVar.ed(Command.HTTP_HEADER_USER_AGENT, pOH.pc());
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", "ADD header exceptopn", e10.getMessage());
        }
    }

    private void ZAy(JSONObject jSONObject, boolean z3) throws Throwable {
        Object obj;
        if (JEb.ed().YF()) {
            try {
                jSONObject.getJSONObject("header").put(TTVideoEngineInterface.PLAY_API_KEY_APPID, "4562");
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", "reportETEvent error", e2.getMessage());
            }
            com.bytedance.sdk.component.qQ.ed.pc pcVarEd = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().ed();
            pcVarEd.ed(pOH.nZD());
            byte[] bArrEncryptV3 = null;
            if (z3) {
                com.bytedance.sdk.openadsdk.core.settings.HFI hfiJA = com.bytedance.sdk.openadsdk.core.settings.TH.JA();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean zZAy = hfiJA.ZAy(cryptDataScene);
                byte[] bArrYs = ys(jSONObject.toString());
                if (zZAy) {
                    Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(bArrYs);
                    if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                        bArrEncryptV3 = (byte[]) obj;
                        zJF.ed(true);
                    } else {
                        int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                        zJF.ed(false);
                        zJF.ZAy(1, cryptDataScene, iIntValue);
                    }
                }
                if (bArrEncryptV3 != null) {
                    pcVarEd.ed("Content-Encoding", "union_sdk_encode");
                    pcVarEd.ed("x-pgli18n", "4");
                    pcVarEd.ZAy("application/octet-stream;tt-data=a", bArrEncryptV3);
                } else {
                    bArrEncryptV3 = PangleEncryptManager.encryptV3(bArrYs);
                    if (bArrEncryptV3 != null) {
                        ZAy(ed(), pcVarEd);
                        pcVarEd.ZAy("application/octet-stream;tt-data=a", bArrEncryptV3);
                    }
                }
            }
            if (bArrEncryptV3 == null) {
                JSONObject jSONObjectZAy = com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObject);
                if (JXf(jSONObjectZAy)) {
                    jSONObject = jSONObjectZAy;
                }
                ZAy(pc(jSONObject), pcVarEd);
                pcVarEd.ZAy(jSONObject.toString(), uLe.pc().GEA());
            }
            pcVarEd.ZAy(7);
            pcVarEd.ZAy("et_applog");
            pcVarEd.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.15
                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) {
                    if (edVar == null || !edVar.HFI()) {
                        return;
                    }
                    edVar.pc();
                }

                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                    iOException.getMessage();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw
    public void ZAy(String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        JSONObject jSONObjectEd;
        if (com.bytedance.sdk.openadsdk.core.settings.JEb.ZAy() && (jSONObjectEd = ed(str, list, jSONObject, str2, str3)) != null) {
            com.bytedance.sdk.component.qQ.ed.pc pcVarEd = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().ed();
            final String strPc = pOH.pc("/api/ad/union/dislike_event/");
            JSONObject jSONObjectZAy = ZAy(PangleEncryptConstant.CryptDataScene.DISLIKE, jSONObjectEd);
            String string = jSONObjectZAy != null ? jSONObjectZAy.toString() : null;
            ZAy(pcVarEd, jSONObjectZAy);
            pcVarEd.ed(strPc);
            pcVarEd.pc(string);
            pcVarEd.ZAy(7);
            pcVarEd.ZAy("dislike");
            com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.2
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    return N.e("dislike");
                }
            });
            pcVarEd.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.3
                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) {
                    if (edVar == null) {
                        com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("dislike", strPc, -1, "response is null");
                        com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.3.3
                            @Override // com.bytedance.sdk.openadsdk.uLe.pc
                            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                return N.e("dislike");
                            }
                        });
                    } else if (edVar.HFI()) {
                        com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.3.1
                            @Override // com.bytedance.sdk.openadsdk.uLe.pc
                            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                return N.e("dislike");
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.3.2
                            @Override // com.bytedance.sdk.openadsdk.uLe.pc
                            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                return N.e("dislike");
                            }
                        });
                        com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("dislike", strPc, edVar.ZAy(), edVar.ed());
                    }
                }

                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                    com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("dislike", strPc, -1, iOException != null ? iOException.getMessage() : "null");
                    if (jXf != null) {
                        com.bytedance.sdk.openadsdk.utils.nZD.ZAy(jXf.pc());
                    }
                    com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.3.4
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            return N.e("dislike");
                        }
                    });
                }
            });
            try {
                String strOptString = new JSONObject(str).optString(BidResponsedEx.KEY_CID, "");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy("dislike", strOptString, (String) null, (String) null);
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.VN.JXf(e2.getMessage(), new Object[0]);
            }
        }
    }

    private static JSONObject ZAy(PangleEncryptConstant.CryptDataScene cryptDataScene, JSONObject jSONObject) {
        if (com.bytedance.sdk.openadsdk.core.settings.TH.JA().ZAy(cryptDataScene)) {
            JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new ycf(cryptDataScene));
            zJF.ZAy(jSONObjectEncryptType4);
            return jSONObjectEncryptType4;
        }
        return com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObject);
    }

    private JSONArray ZAy(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    private void ZAy(lw.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
        zAy.ZAy(-1, CjQ.ZAy(-1));
        jXf.ZAy(-1);
        com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(lw.ed edVar) {
        edVar.ZAy(-1, CjQ.ZAy(-1));
    }

    public static JSONObject ZAy(AdSlot adSlot) {
        Vgq vgq;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", uLe.pc().DZJ());
            jSONObject.put("lmt", DeviceUtils.JXf());
            jSONObject.put("gdpr", JEb.ed().cMH());
            jSONObject.put("pa_consent", JEb.ed().par());
            jSONObject.put("is_gdpr_user", uLe.pc().Dvk());
            if (adSlot != null && Vgq.ZAy.containsKey(Integer.valueOf(adSlot.getCodeId())) && (vgq = Vgq.ZAy.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                jSONObject.put("lastadomain", vgq.ed());
                jSONObject.put("lastbundle", vgq.JXf());
                jSONObject.put("lastclick", vgq.pc());
                jSONObject.put("lastskip", vgq.ys());
            }
            ZAy(jSONObject, "data", ed(adSlot));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void ZAy(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private JSONObject ZAy(AdSlot adSlot, int i7, com.bytedance.sdk.openadsdk.core.model.Vgq vgq) {
        Object obj;
        Object obj2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", adSlot.getCodeId());
            jSONObject.put("adtype", i7);
            if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(adSlot.getAdId())) {
                    jSONObject2.put("ad_id", adSlot.getAdId());
                }
                if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                    jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, adSlot.getCreativeId());
                }
                if (adSlot.getExt() != null) {
                    jSONObject2.put("ext", adSlot.getExt());
                }
                jSONObject.put("preview_ads", jSONObject2);
            }
            if (vgq != null) {
                jSONObject.put("render_method", vgq.JEb);
                int i9 = vgq.JEb;
                if (i9 == 1) {
                    ZAy(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (i9 == 2) {
                    ZAy(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject.put("render_method", 1);
                ZAy(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject.put("ptpl_ids", ed(adSlot.getCodeId()));
            jSONObject.put("ugen_ptpl_ids", JXf(adSlot.getCodeId()));
            jSONObject.put("ptpl_ids_v3", JXf(adSlot.getCodeId() + "_v3"));
            jSONObject.put("pos", AdSlot.getPosition(i7));
            jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (i7 == 1 || i7 == 5) {
                jSONObject.put("is_origin_ad", true);
            }
            if (vgq != null && (obj2 = vgq.qQ) != null) {
                jSONObject.put("session_params", obj2);
            }
            if (vgq != null && (obj = vgq.CjQ) != null) {
                jSONObject.put("common_params", obj);
            }
            int adCount = adSlot.getAdCount();
            if (adCount <= 0) {
                adCount = 1;
            }
            if (adCount > 3) {
                adCount = 3;
            }
            if (i7 == 7 || i7 == 8) {
                adCount = 1;
            }
            if (vgq != null && vgq.ys != null) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put("ad_count", adCount);
            if (i7 == 1) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("is_rotate_banner", adSlot.getIsRotateBanner());
                jSONObject3.put("rotate_time", adSlot.getRotateTime());
                jSONObject3.put("rotate_order", adSlot.getRotateOrder());
                jSONObject3.put("type", adSlot.getBannerType());
                jSONObject.put("banner", jSONObject3);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void ZAy(JSONObject jSONObject, String str, int i7, int i9) {
        if (i7 <= 0 || i9 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i7);
            jSONObject2.put("height", i9);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void ZAy(JSONObject jSONObject, String str, float f5, float f10) {
        if (f5 < 0.0f || f10 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f5);
            jSONObject2.put("height", (int) f10);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw
    public void ZAy(JSONObject jSONObject, final lw.ed edVar) {
        if (!com.bytedance.sdk.openadsdk.core.settings.JEb.ZAy()) {
            if (edVar != null) {
                edVar.ZAy(1000, "Ad request is temporarily paused, Please contact your AM");
            }
        } else {
            if (jSONObject == null || edVar == null) {
                return;
            }
            JSONObject jSONObjectZAy = ZAy(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, jSONObject);
            com.bytedance.sdk.component.qQ.ed.pc pcVarEd = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().ed();
            try {
                pcVarEd.ed(com.bytedance.sdk.openadsdk.CjQ.pc.ZAy(pcVarEd, pOH.pc("/api/ad/union/sdk/reward_video/reward/")));
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", e2.getMessage());
            }
            ZAy(pcVarEd, jSONObjectZAy);
            pcVarEd.pc(jSONObjectZAy != null ? jSONObjectZAy.toString() : "");
            pcVarEd.ZAy(10);
            pcVarEd.ZAy("reward");
            com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.4
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    return N.e("reward");
                }
            });
            pcVarEd.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.5
                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar2) {
                    ed edVarZAy;
                    int i7;
                    if (edVar2 == null) {
                        com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.5.3
                            @Override // com.bytedance.sdk.openadsdk.uLe.pc
                            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                return N.e("reward");
                            }
                        });
                        com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("reward", jXf.pc(), -1, "response is null");
                        hjQ.this.ZAy(edVar);
                        return;
                    }
                    if (!edVar2.HFI() || TextUtils.isEmpty(edVar2.pc())) {
                        String strZAy = CjQ.ZAy(-2);
                        int iZAy = edVar2.ZAy();
                        if (!edVar2.HFI() && !TextUtils.isEmpty(edVar2.ed())) {
                            strZAy = edVar2.ed();
                        }
                        edVar.ZAy(iZAy, strZAy);
                        com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.5.2
                            @Override // com.bytedance.sdk.openadsdk.uLe.pc
                            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                return N.e("reward");
                            }
                        });
                        if (edVar2.HFI()) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("reward", jXf.pc(), iZAy, strZAy);
                        return;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject(edVar2.pc());
                        String strEd = hjQ.ed(jSONObject2.optInt("cypher", -1), jSONObject2.optString(PglCryptUtils.KEY_MESSAGE));
                        if (!TextUtils.isEmpty(strEd)) {
                            try {
                                jSONObject2 = new JSONObject(strEd);
                            } catch (Throwable unused) {
                            }
                        }
                        edVarZAy = ed.ZAy(jSONObject2);
                        i7 = edVarZAy.ZAy;
                    } catch (JSONException e10) {
                        com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", e10.getMessage());
                        hjQ.this.ZAy(edVar);
                    }
                    if (i7 != 20000) {
                        edVar.ZAy(i7, CjQ.ZAy(i7));
                    } else if (edVarZAy.JXf == null) {
                        hjQ.this.ZAy(edVar);
                    } else {
                        edVar.ZAy(edVarZAy);
                        com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.5.1
                            @Override // com.bytedance.sdk.openadsdk.uLe.pc
                            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                return N.e("reward");
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                    String message;
                    if (iOException != null) {
                        message = iOException.getMessage();
                    } else {
                        message = "";
                    }
                    edVar.ZAy(-2, message);
                    if (jXf != null) {
                        String strPc = jXf.pc();
                        com.bytedance.sdk.openadsdk.utils.nZD.ZAy(strPc);
                        com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("reward", strPc, -1, message);
                    }
                    com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.5.4
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            return N.e("reward");
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw
    public JSONObject ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
            String strOptString2 = jSONObject.optString("auction_price", "");
            String strEd = ed(iOptInt, strOptString);
            if (TextUtils.isEmpty(strEd)) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(strEd);
            try {
                jSONObject2.put("auction_price", strOptString2);
            } catch (Throwable unused) {
            }
            return jSONObject2;
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    private void ZAy(com.bytedance.sdk.component.qQ.ed.pc pcVar, JSONObject jSONObject) {
        try {
            if (JXf(jSONObject) && jSONObject.optInt("cypher") == 4) {
                pcVar.ed("x-pgli18n", "4");
                pcVar.ed(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/json; charset=utf-8");
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw
    public com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy ZAy() {
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy ZAy2 = null;
        if (!com.bytedance.sdk.openadsdk.core.settings.JEb.ZAy()) {
            return null;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tpl_fetch_model", "date", 0L);
        String strUBq = uLe.pc().uBq();
        String strEd = com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("tpl_fetch_model", "last_url", "");
        if (jCurrentTimeMillis <= uLe.pc().zJF() && jCurrentTimeMillis >= 0 && TextUtils.equals(strUBq, strEd)) {
            String strEd2 = com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("tpl_fetch_model", "model", "");
            try {
                if (!TextUtils.isEmpty(strEd2)) {
                    return com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy.ys(strEd2);
                }
            } catch (Exception unused) {
            }
        }
        try {
            com.bytedance.sdk.component.qQ.ed.ed edVarJXf = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().JXf();
            String strZAy = com.bytedance.sdk.openadsdk.CjQ.pc.ZAy(edVarJXf, strUBq);
            edVarJXf.ed(strZAy);
            com.bytedance.sdk.component.qQ.ed edVarZAy = edVarJXf.ZAy();
            if (edVarZAy == null || !edVarZAy.HFI()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(edVarZAy.pc());
            jSONObject.put("template_fetch_url", strZAy);
            ZAy2 = com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy.ZAy(jSONObject);
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tpl_fetch_model", "model", jSONObject.toString());
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy("tpl_fetch_model", "last_url", strUBq);
            return ZAy2;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("NetApiImpl", th.getMessage());
            return ZAy2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw
    public void ZAy(String str) {
        com.bytedance.sdk.component.qQ.ed.ed edVarJXf = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().JXf();
        edVarJXf.ed(str);
        edVarJXf.ZAy("upload_bidding");
        edVarJXf.ZAy(7);
        edVarJXf.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.6
            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) {
                edVar.pc();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw
    public void ZAy(JSONObject jSONObject, String str) {
        com.bytedance.sdk.component.qQ.ed.pc pcVarEd = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().ed();
        pcVarEd.ed(str);
        Pair<String, String> pairGenerateRequestHeader = ApmHelper.generateRequestHeader();
        pcVarEd.ed("cypher", (String) pairGenerateRequestHeader.first);
        pcVarEd.ed("transfer-param", (String) pairGenerateRequestHeader.second);
        pcVarEd.ed("x-pangle-target-idc", uLe.pc().NfI());
        pcVarEd.ZAy(jSONObject);
        pcVarEd.ZAy(5);
        pcVarEd.ZAy("apm_pv");
        pcVarEd.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.hjQ.7
            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) {
                edVar.pc();
            }
        });
    }
}
