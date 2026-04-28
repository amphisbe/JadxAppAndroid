package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.N;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.settings.QgL;
import com.bytedance.sdk.openadsdk.core.settings.par;
import com.bytedance.sdk.openadsdk.core.settings.ys;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.pc.ZAy.bzE;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.vungle.ads.internal.model.Cookie;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TH implements HFI, par.ZAy {
    private static String Ztl;
    ys.ed<bzE> CjQ;
    private final AtomicBoolean GEA;
    private volatile boolean NJ;
    private final com.bytedance.sdk.openadsdk.core.settings.ZAy TH;
    private final ys.ed<Set<String>> Vgq;
    private int YF;
    private boolean blP;
    private final cMH bzE;
    private Set<String> cMH;
    private final Runnable hjQ;
    private final BroadcastReceiver lw;
    final ys.ed<ConcurrentHashMap<String, Integer>> qQ;
    private ys.ed<JSONObject> uH;
    private int uLe;
    private final ys.ed<Map<String, Integer>> ycf;
    private final Set<String> zJF;
    public static final String ZAy = String.join("_", "bus_con_collect", pOH.lU());
    public static final String ed = String.join("_", "bus_con", pOH.lU(), pOH.Ztl(), "timeout");
    public static final String JXf = String.join("_", "bus_con", pOH.lU(), pOH.Ztl(), TextureRenderKeys.KEY_IS_ALPHA);
    private static final String JEb = pOH.lw();
    private static final com.bytedance.sdk.component.CjQ.CjQ par = new com.bytedance.sdk.component.CjQ.CjQ("TemplateReInitTask") { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.1
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.adexpress.ZAy.ed.ys.ed().JEb();
            com.bytedance.sdk.component.adexpress.ZAy.ed.ys.ed().ed(false);
            com.bytedance.sdk.component.adexpress.ZAy.ed.ed.ed();
            com.bytedance.sdk.component.adexpress.ZAy.ed.ys.ed().JXf();
        }
    };

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static String f18589pc = "";
    public static String ys = "IABTCF_TCString";
    private static boolean QgL = false;
    private static final ConcurrentLinkedQueue<QgL.ZAy> VN = new ConcurrentLinkedQueue<>();
    private static final CjQ nZD = new CjQ();
    static final ConcurrentHashMap<String, Integer> HFI = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.TH$9, reason: invalid class name */
    public class AnonymousClass9 extends BroadcastReceiver {
        private final Runnable ed = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.9.1
            @Override // java.lang.Runnable
            public void run() {
                Dvk.ed(new com.bytedance.sdk.component.CjQ.CjQ("LoadLocalData") { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.9.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            TH.this.ed();
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        };

        public AnonymousClass9() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            if (intent == null) {
                return;
            }
            Dvk.ed(new com.bytedance.sdk.component.CjQ.CjQ("setting_receiver") { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.9.2
                @Override // java.lang.Runnable
                public void run() {
                    String action = intent.getAction();
                    if ("_tryFetRemoDat".equals(action)) {
                        TH.this.ZAy(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                    } else if ("_dataChanged".equals(action)) {
                        com.bytedance.sdk.component.utils.JEb.ZAy().removeCallbacks(AnonymousClass9.this.ed);
                        com.bytedance.sdk.component.utils.JEb.ZAy().postDelayed(AnonymousClass9.this.ed, 10000L);
                    }
                }
            });
        }
    }

    public static final class ZAy {
        static final TH ZAy = new TH();
    }

    private Set<String> DX() {
        return (Set) this.bzE.ZAy("perf_con_applog_send", this.zJF, this.Vgq);
    }

    public static String EQP() {
        if (Ztl == null) {
            String strEd = com.bytedance.sdk.openadsdk.core.JXf.ZAy().ed("settings_host_from_meta", "");
            Ztl = strEd;
            if (strEd == null) {
                Ztl = "";
            }
        }
        return Ztl;
    }

    public static boolean Ey() {
        return QgL;
    }

    public static HFI JA() {
        if (uLe.ZAy() != null) {
            return ZAy.ZAy;
        }
        IllegalStateException illegalStateException = new IllegalStateException("context is null");
        Log.e("TTAD.SdkSettings", "context is null", illegalStateException);
        ApmHelper.reportCustomError("context is null", "context is null", illegalStateException);
        return nZD;
    }

    private static int JXf(boolean z3) {
        return z3 ? 20 : 5;
    }

    private String NNl() {
        return this.bzE.ZAy("force_language", "");
    }

    private static SharedPreferences pc(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void tnr() {
        Context contextZAy;
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf() && (contextZAy = uLe.ZAy()) != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(contextZAy.getPackageName());
                intent.setAction("_dataChanged");
                contextZAy.sendBroadcast(intent);
            } catch (Throwable th) {
                VN.ZAy("TTAD.SdkSettings", "", th);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String[] Al() {
        Set<String> set;
        try {
            set = this.cMH;
        } catch (Throwable unused) {
        }
        if (set == null || set.size() == 0) {
            JSONArray jSONArray = new JSONArray(this.bzE.ZAy("gecko_hosts", (String) null));
            if (jSONArray.length() != 0) {
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    this.cMH.add(jSONArray.getString(i7));
                }
            }
            Set<String> setZAy = cMH.ZAy(this.cMH);
            this.cMH = setZAy;
            if (setZAy != null) {
                if (setZAy.size() == 0) {
                }
            }
            return null;
        }
        return (String[]) this.cMH.toArray(new String[0]);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean Bc() {
        return this.bzE.ZAy("bus_con_dislike_report_raw", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean CjQ() {
        return this.bzE.ZAy("if_both_open", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean DE() {
        return this.bzE.ZAy("token_enable", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int DZJ() {
        int iZAy = this.bzE.ZAy("privacy_personalized_ad", Integer.MAX_VALUE);
        if (iZAy != Integer.MAX_VALUE) {
            return iZAy;
        }
        int iYcf = pOH.ycf();
        if (iYcf == 1 || iYcf == 2) {
            return 2;
        }
        return iYcf != 3 ? 0 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int Dh() {
        int iZAy = this.bzE.ZAy("perf_con_webview_cache_count_v3", 0);
        if (iZAy < 0) {
            return 0;
        }
        return iZAy;
    }

    public void Ds() {
        if (par.ZAy()) {
            com.bytedance.sdk.openadsdk.core.bzE.ed().removeCallbacks(this.hjQ);
            com.bytedance.sdk.openadsdk.core.bzE.ed().postDelayed(this.hjQ, gK());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int Dvk() {
        return this.bzE.ZAy("isGdprUser", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean GEA() {
        return this.bzE.ZAy("support_gzip", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int Gse() {
        int iZAy = this.bzE.ZAy("bus_con_auto_click_delay", AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
        return iZAy <= 0 ? AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS : iZAy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public long HFI() {
        return this.bzE.ZAy("data_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String JEb() {
        return this.bzE.ZAy("ab_test_version", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean JJJ() {
        return this.bzE.ZAy("privacy_app_reg", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public long Ka() {
        return this.bzE.ZAy("perf_con_adlog_expire_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public float MG() {
        return this.bzE.ZAy(JXf, 1.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean NJ() {
        return this.bzE.ZAy("ad_revenue_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean NK() {
        int iZAy = this.TH.ZAy("perf_con_apm", 100);
        if (iZAy == 0) {
            return false;
        }
        return iZAy < 0 || iZAy >= 100 || iZAy > ((int) (Math.random() * 100.0d));
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String NfI() {
        return this.bzE.ZAy("target_region", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int OB() {
        return this.bzE.ZAy("vbtt", 5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int QgL() {
        DX();
        return this.YF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String RMZ() {
        return this.bzE.ZAy("app_log_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean RUe() {
        return this.bzE.ZAy("bus_con_video_keep_screen_on", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean RW() {
        return this.bzE.ZAy("read_video_from_cache", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int Re() {
        int iZAy = this.bzE.ZAy("bus_con_token_thread_count", 4);
        if (iZAy <= 0 || iZAy > 30) {
            return 4;
        }
        return iZAy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String SEt() {
        return this.bzE.ZAy("dc", "TX");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int TGa() {
        return this.bzE.ZAy("perf_con_drawable_code", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int TH() {
        DX();
        return this.uLe;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public void Tw() {
        ys.ZAy ZAy2 = this.bzE.ZAy();
        ZAy2.ZAy("settings_url", "");
        ZAy2.ZAy();
        lU("");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public long VN() {
        return this.bzE.ZAy("duration", 10000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public void Vgq() {
        String strNNl = NNl();
        if (TextUtils.isEmpty(strNNl)) {
            return;
        }
        if (strNNl.equals("zh-Hant")) {
            com.bytedance.sdk.component.utils.QgL.ZAy(uLe.ZAy(), "zh", "tw");
        } else {
            com.bytedance.sdk.component.utils.QgL.ZAy(uLe.ZAy(), strNNl, null);
        }
        try {
            TTAdDislikeToast.onResourceUpdated();
        } catch (Throwable th) {
            VN.JXf("TTAD.SdkSettings", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean XC() {
        return this.bzE.ZAy("privacy_debug_unlock", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String YF() {
        return this.bzE.ZAy("ab_test_param", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public bzE Yh() {
        return (bzE) this.bzE.ZAy("perf_con_track_url_strategy", bzE.ZAy, this.CjQ);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int Zei() {
        return this.bzE.ZAy("bus_con_send_log_type", 1);
    }

    public long Zj() {
        return this.bzE.ZAy("last_req_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String Ztl() {
        return this.bzE.ZAy("ads_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean Zv() {
        return this.NJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String aM() {
        return this.bzE.ZAy("dual_event_url", (String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean bE() {
        return this.bzE.ZAy("bus_con_sec_type", Integer.MAX_VALUE) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean bhT() {
        return this.bzE.ZAy("perf_con_is_new_net_thread", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean bkN() {
        if (com.bytedance.sdk.component.adexpress.pc.ed.ZAy(uLe.ZAy())) {
            return this.bzE.ZAy("support_rtl", false);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean blP() {
        return this.bzE.ZAy("landingpage_new_style", -1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean bzE() {
        return this.bzE.ZAy("allow_blind_mode_request_ad", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean cA() {
        return this.bzE.ZAy("perf_con_adlog_turn_off_retry_stats", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int cMH() {
        return this.bzE.ZAy("splash_video_load_strategy", 0);
    }

    public long gK() {
        long jZAy = this.bzE.ZAy("req_inter_min", TTAdConstant.AD_MAX_EVENT_TIME);
        return (jZAy < 0 || jZAy > SignalManager.TWENTY_FOUR_HOURS_MILLIS) ? TTAdConstant.AD_MAX_EVENT_TIME : jZAy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean gMv() {
        return this.bzE.ZAy("bus_con_url_check", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean gon() {
        return this.bzE.ZAy("perf_con_apm_native", Integer.MAX_VALUE) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String gp() {
        return this.bzE.ZAy("policy_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String hjQ() {
        return this.bzE.ZAy("playableLoadH5Url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int iXK() {
        return this.bzE.ZAy("blank_detect_rate", 30);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public JSONObject igG() {
        return (JSONObject) this.bzE.ZAy("perf_con_thread_pool_config", new JSONObject(), this.uH);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean jPh() {
        return this.bzE.ZAy("perf_con_use_new_thread_pool", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int ju() {
        return this.bzE.ZAy("bus_con_behavior_count", 300);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String lU() {
        return this.bzE.ZAy("settings_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public qQ lw() {
        return (qQ) this.bzE.ZAy("insert_js_config", qQ.ZAy, new ys.ed<qQ>() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.8
            @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ed
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public qQ ed(String str) {
                return new qQ(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int ms() {
        return this.bzE.ZAy("ivrv_downward", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int mtK() {
        return this.bzE.ZAy("perf_con_thread_stack_size", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean nEt() {
        return this.bzE.ZAy("perf_con_adlog_turn_off_retry_ad", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int nZD() {
        return this.bzE.ZAy(AppLovinMediationProvider.MAX, 50);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public Set<String> nsT() {
        return (Set) this.bzE.ZAy("privacy_fields_allowed", Collections.emptySet(), ys.ed);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public Set<String> ocr() {
        return (Set) this.bzE.ZAy("perf_con_drop2rt_skip_label_list", Collections.emptySet(), ys.ed);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int pNG() {
        return this.bzE.ZAy(ed, 10000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean pOH() {
        int iZAy = this.bzE.ZAy("privacy_ad_enable", Integer.MAX_VALUE);
        if (iZAy == 1) {
            return true;
        }
        if (iZAy == 0) {
            return false;
        }
        int iYcf = pOH.ycf();
        return iYcf == 1 || iYcf == 2 || iYcf == 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public Set<String> par() {
        return DX();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String pf() {
        return this.bzE.ZAy("bus_con_check_clz", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public void qQ() {
        this.bzE.ZAy().ZAy("tt_sdk_settings").ZAy("ab_test_param").ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public JSONObject qld() {
        return (JSONObject) this.bzE.ZAy("video_cache_config", null, ys.ZAy);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean qzz() {
        return this.bzE.ZAy(ZAy, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int tbb() {
        return this.bzE.ZAy("perf_con_close_button_delay_check_time", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String th() {
        return this.bzE.ZAy("bus_con_express_host", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String uBq() {
        return this.bzE.ZAy("dyn_draw_engine_url", JEb);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int uH(String str) {
        Integer num;
        Map map = (Map) this.bzE.ZAy("perf_con_applog_rate", null, this.ycf);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int uLe() {
        return this.bzE.ZAy("loadedCallbackOpportunity", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int uk() {
        int iZAy = this.bzE.ZAy("perf_con_webview_cache_count", 0);
        if (iZAy < 0) {
            return 0;
        }
        return iZAy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean yZ() {
        return this.bzE.ZAy("global_rate", 1.0f) == 1.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int ycf() {
        int iZAy = this.bzE.ZAy("fetch_tpl_timeout_ctrl", AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
        return iZAy <= 0 ? AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS : iZAy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public JSONObject ys() {
        return (JSONObject) this.bzE.ZAy("digest", null, ys.ZAy);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean zEM() {
        return this.bzE.ZAy("bus_con_adshow_check_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int zJF() {
        int iZAy = this.bzE.ZAy("fetch_tpl_second", 0);
        if (iZAy <= 0) {
            return 0;
        }
        return iZAy;
    }

    private TH() {
        this.cMH = Collections.synchronizedSet(new HashSet());
        this.TH = new com.bytedance.sdk.openadsdk.core.settings.ZAy();
        this.bzE = new cMH(new QgL.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.5
            @Override // com.bytedance.sdk.openadsdk.core.settings.QgL.ZAy
            public void ZAy() {
                QgL.ZAy[] zAyArr;
                boolean unused = TH.QgL = true;
                if (TH.VN == null || TH.VN.size() == 0 || (zAyArr = (QgL.ZAy[]) TH.VN.toArray()) == null) {
                    return;
                }
                for (QgL.ZAy zAy : zAyArr) {
                    zAy.ZAy();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.QgL.ZAy
            public void ed() {
                if (TH.VN == null || TH.VN.isEmpty()) {
                    return;
                }
                Iterator it = TH.VN.iterator();
                while (it.hasNext()) {
                    ((QgL.ZAy) it.next()).ed();
                }
            }
        });
        this.GEA = new AtomicBoolean(false);
        this.NJ = false;
        this.uLe = 5000;
        this.YF = 10;
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        this.lw = anonymousClass9;
        this.hjQ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.10
            @Override // java.lang.Runnable
            public void run() {
                TH.this.pc(2);
                TH.this.Ds();
            }
        };
        this.qQ = new ys.ed<ConcurrentHashMap<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.11
            @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ed
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public ConcurrentHashMap<String, Integer> ed(String str) {
                if (TextUtils.isEmpty(str)) {
                    return TH.HFI;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        int iOptInt = jSONObject.optInt(next, 100);
                        if (!TextUtils.isEmpty(next) && iOptInt >= 0 && iOptInt <= 100) {
                            concurrentHashMap.put(next, Integer.valueOf(iOptInt));
                        }
                    }
                } catch (JSONException e2) {
                    Log.i("TTAD.SdkSettings", e2.getMessage());
                }
                return concurrentHashMap;
            }
        };
        this.ycf = new ys.ed<Map<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.12
            @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ed
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public Map<String, Integer> ed(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    HashMap map = new HashMap(jSONObject.length());
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next)) {
                            int iOptInt = jSONObject.optInt(next, 100);
                            if (iOptInt < 0 || iOptInt > 100) {
                                map.put(next, 100);
                            } else {
                                map.put(next, Integer.valueOf(iOptInt));
                            }
                        }
                    }
                    return map;
                } catch (Exception e2) {
                    VN.JXf(N.l(e2, new StringBuilder("get applog rate from sp failed:")), new Object[0]);
                    return null;
                }
            }
        };
        this.zJF = new HashSet();
        this.Vgq = new ys.ed<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.2
            @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ed
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public Set<String> ed(String str) {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int iOptInt = jSONObject.optInt("applog_count");
                        if (iOptInt >= 2 && iOptInt <= 100) {
                            TH.this.YF = iOptInt;
                        }
                        int iOptInt2 = jSONObject.optInt("applog_interval");
                        if (iOptInt2 >= 100 && iOptInt2 <= 30000) {
                            TH.this.uLe = iOptInt2;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("core_label_arr");
                        if (jSONArray != null) {
                            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                                String string = jSONArray.getString(i7);
                                if (!TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                }
                            }
                        }
                    } catch (JSONException e2) {
                        Log.i("TTAD.SdkSettings", e2.getMessage());
                    }
                }
                return hashSet.size() == 0 ? new HashSet(Arrays.asList(CampaignEx.JSON_NATIVE_VIDEO_CLICK, "show", "insight_log", "mrc_show")) : hashSet;
            }
        };
        this.uH = new ys.ed<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.3
            @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ed
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public JSONObject ed(String str) {
                JSONObject jSONObject;
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    VN.JXf("TTAD.SdkSettings", th.getMessage());
                    jSONObject = null;
                }
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        };
        this.CjQ = new ys.ed<bzE>() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.4
            @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ed
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public bzE ed(String str) {
                bzE bze = new bzE();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    bze.ZAy(jSONObject.optInt("enable_strategy", 0) == 1);
                    bze.ZAy(ZAy(jSONObject.optJSONObject(DataLoaderHelper.PRELOAD_DEFAULT_SCENE)));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adid_configs");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            bze.ZAy(next, ZAy(jSONObjectOptJSONObject.getJSONObject(next)));
                        }
                    }
                } catch (Exception unused) {
                }
                return bze;
            }

            private bzE.ZAy ZAy(JSONObject jSONObject) {
                if (jSONObject != null) {
                    return new bzE.ZAy(jSONObject.optInt("retry_times", -1), jSONObject.optInt("time_interval", -1));
                }
                return null;
            }
        };
        try {
            Context contextZAy = uLe.ZAy();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("_dataChanged");
            if (Build.VERSION.SDK_INT >= 33) {
                contextZAy.registerReceiver(anonymousClass9, intentFilter, 4);
            } else {
                contextZAy.registerReceiver(anonymousClass9, intentFilter);
            }
        } catch (Exception e2) {
            VN.ZAy("TTAD.SdkSettings", "", e2);
        }
    }

    public static String JXf(Context context) {
        SharedPreferences sharedPreferencesPc;
        return (context == null || (sharedPreferencesPc = pc(context)) == null) ? "" : sharedPreferencesPc.getString(ys, "");
    }

    public static void lU(String str) {
        if (str == null) {
            str = "";
        }
        String strEQP = EQP();
        if (strEQP == null || !strEQP.equals(str)) {
            com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("settings_host_from_meta", str);
            Ztl = str;
            JA().ZAy(8, true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int CjQ(String str) {
        if (str == null) {
            return 1500;
        }
        return zJF(str).NJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean GEA(String str) {
        return zJF(str).lw == 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int HFI(String str) {
        return zJF(str).YF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int JEb(String str) {
        return zJF(str).par;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean NJ(String str) {
        return str == null || DeviceUtils.cMH(uLe.ZAy()) == 0 || zJF(str).TH == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int VN(String str) {
        return zJF(str).Vgq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int YF(String str) {
        return zJF(str).VN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean Ztl(String str) {
        Set set;
        if (TextUtils.isEmpty(str) || (set = (Set) this.bzE.ZAy("token_adx_ids", Collections.emptySet(), ys.ed)) == null || set.size() == 0) {
            return false;
        }
        return set.contains(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean blP(String str) {
        return zJF(str).nZD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int bzE(String str) {
        return zJF(str).cMH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int cMH(String str) {
        return zJF(str).QgL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean hjQ(String str) {
        return zJF(str).gp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int lw(String str) {
        return zJF(str).Ztl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int nZD(String str) {
        return zJF(str).uH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean par(String str) {
        try {
            return zJF(str).hjQ != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int pc() {
        return this.bzE.ZAy("max_tpl_cnts", 100);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean qQ(String str) {
        return str == null || zJF(str).bzE == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public JSONObject uLe(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject(this.bzE.ZAy("core_settings", ""));
        } catch (JSONException e2) {
            e = e2;
        }
        try {
            jSONObject.put("ad_slot_setting", zJF(str).uBq);
            return jSONObject;
        } catch (JSONException e10) {
            e = e10;
            jSONObject2 = jSONObject;
            VN.JXf("TTAD.SdkSettings", "getCoreSettingJsonObj", e.getMessage());
            return jSONObject2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean ycf(String str) {
        return uLe.pc().zJF(str).GEA == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean ys(String str) {
        return zJF(str).qQ == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public ed zJF(String str) {
        return JXf.ZAy(str);
    }

    private static void ed(int i7, boolean z3) {
        Context contextZAy = uLe.ZAy();
        if (contextZAy != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(contextZAy.getPackageName());
                intent.setAction("_tryFetRemoDat");
                intent.putExtra("_force", z3);
                intent.putExtra("_source", i7);
                contextZAy.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int QgL(String str) {
        return zJF(String.valueOf(str)).CjQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean TH(String str) {
        return QgL(str) != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public void ZAy() {
        try {
            JXf.ZAy();
            this.bzE.JXf();
            this.TH.JXf();
            Context contextZAy = uLe.ZAy();
            File file = new File(new File(contextZAy.getDataDir(), "shared_prefs"), "tt_sdk_settings.xml");
            if (file.exists() && file.isFile()) {
                contextZAy.deleteSharedPreferences(file.getName().replace(".xml", ""));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean pc(String str) {
        int i7 = zJF(str).ys;
        if (i7 != 1) {
            return i7 == 2 && YF.JXf(uLe.ZAy()) != 0;
        }
        return YF.pc(uLe.ZAy());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public String JXf() {
        return this.bzE.ZAy("aes_key", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean uH() {
        return this.bzE.ed();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean JXf(String str) {
        return zJF(str).lU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public void pc(int i7) {
        ZAy(i7, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int JXf(int i7) {
        return zJF(String.valueOf(i7)).JEb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean Vgq(String str) {
        Set set = (Set) this.bzE.ZAy("privacy_fields_allowed", Collections.emptySet(), ys.ed);
        if (set.isEmpty()) {
            int iYcf = pOH.ycf();
            if (iYcf != 1) {
                if (iYcf != 2 && iYcf != 3) {
                    return false;
                }
                if (!"mcc".equals(str) && !"mnc".equals(str)) {
                    return false;
                }
            }
            return true;
        }
        return set.contains(str);
    }

    public static int ed(Context context) {
        SharedPreferences sharedPreferencesPc;
        if (context == null || (sharedPreferencesPc = pc(context)) == null) {
            return -2;
        }
        int i7 = sharedPreferencesPc.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE);
        int i9 = sharedPreferencesPc.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE);
        if (i7 == Integer.MIN_VALUE && i9 == Integer.MIN_VALUE) {
            return -2;
        }
        return sharedPreferencesPc.getInt(Cookie.IABTCF_GDPR_APPLIES, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public void ZAy(JSONObject jSONObject, ys.ZAy zAy) {
        if (jSONObject == null || !jSONObject.has("dyn_draw_engine_url")) {
            return;
        }
        cMH cmh = this.bzE;
        String str = JEb;
        String strZAy = cmh.ZAy("dyn_draw_engine_url", str);
        final String strOptString = jSONObject.optString("dyn_draw_engine_url", str);
        if (!TextUtils.isEmpty(strZAy) && !TextUtils.isEmpty(strOptString) && !strOptString.equals(strZAy)) {
            com.bytedance.sdk.openadsdk.core.bzE.ed().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.7
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.equals(TH.this.bzE.ZAy("dyn_draw_engine_url", TH.JEb), strOptString)) {
                        com.bytedance.sdk.component.adexpress.ZAy.ed.ys.ed().JXf();
                    }
                }
            }, 5000L);
        }
        zAy.ZAy("dyn_draw_engine_url", strOptString);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public synchronized void ed() {
        SystemClock.elapsedRealtime();
        boolean z3 = this.NJ;
        this.TH.ZAy(this.NJ);
        this.bzE.ZAy(this.NJ);
        JXf.ZAy(!z3);
        this.NJ = true;
        SystemClock.elapsedRealtime();
        if (!z3) {
            com.bytedance.sdk.openadsdk.core.bzE.ed().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.TH.6
                @Override // java.lang.Runnable
                public void run() {
                    if (!par.ZAy()) {
                        com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy().ed();
                    } else {
                        TH.this.pc(1);
                        TH.this.Ds();
                    }
                }
            }, 1000L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int ZAy(String str) {
        if (str == null) {
            return 0;
        }
        return uLe.pc().zJF(str).blP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int ZAy(String str, int i7) {
        Integer num;
        Map map = (Map) this.bzE.ZAy("perf_con_stats_rate", HFI, this.qQ);
        return (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) ? i7 : num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public void ed(JSONObject jSONObject, ys.ZAy zAy) {
        if (jSONObject.has("is_gdpr_user")) {
            int iOptInt = jSONObject.optInt("is_gdpr_user", -1);
            zAy.ZAy("isGdprUser", (iOptInt == -1 || iOptInt == 1 || iOptInt == 0) ? iOptInt : -1);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int ZAy(String str, boolean z3) {
        if (str == null) {
            return JXf(z3);
        }
        int i7 = zJF(str).zJF;
        return i7 != -1 ? i7 : JXf(z3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean ed(String str) {
        return zJF(str).JXf == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int ZAy(int i7) {
        return zJF(String.valueOf(i7)).ms;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public int ed(int i7) {
        return zJF(String.valueOf(i7)).ed;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public void ZAy(long j) {
        this.bzE.ZAy().ZAy("last_req_time", j).ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public void ZAy(int i7, boolean z3) {
        if (!com.bytedance.sdk.openadsdk.core.bzE.ys() && i7 != 1 && i7 != 2) {
            if (z3) {
                this.blP = true;
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.JEb.ed().pc())) {
                return;
            }
            if (this.blP) {
                this.blP = false;
                if (!z3) {
                    z3 = true;
                }
            }
            long jZj = Zj();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jGK = gK();
            long j = jCurrentTimeMillis - jZj;
            if (z3 || j >= jGK) {
                if (!par.ZAy()) {
                    ed(i7, z3);
                } else if (this.GEA.compareAndSet(false, true)) {
                    Dvk.ed((com.bytedance.sdk.component.CjQ.CjQ) new par(this, this.bzE, this.TH));
                    com.bytedance.sdk.openadsdk.core.bzE.ed().removeCallbacks(this.hjQ);
                }
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("settings request error", "settings", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.par.ZAy
    public void ZAy(boolean z3) {
        this.GEA.set(false);
        Ds();
        if (z3) {
            HashMap map = new HashMap();
            Set<String> setNsT = nsT();
            if (setNsT != null && !setNsT.isEmpty()) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS, setNsT);
            }
            String strYF = pOH.YF();
            if (!TextUtils.isEmpty(strYF)) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST, strYF);
            }
            map.put(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC, NfI());
            com.bytedance.sdk.openadsdk.core.JEb.ed.ed().ZAy(map);
            tnr();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public void ZAy(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.lw, intentFilter, 4);
            } else {
                context.registerReceiver(this.lw, intentFilter);
            }
        } catch (Exception e2) {
            VN.ZAy("TTAD.SdkSettings", "", e2);
        }
        if (Zv()) {
            pc(1);
            Ds();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.HFI
    public boolean ZAy(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        if (cryptDataScene != PangleEncryptConstant.CryptDataScene.GET_ADS && cryptDataScene != PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN) {
            if (cryptDataScene == PangleEncryptConstant.CryptDataScene.APP_LOG) {
                return this.bzE.ZAy("perf_con_crypt_V4_applog", false);
            }
            return this.bzE.ZAy("perf_con_crypt_V4", false);
        }
        return this.bzE.ZAy("perf_con_crypt_V4_get_ad", false);
    }

    public static void ZAy(QgL.ZAy zAy) {
        ConcurrentLinkedQueue<QgL.ZAy> concurrentLinkedQueue = VN;
        if (concurrentLinkedQueue.contains(zAy)) {
            return;
        }
        concurrentLinkedQueue.add(zAy);
    }
}
