package com.bytedance.sdk.openadsdk.pc.ZAy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.adjust.sdk.Constants;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.lU;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.utils.uH;
import com.bytedance.sdk.openadsdk.utils.ycf;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JXf {
    private final Context JXf;
    private long ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final boolean f18655pc;
    private final String ys;

    public static class ZAy {
        private static final JXf ZAy = new JXf();
    }

    private String HFI() {
        StringBuilder sb2 = new StringBuilder();
        try {
            if (uH.ys()) {
                sb2.append("MIUI-");
            } else if (uH.ed()) {
                sb2.append("FLYME-");
            } else {
                String strBzE = uH.bzE();
                if (uH.ZAy(strBzE)) {
                    sb2.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strBzE)) {
                    sb2.append(strBzE);
                    sb2.append("-");
                }
            }
            sb2.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb2.toString();
    }

    private boolean JXf() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static JXf ZAy() {
        return ZAy.ZAy;
    }

    private int pc() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / Constants.ONE_HOUR;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    private String ys() {
        return DeviceUtils.JXf(this.JXf) ? "tv" : DeviceUtils.ed(this.JXf) ? "android_pad" : "android";
    }

    public List<com.bytedance.sdk.openadsdk.pc.ZAy> ed(List<com.bytedance.sdk.openadsdk.pc.ZAy> list) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.pc.ZAy zAy : list) {
            try {
                JSONObject jSONObjectJXf = zAy.JXf();
                jSONObjectJXf.putOpt("_ad_staging_flag", 1);
                arrayList.add(new com.bytedance.sdk.openadsdk.pc.ZAy(zAy.ZAy, jSONObjectJXf));
            } catch (Exception e2) {
                VN.JXf("AdLogParamsGenerate", e2.getMessage());
            }
        }
        return arrayList;
    }

    private JXf() {
        this.f18655pc = JXf();
        this.JXf = uLe.ZAy().getApplicationContext();
        this.ys = ys();
    }

    public String ZAy(List<com.bytedance.sdk.openadsdk.pc.ZAy> list) {
        return pOH.ys((list.size() <= 0 || list.get(0) == null || list.get(0).JXf() == null) ? "" : list.get(0).JXf().optString("app_log_url"));
    }

    private void ZAy(com.bytedance.sdk.openadsdk.pc.ZAy zAy, boolean z3) {
        if (zAy == null) {
            return;
        }
        try {
            String strOptString = z3 ? zAy.JXf().optJSONObject(MetricsSQLiteCacheKt.METRICS_PARAMS).optString("log_extra", "") : zAy.JXf().optString("log_extra", "");
            long jZAy = hjQ.ZAy(strOptString);
            int iPc = hjQ.pc(strOptString);
            if (jZAy == 0) {
                jZAy = this.ZAy;
            }
            this.ZAy = jZAy;
            if (iPc == 0) {
                iPc = this.ed;
            }
            this.ed = iPc;
        } catch (Exception e2) {
            VN.JXf("AdLogParamsGenerate", "getInfoFromLogExtra exception", e2.getMessage());
        }
    }

    @SuppressLint({"HardwareIds"})
    public JSONObject ed() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ua", pOH.pc());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", pOH.CjQ());
            jSONObject.put("sim_op", ZAy(this.JXf));
            jSONObject.put("root", this.f18655pc ? 1 : 0);
            jSONObject.put("timezone", pc());
            jSONObject.put("access", ycf.ZAy(this.JXf));
            jSONObject.put("os", "Android");
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, this.ys);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put(MediaFormat.KEY_LANGUAGE, Locale.getDefault().getLanguage());
            jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, DZJ.ys(this.JXf) + TextureRenderKeys.KEY_IS_X + DZJ.JXf(this.JXf));
            jSONObject.put("display_density", ZAy(DZJ.cMH(this.JXf)));
            jSONObject.put("density_dpi", DZJ.cMH(this.JXf));
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, "1371");
            jSONObject.put("device_id", com.bytedance.sdk.openadsdk.core.QgL.ZAy(this.JXf));
            jSONObject.put("rom", HFI());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.ed);
            jSONObject.put("uid", this.ZAy);
            jSONObject.put("google_aid", com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ed());
            jSONObject.put("locale_language", DeviceUtils.pc());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.ys() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !DeviceUtils.ed() ? 1 : 0);
            com.bytedance.sdk.openadsdk.core.settings.HFI hfiPc = uLe.pc();
            jSONObject.put("force_language", com.bytedance.sdk.component.utils.hjQ.ZAy(this.JXf, "tt_choose_language"));
            if (hfiPc.Vgq("mnc")) {
                jSONObject.put("mnc", lU.JXf());
            }
            if (hfiPc.Vgq("mcc")) {
                jSONObject.put("mcc", lU.ed());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public JSONObject ZAy(List<com.bytedance.sdk.openadsdk.pc.ZAy> list, long j, JSONObject jSONObject, boolean z3) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            ZAy(list.get(0), z3);
            jSONObject2.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.pc.ZAy> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().ZAy(z3));
            }
            if (z3) {
                jSONObject2.put("event_v3", jSONArray);
                jSONObject2.put("magic_tag", "ss_app_log");
            } else {
                jSONObject2.put(NotificationCompat.CATEGORY_EVENT, jSONArray);
            }
            jSONObject2.put("_gen_time", j);
            jSONObject2.put("local_time", j / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public List<com.bytedance.sdk.openadsdk.pc.ZAy> ZAy(List<com.bytedance.sdk.openadsdk.pc.ZAy> list, boolean z3) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.pc.ZAy zAy : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectJXf = zAy.JXf();
                jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, jSONObjectJXf.optString("label"));
                long jOptLong = jSONObjectJXf.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(jOptLong));
                jSONObject.putOpt("datetime", com.bytedance.sdk.openadsdk.pc.HFI.JXf.format(new Date(jOptLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObjectJXf.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.equals(next, "label")) {
                        jSONObject2.putOpt(next, jSONObjectJXf.opt(next));
                    }
                }
                if (z3) {
                    jSONObject2.putOpt("_ad_staging_flag", 3);
                }
                jSONObject.putOpt(MetricsSQLiteCacheKt.METRICS_PARAMS, jSONObject2);
                arrayList.add(new com.bytedance.sdk.openadsdk.pc.HFI(zAy.ZAy, jSONObject));
            } catch (Exception e2) {
                VN.JXf("AdLogParamsGenerate", e2.getMessage());
            }
        }
        return arrayList;
    }

    private String ZAy(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private String ZAy(int i7) {
        if (i7 == 120) {
            return "ldpi";
        }
        if (i7 == 160) {
            return "mdpi";
        }
        if (i7 == 240) {
            return "hdpi";
        }
        if (i7 == 320) {
            return "xhdpi";
        }
        if (i7 == 480) {
            return "xxhdpi";
        }
        if (i7 != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }
}
