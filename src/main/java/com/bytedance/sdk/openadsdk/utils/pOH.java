package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.just.agentweb.DefaultWebClient;
import com.kuaishou.security.kste.logic.util.RomUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttm.player.C;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public class pOH {
    private static String GEA;
    private static final byte[] QgL;
    private static final byte[] TH;
    public static Integer ZAy;
    private static String bzE;
    private static final HashSet<String> par;
    private static final ExecutorService ed = Executors.newSingleThreadExecutor();
    private static volatile boolean JXf = false;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static final AtomicInteger f18691pc = new AtomicInteger(0);
    private static volatile String ys = "";
    private static final ReentrantLock HFI = new ReentrantLock();
    private static String qQ = null;
    private static String CjQ = null;
    private static String JEb = null;
    private static final HashSet<String> cMH = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.pOH$2, reason: invalid class name */
    public static class AnonymousClass2 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(pOH.ys)) {
                    com.bytedance.sdk.component.JEb.HFI hfi = new com.bytedance.sdk.component.JEb.HFI(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
                    hfi.setWebViewClient(new HFI.ZAy());
                    String unused = pOH.ys = hfi.getUserAgentString();
                }
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ToolUtils", "", e2);
            } catch (NoClassDefFoundError e10) {
                com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ToolUtils", "", e10);
            }
        }
    }

    public static class JXf {
        private static final int ZAy;

        static {
            com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ToolUtils", "init hasBindingAdapterPositionMethod start status = 0");
            int i7 = 2;
            try {
                int i9 = RecyclerView.ViewHolder.f10228s;
                if (RecyclerView.ViewHolder.class.getDeclaredMethod("getBindingAdapterPosition", null) != null) {
                    i7 = 0;
                }
            } catch (ClassNotFoundException unused) {
                i7 = 1;
            } catch (NoSuchMethodException unused2) {
            }
            ZAy = i7;
            com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ToolUtils", "init hasBindingAdapterPositionMethod end status = ".concat(String.valueOf(i7)));
        }
    }

    public static class ZAy implements Callable<String> {
        private final int ZAy;

        public ZAy(int i7) {
            this.ZAy = i7;
        }

        private synchronized String JXf() {
            final String[] strArr;
            strArr = new String[]{"unKnow"};
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.pOH.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = pOH.SEt();
                    String str = strArr[0];
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(2L, TimeUnit.SECONDS);
            } catch (InterruptedException e2) {
                com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", e2.getMessage());
            }
            return strArr[0];
        }

        private String ed() {
            String property;
            Throwable th;
            try {
                property = System.getProperty("http.agent");
                if (property != null) {
                    try {
                        if (!"unKnow".equals(property)) {
                            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                                com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_ua_data", "android_system_ua", property);
                            } else {
                                com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("android_system_ua", property);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        com.bytedance.sdk.component.utils.VN.JXf("getUA", "e:" + th.getMessage());
                    }
                }
            } catch (Throwable th3) {
                property = "unKnow";
                th = th3;
            }
            return property;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public synchronized String call() throws Exception {
            String strEd;
            try {
                strEd = "unKnow";
                int i7 = this.ZAy;
                if (i7 == 1) {
                    strEd = JXf();
                } else if (i7 == 2) {
                    strEd = ed();
                }
            } catch (Throwable th) {
                throw th;
            }
            return strEd;
        }
    }

    public static class ed {
        public final ComponentName ZAy;
        public final int ed;

        public ed(ComponentName componentName, int i7) {
            this.ZAy = componentName;
            this.ed = i7;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        par = hashSet;
        hashSet.addAll(Arrays.asList("America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"));
        ZAy = null;
        QgL = new byte[]{108, 111, 97, 100, 105, 110, 103};
        TH = new byte[]{97, 114, 98, 105, 116, 114, 97, 103, 101};
    }

    public static synchronized String CjQ() {
        try {
            if (TextUtils.isEmpty(JEb) && com.bytedance.sdk.openadsdk.core.uLe.ZAy() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.uLe.ZAy().getPackageManager().getPackageInfo(HFI(), 0);
                    CjQ = String.valueOf(packageInfo.versionCode);
                    JEb = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ToolUtils", "ToolUtils getVersionName throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return JEb;
    }

    private static boolean Dvk() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static long GEA() {
        try {
            if (!Dvk()) {
                return 0L;
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", th.getMessage());
            return 0L;
        }
    }

    public static boolean HFI(int i7) {
        return i7 == 6;
    }

    public static String JEb() {
        try {
            ActivityManager activityManager = (ActivityManager) com.bytedance.sdk.openadsdk.core.uLe.ZAy().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem;
            if (j > 0) {
                return String.valueOf(j / 1024);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String JXf(int i7) {
        return i7 != 1 ? i7 != 2 ? (i7 == 3 || i7 == 4) ? "open_ad" : i7 != 7 ? i7 != 8 ? "embeded_ad" : "fullscreen_interstitial_ad" : "rewarded_video" : "interaction" : "banner_ad";
    }

    public static int NJ() {
        return com.bytedance.sdk.openadsdk.core.JXf.ZAy().ed("is_root", -1);
    }

    public static long QgL() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static int RMZ() {
        return JXf.ZAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String SEt() {
        try {
            WebView webView = new WebView(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
            webView.setWebViewClient(new HFI.ZAy());
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString != null && !"unKnow".equals(userAgentString)) {
                if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                    com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_ua_data", "webview_ua", userAgentString);
                } else {
                    com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("webview_ua", userAgentString);
                }
            }
            return userAgentString;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("getUA", "e:" + th.getMessage());
            return "unKnow";
        }
    }

    public static long TH() {
        return com.bytedance.sdk.openadsdk.core.JXf.ZAy().ed("free_internal_storage", 0L).longValue();
    }

    public static String VN() {
        String strEQP = com.bytedance.sdk.openadsdk.core.settings.TH.EQP();
        if (!TextUtils.isEmpty(strEQP)) {
            return strEQP;
        }
        String strLU = com.bytedance.sdk.openadsdk.core.uLe.pc().lU();
        return TextUtils.isEmpty(strLU) ? nZD.ZAy() : strLU;
    }

    public static String Vgq() {
        int i7 = -zJF();
        return i7 >= 0 ? "Etc/GMT+".concat(String.valueOf(i7)) : "Etc/GMT".concat(String.valueOf(i7));
    }

    public static String YF() {
        String strZtl = com.bytedance.sdk.openadsdk.core.uLe.pc().Ztl();
        return TextUtils.isEmpty(strZtl) ? nZD.ZAy() : strZtl;
    }

    public static void ZAy(@NonNull com.bytedance.sdk.openadsdk.core.model.hjQ hjq, @NonNull View view) {
    }

    public static String Ztl() {
        String str = bzE;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(QgL);
        bzE = str2;
        return str2;
    }

    public static String blP() {
        String strAM = com.bytedance.sdk.openadsdk.core.uLe.pc().aM();
        if (!TextUtils.isEmpty(strAM)) {
            return strAM;
        }
        String strZAy = nZD.ZAy();
        return !TextUtils.isEmpty(strZAy) ? AbstractC4549a.g(DefaultWebClient.HTTPS_SCHEME, strZAy, "/service/2/dual_events/") : strAM;
    }

    public static long bzE() {
        return com.bytedance.sdk.openadsdk.core.JXf.ZAy().ed("total_sdcard_storage", 0L).longValue();
    }

    public static String cMH() {
        return com.bytedance.sdk.openadsdk.core.JXf.ZAy().ed("total_memory", "0");
    }

    public static boolean ed(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(C.ENCODING_PCM_MU_LAW);
                }
                com.bytedance.sdk.component.utils.ed.ZAy(context, intent, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static String hjQ() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", e2.toString());
            return "";
        }
    }

    public static String lU() {
        String str = GEA;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(TH);
        GEA = str2;
        return str2;
    }

    public static String lw() {
        return "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/renderer/package_tx.json";
    }

    public static String nZD() {
        return "https://log.byteoversea.com/service/2/app_log_test/";
    }

    public static boolean pc(int i7) {
        return i7 == 4;
    }

    public static int qQ(int i7) {
        if (i7 == 1) {
            return 0;
        }
        if (i7 == 4) {
            return 1;
        }
        if (i7 == 5) {
            return 4;
        }
        if (i7 != 6) {
            return i7;
        }
        return 5;
    }

    public static boolean uH() {
        return f18691pc.get() == 1;
    }

    public static boolean uLe() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int ycf() {
        try {
            String id = TimeZone.getDefault().getID();
            if (cMH.contains(id)) {
                return 2;
            }
            if (id != null && id.startsWith("Asia/")) {
                return 2;
            }
            if (id != null && id.startsWith("Europe/")) {
                return 4;
            }
            if (id != null && id.startsWith("America/")) {
                if (!par.contains(id)) {
                    return 5;
                }
            }
            return 3;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", th.toString());
            return 0;
        }
    }

    public static boolean ys(int i7) {
        return i7 == 5;
    }

    public static int zJF() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / Constants.ONE_HOUR;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static synchronized String HFI() {
        Context contextZAy;
        try {
            if (TextUtils.isEmpty(qQ) && (contextZAy = com.bytedance.sdk.openadsdk.core.uLe.ZAy()) != null) {
                try {
                    qQ = contextZAy.getPackageName();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ToolUtils", "ToolUtils getPackageName throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return qQ;
    }

    public static void cMH(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        com.bytedance.sdk.component.utils.VN.JXf(AbstractC4549a.g("You should use method '", str, "' on the asynchronous thread,it may cause anr, please check."), new Object[0]);
    }

    public static String par() {
        return JXf("MemTotal");
    }

    public static boolean pc(Context context) {
        return false;
    }

    public static synchronized String qQ() {
        try {
            if (TextUtils.isEmpty(CjQ) && com.bytedance.sdk.openadsdk.core.uLe.ZAy() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.uLe.ZAy().getPackageManager().getPackageInfo(HFI(), 0);
                    CjQ = String.valueOf(packageInfo.versionCode);
                    JEb = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ToolUtils", "ToolUtils getVersionCode throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return CjQ;
    }

    public static String ys() {
        return zJF.ZAy();
    }

    public static Intent ZAy(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(C.ENCODING_PCM_MU_LAW);
        return launchIntentForPackage;
    }

    public static String pc() {
        if (!TextUtils.isEmpty(ys)) {
            return ys;
        }
        com.bytedance.sdk.openadsdk.multipro.JXf.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
        String strZAy = com.bytedance.sdk.openadsdk.core.JEb.ZAy("sdk_local_web_ua", SignalManager.TWENTY_FOUR_HOURS_MILLIS);
        ys = strZAy;
        if (TextUtils.isEmpty(strZAy)) {
            ReentrantLock reentrantLock = HFI;
            try {
                if (reentrantLock.tryLock()) {
                    try {
                        if (TextUtils.isEmpty(ys)) {
                            ys = WebSettings.getDefaultUserAgent(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
                        }
                        com.bytedance.sdk.openadsdk.core.JEb.ZAy("sdk_local_web_ua", ys);
                        reentrantLock.unlock();
                    } catch (Exception e2) {
                        com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ToolUtils", "", e2);
                        HFI.unlock();
                    } catch (NoClassDefFoundError e10) {
                        com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ToolUtils", "", e10);
                        HFI.unlock();
                    }
                }
            } catch (Throwable th) {
                HFI.unlock();
                throw th;
            }
        }
        return ys;
    }

    public static String ys(String str) {
        if (TextUtils.isEmpty(str)) {
            str = com.bytedance.sdk.openadsdk.core.uLe.pc().RMZ();
        }
        if (TextUtils.isEmpty(str)) {
            return "https://api16-access-ttp.tiktokpangle.us/service/2/app_log/";
        }
        return !str.startsWith("http") ? DefaultWebClient.HTTPS_SCHEME.concat(str) : str;
    }

    private static String QgL(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter(TTVideoEngineInterface.PLAY_API_KEY_APPID, "1371").appendQueryParameter(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "android").appendQueryParameter(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, qQ()).toString();
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", e2.getMessage());
            return str;
        }
    }

    public static boolean HFI(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean JEb(String str) {
        if (com.bytedance.sdk.openadsdk.core.bzE.ys()) {
            return true;
        }
        com.bytedance.sdk.component.utils.VN.JXf(AbstractC4549a.g("You must use method '", str, "' after initialization, please check."), new Object[0]);
        return false;
    }

    public static void JXf() {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("recycle_version_not_valid", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.utils.pOH.1
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("method_exist", pOH.RMZ());
                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("recycle_version_not_valid").ed(jSONObject.toString());
            }
        });
    }

    public static String ed(int i7) {
        if (i7 == 1) {
            return "embeded_ad_landingpage";
        }
        if (i7 == 2) {
            return "banner_ad_landingpage";
        }
        if (i7 == 3) {
            return "interaction_landingpage";
        }
        if (i7 == 4) {
            return "splash_ad_landingpage";
        }
        if (i7 == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i7 != 7) {
            return "unknow";
        }
        return "rewarded_video_landingpage";
    }

    public static String JXf(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String line;
        try {
            fileReader = new FileReader(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO);
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", th.getMessage());
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        } finally {
                        }
                    }
                } while (!line.contains(str));
                if (line == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused4) {
                    }
                    return null;
                }
                String str2 = line.split("\\s+")[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused5) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused6) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static boolean ys(Context context) {
        if (context == null) {
            return false;
        }
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    @NonNull
    public static ed ZAy(Context context, Intent intent) {
        return new ed(null, 0);
    }

    public static void CjQ(final String str) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy();
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("reportMultiLog", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.utils.pOH.3
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                if (pOH.JXf || !com.bytedance.sdk.openadsdk.core.uLe.pc().yZ()) {
                    return null;
                }
                boolean unused = pOH.JXf = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error", str);
                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("reportMultiLog").ed(jSONObject.toString());
            }
        });
    }

    public static int HFI(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", th.getMessage());
            return -1;
        }
    }

    public static boolean ZAy() {
        return (com.bytedance.sdk.openadsdk.core.GEA.ZAy() == null || com.bytedance.sdk.openadsdk.core.GEA.ZAy().pc()) ? false : true;
    }

    public static int CjQ(Context context) {
        return qQ(com.bytedance.sdk.component.utils.Vgq.ZAy(context, 0L));
    }

    public static String ZAy(int i7) {
        if (i7 == 1) {
            return "embeded_ad";
        }
        if (i7 == 2) {
            return "banner_ad";
        }
        if (i7 == 3) {
            return "interaction";
        }
        if (i7 == 4) {
            return "open_ad";
        }
        if (i7 == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i7 != 7) {
            return null;
        }
        return "rewarded_video";
    }

    public static int cMH(Context context) {
        List<ResolveInfo> listQueryIntentActivities;
        Integer num = ZAy;
        if (num != null) {
            return num.intValue();
        }
        if (context == null || (listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com")), 0)) == null) {
            return 0;
        }
        int size = listQueryIntentActivities.size();
        ZAy = Integer.valueOf(size);
        return size;
    }

    public static String qQ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", RomUtils.ROM_OPPO);
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }

    public static boolean CjQ(int i7) {
        if (i7 <= 0) {
            return false;
        }
        return i7 >= 100 || new Random(System.currentTimeMillis()).nextInt(100) + 1 <= i7;
    }

    public static int ed(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (hjq == null) {
            return -1;
        }
        int iGQ = hjq.GQ();
        int i7 = 1;
        if (iGQ == 1) {
            return 2;
        }
        if (iGQ == 3) {
            return 4;
        }
        if (iGQ != 5) {
            i7 = 7;
            if (iGQ != 7) {
                return iGQ != 8 ? -1 : 5;
            }
        }
        return i7;
    }

    public static String ed() {
        String str = "unKnow";
        com.bytedance.sdk.openadsdk.multipro.JXf.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
        try {
            String strEd = com.bytedance.sdk.openadsdk.multipro.ed.JXf() ? com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ed("sp_multi_ua_data", "android_system_ua", "unKnow") : com.bytedance.sdk.openadsdk.core.JXf.ZAy().ed("android_system_ua", "unKnow");
            if (strEd != null && !"unKnow".equals(strEd)) {
                return strEd;
            }
            FutureTask futureTask = new FutureTask(new ZAy(2));
            ed.execute(futureTask);
            str = (String) futureTask.get(500L, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
        }
        com.bytedance.sdk.component.utils.VN.JXf("getUA", " getAndroidSystemUA userAgent".concat(String.valueOf(str)));
        return str;
    }

    public static void JEb(Context context) {
        try {
            AtomicInteger atomicInteger = f18691pc;
            if (atomicInteger.get() != 0) {
                return;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            boolean zIsEnabled = accessibilityManager.isEnabled();
            boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (zIsEnabled && zIsTouchExplorationEnabled) {
                atomicInteger.set(1);
                com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().JXf();
            } else {
                atomicInteger.set(2);
            }
        } catch (Exception unused) {
            f18691pc.set(2);
        }
    }

    public static long qQ(Context context) {
        int i7;
        try {
            i7 = context.getApplicationInfo().minSdkVersion;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", th.getMessage());
            i7 = -1;
        }
        return i7;
    }

    public static String ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (hjq == null) {
            return null;
        }
        try {
            return JXf(hjq.GQ());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String pc(String str) {
        return ZAy(str, false, false);
    }

    public static int ZAy(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return 2;
            case "rewarded_video":
                return 7;
            case "open_ad":
            case "cache_splash_ad":
                return 4;
            case "fullscreen_interstitial_ad":
                return 5;
            case "interaction":
                return 3;
            default:
                return 1;
        }
    }

    public static boolean pc(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        return hjq != null && hjq.Ds() == 3 && hjq.Mr() && (hjq.NNl() == 4 || hjq.NNl() == 5);
    }

    public static String ZAy(Context context) {
        String strEd = com.bytedance.sdk.openadsdk.core.JXf.ZAy().ed("total_memory", (String) null);
        if (strEd == null || ed(strEd) <= 0) {
            strEd = JXf("MemTotal");
            if (ed(strEd) <= 0) {
                strEd = JEb();
            }
            com.bytedance.sdk.openadsdk.core.JXf.ZAy().ZAy("total_memory", strEd);
        }
        return strEd;
    }

    public static String JXf(@NonNull Context context) {
        try {
            return context.getResources().getConfiguration().getLocales().get(0).getLanguage();
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", e2.toString());
            return "";
        }
    }

    public static long ed(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String ZAy(@NonNull String str, boolean z3, boolean z7) {
        String strYF;
        if (str != null && !str.startsWith("/")) {
            str = "/".concat(str);
        }
        if (z7) {
            strYF = VN();
        } else {
            strYF = YF();
        }
        if (TextUtils.isEmpty(strYF)) {
            strYF = "api16-access-ttp.tiktokpangle.us";
        }
        String strG = AbstractC4549a.g(DefaultWebClient.HTTPS_SCHEME, strYF, str);
        if (SEt.ZAy() && !z3) {
            strG = SEt.ZAy(strG);
        }
        return z3 ? QgL(strG) : strG;
    }

    public static long ed(Context context) {
        return com.bytedance.sdk.openadsdk.core.JXf.ZAy().ed("total_internal_storage", 0L).longValue();
    }

    public static boolean JXf(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (hjq == null) {
            return true;
        }
        int iEd = com.bytedance.sdk.openadsdk.core.uLe.pc().ed(hjq.mwh());
        int iJXf = com.bytedance.sdk.component.utils.YF.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
        if (iEd == 1) {
            return pc(iJXf);
        }
        if (iEd == 2) {
            return ys(iJXf) || pc(iJXf) || HFI(iJXf);
        }
        if (iEd != 3) {
            return iEd != 5 || pc(iJXf) || HFI(iJXf);
        }
        return false;
    }

    public static JSONObject ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, long j, com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
        if (hjq == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, hjq.dsM());
            jSONObject.put("buffers_time", j);
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA = hjq.JA();
            if (edVarJA != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, edVarJA.ys());
                jSONObject.put("video_resolution", edVarJA.JEb());
            }
            ZAy(jSONObject, zAy);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.VN.ZAy("TTAD.ToolUtils", "getVideoAction json error", e2);
        }
        return jSONObject;
    }

    private static void ZAy(JSONObject jSONObject, com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
        if (jSONObject.has("video_resolution") || zAy == null) {
            return;
        }
        try {
            jSONObject.put("video_resolution", String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(zAy.pc()), Integer.valueOf(zAy.ys())));
        } catch (Throwable unused) {
        }
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str) {
        if (hjq != null) {
            try {
                String strQOE = hjq.qOE();
                if (TextUtils.isEmpty(strQOE) && hjq.UK() != null && hjq.UK().JXf() == 1 && !TextUtils.isEmpty(hjq.UK().ed())) {
                    strQOE = hjq.UK().ed();
                }
                String str2 = strQOE;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.SEt.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), str2, hjq, ZAy(str), str, false);
            } catch (Throwable unused) {
            }
        }
    }

    public static void ZAy(String str, String str2, Context context) {
        int i7;
        if (TextUtils.isEmpty(str2) || !ys(context)) {
            return;
        }
        int length = str2.length();
        int i9 = 1;
        if (length % 3572 == 0) {
            i7 = length / 3572;
        } else {
            i7 = (length / 3572) + 1;
        }
        int i10 = 3572;
        int i11 = 0;
        while (i9 <= i7) {
            if (i10 < length) {
                Log.d(str, i7 + "-" + i9 + ":" + str2.substring(i11, i10));
                i9++;
                i11 = i10;
                i10 += 3572;
            } else {
                Log.d(str, i7 + "-" + i9 + ":" + str2.substring(i11));
                return;
            }
        }
    }

    public static void ZAy(StringBuilder sb2, String str, String str2) {
        int iIndexOf;
        if (sb2 == null || TextUtils.isEmpty(str) || (iIndexOf = sb2.indexOf(str)) <= 0) {
            return;
        }
        sb2.replace(iIndexOf, str.length() + iIndexOf, str2);
    }

    public static com.bytedance.sdk.openadsdk.common.pc ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, com.bytedance.sdk.component.JEb.HFI hfi, Context context, String str) {
        int iNNl = hjq.NNl();
        if (!hjq.Mr() || (iNNl != 1 && iNNl != 3)) {
            return null;
        }
        hfi.ZAy(true, (View) new com.bytedance.sdk.openadsdk.common.JXf(context));
        return new com.bytedance.sdk.openadsdk.common.pc(hjq, hfi, str, false);
    }

    public static void ZAy(JSONObject jSONObject) {
        int iIntValue;
        try {
            Pair<String, Long> pairPc = com.bytedance.sdk.openadsdk.core.JEb.pc("oem_store");
            int i7 = -1;
            if (pairPc != null && ((iIntValue = Integer.valueOf((String) pairPc.first).intValue()) != -2 || System.currentTimeMillis() - ((Long) pairPc.second).longValue() < com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("oem_store_state_time", 259200000))) {
                i7 = iIntValue;
            }
            jSONObject.put("oem_store", i7);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", th.getMessage());
        }
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, com.bytedance.sdk.component.JEb.HFI hfi) {
        ZAy(hjq, hfi, false);
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, com.bytedance.sdk.component.JEb.HFI hfi, boolean z3) {
        com.bytedance.sdk.openadsdk.core.model.CjQ cjQVN;
        List<Integer> list;
        if (hjq == null || hfi == null) {
            return;
        }
        int iNNl = hjq.NNl();
        if (hjq.Mr() && ((iNNl == 2 || iNNl == 3 || iNNl == 5) && (cjQVN = hjq.VN()) != null)) {
            List<Integer> listYs = cjQVN.ys();
            ArrayList arrayList = new ArrayList();
            if (z3) {
                for (int i7 = 0; i7 < listYs.size(); i7++) {
                    arrayList.add(Integer.valueOf(listYs.get(i7).intValue() - 1));
                }
                list = arrayList;
            } else {
                list = listYs;
            }
            hfi.ZAy(true, cjQVN.JXf(), cjQVN.pc(), list, cjQVN.HFI(), cjQVN.ed());
        }
        int iPBM = hjq.pBM();
        long jYer = hjq.yer();
        if ((iPBM == 1 || iPBM == 2) && jYer > 0) {
            hfi.ZAy(iPBM, jYer);
        }
    }

    public static int ZAy(WebView webView) {
        if (webView == null) {
            return -1;
        }
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
            int size = webBackForwardListCopyBackForwardList.getSize();
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < size; i7++) {
                WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(i7);
                if (itemAtIndex != null) {
                    String url = itemAtIndex.getUrl();
                    if (!arrayList.contains(url)) {
                        arrayList.add(url);
                    }
                }
            }
            return arrayList.indexOf(webView.getUrl()) + 1;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.ToolUtils", th.toString());
            return -1;
        }
    }

    public static JSONObject ZAy(AdSlot adSlot) {
        JSONObject jSONObject = new JSONObject();
        if (adSlot != null) {
            try {
                jSONObject.put("is_sb", !TextUtils.isEmpty(adSlot.getBidAdm()));
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }
}
