package com.kwai.network.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.graphics.Point;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kuaishou.security.kste.logic.util.RomUtils;
import com.kwai.network.a.b8;
import com.kwai.network.framework.adRequest.info.DeviceInfo;
import com.kwai.network.framework.adRequest.info.GeoInfo;
import com.kwai.network.library.crash.model.message.CaughtExceptionMessage;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.library.crash.report.ReportEvent;
import com.kwai.network.maxadapter.BuildConfig;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.core.KwaiCustomController;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwai.network.a.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3139f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static k3 f22036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SdkConfig f22037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f22038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Location f22039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static b7 f22040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f22041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f22042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f22043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static File f22044i;
    public static Class<?> j;
    public static Context k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f22045l;

    public static final long a(String str, long j9, int i7) {
        if (str == null) {
            return j9;
        }
        try {
            AbstractC3777b.g(i7);
            return Long.parseLong(str, i7);
        } catch (Exception unused) {
            return j9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File b(android.content.Context r3) {
        /*
            java.io.File r0 = com.kwai.network.a.C3139f.f22044i
            if (r0 == 0) goto L5
            return r0
        L5:
            boolean r0 = d()
            if (r0 == 0) goto L1a
            java.io.File r0 = r3.getExternalCacheDir()     // Catch: java.lang.Exception -> L16
            if (r0 == 0) goto L1a
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.Exception -> L16
            goto L1b
        L16:
            r0 = move-exception
            com.kwai.network.a.gc.a(r0)
        L1a:
            r0 = 0
        L1b:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L29
            java.io.File r3 = r3.getCacheDir()
            java.lang.String r0 = r3.getPath()
        L29:
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r0 = t.AbstractC4428f.b(r0)
            java.lang.String r1 = java.io.File.separator
            java.lang.String r2 = "kwaiadsdk"
            java.lang.String r0 = com.mbridge.msdk.video.bt.component.e.i(r0, r1, r2)
            r3.<init>(r0)
            com.kwai.network.a.C3139f.f22044i = r3
            boolean r3 = r3.exists()
            if (r3 != 0) goto L47
            java.io.File r3 = com.kwai.network.a.C3139f.f22044i
            r3.mkdirs()
        L47:
            java.io.File r3 = com.kwai.network.a.C3139f.f22044i
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.C3139f.b(android.content.Context):java.io.File");
    }

    public static int c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point.y;
    }

    public static int d(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point.x;
    }

    public static int e(@NonNull Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static boolean f(Context context) {
        b7 b7Var = f22040e;
        if (b7Var == null) {
            b7Var = Process.is64Bit() ? b7.ARM64_V8A : b7.ARMEABI_V7A;
            f22040e = b7Var;
        }
        return b7Var == b7.ARM64_V8A;
    }

    public static final int g(String str) {
        if (str != null) {
            try {
                Integer numValueOf = Integer.valueOf(str);
                Intrinsics.checkNotNullExpressionValue(numValueOf, "Integer.valueOf(this)");
                return numValueOf.intValue();
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public static <T> T a(T t10, @Nullable String str) {
        if (t10 == null) {
            gc.a(new NullPointerException(Z1.a.l("Argument cannot be null ", str)));
        }
        return t10;
    }

    public static String c(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (i7 == 0) {
                cCharAt = Character.toLowerCase(cCharAt);
            } else if (Character.isUpperCase(cCharAt)) {
                stringBuffer.append('_');
                cCharAt = Character.toLowerCase(cCharAt);
            }
            stringBuffer.append(cCharAt);
        }
        return stringBuffer.toString();
    }

    public static boolean d() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                if (Environment.isExternalStorageRemovable()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            gc.b(th);
            return false;
        }
    }

    public static String e(String str) {
        Object objB;
        Object[] objArr = {str};
        try {
            if (j == null) {
                j = Class.forName("android.os.SystemProperties");
            }
            objB = j7.b(j, "get", objArr);
        } catch (Throwable th) {
            gc.a(th);
            objB = null;
        }
        if (objB instanceof String) {
            return (String) objB;
        }
        try {
            return i7.a(Runtime.getRuntime().exec("getprop " + str).getInputStream());
        } catch (IOException e2) {
            gc.a(e2);
            return null;
        }
    }

    public static File c() {
        File file;
        File dataDir;
        if (TextUtils.isEmpty(f22045l)) {
            Context context = k;
            if (Build.VERSION.SDK_INT >= 29) {
                dataDir = new File(context.getExternalFilesDir(null).getAbsolutePath());
            } else {
                dataDir = context.getDataDir();
                if (dataDir == null) {
                    dataDir = new File(Environment.getDataDirectory().getPath() + "/data/" + context.getPackageName());
                    if (!dataDir.exists()) {
                        dataDir = new File("/data/data/" + context.getPackageName());
                    }
                }
            }
            file = new File(dataDir, "kwad_ex");
        } else {
            file = new File(f22045l);
        }
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public static byte[] d(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public static b3 f(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrD = d(str);
            if (bArrD == null) {
                return null;
            }
            b3 b3Var = new b3();
            try {
                try {
                    C3134a c3134a = new C3134a(bArrD, 0, bArrD.length);
                    b3Var.a(c3134a);
                    c3134a.a(0);
                    return b3Var;
                } catch (C3136c e2) {
                    throw e2;
                }
            } catch (IOException unused) {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static final boolean e() {
        return mb.u.H(BuildConfig.VERSION_NAME, "888", false);
    }

    public static boolean f() {
        KwaiCustomController kwaiCustomController;
        try {
            SdkConfig sdkConfig = f22037b;
            if (sdkConfig == null || (kwaiCustomController = sdkConfig.mKwaiCustomController) == null) {
                return false;
            }
            return !kwaiCustomController.canUsePhoneState();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String a(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return "UNKNOWN";
        }
        try {
            int i7 = activity.getResources().getConfiguration().orientation;
            return i7 != 0 ? i7 != 1 ? i7 != 2 ? "UNKNOWN" : "LANDSCAPE" : "PORTRAIT" : "UNDEFINED";
        } catch (Exception e2) {
            gc.a("DisplayUtil", "getOrientationStr error", e2);
            return "UNKNOWN";
        }
    }

    public static String a(Context context) {
        try {
            PackageInfo packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 64);
            return packageInfo != null ? packageInfo.versionName : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String a(@Nullable Context context, String str, String str2) {
        gc.d("LandPageUtil", "openLandPage url:" + str + " deepLink:" + str2);
        if (context == null) {
            gc.c("LandPageUtil", "openLandPage failed context is null");
            return "openLandPage failed context is null";
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        } else if (TextUtils.isEmpty(str)) {
            gc.c("LandPageUtil", "openLandPage failed url is null");
            return "openLandPage failed url is null";
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(com.ss.ttm.player.C.ENCODING_PCM_MU_LAW);
            }
            context.startActivity(intent);
            return null;
        } catch (Throwable th) {
            gc.a("LandPageUtil", "openLandPage failed :", th);
            return Z1.a.n(new StringBuilder("openLandPage failed :"), th);
        }
    }

    public static String b(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return "UNKNOWN";
        }
        try {
            int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            return rotation != 0 ? rotation != 1 ? rotation != 2 ? rotation != 3 ? "UNKNOWN" : "ROTATION_270" : "ROTATION_180" : "ROTATION_90" : "ROTATION_0";
        } catch (Exception e2) {
            gc.a("DisplayUtil", "getRotationStr error", e2);
            return "UNKNOWN";
        }
    }

    public static boolean b(String str) {
        String upperCase;
        String str2 = f22041f;
        if (str2 != null) {
            return str2.contains(str);
        }
        String strE = e(RomUtils.KEY_VERSION_OPPO);
        f22042g = strE;
        if (TextUtils.isEmpty(strE)) {
            String strE2 = e(RomUtils.KEY_VERSION_VIVO);
            f22042g = strE2;
            if (TextUtils.isEmpty(strE2)) {
                String strE3 = e(RomUtils.KEY_VERSION_EMUI);
                f22042g = strE3;
                if (TextUtils.isEmpty(strE3)) {
                    String strE4 = e(RomUtils.KEY_VERSION_MIUI);
                    f22042g = strE4;
                    if (TextUtils.isEmpty(strE4)) {
                        String strE5 = e(RomUtils.KEY_VERSION_ONEPLUS);
                        f22042g = strE5;
                        if (TextUtils.isEmpty(strE5)) {
                            String strE6 = e(RomUtils.KEY_VERSION_SMARTISAN);
                            f22042g = strE6;
                            if (TextUtils.isEmpty(strE6)) {
                                String upperCase2 = e(RomUtils.KEY_VERSION_SAMSUNG).toUpperCase();
                                String str3 = RomUtils.ROM_SAMSUNG;
                                if (!upperCase2.contains(RomUtils.ROM_SAMSUNG)) {
                                    String str4 = Build.DISPLAY;
                                    f22042g = str4;
                                    String upperCase3 = str4.toUpperCase();
                                    str3 = RomUtils.ROM_FLYME;
                                    if (!upperCase3.contains(RomUtils.ROM_FLYME)) {
                                        f22042g = "unknown";
                                        upperCase = Build.MANUFACTURER.toUpperCase();
                                    }
                                }
                                f22041f = str3;
                                return f22041f.contains(str);
                            }
                            upperCase = RomUtils.ROM_SMARTISAN;
                        } else {
                            upperCase = RomUtils.ROM_ONEPLUS;
                        }
                    } else {
                        upperCase = RomUtils.ROM_MIUI;
                    }
                } else {
                    upperCase = RomUtils.ROM_EMUI;
                }
            } else {
                upperCase = RomUtils.ROM_VIVO;
            }
        } else {
            upperCase = RomUtils.ROM_OPPO;
        }
        f22041f = upperCase;
        return f22041f.contains(str);
    }

    public static ReportEvent b() {
        ReportEvent reportEvent = new ReportEvent();
        reportEvent.f24094a = System.currentTimeMillis();
        reportEvent.f24096c = UUID.randomUUID() + "";
        reportEvent.f24097d = a();
        ReportEvent.StatPackage statPackage = new ReportEvent.StatPackage();
        ReportEvent.LaunchEvent launchEvent = new ReportEvent.LaunchEvent();
        statPackage.f24127a = launchEvent;
        launchEvent.f24121a = true;
        reportEvent.f24098e = statPackage;
        return reportEvent;
    }

    public static final String a(String adProcessTagPrefix) {
        Intrinsics.checkNotNullParameter(adProcessTagPrefix, "$this$adProcessTagPrefix");
        return "AdProcess-" + adProcessTagPrefix;
    }

    public static void b(@NonNull Throwable th) {
        CaughtExceptionMessage caughtExceptionMessage = new CaughtExceptionMessage();
        caughtExceptionMessage.f24056i = UUID.randomUUID().toString();
        caughtExceptionMessage.f24048a = th.toString();
        caughtExceptionMessage.f24047F = 1;
        z8.a(th, caughtExceptionMessage, b8.a.f21801a.f21799b.f23880i);
        z8.a(caughtExceptionMessage, 2);
        gc.a("AdExceptionCollector", "upload msg=" + caughtExceptionMessage);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(a(caughtExceptionMessage));
        a(arrayList, (CountDownLatch) null);
    }

    public static String a(String str, @Nullable String str2) {
        if (TextUtils.isEmpty(str)) {
            gc.a(new NullPointerException(Z1.a.l("Argument cannot be null ", str2)));
        }
        return str;
    }

    public static void b(URLConnection uRLConnection) {
        X509TrustManager x509TrustManager;
        TrustManager[] trustManagers;
        if (uRLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnection;
            SSLSocketFactory socketFactory = null;
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                trustManagers = trustManagerFactory.getTrustManagers();
            } catch (GeneralSecurityException unused) {
                x509TrustManager = null;
            }
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    x509TrustManager = (X509TrustManager) trustManager;
                    if (x509TrustManager != null) {
                        try {
                            SSLContext sSLContext = SSLContext.getInstance("TLS");
                            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
                            socketFactory = sSLContext.getSocketFactory();
                        } catch (GeneralSecurityException unused2) {
                        }
                    }
                    if (socketFactory != null) {
                        httpsURLConnection.setSSLSocketFactory(socketFactory);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        }
    }

    public static <T> List<T> a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            try {
                Object obj = jSONArray.get(i7);
                if (obj != null) {
                    arrayList.add(obj);
                }
            } catch (Throwable th) {
                gc.a(th);
            }
        }
        return arrayList;
    }

    public static final JSONObject a(Map<String, ? extends JSONObject> toJSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(toJSONObject, "$this$toJSONObject");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ? extends JSONObject> entry : toJSONObject.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static final void a(Runnable runnable) {
        ExecutorService executorServiceD;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        f0 f0Var = (f0) ServiceManager.get(f0.class);
        if (f0Var == null || (executorServiceD = f0Var.d()) == null) {
            return;
        }
        executorServiceD.execute(runnable);
    }

    public static void a(HttpURLConnection httpURLConnection, Map<String, String> map) {
        if (map == null || httpURLConnection == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public static void a(URLConnection uRLConnection) {
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).disconnect();
        }
    }

    public static void a(JSONObject jSONObject, String str, u7 u7Var) {
        if (jSONObject == null || u7Var == null) {
            return;
        }
        try {
            jSONObject.put(str, u7Var.toJson());
        } catch (JSONException unused) {
        }
    }

    public static boolean a(String str, @Nullable b3 b3Var) {
        return (b3Var == null || TextUtils.isEmpty(b3Var.f21770i) || !b3Var.f21770i.startsWith(str)) ? false : true;
    }

    public static boolean a(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static ReportEvent.CommonPackage a() {
        DeviceInfo deviceInfoA = DeviceInfo.a();
        ReportEvent.CommonPackage commonPackage = new ReportEvent.CommonPackage();
        ReportEvent.IdentityPackage identityPackage = new ReportEvent.IdentityPackage();
        identityPackage.f24120a = TextUtils.isEmpty(deviceInfoA.f23959B) ? "" : deviceInfoA.f23959B;
        ReportEvent.AppPackage appPackage = new ReportEvent.AppPackage();
        appPackage.f24099a = 1;
        appPackage.f24100b = TextUtils.isEmpty(deviceInfoA.f23967d) ? "" : deviceInfoA.f23967d;
        appPackage.f24101c = "nomal";
        appPackage.f24102d = BuildConfig.VERSION_NAME;
        appPackage.f24103e = BuildConfig.VERSION_CODE;
        appPackage.f24104f = "com.kwai.network";
        appPackage.f24105g = "KwaiAdSDK";
        ReportEvent.DevicePackage devicePackage = new ReportEvent.DevicePackage();
        devicePackage.f24114a = TextUtils.isEmpty(deviceInfoA.f23977p) ? "" : deviceInfoA.f23977p;
        devicePackage.f24115b = TextUtils.isEmpty(deviceInfoA.f23968e) ? "" : deviceInfoA.f23968e;
        devicePackage.f24116c = TextUtils.isEmpty(deviceInfoA.f23978q) ? "" : deviceInfoA.f23978q;
        ReportEvent.NetworkPackage networkPackage = new ReportEvent.NetworkPackage();
        int i7 = deviceInfoA.f23966c;
        int i9 = 2;
        if (i7 != 100) {
            if (i7 != 2) {
                i9 = 4;
                if (i7 != 3) {
                    i9 = i7 != 4 ? i7 != 5 ? 0 : 7 : 3;
                }
            } else {
                i9 = 5;
            }
        }
        networkPackage.f24125a = i9;
        networkPackage.f24126b = TextUtils.isEmpty(deviceInfoA.f23979r) ? "" : deviceInfoA.f23979r;
        ReportEvent.LocationPackage locationPackage = new ReportEvent.LocationPackage();
        GeoInfo geoInfo = deviceInfoA.f23964a;
        if (geoInfo != null) {
            locationPackage.f24122a = TextUtils.isEmpty(geoInfo.f23993c) ? "" : deviceInfoA.f23964a.f23993c;
            GeoInfo geoInfo2 = deviceInfoA.f23964a;
            locationPackage.f24123b = geoInfo2.f23991a;
            locationPackage.f24124c = geoInfo2.f23992b;
        }
        commonPackage.f24106a = identityPackage;
        commonPackage.f24107b = appPackage;
        commonPackage.f24108c = devicePackage;
        commonPackage.f24109d = networkPackage;
        commonPackage.f24110e = locationPackage;
        commonPackage.f24111f = new ArrayList();
        commonPackage.f24112g = BuildConfig.VERSION_NAME;
        commonPackage.f24113h = "";
        return commonPackage;
    }

    public static boolean a(@NonNull Throwable th) {
        ArrayList arrayList = new ArrayList(5);
        for (int i7 = 0; i7 < 5; i7++) {
            arrayList.add(th.getStackTrace());
            th = th.getCause();
            if (th == null) {
                break;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (a((StackTraceElement[]) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static ReportEvent a(@NonNull ExceptionMessage exceptionMessage) {
        SharedPreferences sharedPreferences;
        ReportEvent reportEvent = new ReportEvent();
        reportEvent.f24094a = exceptionMessage.f24061p;
        Context context = u8.f23375a;
        long j9 = (context == null || (sharedPreferences = context.getSharedPreferences("ksadsdk_crashseq", 0)) == null) ? 0L : sharedPreferences.getLong("crashseq", 1L);
        Context context2 = u8.f23375a;
        long j10 = 1 + j9;
        if (context2 != null) {
            SharedPreferences.Editor editorEdit = context2.getSharedPreferences("ksadsdk_crashseq", 0).edit();
            editorEdit.putLong("crashseq", j10);
            editorEdit.commit();
        }
        reportEvent.f24095b = j9;
        String str = exceptionMessage.k;
        String str2 = "Unknown";
        if (!TextUtils.isEmpty(str) && !"Unknown".equals(str)) {
            try {
                String strOptString = new JSONObject(str).optString(a8.f21724g);
                if (!TextUtils.isEmpty(strOptString)) {
                    str2 = strOptString;
                }
            } catch (Exception e2) {
                gc.b(e2);
            }
        }
        reportEvent.f24096c = str2;
        reportEvent.f24097d = a();
        ReportEvent.StatPackage statPackage = new ReportEvent.StatPackage();
        ReportEvent.ExceptionEvent exceptionEvent = new ReportEvent.ExceptionEvent();
        statPackage.f24128b = exceptionEvent;
        exceptionEvent.f24117a = exceptionMessage.f24052e;
        exceptionEvent.f24118b = exceptionMessage.toJson().toString();
        exceptionEvent.f24119c = new ReportEvent.UrlPackage();
        reportEvent.f24098e = statPackage;
        return reportEvent;
    }

    public static boolean a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return false;
        }
        String[] strArrB = b8.a.f21801a.f21798a.b();
        if (strArrB == null || strArrB.length == 0) {
            return true;
        }
        boolean z3 = false;
        for (String str : strArrB) {
            int length = stackTraceElementArr.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    z3 = false;
                    break;
                }
                String className = stackTraceElementArr[i7].getClassName();
                if (!TextUtils.isEmpty(className) && className.contains(str)) {
                    gc.a("AdExceptionCollector", "CrashFilter filterTags element className=" + className + " filter tag=" + str);
                    z3 = true;
                    break;
                }
                i7++;
            }
            if (z3) {
                break;
            }
        }
        if (z3) {
            for (String str2 : b8.a.f21801a.f21798a.a()) {
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    String className2 = stackTraceElement.getClassName();
                    if (!TextUtils.isEmpty(className2) && className2.contains(str2)) {
                        gc.a("AdExceptionCollector", "CrashFilter excludeTags element className=" + className2 + " exclude tag=" + str2);
                        return false;
                    }
                }
            }
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> a(java.lang.String[] r8, int r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.C3139f.a(java.lang.String[], int):java.util.List");
    }

    public static void a(String str, Object obj, StringBuffer stringBuffer, StringBuffer stringBuffer2) throws IllegalAccessException {
        if (obj == null) {
            return;
        }
        int i7 = 0;
        if (obj instanceof AbstractC3138e) {
            int length = stringBuffer.length();
            if (str != null) {
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(c(str));
                stringBuffer2.append(" <\n");
                stringBuffer.append("  ");
            }
            Class<?> cls = obj.getClass();
            for (Field field : cls.getFields()) {
                int modifiers = field.getModifiers();
                String name = field.getName();
                if (!"cachedSize".equals(name) && (modifiers & 1) == 1 && (modifiers & 8) != 8 && !name.startsWith("_") && !name.endsWith("_")) {
                    Class<?> type = field.getType();
                    Object obj2 = field.get(obj);
                    if (!type.isArray() || type.getComponentType() == Byte.TYPE) {
                        a(name, obj2, stringBuffer, stringBuffer2);
                    } else {
                        int length2 = obj2 == null ? 0 : Array.getLength(obj2);
                        for (int i9 = 0; i9 < length2; i9++) {
                            a(name, Array.get(obj2, i9), stringBuffer, stringBuffer2);
                        }
                    }
                }
            }
            Method[] methods = cls.getMethods();
            int length3 = methods.length;
            while (i7 < length3) {
                String name2 = methods[i7].getName();
                if (name2.startsWith("set")) {
                    String strSubstring = name2.substring(3);
                    try {
                        if (((Boolean) cls.getMethod("has" + strSubstring, null).invoke(obj, null)).booleanValue()) {
                            a(strSubstring, cls.getMethod("get" + strSubstring, null).invoke(obj, null), stringBuffer, stringBuffer2);
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                }
                i7++;
            }
            if (str != null) {
                stringBuffer.setLength(length);
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(">\n");
                return;
            }
            return;
        }
        if (obj instanceof Map) {
            String strC = c(str);
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(strC);
                stringBuffer2.append(" <\n");
                int length4 = stringBuffer.length();
                stringBuffer.append("  ");
                a("key", entry.getKey(), stringBuffer, stringBuffer2);
                a(AppMeasurementSdk.ConditionalUserProperty.VALUE, entry.getValue(), stringBuffer, stringBuffer2);
                stringBuffer.setLength(length4);
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(">\n");
            }
            return;
        }
        String strC2 = c(str);
        stringBuffer2.append(stringBuffer);
        stringBuffer2.append(strC2);
        stringBuffer2.append(": ");
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (!str2.startsWith("http") && str2.length() > 200) {
                str2 = str2.substring(0, 200) + "[...]";
            }
            int length5 = str2.length();
            StringBuilder sb2 = new StringBuilder(length5);
            while (i7 < length5) {
                char cCharAt = str2.charAt(i7);
                if (cCharAt < ' ' || cCharAt > '~' || cCharAt == '\"' || cCharAt == '\'') {
                    sb2.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                } else {
                    sb2.append(cCharAt);
                }
                i7++;
            }
            String string = sb2.toString();
            stringBuffer2.append("\"");
            stringBuffer2.append(string);
            stringBuffer2.append("\"");
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            stringBuffer2.append('\"');
            while (i7 < bArr.length) {
                int i10 = bArr[i7] & 255;
                if (i10 == 92 || i10 == 34) {
                    stringBuffer2.append('\\');
                } else {
                    if (i10 < 32 || i10 >= 127) {
                        stringBuffer2.append(String.format("\\%03o", Integer.valueOf(i10)));
                    }
                    i7++;
                }
                stringBuffer2.append((char) i10);
                i7++;
            }
            stringBuffer2.append('\"');
        } else {
            stringBuffer2.append(obj);
        }
        stringBuffer2.append("\n");
    }

    public static void a(JSONObject jSONObject, String str, double d9) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, d9);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, int i7) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, i7);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, long j9) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, j9);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, obj);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, List<?> list) {
        if (jSONObject == null || list == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        boolean z3 = false;
        for (Object obj : list) {
            if (obj instanceof u7) {
                jSONArray.put(((u7) obj).toJson());
            } else if ((obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof JSONObject) || (obj instanceof JSONArray) || (obj instanceof Double) || (obj instanceof Boolean)) {
                jSONArray.put(obj);
            } else if (!(obj instanceof Float)) {
                break;
            } else {
                try {
                    jSONArray.put(((Float) obj).floatValue());
                } catch (JSONException unused) {
                }
            }
            z3 = true;
        }
        if (z3) {
            a(jSONObject, str, jSONArray);
        }
    }

    public static <T> void a(JSONObject jSONObject, String str, Map<String, T> map) {
        if (jSONObject == null || map == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!map.isEmpty()) {
                try {
                    for (Map.Entry<String, T> entry : map.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                } catch (Exception unused) {
                }
            }
            jSONObject.put(str, jSONObject2);
        } catch (JSONException unused2) {
        }
    }

    public static void a(JSONObject jSONObject, String str, JSONArray jSONArray) {
        if (jSONObject == null || jSONArray == null || jSONArray.length() == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, jSONArray);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, jSONObject2);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject, String str, boolean z3) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, z3);
        } catch (Throwable unused) {
        }
    }

    public static void a(List<ReportEvent> list, @Nullable CountDownLatch countDownLatch) {
        c0 c0Var;
        gc.a("AdExceptionCollector", "CrashReportRequestManager request");
        if (list == null || list.size() <= 0 || (c0Var = (c0) ServiceManager.get(c0.class)) == null) {
            return;
        }
        c0Var.a(new s8(list), new t8(String.class, new s8(list), list, countDownLatch));
    }
}
