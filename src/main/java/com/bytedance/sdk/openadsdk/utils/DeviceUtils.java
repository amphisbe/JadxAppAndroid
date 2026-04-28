package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.sdk.openadsdk.core.settings.QgL;
import com.bytedance.sdk.openadsdk.utils.qQ;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceUtils {
    private static int CjQ = 0;
    private static int GEA = 0;
    private static int JEb = 0;
    private static int NJ = 0;
    private static int TH = 0;
    public static String ZAy = "";
    private static int bzE;
    private static volatile long ed = System.currentTimeMillis();
    private static volatile boolean JXf = false;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static volatile boolean f18681pc = false;
    private static volatile boolean ys = false;
    private static volatile boolean HFI = true;
    private static long qQ = 0;
    private static String cMH = "";
    private static int par = 0;
    private static final AtomicBoolean QgL = new AtomicBoolean(false);
    private static AtomicBoolean uLe = new AtomicBoolean(false);

    public static class AudioInfoReceiver extends BroadcastReceiver {
        static final CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.QgL.CjQ> ZAy = new CopyOnWriteArrayList<>();

        /* JADX INFO: Access modifiers changed from: private */
        public static void ed(Context context) {
            if (DeviceUtils.f18681pc || context == null) {
                return;
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                context.registerReceiver(new AudioInfoReceiver(), intentFilter, null, com.bytedance.sdk.component.utils.JEb.ZAy());
                boolean unused = DeviceUtils.f18681pc = true;
            } catch (Throwable unused2) {
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            try {
                if (!"android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction())) {
                    if ("android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
                        int unused = DeviceUtils.GEA = intent.getIntExtra("state", 0);
                    }
                } else if (intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
                    int unused2 = DeviceUtils.TH = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0);
                    if (!ZAy.isEmpty()) {
                        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.AudioInfoReceiver.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Iterator<com.bytedance.sdk.openadsdk.QgL.CjQ> it = AudioInfoReceiver.ZAy.iterator();
                                while (it.hasNext()) {
                                    it.next().ed(DeviceUtils.TH);
                                }
                            }
                        });
                    }
                    if (DeviceUtils.JEb != 0) {
                        int unused3 = DeviceUtils.bzE = (int) ((((double) DeviceUtils.TH) / ((double) DeviceUtils.JEb)) * 100.0d);
                    }
                }
            } catch (Exception unused4) {
            }
        }

        public static void ZAy(com.bytedance.sdk.openadsdk.QgL.CjQ cjQ) {
            if (cjQ != null) {
                CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.QgL.CjQ> copyOnWriteArrayList = ZAy;
                if (copyOnWriteArrayList.contains(cjQ)) {
                    return;
                }
                copyOnWriteArrayList.add(cjQ);
            }
        }

        public static void ed(com.bytedance.sdk.openadsdk.QgL.CjQ cjQ) {
            if (cjQ == null) {
                return;
            }
            ZAy.remove(cjQ);
        }
    }

    public static class JXf extends com.bytedance.sdk.component.CjQ.CjQ {
        public JXf() {
            super("gaid_task");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v4, types: [com.bytedance.sdk.openadsdk.core.JXf] */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [int] */
        /* JADX WARN: Type inference failed for: r4v3 */
        @Override // java.lang.Runnable
        public void run() {
            ?? r42;
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
                if (advertisingIdInfo != null) {
                    boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                    if (zIsLimitAdTrackingEnabled) {
                        com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(1);
                    }
                    DeviceUtils.ed(advertisingIdInfo, zIsLimitAdTrackingEnabled);
                    r42 = zIsLimitAdTrackingEnabled;
                } else {
                    r42 = -1;
                }
                if (r42 != -1) {
                    com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("limit_ad_track", r42);
                }
            } catch (IOException e2) {
                com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(2);
                com.bytedance.sdk.component.utils.VN.ZAy("TTAD.DeviceUtils", "getLmtTask error : signaling connection to Google Play Services failed.", e2);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(2);
                com.bytedance.sdk.component.utils.VN.JXf("TTAD.DeviceUtils", th.getMessage());
            }
        }
    }

    public static class ZAy extends BroadcastReceiver {
        private ZAy() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void ed(Context context) {
            int i7 = Build.VERSION.SDK_INT;
            if (context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                intentFilter.addAction("huawei.intent.action.POWER_MODE_CHANGED_ACTION");
                if (i7 >= 33) {
                    context.registerReceiver(new ZAy(), intentFilter, 2);
                } else {
                    context.registerReceiver(new ZAy(), intentFilter);
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || context == null) {
                return;
            }
            if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(intent.getAction())) {
                DeviceUtils.nZD(context);
            } else if ("huawei.intent.action.POWER_MODE_CHANGED_ACTION".equals(intent.getAction())) {
                int unused = DeviceUtils.NJ = intent.getIntExtra("state", 0) == 1 ? 1 : 0;
            }
        }
    }

    public static class ed extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                boolean unused = DeviceUtils.HFI = true;
            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                boolean unused2 = DeviceUtils.HFI = false;
            } else if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                long unused3 = DeviceUtils.ed = System.currentTimeMillis();
            }
        }
    }

    public static int CjQ(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", -1);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.DeviceUtils", th.getMessage());
            return -1;
        }
    }

    public static int HFI(Context context) {
        if (!QgL.get()) {
            GEA(context);
        }
        return par;
    }

    public static int JEb(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    private static int NJ(Context context) {
        int i7;
        try {
            i7 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } catch (Throwable unused) {
        }
        if (i7 == 32) {
            return 1;
        }
        return i7 == 16 ? 0 : -1;
    }

    public static void QgL() {
        try {
            int ringerMode = ((AudioManager) com.bytedance.sdk.openadsdk.core.uLe.ZAy().getSystemService("audio")).getRingerMode();
            if (ringerMode == 2) {
                CjQ = 1;
            } else if (ringerMode == 1) {
                CjQ = 2;
            } else {
                CjQ = 0;
            }
        } catch (Throwable unused) {
        }
    }

    private static void VN(Context context) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            JEb = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            TH = streamVolume;
            bzE = (int) ((((double) streamVolume) / ((double) JEb)) * 100.0d);
        } catch (Throwable unused) {
        }
    }

    private static float YF(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    private static int blP(Context context) {
        return NJ;
    }

    public static int cMH(Context context) {
        return CjQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int hjQ(android.content.Context r4) {
        /*
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = "XIAOMI"
            boolean r1 = r0.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L33
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1c
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "POWER_SAVE_MODE_OPEN"
            int r4 = android.provider.Settings.System.getInt(r4, r0)     // Catch: java.lang.Throwable -> L33
            if (r4 != r2) goto L19
            goto L1a
        L19:
            r2 = r3
        L1a:
            r3 = r2
            goto L32
        L1c:
            java.lang.String r1 = "HUAWEI"
            boolean r0 = r0.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L32
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "SmartModeStatus"
            int r4 = android.provider.Settings.System.getInt(r4, r0)     // Catch: java.lang.Throwable -> L33
            r0 = 4
            if (r4 != r0) goto L19
            goto L1a
        L32:
            return r3
        L33:
            r4 = -1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.DeviceUtils.hjQ(android.content.Context):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lw(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            String str = Build.MANUFACTURER;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("HUAWEI")) {
                return ((PowerManager) context.getSystemService("power")).isPowerSaveMode() ? 1 : 0;
            }
            return hjQ(context);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void nZD(Context context) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        Dvk.ed(new com.bytedance.sdk.component.CjQ.CjQ("DeviceUtils_get_low_power_mode") { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.2
            @Override // java.lang.Runnable
            public void run() {
                int unused = DeviceUtils.NJ = DeviceUtils.lw(applicationContext);
            }
        });
    }

    public static void par() {
        com.bytedance.sdk.openadsdk.core.settings.TH.ZAy(new QgL.ZAy() { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.1
            @Override // com.bytedance.sdk.openadsdk.core.settings.QgL.ZAy
            public void ZAy() {
                com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(true);
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.QgL.ZAy
            public void ed() {
                com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(true);
            }
        });
        Context contextZAy = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        if (contextZAy != null) {
            com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("cpu_count", cMH.ZAy());
            com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("cpu_max_frequency", cMH.ZAy(cMH.ZAy()));
            com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("cpu_min_frequency", cMH.ed(cMH.ZAy()));
            String strPar = pOH.par();
            if (strPar != null) {
                com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("total_memory", strPar);
            }
            com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("total_internal_storage", pOH.QgL());
            com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("free_internal_storage", com.bytedance.sdk.component.utils.uLe.ZAy());
            com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("total_sdcard_storage", pOH.GEA());
            com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("is_root", pOH.uLe() ? 1 : 0);
            if (TextUtils.isEmpty(cMH())) {
                try {
                    Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
                    ZAy = "unity";
                } catch (ClassNotFoundException unused) {
                    ZAy = "native";
                }
                com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("framework_name", ZAy);
            }
            QgL();
            VN(contextZAy);
            NJ = lw(contextZAy);
            CjQ.ZAy(contextZAy);
        }
    }

    public static JSONObject qQ(Context context) {
        return ZAy(context, false);
    }

    private static int uLe(Context context) {
        return GEA;
    }

    private static void ycf(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        context.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/POWER_SAVE_MODE_OPEN"), false, new ContentObserver(null) { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.3
            @Override // android.database.ContentObserver
            public void onChange(boolean z3) {
                super.onChange(z3);
                DeviceUtils.nZD(applicationContext);
            }
        });
    }

    public static String ys(Context context) {
        if (!QgL.get()) {
            GEA(context);
        }
        return cMH;
    }

    private static void GEA(Context context) {
        if (context == null || !QgL.compareAndSet(false, true)) {
            return;
        }
        try {
            if (com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("gp_v_enable", 0) == 1) {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 0);
                cMH = packageInfo.versionName;
                par = packageInfo.versionCode;
            }
        } catch (Throwable unused) {
        }
    }

    public static int JEb() {
        return JEb;
    }

    public static boolean JXf(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String cMH() {
        if (TextUtils.isEmpty(ZAy)) {
            ZAy = com.bytedance.sdk.openadsdk.core.JXf.ZAy().ed("framework_name", "");
        }
        return ZAy;
    }

    public static int pc(Context context) {
        if (JXf(context)) {
            return 3;
        }
        return ed(context) ? 2 : 1;
    }

    public static int qQ() {
        return TH;
    }

    public static int CjQ() {
        return bzE;
    }

    public static int JXf() {
        return com.bytedance.sdk.openadsdk.core.JXf.ZAy().ed("limit_ad_track", -1);
    }

    public static boolean ed() {
        if (SystemClock.elapsedRealtime() - qQ >= 20000) {
            qQ = SystemClock.elapsedRealtime();
            try {
                PowerManager powerManager = (PowerManager) com.bytedance.sdk.openadsdk.core.uLe.ZAy().getSystemService("power");
                if (powerManager != null) {
                    HFI = powerManager.isInteractive();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf("TTAD.DeviceUtils", th.getMessage());
            }
        }
        return HFI;
    }

    public static int HFI() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.bytedance.sdk.openadsdk.core.uLe.ZAy().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        return accessibilityManager.isEnabled() ? 1 : 0;
    }

    public static String pc() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    public static float ys() {
        int i7 = -1;
        try {
            Context contextZAy = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
            if (contextZAy != null) {
                i7 = Settings.System.getInt(contextZAy.getContentResolver(), "screen_brightness", -1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.DeviceUtils", th.getMessage());
        }
        if (i7 < 0) {
            return -1.0f;
        }
        return Math.round((i7 / 255.0f) * 10.0f) / 10.0f;
    }

    public static void ZAy(Context context) {
        if (JXf) {
            return;
        }
        try {
            ed edVar = new ed();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            context.getApplicationContext().registerReceiver(edVar, intentFilter);
            JXf = true;
        } catch (Throwable unused) {
        }
    }

    public static void QgL(Context context) {
        Context applicationContext;
        if (ys || context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        try {
            if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
                ycf(applicationContext);
            } else {
                ZAy.ed(applicationContext);
            }
            ys = true;
        } catch (Throwable unused) {
        }
    }

    public static boolean ed(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void ed(JSONObject jSONObject) throws JSONException {
        jSONObject.put("model", Build.MODEL);
        com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(AdvertisingIdClient.Info info, boolean z3) {
        if (z3 || !com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().JXf()) {
            return;
        }
        String id = info.getId();
        String strEd = com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ed();
        if (!TextUtils.isEmpty(id)) {
            com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(id);
            com.bytedance.sdk.openadsdk.core.JEb.JXf.ZAy(id);
        }
        if (strEd.equals(id)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.QgL.ZAy();
    }

    public static long ZAy() {
        return ed;
    }

    private static void ZAy(JSONObject jSONObject) throws JSONException {
        ed(jSONObject);
    }

    public static JSONObject ZAy(Context context, boolean z3) {
        String strCMH;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sys_adb_status", CjQ(context));
            ZAy(jSONObject);
            jSONObject.put("type", pc(context));
            jSONObject.put("os", 1);
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("conn_type", pOH.CjQ(context));
            jSONObject.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.pc.JXf());
            jSONObject.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.pc.ed());
            jSONObject.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.pc.pc());
            jSONObject.put("screen_scale", DZJ.HFI(context));
            jSONObject.put("density", DZJ.CjQ(context));
            jSONObject.put("screen_width", DZJ.JXf(context));
            jSONObject.put("screen_height", DZJ.ys(context));
            jSONObject.put("sec_did", com.bytedance.sdk.openadsdk.core.JEb.JXf.HFI());
            com.bytedance.sdk.openadsdk.core.settings.HFI hfiPc = com.bytedance.sdk.openadsdk.core.uLe.pc();
            if (hfiPc.Vgq("boot")) {
                jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                jSONObject.put("power_on_time", String.valueOf(SystemClock.elapsedRealtime()));
            }
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.QgL.JXf(context));
            jSONObject.put("rom_version", uH.ZAy());
            jSONObject.put("sys_compiling_time", com.bytedance.sdk.openadsdk.core.QgL.ed(context));
            jSONObject.put("timezone", pOH.Vgq());
            jSONObject.put(MediaFormat.KEY_LANGUAGE, com.bytedance.sdk.openadsdk.core.QgL.ed());
            jSONObject.put("carrier_name", lU.ZAy());
            if (z3) {
                strCMH = pOH.ZAy(context);
            } else {
                strCMH = pOH.cMH();
            }
            jSONObject.put("total_mem", String.valueOf(Long.parseLong(strCMH) * 1024));
            jSONObject.put("locale_language", pc());
            jSONObject.put("screen_bright", Math.ceil(ys() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", 1 ^ (ed() ? 1 : 0));
            jSONObject.put("cpu_num", cMH.ed());
            jSONObject.put("cpu_max_freq", cMH.JXf());
            jSONObject.put("cpu_min_freq", cMH.pc());
            qQ.ZAy ZAy2 = qQ.ZAy();
            jSONObject.put("battery_remaining_pct", (int) ZAy2.ed);
            jSONObject.put("is_charging", ZAy2.ZAy);
            jSONObject.put("total_space", String.valueOf(pOH.ed(context)));
            jSONObject.put("free_space_in", String.valueOf(pOH.TH()));
            jSONObject.put("sdcard_size", String.valueOf(pOH.bzE()));
            jSONObject.put("rooted", pOH.NJ());
            jSONObject.put("enable_assisted_clicking", HFI());
            jSONObject.put("force_language", com.bytedance.sdk.component.utils.hjQ.ZAy(context, "tt_choose_language"));
            jSONObject.put("airplane", JEb(context));
            jSONObject.put("darkmode", NJ(context));
            jSONObject.put("headset", uLe(context));
            jSONObject.put("ringmute", cMH(context));
            jSONObject.put("screenscale", YF(context));
            jSONObject.put(ITTVideoEngineEventSource.KEY_VOLUME, CjQ());
            jSONObject.put("low_power_mode", blP(context));
            jSONObject.put("enable_draw_feed", pOH.RMZ());
            if (z3) {
                CjQ.ZAy(jSONObject, context);
                jSONObject.put("gp_v_name", ys(context));
                jSONObject.put("gp_v_code", HFI(context));
            }
            if (hfiPc.Vgq("mnc")) {
                jSONObject.put("mnc", lU.JXf());
            }
            if (hfiPc.Vgq("mcc")) {
                jSONObject.put("mcc", lU.ed());
            }
            jSONObject.put("act", com.bytedance.sdk.openadsdk.core.act.ZAy.ed(context));
            jSONObject.put("act_event", com.bytedance.sdk.openadsdk.core.act.ZAy.ZAy());
            String strJXf = com.bytedance.sdk.openadsdk.core.JEb.JXf.JXf();
            com.bytedance.sdk.openadsdk.core.JEb.JXf.pc();
            if (!TextUtils.isEmpty(strJXf)) {
                jSONObject.put("sof_chara", strJXf);
            }
            String strEd = com.bytedance.sdk.openadsdk.multipro.pc.pc.ed("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
            if (!strEd.isEmpty()) {
                jSONObject.put("ipv6", strEd);
            }
            jSONObject.put("is_multi", com.bytedance.sdk.openadsdk.multipro.ed.JXf());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static void par(Context context) {
        AudioInfoReceiver.ed(context);
    }
}
