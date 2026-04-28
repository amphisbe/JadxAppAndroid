package com.apm.insight.entity;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.adjust.sdk.Constants;
import com.apm.insight.e;
import com.apm.insight.l.k;
import com.apm.insight.l.l;
import com.apm.insight.runtime.o;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Header {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f12975a = {TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, "manifest_version_code", TTVideoEngineInterface.PLAY_API_KEY_APPID, TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f12976d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f12977e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f12978f = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f12979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f12980c = new JSONObject();

    public Header(Context context) {
        this.f12979b = context;
    }

    public static Header a(Context context) {
        Header header = new Header(context);
        JSONObject jSONObject = header.f12980c;
        try {
            jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, 20089);
            jSONObject.put("sdk_version_name", "2008-20250701130429");
        } catch (Exception unused) {
        }
        return header;
    }

    public static void addOtherHeader(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            if (com.apm.insight.l.d.b()) {
                sb2.append("MIUI-");
            } else if (com.apm.insight.l.d.c()) {
                sb2.append("FLYME-");
            } else {
                String strA = com.apm.insight.l.d.a();
                if (com.apm.insight.l.d.a(strA)) {
                    sb2.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strA)) {
                    sb2.append(strA);
                    sb2.append("-");
                }
            }
            sb2.append(Build.VERSION.INCREMENTAL);
            if (sb2.length() > 0) {
                jSONObject.put("rom", sb2.toString());
            }
            jSONObject.put("rom_version", l.a());
        } catch (Throwable unused) {
        }
        try {
            DisplayMetrics displayMetrics = e.g().getResources().getDisplayMetrics();
            int i7 = displayMetrics.densityDpi;
            String str = i7 != 120 ? i7 != 240 ? i7 != 320 ? "mdpi" : "xhdpi" : "hdpi" : "ldpi";
            jSONObject.put("density_dpi", i7);
            jSONObject.put("display_density", str);
            jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, displayMetrics.heightPixels + TextureRenderKeys.KEY_IS_X + displayMetrics.widthPixels);
        } catch (Exception unused2) {
        }
        try {
            String language = e.g().getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put(MediaFormat.KEY_LANGUAGE, language);
            }
            int rawOffset = TimeZone.getDefault().getRawOffset() / Constants.ONE_HOUR;
            if (rawOffset < -12) {
                rawOffset = -12;
            }
            if (rawOffset > 12) {
                rawOffset = 12;
            }
            jSONObject.put("timezone", rawOffset);
        } catch (Exception unused3) {
        }
        try {
            jSONObject.put("os", "Android");
            jSONObject.put("device_id", e.c().a());
            String strConcat = Build.VERSION.RELEASE;
            if (!strConcat.contains(".")) {
                strConcat = strConcat.concat(".0");
            }
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, strConcat);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            String str2 = Build.MODEL;
            String str3 = Build.BRAND;
            if (str2 == null) {
                str2 = str3;
            } else if (str3 != null && !str2.contains(str3)) {
                str2 = str3 + ' ' + str2;
            }
            jSONObject.put("device_model", str2);
            jSONObject.put("device_brand", str3);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("cpu_abi", g());
            Context contextG = e.g();
            String packageName = contextG.getPackageName();
            jSONObject.put("package", packageName);
            PackageInfo packageInfo = contextG.getPackageManager().getPackageInfo(packageName, 0);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null) {
                int i9 = applicationInfo.labelRes;
                if (i9 > 0) {
                    jSONObject.put("display_name", contextG.getString(i9));
                } else {
                    jSONObject.put("display_name", contextG.getPackageManager().getApplicationLabel(packageInfo.applicationInfo));
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        d.a(jSONObject);
    }

    public static void addRuntimeHeader(JSONObject jSONObject) {
        try {
            jSONObject.put("access", k.a(e.g()));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) e.g().getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    jSONObject.put("carrier", networkOperatorName);
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (TextUtils.isEmpty(networkOperator)) {
                    return;
                }
                jSONObject.put("mcc_mnc", networkOperator);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static Header b(Context context) {
        Header headerA = a(context);
        a(headerA);
        b(headerA);
        headerA.c();
        headerA.d();
        headerA.e();
        return headerA;
    }

    private static String g() {
        if (f12976d == null) {
            try {
                StringBuilder sb2 = new StringBuilder();
                if (Build.SUPPORTED_ABIS.length > 0) {
                    int i7 = 0;
                    while (true) {
                        String[] strArr = Build.SUPPORTED_ABIS;
                        if (i7 >= strArr.length) {
                            break;
                        }
                        sb2.append(strArr[i7]);
                        if (i7 != strArr.length - 1) {
                            sb2.append(", ");
                        }
                        i7++;
                    }
                } else {
                    sb2 = new StringBuilder(Build.CPU_ABI);
                }
                if (TextUtils.isEmpty(sb2.toString())) {
                    f12976d = "unknown";
                }
                f12976d = sb2.toString();
            } catch (Exception e2) {
                com.apm.insight.a.b((Throwable) e2);
                f12976d = "unknown";
            }
        }
        return f12976d;
    }

    public final JSONObject c() {
        return a(e.a().a());
    }

    public final JSONObject d() {
        try {
            this.f12980c.put("device_id", e.c().a());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.f12980c;
    }

    public final JSONObject e() {
        try {
            long jF = e.a().f();
            if (jF > 0) {
                this.f12980c.put(TTVideoEngineInterface.PLAY_API_KEY_USERID, jF);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.f12980c;
    }

    public final JSONObject f() {
        return this.f12980c;
    }

    public static boolean c(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return true;
        }
        return (jSONObject.opt("app_version") == null && jSONObject.opt("version_name") == null) || jSONObject.opt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE) == null || jSONObject.opt(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE) == null;
    }

    public static boolean d(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            String strOptString = jSONObject.optString(TTVideoEngineInterface.PLAY_API_KEY_APPID);
            if (TextUtils.isEmpty(strOptString)) {
                return true;
            }
            try {
                return Integer.parseInt(strOptString) <= 0;
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    public static Header a(long j) {
        Header headerA;
        o oVarA = o.a();
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        JSONObject jSONObjectA = oVarA.a(j);
        if (jSONObjectA != null && jSONObjectA.length() != 0) {
            try {
                if (!jSONObjectA.has(TTVideoEngineInterface.PLAY_API_KEY_APPID)) {
                    jSONObjectA.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, 4444);
                }
            } catch (Exception unused) {
            }
            headerA = new Header(e.g());
        } else {
            headerA = a(e.g());
            headerA.c();
            try {
                headerA.f12980c.put("errHeader", 1);
            } catch (Throwable unused2) {
            }
        }
        b(headerA);
        headerA.a(jSONObjectA);
        return headerA;
    }

    public static boolean b() {
        if (f12978f == -1) {
            f12978f = g().contains("86") ? 1 : 0;
        }
        return f12978f == 1;
    }

    public static boolean b(JSONObject jSONObject) {
        return jSONObject.optInt("unauthentic_version", 0) == 1;
    }

    public static void b(Header header) {
        if (header == null) {
            return;
        }
        addOtherHeader(header.f12980c);
    }

    public static boolean a() {
        if (f12977e == -1) {
            f12977e = g().contains("64") ? 1 : 0;
        }
        return f12977e == 1;
    }

    public final JSONObject a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return this.f12980c;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                this.f12980c.put(next, jSONObject.opt(next));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return this.f12980c;
    }

    public final JSONObject a(Map<String, Object> map) {
        try {
            if (map == null) {
                return this.f12980c;
            }
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!this.f12980c.has(entry.getKey())) {
                    this.f12980c.put(entry.getKey(), entry.getValue());
                }
            }
            String[] strArr = f12975a;
            for (int i7 = 0; i7 < 4; i7++) {
                String str = strArr[i7];
                if (map.containsKey(str)) {
                    try {
                        this.f12980c.put(str, Integer.parseInt(String.valueOf(map.get(str))));
                    } catch (Throwable unused) {
                        this.f12980c.put(str, map.get(str));
                    }
                }
            }
            if (map.containsKey(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE) && !map.containsKey("manifest_version_code")) {
                try {
                    this.f12980c.put("manifest_version_code", Integer.parseInt(String.valueOf(map.get(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE))));
                } catch (Throwable unused2) {
                }
            }
            if (map.containsKey("iid")) {
                this.f12980c.put("udid", map.get("iid"));
                this.f12980c.remove("iid");
            }
            if (map.containsKey("version_name")) {
                this.f12980c.put("app_version", map.get("version_name"));
                this.f12980c.remove("version_name");
            }
        } catch (Throwable unused3) {
        }
        return this.f12980c;
    }

    public static Header a(Header header) {
        addRuntimeHeader(header.f12980c);
        return header;
    }
}
