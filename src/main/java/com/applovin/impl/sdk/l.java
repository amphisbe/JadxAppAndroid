package com.applovin.impl.sdk;

import B.RunnableC0324a;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.AbstractC1104k0;
import com.applovin.impl.AbstractC1106l0;
import com.applovin.impl.AbstractC1110n0;
import com.applovin.impl.AbstractC1122u;
import com.applovin.impl.C1099i;
import com.applovin.impl.C1108m0;
import com.applovin.impl.a7;
import com.applovin.impl.a8;
import com.applovin.impl.c5;
import com.applovin.impl.e4;
import com.applovin.impl.f6;
import com.applovin.impl.i4;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.n4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.impl.x6;
import com.applovin.impl.z6;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.just.agentweb.DefaultWebClient;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.vungle.ads.internal.model.Cookie;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {
    private static String j;
    private static String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AtomicReference f15772l = new AtomicReference();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final AtomicReference f15773m = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f15775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f15776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f15777d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f15779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f15780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Long f15781h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f15778e = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicReference f15782i = new AtomicReference();

    public class a implements c5.a {
        public a() {
        }

        @Override // com.applovin.impl.c5.a
        public void a(AbstractC1122u.a aVar) {
            l.f15772l.set(aVar);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15785b;

        public b(String str, int i7) {
            this.f15784a = str;
            this.f15785b = i7;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15786a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15787b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Boolean f15788c = null;
    }

    public l(k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f15774a = kVar;
        this.f15775b = kVar.O();
        this.f15776c = k.o();
        this.f15777d = A();
        this.f15779f = z();
    }

    private Map A() {
        HashMap map = new HashMap(35);
        map.put("api_level", Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("brand", Build.MANUFACTURER);
        map.put("brand_name", Build.BRAND);
        map.put("hardware", Build.HARDWARE);
        map.put("sim", Boolean.valueOf(AppLovinSdkUtils.isEmulator()));
        map.put("aida", Boolean.valueOf(AbstractC1122u.a()));
        map.put("locale", Locale.getDefault().toString());
        map.put("model", Build.MODEL);
        map.put("os", Build.VERSION.RELEASE);
        map.put("platform", x());
        map.put("revision", Build.DEVICE);
        map.put("tz_offset", Double.valueOf(B()));
        map.put("gy", Boolean.valueOf(r()));
        map.put("country_code", k());
        map.put("mcc", v());
        map.put("mnc", w());
        map.put("carrier", i());
        map.put("tv", Boolean.valueOf(AppLovinSdkUtils.isTv(this.f15776c)));
        map.put(com.kuaishou.weapon.p0.t.f21505x, Integer.valueOf(Runtime.getRuntime().availableProcessors()));
        map.put("hdr", Q());
        map.put("supported_abis", M());
        DisplayMetrics displayMetrics = this.f15776c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            map.put("adns", Float.valueOf(displayMetrics.density));
            map.put("adnsd", Integer.valueOf(displayMetrics.densityDpi));
            map.put("xdpi", Float.valueOf(displayMetrics.xdpi));
            map.put("ydpi", Float.valueOf(displayMetrics.ydpi));
            AbstractC1104k0.a aVarA = AbstractC1104k0.a(this.f15776c, this.f15774a);
            if (aVarA != null) {
                map.put("tl_cr", Integer.valueOf(aVarA.c()));
                map.put("tr_cr", Integer.valueOf(aVarA.d()));
                map.put("bl_cr", Integer.valueOf(aVarA.a()));
                map.put("br_cr", Integer.valueOf(aVarA.b()));
            }
        }
        map.put("bt_ms", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        map.put("tbalsi_ms", Long.valueOf(this.f15774a.L() - k.n()));
        CollectionUtils.putBooleanIfValid("psase", Boolean.valueOf(e4.e(this.f15776c)), map);
        CollectionUtils.putStringIfValid("process_name", a7.b(this.f15776c), map);
        CollectionUtils.putBooleanIfValid("is_main_process", a7.g(this.f15776c), map);
        try {
            PackageInfo packageInfo = this.f15776c.getPackageManager().getPackageInfo("com.android.vending", 0);
            map.put("ps_version", packageInfo.versionName);
            map.put("ps_version_code", Integer.valueOf(packageInfo.versionCode));
        } catch (Throwable unused) {
            map.put("ps_version", "");
            map.put("ps_version_code", -1);
        }
        CollectionUtils.putBooleanIfValid("play_store_disabled", x6.a(this.f15776c), map);
        a(map);
        return map;
    }

    private double B() {
        return Math.round((((double) TimeZone.getDefault().getOffset(new Date().getTime())) * 10.0d) / 3600000.0d) / 10.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.json.JSONArray C() {
        /*
            Method dump skipped, instruction units count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.l.C():org.json.JSONArray");
    }

    public static String G() {
        return k;
    }

    private Map J() {
        return a7.a(a((Map) null, true, false));
    }

    private JSONArray M() {
        if (AbstractC1104k0.d()) {
            return CollectionUtils.toJSONArray(Build.SUPPORTED_ABIS);
        }
        JSONArray jSONArray = new JSONArray();
        JsonUtils.putStringIfValid(jSONArray, Build.CPU_ABI);
        JsonUtils.putStringIfValid(jSONArray, Build.CPU_ABI2);
        return jSONArray;
    }

    private boolean N() {
        try {
            if (!b()) {
                if (!c()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean O() {
        ConnectivityManager connectivityManager;
        if (AbstractC1104k0.f() && (connectivityManager = (ConnectivityManager) this.f15776c.getSystemService("connectivity")) != null) {
            try {
                return connectivityManager.getRestrictBackgroundStatus() == 3;
            } catch (Throwable th) {
                this.f15774a.O();
                if (o.a()) {
                    this.f15774a.O().a("DataCollector", "Unable to collect constrained network info.", th);
                }
            }
        }
        return false;
    }

    private boolean P() {
        boolean z3 = this.f15776c.getResources().getConfiguration().keyboard == 2;
        PackageManager packageManager = this.f15776c.getPackageManager();
        boolean zHasSystemFeature = packageManager.hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE");
        boolean zHasSystemFeature2 = packageManager.hasSystemFeature("android.hardware.type.pc");
        if (z3) {
            return zHasSystemFeature || zHasSystemFeature2;
        }
        return false;
    }

    private Boolean Q() {
        if (AbstractC1104k0.g()) {
            return Boolean.valueOf(this.f15776c.getResources().getConfiguration().isScreenHdr());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        this.f15782i.set(p());
    }

    private boolean c() {
        String[] strArr = {"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        for (int i7 = 0; i7 < 9; i7++) {
            if (new File(c(strArr[i7])).exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private long d() {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.l.d():long");
    }

    private String g() {
        int orientation = AppLovinSdkUtils.getOrientation(this.f15776c);
        return orientation == 1 ? "portrait" : orientation == 2 ? "landscape" : DevicePublicKeyStringDef.NONE;
    }

    private c h() {
        c cVar = new c();
        Intent intentRegisterReceiver = this.f15776c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : -1;
        int intExtra2 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(TextureRenderKeys.KEY_IS_SCALE, -1) : -1;
        if (intExtra <= 0 || intExtra2 <= 0) {
            cVar.f15787b = -1;
        } else {
            cVar.f15787b = (int) ((intExtra / intExtra2) * 100.0f);
        }
        cVar.f15786a = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1) : -1;
        cVar.f15788c = Boolean.valueOf(Settings.Global.getInt(this.f15776c.getContentResolver(), "stay_on_while_plugged_in", -1) > 0);
        return cVar;
    }

    private String i() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f15776c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            return telephonyManager.getNetworkOperatorName();
        } catch (Throwable th) {
            if (!o.a()) {
                return "";
            }
            this.f15775b.a("DataCollector", "Unable to collect carrier", th);
            return "";
        }
    }

    private String k() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f15776c.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH) : "";
    }

    private String l() {
        ActivityInfo activityInfo;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(DefaultWebClient.HTTPS_SCHEME));
        ResolveInfo resolveInfoResolveActivity = this.f15776c.getPackageManager().resolveActivity(intent, 65536);
        if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
            k = activityInfo.packageName;
        }
        return k;
    }

    private String m() {
        Point pointB = AbstractC1104k0.b(this.f15776c);
        int i7 = pointB.x;
        int i9 = pointB.y;
        int iC = a7.c(this.f15776c);
        return ((i7 <= i9 || !(iC == 0 || iC == 2)) && (i9 <= i7 || !(iC == 1 || iC == 3))) ? b(iC) : a(iC);
    }

    private String o() {
        if (!AbstractC1104k0.f()) {
            return null;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            LocaleList locales = this.f15776c.getResources().getConfiguration().getLocales();
            for (int i7 = 0; i7 < locales.size(); i7++) {
                sb2.append(locales.get(i7));
                sb2.append(",");
            }
            if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == ',') {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return sb2.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    private Float p() {
        Float f5 = (Float) this.f15774a.a(l4.f14377Q3);
        Float fB = this.f15774a.q().b();
        if (fB == null) {
            return null;
        }
        return Float.valueOf(f5.floatValue() * fB.floatValue());
    }

    private float q() {
        try {
            return Settings.System.getFloat(this.f15776c.getContentResolver(), "font_scale");
        } catch (Settings.SettingNotFoundException e2) {
            if (!o.a()) {
                return -1.0f;
            }
            this.f15775b.a("DataCollector", "Error collecting font scale", e2);
            return -1.0f;
        }
    }

    private boolean r() {
        SensorManager sensorManager = (SensorManager) this.f15776c.getSystemService("sensor");
        return (sensorManager == null || sensorManager.getDefaultSensor(4) == null) ? false : true;
    }

    private Map s() {
        HashMap map = new HashMap();
        CollectionUtils.putIntegerIfValid(Cookie.IABTCF_GDPR_APPLIES, this.f15774a.r0().g(), map);
        CollectionUtils.putStringIfValid("IABTCF_TCString", this.f15774a.r0().j(), map);
        CollectionUtils.putStringIfValid("IABTCF_AddtlConsent", this.f15774a.r0().c(), map);
        return map;
    }

    private Boolean t() {
        AudioManager audioManager = (AudioManager) this.f15776c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isMusicActive());
    }

    private Boolean u() {
        AudioManager audioManager = (AudioManager) this.f15776c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isSpeakerphoneOn());
    }

    private String v() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f15776c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(0, Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!o.a()) {
                return "";
            }
            this.f15775b.a("DataCollector", "Unable to collect mobile country code", th);
            return "";
        }
    }

    private String w() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f15776c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!o.a()) {
                return "";
            }
            this.f15775b.a("DataCollector", "Unable to collect mobile network code", th);
            return "";
        }
    }

    private String y() {
        AudioManager audioManager = (AudioManager) this.f15776c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (AbstractC1104k0.e()) {
            for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
                sb2.append(audioDeviceInfo.getType());
                sb2.append(",");
            }
        } else {
            if (audioManager.isWiredHeadsetOn()) {
                sb2.append("3,");
            }
            if (audioManager.isBluetoothScoOn()) {
                sb2.append("7,");
            }
            if (audioManager.isBluetoothA2dpOn()) {
                sb2.append(8);
            }
        }
        if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == ',') {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        String string = sb2.toString();
        if (TextUtils.isEmpty(string) && o.a()) {
            this.f15775b.a("DataCollector", "No sound outputs detected");
        }
        return string;
    }

    private Map z() {
        PackageInfo packageInfo;
        HashMap map = new HashMap();
        PackageManager packageManager = this.f15776c.getPackageManager();
        ApplicationInfo applicationInfo = this.f15776c.getApplicationInfo();
        long jLastModified = new File(applicationInfo.sourceDir).lastModified();
        try {
            packageInfo = packageManager.getPackageInfo(this.f15776c.getPackageName(), 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        String strA = a(applicationInfo.packageName, packageManager, this.f15774a);
        map.put(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, packageManager.getApplicationLabel(applicationInfo));
        map.put("app_version", packageInfo != null ? packageInfo.versionName : "");
        map.put("app_version_code", Integer.valueOf(packageInfo != null ? packageInfo.versionCode : -1));
        if (strA == null) {
            strA = "";
        }
        map.put("installer_name", strA);
        map.put("tg", z6.a(this.f15774a));
        map.put("debug", Boolean.valueOf(a7.c(this.f15774a)));
        map.put("ia", Long.valueOf(jLastModified));
        map.put("alts_ms", Long.valueOf(k.n()));
        map.put("session_id", this.f15774a.m0().getSessionId());
        map.put("j8", Boolean.valueOf(k.F0()));
        map.put("ps_tpg", Boolean.valueOf(e4.d(this.f15776c)));
        map.put("ps_apg", Boolean.valueOf(e4.b(this.f15776c)));
        map.put("ps_capg", Boolean.valueOf(e4.c(this.f15776c)));
        map.put("ps_aipg", Boolean.valueOf(e4.a(this.f15776c)));
        k kVar = this.f15774a;
        n4 n4Var = n4.f15107h;
        Long l9 = (Long) kVar.a(n4Var);
        if (l9 != null) {
            map.put("ia_v2", l9);
        } else {
            this.f15774a.b(n4Var, Long.valueOf(jLastModified));
        }
        map.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, AppLovinSdk.VERSION);
        map.put("omid_sdk_version", this.f15774a.d0().c());
        CollectionUtils.putStringIfValid("ad_review_sdk_version", C1099i.b(), map);
        map.put("api_did", this.f15774a.a(l4.f14475f));
        map.put("first_install_v3_ms", packageInfo != null ? Long.valueOf(packageInfo.firstInstallTime) : "");
        CollectionUtils.putLongIfValid("last_launch_ms", this.f15774a.M(), map);
        CollectionUtils.putLongIfValid("app_launch_count", Long.valueOf(this.f15774a.N()), map);
        map.put("target_sdk", Integer.valueOf(applicationInfo.targetSdkVersion));
        if (AbstractC1104k0.f()) {
            map.put("min_sdk", Integer.valueOf(applicationInfo.minSdkVersion));
        }
        if (this.f15774a.H0()) {
            map.put("unity_version", a7.a(this.f15774a.n0()));
        }
        return map;
    }

    public Map D() {
        Map map = CollectionUtils.map(this.f15779f);
        String str = StringUtils.isValidString(j) ? j : this.f15776c.getApplicationInfo().packageName;
        map.put(CampaignEx.JSON_KEY_PACKAGE_NAME, str);
        map.put("vz", StringUtils.toShortSHA1Hash(str));
        map.put("first_install", Boolean.valueOf(this.f15774a.C0()));
        map.put("first_install_v2", Boolean.valueOf(!this.f15774a.z0()));
        map.put("test_ads", Boolean.valueOf(this.f15780g));
        map.put("test_mode", Integer.valueOf(this.f15774a.s0().c() ? 1 : 0));
        map.put("muted", Boolean.valueOf(this.f15774a.n0().isMuted()));
        if (((Boolean) this.f15774a.a(l4.f14562q3)).booleanValue()) {
            CollectionUtils.putStringIfValid("cuid", this.f15774a.w0().e(), map);
        }
        if (((Boolean) this.f15774a.a(l4.f14584t3)).booleanValue()) {
            map.put("compass_random_token", this.f15774a.v());
        }
        if (((Boolean) this.f15774a.a(l4.f14600v3)).booleanValue()) {
            map.put("applovin_random_token", this.f15774a.h0());
        }
        if (((Boolean) this.f15774a.a(l4.z3)).booleanValue()) {
            map.put("art", this.f15774a.s());
        }
        map.putAll(s());
        if (this.f15774a.g0() != null) {
            CollectionUtils.putJsonArrayIfValid("ps_topics", this.f15774a.g0().a(), map);
        }
        CollectionUtils.putStringIfValid("template_browser_package_name", (String) this.f15774a.p0().a(n4.f15101N, null), map);
        return map;
    }

    public b E() {
        return (b) f15773m.get();
    }

    public String F() {
        String strEncodeToString = Base64.encodeToString(new JSONObject(J()).toString().getBytes(Charset.defaultCharset()), 2);
        return ((Boolean) this.f15774a.a(l4.f14358N4)).booleanValue() ? i4.b(strEncodeToString, a7.a(this.f15774a), i4.a.a(((Integer) this.f15774a.a(l4.f14364O4)).intValue()), this.f15774a.i0(), this.f15774a) : strEncodeToString;
    }

    public Long H() {
        return this.f15781h;
    }

    public String I() {
        ActivityManager activityManager = (ActivityManager) this.f15776c.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        return activityManager.getDeviceConfigurationInfo().getGlEsVersion();
    }

    public Map K() {
        return CollectionUtils.map(this.f15779f);
    }

    public Map L() {
        return CollectionUtils.map(this.f15777d);
    }

    public boolean R() {
        return this.f15780g;
    }

    public void T() {
        r5 r5VarQ0 = this.f15774a.q0();
        c5 c5Var = new c5(this.f15774a, new a());
        r5.b bVar = r5.b.OTHER;
        r5VarQ0.a((w4) c5Var, bVar);
        this.f15774a.q0().a((w4) new f6(this.f15774a, true, "setDeviceVolume", new RunnableC0324a(this, 19)), bVar);
    }

    public void U() {
        synchronized (this.f15778e) {
            a(this.f15777d);
        }
    }

    public Map e() {
        HashMap map = new HashMap();
        map.put(SRStrategy.KEY_SR_STRATEGY_CONFIG, this.f15774a.a(l4.f14520l));
        map.put("sc2", this.f15774a.a(l4.f14527m));
        map.put("sc3", this.f15774a.a(l4.f14534n));
        map.put("server_installed_at", this.f15774a.a(l4.f14542o));
        CollectionUtils.putStringIfValid("persisted_data", (String) this.f15774a.a(n4.f15094F), map);
        return map;
    }

    public AbstractC1122u.a f() {
        AbstractC1122u.a aVarB = AbstractC1122u.b(this.f15776c);
        if (aVarB == null) {
            return new AbstractC1122u.a();
        }
        if (((Boolean) this.f15774a.a(l4.f14546o3)).booleanValue()) {
            if (aVarB.c() && !((Boolean) this.f15774a.a(l4.f14538n3)).booleanValue()) {
                aVarB.a("");
            }
            f15772l.set(aVarB);
        } else {
            aVarB = new AbstractC1122u.a();
        }
        List<String> testDeviceAdvertisingIds = this.f15774a.K() != null ? this.f15774a.K().getTestDeviceAdvertisingIds() : null;
        if (testDeviceAdvertisingIds != null) {
            String strA = aVarB.a();
            if (StringUtils.isValidString(strA)) {
                this.f15780g = testDeviceAdvertisingIds.contains(strA);
            }
            b bVarE = E();
            String str = bVarE != null ? bVarE.f15784a : null;
            if (StringUtils.isValidString(str)) {
                this.f15780g = testDeviceAdvertisingIds.contains(str) | this.f15780g;
            }
        } else {
            this.f15780g = false;
        }
        return aVarB;
    }

    public Map j() {
        HashMap map = new HashMap();
        CollectionUtils.putLongIfValid("network_throughput_kbps", H(), map);
        C1108m0.d dVarA = this.f15774a.x().a();
        if (dVarA != null) {
            map.put("lrm_ts_ms", String.valueOf(dVarA.c()));
            map.put("lrm_url", dVarA.d());
            map.put("lrm_ct_ms", String.valueOf(dVarA.a()));
            map.put("lrm_rs", String.valueOf(dVarA.b()));
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public Map n() {
        return a(false);
    }

    public String x() {
        return AppLovinSdkUtils.isFireOS(this.f15776c) ? "fireos" : "android";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        try {
            String strF = F();
            if (StringUtils.isValidString(strF)) {
                this.f15774a.O();
                if (o.a()) {
                    this.f15774a.O().a("DataCollector", "Successfully retrieved bid token");
                }
                l2.a(appLovinBidTokenCollectionListener, strF);
                return;
            }
            this.f15774a.O();
            if (o.a()) {
                this.f15774a.O().b("DataCollector", "Empty bid token");
            }
            l2.b(appLovinBidTokenCollectionListener, "Empty bid token");
        } catch (Throwable th) {
            if (o.a()) {
                this.f15775b.a("DataCollector", "Failed to collect bid token", th);
            }
            this.f15774a.E().a("DataCollector", "collectBidToken", th);
            l2.b(appLovinBidTokenCollectionListener, "Failed to collect bid token");
        }
    }

    public void a(Long l9) {
        this.f15781h = l9;
    }

    public void a(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        this.f15774a.q0().a((w4) new f6(this.f15774a, ((Boolean) this.f15774a.a(l4.f14288D3)).booleanValue(), "DataCollector", new u(4, this, appLovinBidTokenCollectionListener)), r5.b.CORE);
    }

    private String c(String str) {
        int length = str.length();
        int[] iArr = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] cArr = new char[length];
        for (int i7 = 0; i7 < length; i7++) {
            cArr[i7] = str.charAt(i7);
            for (int i9 = 9; i9 >= 0; i9--) {
                cArr[i7] = (char) (cArr[i7] ^ iArr[i9]);
            }
        }
        return new String(cArr);
    }

    public Map a(Map map, boolean z3, boolean z7) {
        HashMap map2 = new HashMap(64);
        Map mapA = a(z3);
        Map mapD = D();
        Map mapJ = j();
        Map mapK0 = this.f15774a.k0();
        if (z7) {
            map2.put("device_info", mapA);
            map2.put("app_info", mapD);
            if (mapJ != null) {
                map2.put("connection_info", mapJ);
            }
            if (map != null) {
                map2.put("ad_info", map);
            }
            if (!CollectionUtils.isEmpty(mapK0)) {
                map2.put("segments", mapK0);
            }
        } else {
            map2.putAll(mapA);
            map2.putAll(mapD);
            if (mapJ != null) {
                map2.putAll(mapJ);
            }
            if (map != null) {
                map2.putAll(map);
            }
            if (!CollectionUtils.isEmpty(mapK0)) {
                map2.putAll(mapK0);
            }
        }
        map2.put("accept", "custom_size,launch_app,video");
        map2.put("format", "json");
        CollectionUtils.putStringIfValid("mediation_provider", this.f15774a.V(), map2);
        CollectionUtils.putStringIfValid("mediation_provider_v2", this.f15774a.D(), map2);
        CollectionUtils.putStringIfValid("plugin_version", (String) this.f15774a.a(l4.f14272B3), map2);
        CollectionUtils.putLongIfValid("tssf_ms", Long.valueOf(this.f15774a.t0()), map2);
        if (!((Boolean) this.f15774a.a(l4.f14346L4)).booleanValue()) {
            map2.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f15774a.i0());
        }
        CollectionUtils.putStringIfValid("connectEventKey", this.f15774a.r(), map2);
        map2.putAll(e());
        map2.put("rid", UUID.randomUUID().toString());
        return map2;
    }

    private String b(int i7) {
        if (i7 == 0) {
            return "portrait";
        }
        if (i7 == 1) {
            return "landscape_right";
        }
        if (i7 == 2) {
            return "portrait_upside_down";
        }
        if (i7 != 3) {
            return "unknown";
        }
        return "landscape_left";
    }

    private int b(String str) {
        try {
            return Settings.Secure.getInt(this.f15776c.getContentResolver(), str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    private boolean b() {
        String str = Build.TAGS;
        return str != null && str.contains(c("lz}$blpz"));
    }

    public Map a(boolean z3) {
        Map map;
        synchronized (this.f15778e) {
            map = CollectionUtils.map(this.f15777d);
        }
        return a(map, z3);
    }

    private void a(Map map) {
        JSONArray jSONArrayC;
        if (((Boolean) this.f15774a.a(l4.K3)).booleanValue() && !map.containsKey("af")) {
            map.put("af", Long.valueOf(d()));
        }
        if (((Boolean) this.f15774a.a(l4.f14345L3)).booleanValue() && !map.containsKey("font")) {
            map.put("font", Float.valueOf(q()));
        }
        if (((Boolean) this.f15774a.a(l4.f14390S3)).booleanValue() && a7.d(this.f15774a)) {
            a8.a(this.f15774a);
        }
        if (((Boolean) this.f15774a.a(l4.f14465d4)).booleanValue()) {
            a8.b(this.f15774a);
        }
        if (((Boolean) this.f15774a.a(l4.f14383R3)).booleanValue() && !map.containsKey("sua")) {
            map.put("sua", System.getProperty("http.agent"));
        }
        if (((Boolean) this.f15774a.a(l4.f14357N3)).booleanValue() && !map.containsKey("network_restricted")) {
            map.put("network_restricted", Boolean.valueOf(O()));
        }
        map.put("is_pc", Boolean.valueOf(P()));
        if (((Boolean) this.f15774a.a(l4.f14480f4)).booleanValue()) {
            CollectionUtils.putStringIfValid("oglv", I(), map);
        }
        if (((Boolean) this.f15774a.a(l4.f14489g6)).booleanValue()) {
            CollectionUtils.putStringIfValid("dbpn", l(), map);
        }
        if (!((Boolean) this.f15774a.a(l4.f14497h6)).booleanValue() || map.containsKey("video_decoders") || (jSONArrayC = C()) == null || jSONArrayC.length() <= 0) {
            return;
        }
        map.put("video_decoders", jSONArrayC);
    }

    private Map a(Map map, boolean z3) {
        AbstractC1122u.a aVarF;
        PowerManager powerManager;
        Map map2 = CollectionUtils.map(map);
        Point pointB = AbstractC1104k0.b(this.f15776c);
        map2.put("dx", Integer.valueOf(pointB.x));
        map2.put("dy", Integer.valueOf(pointB.y));
        DisplayMetrics displayMetrics = this.f15776c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            map2.put("screen_size_in", Double.valueOf(Math.sqrt(Math.pow(pointB.y, 2.0d) + Math.pow(pointB.x, 2.0d)) / ((double) displayMetrics.xdpi)));
        }
        map2.put("is_tablet", Boolean.valueOf(AppLovinSdkUtils.isTablet(this.f15776c)));
        if (z3) {
            aVarF = (AbstractC1122u.a) f15772l.get();
            if (aVarF != null) {
                T();
            } else if (a7.h()) {
                aVarF = new AbstractC1122u.a();
                map2.put("inc", Boolean.TRUE);
            } else {
                aVarF = f();
            }
        } else {
            aVarF = f();
        }
        String strA = aVarF.a();
        if (StringUtils.isValidString(strA)) {
            map2.put("idfa", strA);
        }
        map2.put("dnt", Boolean.valueOf(aVarF.c()));
        map2.put("dnt_code", aVarF.b().b());
        b bVar = (b) f15773m.get();
        if (((Boolean) this.f15774a.a(l4.f14554p3)).booleanValue() && bVar != null) {
            map2.put("idfv", bVar.f15784a);
            map2.put("idfv_scope", Integer.valueOf(bVar.f15785b));
        }
        Boolean boolB = AbstractC1106l0.b().b(this.f15776c);
        if (boolB != null) {
            map2.put("huc", boolB);
        }
        Boolean boolB2 = AbstractC1106l0.c().b(this.f15776c);
        if (boolB2 != null) {
            map2.put("aru", boolB2);
        }
        Boolean boolB3 = AbstractC1106l0.a().b(this.f15776c);
        if (boolB3 != null) {
            map2.put("dns", boolB3);
        }
        if (((Boolean) this.f15774a.a(l4.f14296E3)).booleanValue()) {
            c cVarH = h();
            CollectionUtils.putIntegerIfValid("act", Integer.valueOf(cVarH.f15786a), map2);
            CollectionUtils.putIntegerIfValid("acm", Integer.valueOf(cVarH.f15787b), map2);
            CollectionUtils.putBooleanIfValid("sowpie", cVarH.f15788c, map2);
        }
        if (((Boolean) this.f15774a.a(l4.f14352M3)).booleanValue()) {
            map2.put("mtl", Integer.valueOf(this.f15774a.m0().getLastTrimMemoryLevel()));
        }
        if (((Boolean) this.f15774a.a(l4.f14370P3)).booleanValue()) {
            map2.put("adr", Boolean.valueOf(N()));
        }
        Float fP = z3 ? (Float) this.f15782i.get() : p();
        if (fP != null) {
            map2.put(ITTVideoEngineEventSource.KEY_VOLUME, fP);
        }
        CollectionUtils.putBooleanIfValid("ma", t(), map2);
        CollectionUtils.putBooleanIfValid("spo", u(), map2);
        CollectionUtils.putBooleanIfValid("aif", Boolean.valueOf(!this.f15774a.m0().isApplicationPaused()), map2);
        CollectionUtils.putLongIfValid("af_ts_ms", Long.valueOf(this.f15774a.m0().getAppEnteredForegroundTimeMillis()), map2);
        CollectionUtils.putLongIfValid("ab_ts_ms", Long.valueOf(this.f15774a.m0().getAppEnteredBackgroundTimeMillis()), map2);
        try {
            map2.put("sb", Integer.valueOf((int) ((Settings.System.getInt(this.f15776c.getContentResolver(), "screen_brightness") / 255.0f) * 100.0f)));
        } catch (Settings.SettingNotFoundException e2) {
            if (o.a()) {
                this.f15775b.a("DataCollector", "Unable to collect screen brightness", e2);
            }
        }
        if (((Boolean) this.f15774a.a(l4.f14390S3)).booleanValue() && a7.d(this.f15774a)) {
            a8.a(this.f15774a);
            String strA2 = a8.a();
            if (StringUtils.isValidString(strA2)) {
                map2.put("ua", strA2);
            }
        }
        if (((Boolean) this.f15774a.a(l4.f14465d4)).booleanValue()) {
            a8.b(this.f15774a);
            CollectionUtils.putIntegerIfValid("wvvc", Integer.valueOf(a8.d()), map2);
            CollectionUtils.putStringIfValid("wvv", a8.c(), map2);
            CollectionUtils.putStringIfValid("wvpn", a8.b(), map2);
        }
        if (((Boolean) this.f15774a.a(l4.f14312G3)).booleanValue()) {
            try {
                map2.put("fs", Long.valueOf(Environment.getDataDirectory().getFreeSpace()));
                map2.put("tds", Long.valueOf(Environment.getDataDirectory().getTotalSpace()));
            } catch (Throwable th) {
                map2.put("fs", -1);
                map2.put("tds", -1);
                if (o.a()) {
                    this.f15775b.a("DataCollector", "Unable to collect total & free space.", th);
                }
            }
        }
        if (((Boolean) this.f15774a.a(l4.f14318H3)).booleanValue()) {
            ActivityManager.MemoryInfo memoryInfoA = a7.a((ActivityManager) this.f15776c.getSystemService("activity"));
            if (memoryInfoA != null) {
                map2.put("fm", Long.valueOf(memoryInfoA.availMem));
                map2.put("tm", Long.valueOf(memoryInfoA.totalMem));
                map2.put("lmt", Long.valueOf(memoryInfoA.threshold));
                map2.put("lm", Boolean.valueOf(memoryInfoA.lowMemory));
            } else {
                map2.put("fm", -1);
                map2.put("tm", -1);
                map2.put("lmt", -1);
            }
        }
        if (((Boolean) this.f15774a.a(l4.f14325I3)).booleanValue() && AbstractC1104k0.a(com.kuaishou.weapon.p0.g.f21392c, this.f15776c) && AbstractC1104k0.f()) {
            map2.put("rat", Integer.valueOf(((TelephonyManager) this.f15776c.getSystemService("phone")).getDataNetworkType()));
        }
        if (((Boolean) this.f15774a.a(l4.f14304F3)).booleanValue()) {
            String strY = y();
            if (!TextUtils.isEmpty(strY)) {
                map2.put(SRStrategy.KEY_SR_OPEN, strY);
            }
        }
        map2.put("device_orientation", m());
        map2.put("orientation_lock", g());
        if (((Boolean) this.f15774a.a(l4.f14333J3)).booleanValue()) {
            map2.put("vs", Boolean.valueOf(a7.j()));
        }
        if (AbstractC1104k0.d() && (powerManager = (PowerManager) this.f15776c.getSystemService("power")) != null) {
            map2.put("lpm", Integer.valueOf(powerManager.isPowerSaveMode() ? 1 : 0));
        }
        if (((Boolean) this.f15774a.a(l4.f14403U3)).booleanValue() && this.f15774a.l0() != null) {
            map2.put("da", Float.valueOf(this.f15774a.l0().a()));
        }
        if (((Boolean) this.f15774a.a(l4.f14410V3)).booleanValue() && this.f15774a.l0() != null) {
            map2.put(com.kuaishou.weapon.p0.t.f21503v, Float.valueOf(this.f15774a.l0().b()));
        }
        map2.put("mute_switch", Integer.valueOf(this.f15774a.q().c()));
        map2.put("network", AbstractC1110n0.g(this.f15774a));
        String strO = o();
        if (StringUtils.isValidString(strO)) {
            map2.put("kb", strO);
        }
        ArrayService arrayServiceP = this.f15774a.p();
        if (arrayServiceP.isAppHubInstalled()) {
            if (arrayServiceP.getIsDirectDownloadEnabled() != null) {
                map2.put("ah_dd_enabled", arrayServiceP.getIsDirectDownloadEnabled());
            }
            map2.put("ah_sdk_version_code", Long.valueOf(arrayServiceP.getAppHubVersionCode()));
            map2.put("ah_random_user_token", StringUtils.emptyIfNull(arrayServiceP.getRandomUserToken()));
            map2.put("ah_sdk_package_name", StringUtils.emptyIfNull(arrayServiceP.getAppHubPackageName()));
        }
        return map2;
    }

    private String a(int i7) {
        if (i7 == 0) {
            return "landscape_right";
        }
        if (i7 == 1) {
            return "portrait_upside_down";
        }
        if (i7 == 2) {
            return "landscape_left";
        }
        if (i7 != 3) {
            return "unknown";
        }
        return "portrait";
    }

    public static void a(AbstractC1122u.a aVar) {
        f15772l.set(aVar);
    }

    public static void a(b bVar) {
        f15773m.set(bVar);
    }

    public static void a(String str, k kVar) {
        String strA = a(k.o().getApplicationInfo().packageName, k.o().getPackageManager(), kVar);
        List listC = kVar.c(l4.f14565q6);
        if (!StringUtils.isValidString(strA) || listC.contains(strA)) {
            j = str;
        }
    }

    private boolean a(String str) {
        return b(str) == 1;
    }

    private static String a(String str, PackageManager packageManager, k kVar) {
        try {
            if (((Boolean) kVar.a(l4.f14524l4)).booleanValue() && AbstractC1104k0.b()) {
                return packageManager.getInstallSourceInfo(str).getInstallingPackageName();
            }
            return packageManager.getInstallerPackageName(str);
        } catch (Throwable th) {
            kVar.E().a("DataCollector", "getInstallerName", th);
            return null;
        }
    }
}
