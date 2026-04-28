package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.apm.insight.AttachUserData;
import com.apm.insight.MonitorCrash;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.encryptor.EncryptorUtil;
import com.bytedance.sdk.shortplay.a.b;
import com.bytedance.sdk.shortplay.a.d;
import com.bytedance.sdk.shortplay.a.f;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.a.s;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.pandora.common.applog.AppLogWrapper;
import com.pandora.ttlicense2.LicenseManager;
import com.pandora.ttlicense2.utils.IOUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngine;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f18908b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static PSSDK.Config f18911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Context f18912f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f18907a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CopyOnWriteArrayList<PSSDK.PSSDKInitListener> f18909c = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicInteger f18910d = new AtomicInteger(0);

    public static Context a() {
        return f18912f;
    }

    public static PSSDK.Config b() {
        return f18911e;
    }

    public static List<String> c() {
        return f18907a;
    }

    public static int d() {
        return f18910d.get();
    }

    public static void e() {
        n.a(new n.a("clearCache") { // from class: com.bytedance.sdk.shortplay.a.l.2
            @Override // java.lang.Runnable
            public final void run() {
                TTVideoEngine.clearAllCaches();
                File fileL = g.l();
                if (fileL != null) {
                    g.a(fileL);
                }
            }
        });
    }

    @Nullable
    public static ShortPlayFragment a(ShortPlay shortPlay, PSSDK.DetailPageConfig detailPageConfig, PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener) {
        if (shortPlay == null) {
            e.a("create detail page fail, shortPlay is null");
            return null;
        }
        if (shortPlay.total <= 0) {
            e.a("create detail page fail, shortPlay.total is " + shortPlay.total);
            return null;
        }
        if (shortPlay.id == 0) {
            e.a("create detail page fail, shortPlay.id is " + shortPlay.id);
            return null;
        }
        if (f18910d.get() != 2) {
            e.a("create detail page fail, sdk is not init finished");
            return null;
        }
        if (f18908b) {
            m mVar = new m();
            mVar.a(shortPlay, detailPageConfig, shortPlayDetailPageListener);
            return mVar;
        }
        e.a("create detail page fail, " + PSSDK.ErrorInfo.SDK_NOT_AVAILABLE_BY_AGE_LOWER_THAN_18.msg);
        return null;
    }

    public static void b(int i7, int i9, PSSDK.FeedListResultListener feedListResultListener) {
        f.a(null, null, null, i7, i9, 2, feedListResultListener);
    }

    public static void c(int i7, int i9, PSSDK.FeedListResultListener feedListResultListener) {
        f.a(i7, i9, feedListResultListener);
    }

    public static void a(int i7, int i9, PSSDK.FeedListResultListener feedListResultListener) {
        f.a(null, null, null, i7, i9, 1, feedListResultListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(PSSDK.ErrorInfo errorInfo) {
        CopyOnWriteArrayList<PSSDK.PSSDKInitListener> copyOnWriteArrayList = f18909c;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        if (PSSDK.ErrorInfo.SUCCESS == errorInfo) {
            f18910d.set(2);
            Iterator<PSSDK.PSSDKInitListener> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().onInitFinished(true, PSSDK.ErrorInfo.SUCCESS);
            }
        } else {
            f18910d.set(0);
            Iterator<PSSDK.PSSDKInitListener> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                it2.next().onInitFinished(false, errorInfo);
            }
        }
        f18909c.clear();
    }

    public static void a(long j, int i7, int i9, PSSDK.FeedListResultListener feedListResultListener) {
        if (j <= 0) {
            if (feedListResultListener != null) {
                feedListResultListener.onFail(new PSSDK.ErrorInfo(-1, "tagId should be greater than 0"));
            }
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(j));
            f.a(null, null, arrayList, i7, i9, 3, feedListResultListener);
        }
    }

    public static /* synthetic */ void a(long j, long j9, long j10, long j11, long j12) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
            jSONObject.put("task_wait_time", j9 - j);
            jSONObject.put("logger_used_time", j10);
            jSONObject.put("player_used_time", j11);
            jSONObject.put("others_used_time", j12);
            try {
                s.a aVarA = s.a.a(new JSONObject(new String(Base64.decode(new JSONObject(IOUtils.inputStream2String(f18912f.getAssets().open(f18911e.licenseAssertPath))).optString("Content"), 0))));
                s.f19040a = aVarA;
                e.a("lic: ", aVarA);
            } catch (Exception e2) {
                e.a("parse lic fail", e2);
            }
            s.a aVar = s.f19040a;
            if (aVar != null) {
                jSONObject.put("lic_id", aVar.f19042a);
                jSONObject.put("lic_type", aVar.f19043b);
                jSONObject.put("lic_edition", aVar.f19044c);
                jSONObject.put("lic_start_time", aVar.f19045d);
                jSONObject.put("lic_expire_time", aVar.f19046e);
            }
        } catch (Exception e10) {
            e.a("", e10);
        }
        d.a("sdk_init", jSONObject);
    }

    public static void a(final Context context, PSSDK.Config config, PSSDK.PSSDKInitListener pSSDKInitListener) {
        AtomicInteger atomicInteger = f18910d;
        if (!atomicInteger.compareAndSet(0, 1)) {
            if (pSSDKInitListener != null && atomicInteger.get() == 2) {
                pSSDKInitListener.onInitFinished(true, PSSDK.ErrorInfo.SUCCESS);
                return;
            }
            return;
        }
        if (context == null) {
            b(new PSSDK.ErrorInfo(-1, "context is null"));
            return;
        }
        f18912f = context;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            f18912f = applicationContext;
        }
        if (config == null) {
            b(new PSSDK.ErrorInfo(-1, "config is null"));
            return;
        }
        if (pSSDKInitListener != null) {
            f18909c.add(pSSDKInitListener);
        }
        if (TextUtils.isEmpty(config.appId)) {
            b(new PSSDK.ErrorInfo(-1, "appId is invalid"));
            return;
        }
        if (TextUtils.isEmpty(config.vodAppId)) {
            b(new PSSDK.ErrorInfo(-1, "vodAppId is invalid"));
            return;
        }
        if (TextUtils.isEmpty(config.securityKey)) {
            b(new PSSDK.ErrorInfo(-1, "securityKey is invalid"));
            return;
        }
        if (TextUtils.isEmpty(config.licenseAssertPath)) {
            b(new PSSDK.ErrorInfo(-1, "licenseAssertPath is empty"));
            return;
        }
        f18911e = config;
        e.a("package=", context.getPackageName());
        e.a("appId=", config.appId);
        e.a("vodAppId=", config.vodAppId);
        e.a("securityKey=", config.securityKey);
        e.a("licenseAssertPath=", config.licenseAssertPath);
        e.a("version=", PSSDK.getVersion());
        e.a("autoInitVideoPlayer=", Boolean.valueOf(config.autoInitVideoPlayer));
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        n.a(new n.a("init") { // from class: com.bytedance.sdk.shortplay.a.l.1
            @Override // java.lang.Runnable
            public final void run() {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                try {
                    Context context2 = l.f18912f;
                    b.f18738a = l.b().appId;
                    String[] strArr = {"com.bytedance.sdk.shortplay", "com.ss.ttm", "com.ss.ttvideoengine", "com.ss.mediakit", "com.ss.texturerender", "com.pandora"};
                    try {
                        final String strA = g.a();
                        MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(context2, "10000003", 1600L, "1.6.0.0", strArr);
                        b.f18741d = monitorCrashInitSDK;
                        monitorCrashInitSDK.setCustomDataCallback(new AttachUserData() { // from class: com.bytedance.sdk.shortplay.a.b.1
                        });
                        b.f18741d.config().setDeviceId(strA);
                        b.f18741d.setReportUrl("pangolin16.sgsnssdk.com");
                        b.f18741d.addTags("host_appid", b.f18738a);
                        b.f18741d.addTags(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "1.6.0.0");
                        b.f18741d.config().setChannel("release");
                        b.f18739b = new b.InterfaceC0155b() { // from class: com.bytedance.sdk.shortplay.a.b.2
                            @Override // com.bytedance.sdk.shortplay.a.b.InterfaceC0155b
                            public final void a(String str, String str2, Throwable th) {
                                b.f18741d.reportCustomErr(str, str2, th);
                            }
                        };
                        if (!TextUtils.isEmpty(strA)) {
                            final String str = "reportApmPV";
                            n.a(new n.a(str) { // from class: com.bytedance.sdk.shortplay.a.b.3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    b.a(strA);
                                }
                            });
                        }
                        b.a aVar = b.f18740c;
                        b.f18740c = null;
                        if (aVar != null) {
                            b.f18739b.a(aVar.f18744a, aVar.f18745b, aVar.f18746c);
                        }
                    } catch (Throwable th) {
                        e.a("init Apm fail or not include Apm module, " + th.getMessage());
                    }
                    Context context3 = l.f18912f;
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                    d.f18777a = AppLog.newInstance();
                    InitConfig initConfig = new InitConfig("567658", "pssdk");
                    initConfig.setUriConfig(1);
                    initConfig.setMacEnable(false);
                    initConfig.setImeiEnable(false);
                    initConfig.setAutoStart(true);
                    initConfig.setAutoTrackEnabled(false);
                    d.f18777a.init(context3, initConfig);
                    d.f18777a.addDataObserver(new IDataObserver() { // from class: com.bytedance.sdk.shortplay.a.d.1
                        @Override // com.bytedance.applog.IDataObserver
                        public final void onAbVidsChange(String str2, String str3) {
                        }

                        @Override // com.bytedance.applog.IDataObserver
                        public final void onIdLoaded(String str2, String str3, String str4) {
                            g.a(str2);
                        }

                        @Override // com.bytedance.applog.IDataObserver
                        public final void onRemoteAbConfigGet(boolean z3, JSONObject jSONObject) {
                        }

                        @Override // com.bytedance.applog.IDataObserver
                        public final void onRemoteConfigGet(boolean z3, JSONObject jSONObject) {
                        }

                        @Override // com.bytedance.applog.IDataObserver
                        public final void onRemoteIdGet(boolean z3, String str2, String str3, String str4, String str5, String str6, String str7) {
                            g.a(str3);
                        }
                    });
                    d.f18778b = UUID.randomUUID().toString();
                    e.a(String.valueOf(EncryptorUtil.class));
                    long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                    Context context4 = l.f18912f;
                    long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                    TTVideoEngine.setIntValue(DataLoaderHelper.DATALOADER_KEY_ENABLE_USE_ORIGINAL_URL, 1);
                    TTVideoEngine.setIntValue(DataLoaderHelper.DATALOADER_KEY_ENABLE_HLS_PROXY, 1);
                    File fileL = g.l();
                    if (fileL == null) {
                        fileL = context4.getCacheDir();
                    }
                    File file = new File(fileL, "pssdk_video_cache");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    B8.d dVar = new B8.d(context4);
                    dVar.f578d = file.getAbsolutePath();
                    dVar.f576b = 1073741824;
                    PSSDK.Config configB = l.b();
                    if (configB.autoInitVideoPlayer) {
                        B8.a aVar2 = new B8.a();
                        aVar2.f558a = context4;
                        aVar2.f559b = configB.vodAppId;
                        aVar2.f560c = "pangleshortplay";
                        aVar2.f561d = "googleplay";
                        aVar2.f562e = "assets:///" + configB.licenseAssertPath;
                        aVar2.f563f = new LicenseManager.Callback() { // from class: com.bytedance.sdk.shortplay.a.s.1
                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseLoadError(String str2, Exception exc, boolean z3) {
                                e.a("license load error, " + str2 + ", " + z3, exc);
                            }

                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseLoadRetry(String str2) {
                                e.a("license load retry, ", str2);
                            }

                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseLoadSuccess(String str2, String str3) {
                                e.a("license load success, id is ", str3);
                            }

                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseUpdateError(String str2, Exception exc, boolean z3) {
                                e.a("license update error, " + str2 + ", " + z3, exc);
                            }

                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseUpdateRetry(String str2) {
                                e.a("license update retry, ", str2);
                            }

                            @Override // com.pandora.ttlicense2.LicenseManager.Callback
                            public final void onLicenseUpdateSuccess(String str2, String str3) {
                                e.a("license update success, ", str2, ", ", str3);
                            }
                        };
                        aVar2.f564g = dVar.a();
                        A8.b.b(aVar2.a());
                    }
                    String str2 = configB.userId;
                    if (!TextUtils.isEmpty(str2)) {
                        AppLogWrapper.getAppLogInstance().setUserUniqueID(str2);
                    }
                    long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime5;
                    long jElapsedRealtime7 = SystemClock.elapsedRealtime();
                    o.a();
                    com.bytedance.sdk.shortplay.a.e.a.a(l.f18912f);
                    l.b(PSSDK.ErrorInfo.SUCCESS);
                    l.a(jElapsedRealtime, jElapsedRealtime2, jElapsedRealtime4, jElapsedRealtime6, SystemClock.elapsedRealtime() - jElapsedRealtime7);
                    c.a(l.f18912f);
                    g.d();
                    com.bytedance.sdk.shortplay.a.d.a.a(context);
                } catch (Throwable th2) {
                    e.a("init fail", th2);
                    l.b(new PSSDK.ErrorInfo(-1, th2.getMessage()));
                }
            }
        });
    }

    public static void a(PSSDK.PSSDKInitListener pSSDKInitListener) {
        if (f18910d.get() == 2) {
            pSSDKInitListener.onInitFinished(true, PSSDK.ErrorInfo.SUCCESS);
        } else {
            f18909c.add(pSSDKInitListener);
        }
    }

    public static void a(final PSSDK.RevenueInfo revenueInfo) {
        final String str;
        i iVarA;
        m mVarA = m.a();
        if (mVarA != null) {
            com.bytedance.sdk.shortplay.a.a.f fVar = mVarA.f18923c;
            iVarA = fVar == null ? null : fVar.a();
            str = mVarA.f18922b;
        } else {
            str = null;
            iVarA = null;
        }
        if (revenueInfo != null) {
            d.a("shortplay_revenue", iVarA, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.d.8

                /* JADX INFO: renamed from: b */
                final /* synthetic */ String f18793b;

                public AnonymousClass8(final String str2) {
                    str = str2;
                }

                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("activity", revenueInfo.revenueType.type);
                        jSONObject.put("revenue", revenueInfo.dollars);
                        jSONObject.put("currency", revenueInfo.currency);
                        jSONObject.put("adn_name", revenueInfo.adnName);
                        jSONObject.put("action_id", str);
                        jSONObject.put("reason", revenueInfo.aboutUnlock ? 1 : 2);
                        PSSDK.RevenueInfo.AdFormat adFormat = revenueInfo.adFormat;
                        if (adFormat != null) {
                            jSONObject.put("ad_format", adFormat.type);
                        }
                    } catch (Exception unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void a(final PSSDK.ServiceCheckResultListener serviceCheckResultListener) {
        if (serviceCheckResultListener == null) {
            return;
        }
        f.a(new ShortPlay(101001L, "", 1, 1, "", "", ""), 1, 1, new f.b<i>() { // from class: com.bytedance.sdk.shortplay.a.l.3
            @Override // com.bytedance.sdk.shortplay.a.f.b
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                PSSDK.ServiceAvailableResult serviceAvailableResult = errorInfo.code == 10011 ? PSSDK.ServiceAvailableResult.NOT_SUPPORT : PSSDK.ServiceAvailableResult.NETWORK_ERROR;
                e.a("checkPlayStatus: result is ", serviceAvailableResult);
                serviceCheckResultListener.onCheckResult(serviceAvailableResult);
            }

            @Override // com.bytedance.sdk.shortplay.a.f.b
            public final void onSuccess(PSSDK.FeedListLoadResult<i> feedListLoadResult) {
                PSSDK.ServiceAvailableResult serviceAvailableResult = PSSDK.ServiceAvailableResult.SUPPORT;
                e.a("checkPlayStatus: result is ", serviceAvailableResult);
                serviceCheckResultListener.onCheckResult(serviceAvailableResult);
            }
        }, false);
    }

    public static void a(String str) {
        List<String> list = f18907a;
        list.clear();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        list.add(str);
    }

    public static void a(String str, PSSDK.CategoryListResultListener categoryListResultListener) {
        f.a(str, categoryListResultListener);
    }

    public static void a(String str, boolean z3, int i7, int i9, f.b<ShortPlay> bVar) {
        f.a(str, z3, i7, i9, bVar);
    }

    public static void a(List<String> list) {
        f18907a.clear();
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    f18907a.add(str);
                }
            }
        }
    }

    public static void a(List<Long> list, List<Long> list2, int i7, int i9, PSSDK.FeedListResultListener feedListResultListener) {
        f.a(list, list2, null, i7, i9, 1, feedListResultListener);
    }

    public static void a(boolean z3) {
        f18908b = z3;
    }
}
