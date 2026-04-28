package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.N;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.Vgq;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.RMZ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.lU;
import com.bytedance.sdk.openadsdk.utils.nZD;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class par extends com.bytedance.sdk.component.CjQ.CjQ {
    private final Set<ys> JXf;
    private final ZAy ZAy;
    private final cMH ed;

    public interface ZAy {
        void ZAy(boolean z3);
    }

    public par(ZAy zAy, cMH cmh, ys... ysVarArr) {
        super("SetF");
        HashSet hashSet = new HashSet();
        this.JXf = hashSet;
        this.ZAy = zAy;
        this.ed = cmh;
        hashSet.addAll(Arrays.asList(ysVarArr));
    }

    private JSONObject ed(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d("TTAD.SdkSettingsFetch", "Start Try");
        int iZAy = Vgq.ZAy(uLe.ZAy(), 0L);
        if (iZAy == 0) {
            Log.d("TTAD.SdkSettingsFetch", "No net");
            this.ZAy.ZAy(false);
            return;
        }
        JSONObject jSONObjectZAy = ZAy(iZAy);
        com.bytedance.sdk.component.qQ.ed.pc pcVarEd = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().ed();
        try {
            pcVarEd.ed(com.bytedance.sdk.openadsdk.CjQ.pc.ZAy(pcVarEd, pOH.ZAy("/api/ad/union/sdk/settings/", false, true)));
            pcVarEd.ed(Command.HTTP_HEADER_USER_AGENT, pOH.pc());
        } catch (Exception unused) {
        }
        String string = ed(jSONObjectZAy).toString();
        if (uLe.pc().XC() && RMZ.ZAy().pc() == 1) {
            pOH.ZAy("Pangle_Debug_Mode", string, uLe.ZAy());
        }
        pcVarEd.ZAy(string, uLe.pc().GEA());
        pcVarEd.ZAy(6);
        pcVarEd.ZAy("setting");
        com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.settings.par.1
            @Override // com.bytedance.sdk.openadsdk.uLe.pc
            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                return N.e("settings_fetch");
            }
        });
        pcVarEd.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.settings.par.2
            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) {
                JSONObject jSONObject;
                int iOptInt;
                int iZAy2 = edVar.ZAy();
                String strPc = edVar.pc();
                if (uLe.pc().XC() && RMZ.ZAy().pc() == 1) {
                    pOH.ZAy("Pangle_Debug_Mode", strPc, uLe.ZAy());
                }
                if (!edVar.HFI() || TextUtils.isEmpty(strPc)) {
                    com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.settings.par.2.2
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            return N.e("settings_fetch");
                        }
                    });
                    if (jXf != null) {
                        nZD.ZAy(jXf.pc());
                    }
                } else {
                    String strJXf = null;
                    try {
                        jSONObject = new JSONObject(strPc);
                    } catch (JSONException unused2) {
                        jSONObject = null;
                    }
                    if (jSONObject != null && (iOptInt = jSONObject.optInt("cypher", -1)) != -1) {
                        if (iOptInt == 3) {
                            strJXf = com.bytedance.sdk.component.utils.ZAy.JXf(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
                            if (!TextUtils.isEmpty(strJXf)) {
                                try {
                                    jSONObject = new JSONObject(strJXf);
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        try {
                            par.this.ZAy(strJXf, edVar.JXf());
                        } catch (Throwable unused4) {
                        }
                        try {
                            par.this.ZAy(jSONObject);
                            uLe.pc().ZAy(System.currentTimeMillis());
                            com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.settings.par.2.1
                                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                    return N.e("settings_fetch");
                                }
                            });
                            nZD.ed();
                        } catch (Throwable unused5) {
                        }
                        par.this.ZAy.ZAy(true);
                        return;
                    }
                }
                if (!edVar.HFI()) {
                    com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("settings_fetch", jXf.pc(), iZAy2, edVar.ed());
                }
                par.this.ZAy.ZAy(false);
            }

            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                par.this.ZAy.ZAy(false);
                com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.settings.par.2.3
                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                        return N.e("settings_fetch");
                    }
                });
                if (jXf != null) {
                    nZD.ZAy(jXf.pc());
                    com.bytedance.sdk.openadsdk.GEA.ZAy.ys.ZAy("settings_fetch", jXf.pc(), -1, iOException != null ? iOException.getMessage() : null);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.par.ed(com.bytedance.sdk.openadsdk.core.QgL.ZAy(uLe.ZAy()));
        DeviceUtils.QgL();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str, Map<String, String> map) {
        int i7 = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        map2.put(key.toLowerCase(Locale.US), entry.getValue());
                    }
                }
                String str2 = (String) map2.get("active-control");
                if (str2 != null) {
                    int i9 = Integer.parseInt(str2);
                    String str3 = (String) map2.get(CampaignEx.JSON_KEY_ST_TS);
                    if (str3 != null) {
                        long j = Long.parseLong(str3);
                        String str4 = (String) map2.get(t.f21500s);
                        String strZAy = com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ.ed.ZAy(str + i9 + j);
                        if (strZAy != null) {
                            if (strZAy.equalsIgnoreCase(str4)) {
                                i7 = i9;
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        JEb.ZAy(i7);
    }

    public static JSONObject ZAy(int i7) {
        JSONObject jSONObject = new JSONObject();
        try {
            HFI hfiPc = uLe.pc();
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("device_city", pOH.hjQ());
            com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(jSONObject);
            jSONObject.put("gdpr", com.bytedance.sdk.openadsdk.core.JEb.ed().cMH());
            jSONObject.put("pa_consent", com.bytedance.sdk.openadsdk.core.JEb.ed().par());
            if (hfiPc.Vgq("mcc")) {
                jSONObject.put("mcc", lU.ed());
            }
            Context contextZAy = uLe.ZAy();
            jSONObject.put("conn_type", pOH.qQ(i7));
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, Build.VERSION.RELEASE);
            jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
            jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, BuildConfig.VERSION_NAME);
            jSONObject.put(MediaFormat.KEY_LANGUAGE, com.bytedance.sdk.openadsdk.core.QgL.ed());
            jSONObject.put("time_zone", pOH.Vgq());
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, pOH.HFI());
            jSONObject.put("position", pOH.ZAy() ? 1 : 2);
            jSONObject.put("app_version", pOH.CjQ());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.QgL.JXf(contextZAy));
            String strPc = com.bytedance.sdk.openadsdk.core.JEb.ed().pc();
            if (strPc != null) {
                jSONObject.put(MBridgeConstans.APP_ID, strPc);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, jCurrentTimeMillis);
            String strConcat = "";
            if (strPc != null) {
                strConcat = strPc.concat(String.valueOf(jCurrentTimeMillis)).concat(BuildConfig.VERSION_NAME);
            }
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.ys.ZAy(strConcat));
            jSONObject.put("tcstring", TH.JXf(contextZAy));
            jSONObject.put("tcf_gdpr", TH.ed(contextZAy));
            jSONObject.put("lmt", DeviceUtils.JXf());
            jSONObject.put("locale_language", DeviceUtils.pc());
            jSONObject.put("channel", "main");
            JSONObject jSONObjectYs = hfiPc.ys();
            if (jSONObjectYs != null) {
                jSONObject.put("digest", jSONObjectYs);
            }
            jSONObject.put("data_time", hfiPc.HFI());
            jSONObject.put("app_set_id_scope", pc.ed());
            jSONObject.put("app_set_id", pc.JXf());
            jSONObject.put("installed_source", pc.pc());
            if (hfiPc.Vgq("gaid")) {
                jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, com.bytedance.sdk.openadsdk.core.QgL.ZAy(uLe.ZAy()));
            }
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ed());
            String strQQ = com.bytedance.sdk.openadsdk.core.JEb.ed().qQ();
            if (!TextUtils.isEmpty(strQQ)) {
                jSONObject.put("mediation", strQQ);
            }
            jSONObject.put("device", DeviceUtils.ZAy(contextZAy, true));
            jSONObject.put("adx_id", com.bytedance.sdk.openadsdk.core.JEb.ed().ycf());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public boolean ZAy(JSONObject jSONObject) throws Throwable {
        this.ed.ZAy(jSONObject);
        for (ys ysVar : this.JXf) {
            if (ysVar != null) {
                ysVar.ZAy(jSONObject);
            }
        }
        return this.ed.JXf;
    }

    public static boolean ZAy() {
        return BinderPoolService.ZAy;
    }
}
