package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.CustomRequestHeader;
import com.apm.insight.MonitorCrash;
import com.apm.insight.Npth;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.QgL;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.settings.HFI;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.ycf;
import com.bytedance.sdk.openadsdk.multipro.pc.pc;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.just.agentweb.DefaultWebClient;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class ApmHelper {
    private static ZAy HFI = null;
    private static String JXf = null;
    private static volatile boolean ZAy = false;
    private static final AtomicBoolean ed = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static boolean f18293pc;
    private static ed ys;

    public static class ZAy {
        public final Throwable JXf;
        public final String ZAy;
        public final String ed;

        public ZAy(String str, String str2, Throwable th) {
            this.ZAy = str;
            this.ed = str2;
            this.JXf = th;
        }
    }

    public interface ed {
        void ZAy(String str, String str2, Throwable th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> CjQ() {
        HashMap map = new HashMap();
        hjQ hjqEd = com.bytedance.sdk.openadsdk.utils.ed.ed();
        if (hjqEd != null) {
            map.put("adType", String.valueOf(hjqEd.uyq()));
            map.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, String.valueOf(hjqEd.ZPE()));
            map.put(BidResponsedEx.KEY_CID, hjqEd.dsM());
            map.put("reqId", hjqEd.Ud());
            map.put("rit", hjqEd.gp(PerfUtils.NATIVE_SECURITY_SESSION_ID));
            int iJu = hjqEd.ju();
            if (hjqEd.zEM() != 2) {
                iJu = -1;
            }
            map.put("render_type", String.valueOf(iJu));
        }
        return map;
    }

    public static Pair<String, String> generateRequestHeader() {
        String string = "";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ed());
            jSONObject.put("ipv6", pc.ed("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, ""));
            jSONObject.put(TtmlNode.TAG_REGION, uLe.pc().SEt());
        } catch (JSONException unused) {
        }
        JSONObject jSONObjectEncryptType4WithNoWrapBase64 = PangleEncryptManager.encryptType4WithNoWrapBase64(jSONObject, new ycf(PangleEncryptConstant.CryptDataScene.UNKNOWN));
        String str = "0";
        if (jSONObjectEncryptType4WithNoWrapBase64 != null) {
            int iOptInt = jSONObjectEncryptType4WithNoWrapBase64.optInt("cypher");
            if (iOptInt == 4) {
                string = jSONObjectEncryptType4WithNoWrapBase64.optString(PglCryptUtils.KEY_MESSAGE);
                str = "4";
            } else if (iOptInt == 3) {
                string = jSONObjectEncryptType4WithNoWrapBase64.optString(PglCryptUtils.KEY_MESSAGE);
                str = "3";
            } else {
                string = jSONObject.toString();
            }
        }
        return new Pair<>(str, string);
    }

    public static void initApm(final Context context, final InitConfig initConfig) {
        if (ed.compareAndSet(false, true) && !ZAy) {
            Dvk.ZAy(new CjQ("init-apm") { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!ApmHelper.ZAy) {
                        HFI hfiPc = uLe.pc();
                        boolean unused = ApmHelper.f18293pc = hfiPc.NK();
                        String strYF = pOH.YF();
                        if (ApmHelper.f18293pc && !TextUtils.isEmpty(strYF)) {
                            String unused2 = ApmHelper.JXf = initConfig.getAppId();
                            String[] strArr = {"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", BuildConfig.LIBRARY_PACKAGE_NAME, "com.com.bytedance.overseas.sdk", "com.pgl.ssdk", "com.bykv.vk", "com.iab.omid.library.bytedance2", "com.bytedance.adsdk"};
                            String strZAy = QgL.ZAy(context);
                            try {
                                Npth.setCrashWaitTime(com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("apm_crash_wait_time", 10000));
                                Npth.enableLoopMonitor(false);
                                Npth.enableAnrInfo(false);
                                Npth.enableNativeDump(false);
                                Npth.enableActivityDump(false);
                                Npth.enableMessageDump(false);
                                MonitorCrash.setCustomRequestHeaderCallback(new CustomRequestHeader() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.1
                                    @Override // com.apm.insight.CustomRequestHeader
                                    public void addRequestHeader(HttpURLConnection httpURLConnection) {
                                        Pair<String, String> pairGenerateRequestHeader = ApmHelper.generateRequestHeader();
                                        httpURLConnection.setRequestProperty("cypher", (String) pairGenerateRequestHeader.first);
                                        httpURLConnection.setRequestProperty("transfer-param", (String) pairGenerateRequestHeader.second);
                                        httpURLConnection.setRequestProperty("x-pangle-target-idc", uLe.pc().NfI());
                                    }
                                });
                                final MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(context, "10000001", 7502L, BuildConfig.VERSION_NAME, strArr);
                                monitorCrashInitSDK.setCustomDataCallback(new AttachUserData() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.2
                                    @Override // com.apm.insight.AttachUserData
                                    public Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                                        Map<? extends String, ? extends String> mapCjQ = ApmHelper.CjQ();
                                        if (mapCjQ.containsKey("render_type")) {
                                            monitorCrashInitSDK.addTags("render_type", mapCjQ.get("render_type"));
                                        } else {
                                            monitorCrashInitSDK.addTags("render_type", PerfUtils.RANDOM_ID);
                                        }
                                        return mapCjQ;
                                    }
                                });
                                if (hfiPc.gon()) {
                                    monitorCrashInitSDK.config().setSoList(new String[]{"libnms.so", "libtobEmbedPagEncrypt.so", "tt_ugen_layout.so"});
                                }
                                monitorCrashInitSDK.config().setDeviceId(strZAy);
                                monitorCrashInitSDK.setReportUrl(strYF);
                                monitorCrashInitSDK.addTags("host_appid", ApmHelper.JXf);
                                monitorCrashInitSDK.addTags(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, BuildConfig.VERSION_NAME);
                                ed unused3 = ApmHelper.ys = new ed() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.3
                                    @Override // com.bytedance.sdk.openadsdk.ApmHelper.ed
                                    public void ZAy(String str, String str2, Throwable th) {
                                        monitorCrashInitSDK.reportCustomErr(str, str2, th);
                                    }
                                };
                                boolean unused4 = ApmHelper.ZAy = true;
                                ApmHelper.JXf(strZAy, strYF);
                                ZAy zAy = ApmHelper.HFI;
                                ZAy unused5 = ApmHelper.HFI = null;
                                if (zAy != null) {
                                    ApmHelper.ys.ZAy(zAy.ZAy, zAy.ed, zAy.JXf);
                                }
                            } catch (Throwable unused6) {
                                boolean unused7 = ApmHelper.ZAy = false;
                            }
                        }
                    }
                    ApmHelper.ed.set(false);
                }
            });
        }
    }

    public static boolean isIsInit() {
        return ZAy;
    }

    public static void reportCustomError(String str, String str2, Throwable th) {
        ed edVar = ys;
        if (edVar != null) {
            edVar.ZAy(str, str2, th);
        } else {
            HFI = new ZAy(str, str2, th);
        }
    }

    public static void reportPvFromBackGround() {
        if (f18293pc) {
            ed(QgL.ZAy(uLe.ZAy()), pOH.YF());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void JXf(String str, String str2) {
        ed(str, str2);
    }

    private static void ed(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String strG = AbstractC4549a.g(DefaultWebClient.HTTPS_SCHEME, str2, "/monitor/collect/c/session?version_code=7502&device_platform=android&aid=10000001");
        uLe.JXf().ZAy(ed(str), strG);
    }

    private static JSONObject ed(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, BuildConfig.VERSION_NAME);
            jSONObject3.put("host_app_id", JXf);
            jSONObject2.putOpt("custom", jSONObject3);
            jSONObject2.put("os", "Android");
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, Build.VERSION.RELEASE);
            jSONObject2.put("device_model", Build.MODEL);
            jSONObject2.put("device_brand", Build.BRAND);
            jSONObject2.put("sdk_version_name", "0.0.5");
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, "10000001");
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, 7502);
            jSONObject2.put("bd_did", str);
            jSONObject.putOpt("apm_id", "20000001");
            jSONObject.putOpt("header", jSONObject2);
            jSONObject.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", jSONArray);
        } catch (JSONException e2) {
            VN.JXf("ApmHelper", e2.getMessage());
        }
        return jSONObject;
    }
}
