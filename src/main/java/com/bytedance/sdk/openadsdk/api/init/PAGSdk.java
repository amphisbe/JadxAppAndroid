package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebView;
import com.applovin.impl.N;
import com.bytedance.sdk.component.CjQ.cMH;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.component.JEb.ys;
import com.bytedance.sdk.component.ZAy;
import com.bytedance.sdk.component.utils.CjQ;
import com.bytedance.sdk.component.utils.ed;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.core.CjQ.QgL;
import com.bytedance.sdk.openadsdk.core.GEA;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.RMZ;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.hjQ.ZAy;
import com.bytedance.sdk.openadsdk.pc.ZAy.pc;
import com.bytedance.sdk.openadsdk.uLe.JXf;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.VN;
import com.bytedance.sdk.openadsdk.utils.YF;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.ycf.ed.qQ;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;
    private static long ZAy;

    public interface PAGInitCallback {
        void fail(int i7, String str);

        void success();
    }

    static {
        try {
            ZAy.ZAy(new ZAy.InterfaceC0076ZAy() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.1
                @Override // com.bytedance.sdk.component.ZAy.InterfaceC0076ZAy
                public ExecutorService getExecutorService() {
                    return Dvk.ys();
                }

                @Override // com.bytedance.sdk.component.ZAy.InterfaceC0076ZAy
                public HandlerThread getSafeHandlerThread(String str, int i7) {
                    return CjQ.ZAy(str, i7);
                }
            });
            Dvk.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("tt_init_memory_data") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(false);
                    PAGInitHelper.initAPM();
                    PAGInitHelper.initMemoryData();
                }
            });
            bzE.ZAy(System.currentTimeMillis());
            bzE.ed();
            HFI.setWebViewProvider(new HFI.JXf() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.3
                @Override // com.bytedance.sdk.component.JEb.HFI.JXf
                public WebView createWebView(Context context, AttributeSet attributeSet, int i7) {
                    if (!(context instanceof MutableContextWrapper)) {
                        context = context.getApplicationContext();
                    }
                    try {
                        return i7 == 0 ? new ys(context, attributeSet) : new ys(context, attributeSet, i7);
                    } catch (Exception unused) {
                        return i7 == 0 ? new ys(context, attributeSet) : new ys(context, attributeSet, i7);
                    }
                }
            });
        } catch (Throwable th) {
            Log.i("TTAD.PAGSdk", th.getMessage());
        }
        ZAy = 0L;
    }

    private static void HFI(final Context context, final InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        Dvk.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("init_sync") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8
            @Override // java.lang.Runnable
            public void run() {
                bzE.ZAy(initConfig.getData());
                com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy(context, initConfig.getAppId());
                com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy();
                JXf.ZAy();
                JXf.ed();
                new NJ();
                com.bytedance.sdk.component.adexpress.ZAy.ed.HFI.ZAy(VN.ZAy() * 10);
                pc.ZAy(context, initConfig.isSupportMultiProcess());
                GEA.ZAy().ed();
                com.bytedance.sdk.openadsdk.core.JEb.JXf.ZAy();
                com.bytedance.sdk.openadsdk.hjQ.ZAy.ZAy(new ZAy.InterfaceC0142ZAy() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8.1
                    public void onGdprChanged(int i7) {
                        PAGConfig.setGDPRConsent(i7);
                    }
                });
                TH.f18589pc = TH.JXf(context);
                qQ.ed();
                com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy(uLe.pc().qld());
                com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy(CacheDirFactory.getICacheDir(0));
                com.bytedance.sdk.openadsdk.core.settings.HFI hfiPc = uLe.pc();
                if (!hfiPc.Zv()) {
                    synchronized (hfiPc) {
                        try {
                            if (!hfiPc.Zv()) {
                                hfiPc.ed();
                                hfiPc.Vgq();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                DeviceUtils.par();
                PAGInitHelper.maybeAsyncInitTask(context);
                PAGSdk.getBiddingToken();
                com.bytedance.sdk.component.CjQ.HFI.ZAy(true);
                com.bytedance.sdk.component.CjQ.HFI.ZAy(new com.bytedance.sdk.openadsdk.GEA.ed.ZAy());
                DeviceUtils.ZAy(context);
                DeviceUtils.par(context);
                DeviceUtils.QgL(context);
                com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy();
                com.bytedance.sdk.openadsdk.core.settings.pc.ZAy();
                com.bytedance.sdk.openadsdk.GEA.JXf.pc();
                pOH.JEb(context);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy();
                PAGSdk.JXf();
                com.bytedance.sdk.openadsdk.core.JEb.JXf.ed();
                com.bytedance.sdk.openadsdk.core.pc.ZAy.ZAy().ed();
                com.bytedance.sdk.component.CjQ.JXf.JXf.ZAy(bzE.ed());
                ed.ZAy(new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8.2
                    @Override // com.bytedance.sdk.component.utils.ed.ZAy
                    public ExecutorService getAsyncStartActivityThreadPool() {
                        return Dvk.JEb();
                    }

                    @Override // com.bytedance.sdk.component.utils.ed.ZAy
                    public boolean isEnableAsyncStartActivity() {
                        return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("start_activity_async", 0) == 1;
                    }

                    @Override // com.bytedance.sdk.component.utils.ed.ZAy
                    public boolean isStartActivityBySubThread() {
                        return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("start_act_asy", 0) == 1;
                    }
                });
                pOH.JXf();
            }
        });
    }

    private static void JXf(Context context, InitConfig initConfig) {
        bzE.ZAy = true;
        RMZ.ZAy().ZAy(initConfig.getAppId()).ed(initConfig.getGdpr()).ys(initConfig.getPA()).pc(initConfig.getAppIconId()).ZAy(initConfig.getTitleBarTheme()).JXf(initConfig.getAdxId());
        JEb.hjQ();
        if (initConfig instanceof PAGConfig) {
            RMZ.ZAy().JXf(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        try {
            if (ed(initConfig)) {
                RMZ.ZAy().ZAy();
                YF.ZAy();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.utils.JEb.ZAy();
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback != null && bzE.pc() == 0) {
            PAGInitHelper.CALLBACK_LIST.add(pAGInitCallback);
        }
    }

    public static void closeMultiWebViewFileLock() {
        com.bytedance.sdk.openadsdk.multipro.JXf.ZAy();
    }

    public static String getApplicationName(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static void getBiddingToken(final Context context, final PAGBiddingRequest pAGBiddingRequest, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.common.ys.ZAy()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            Dvk.ys(new com.bytedance.sdk.component.CjQ.CjQ("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.13
                @Override // java.lang.Runnable
                public void run() {
                    uLe.ed(context);
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.ed(pAGBiddingRequest));
                    com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(false);
                }
            });
        }
    }

    public static String getSDKVersion() {
        return RMZ.ZAy() != null ? RMZ.ZAy().JXf() : "";
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.12
            @Override // java.lang.Runnable
            public void run() {
                PAGSdk.ed(context, pAGConfig, pAGInitCallback);
            }
        });
        bzE.CjQ();
    }

    public static boolean isInitSuccess() {
        return bzE.pc() == 1;
    }

    public static boolean onlyVerityPlayable(String str, int i7, String str2, String str3, String str4) {
        if (RMZ.ZAy() != null) {
            return RMZ.ZAy().ZAy(str, i7, str2, str3, str4);
        }
        return false;
    }

    private static void pc(Context context, InitConfig initConfig) {
        if (TextUtils.isEmpty(initConfig.getPackageName())) {
            hjQ.ZAy((String) null);
            com.bytedance.adsdk.ugeno.qQ.pc.ZAy((String) null);
        } else {
            hjQ.ZAy(initConfig.getPackageName());
            com.bytedance.adsdk.ugeno.qQ.pc.ZAy(initConfig.getPackageName());
        }
        uLe.ed(context);
        if (initConfig.isSupportMultiProcess()) {
            com.bytedance.sdk.openadsdk.multipro.ed.ZAy();
        } else {
            com.bytedance.sdk.openadsdk.multipro.ed.ed();
        }
        QgL.ZAy();
        com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy(context);
    }

    public static void setAabPackageName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hjQ.ZAy(str);
        com.bytedance.adsdk.ugeno.qQ.pc.ZAy(str);
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && uLe.pc().NJ() && isInitSuccess()) {
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ZAy(jSONObject);
        }
    }

    private static void setSdkDisable(boolean z3) {
        com.bytedance.sdk.openadsdk.common.ys.ZAy(z3);
    }

    private static void ys(Context context, InitConfig initConfig) {
        if (com.bytedance.sdk.openadsdk.core.settings.JEb.ZAy()) {
            com.bytedance.sdk.component.CjQ.HFI.JXf(-1);
            com.bytedance.sdk.component.CjQ.ys.ZAy(new cMH() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7
                @Override // com.bytedance.sdk.component.CjQ.cMH
                public com.bytedance.sdk.component.CjQ.JEb createThreadFactory(int i7, String str) {
                    return new com.bytedance.sdk.component.CjQ.JEb(i7, str) { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7.1
                        @Override // com.bytedance.sdk.component.CjQ.JEb, java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            if (com.bytedance.sdk.component.CjQ.JEb.sCrashHappened) {
                                return null;
                            }
                            int iMtK = TH.JA().mtK();
                            if (iMtK < -524288 || iMtK >= 0) {
                                return super.newThread(runnable);
                            }
                            Thread thread = new Thread(this.ZAy, runnable, this.ed, iMtK);
                            if (thread.isDaemon()) {
                                thread.setDaemon(false);
                            }
                            int i9 = this.JXf;
                            if (i9 > 10 || i9 <= 0) {
                                this.JXf = 5;
                            }
                            thread.setPriority(this.JXf);
                            return thread;
                        }
                    };
                }
            });
            com.bytedance.sdk.openadsdk.multipro.JXf.ZAy(context);
            com.bytedance.sdk.openadsdk.qQ.ed.JXf();
            bzE.ed.set(true);
            try {
                com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ZAy(new com.bytedance.sdk.openadsdk.JEb.ZAy());
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.VN.JXf("TTAD.PAGSdk", e2.getMessage());
            }
            JXf(initConfig);
            JXf(context, initConfig);
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(context, null);
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(2);
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(initConfig.isSupportMultiProcess());
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().HFI());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(final Context context, final InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        ZAy = SystemClock.elapsedRealtime();
        uLe.ed(context);
        if (pAGInitCallback != null) {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                if (!list.contains(pAGInitCallback)) {
                    list.add(pAGInitCallback);
                    if (bzE.pc() == 3) {
                        return;
                    }
                }
            }
        }
        if (com.bytedance.sdk.openadsdk.common.ys.ZAy()) {
            ed(-1, "DisableSDK is called, interrupt initialization");
            return;
        }
        if (isInitSuccess()) {
            pc();
            JXf(initConfig);
            return;
        }
        if (initConfig == null) {
            ed(4000, "PAGConfig is null, please check.");
            return;
        }
        bzE.ZAy(3);
        int pa2 = initConfig.getPA();
        if (pa2 < -1 || pa2 > 1) {
            ed(10004, com.bytedance.sdk.openadsdk.core.CjQ.ZAy(10004));
            return;
        }
        if (context == null) {
            ed(4000, "Context is null, please check. ");
            return;
        }
        if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        pc(context, initConfig);
        ApmHelper.initApm(context, initConfig);
        try {
            JEb.ZAy(new com.bytedance.sdk.openadsdk.core.TH() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.4
                @Override // com.bytedance.sdk.openadsdk.core.TH
                public void fail(int i7, String str) {
                    PAGSdk.ed(i7, str);
                }

                public void success() {
                    PAGSdk.pc();
                }
            });
            try {
                hjQ.ZAy(uLe.ZAy(), "tt_ad_logo_txt");
                if (hjQ.pc(context, "tt_ad_logo") == 0) {
                    ZAy(initConfig, pAGInitCallback);
                    return;
                }
                if (isInitSuccess()) {
                    if (pAGInitCallback != null) {
                        pc();
                        return;
                    }
                    return;
                }
                final com.bytedance.sdk.openadsdk.ys.ZAy zAy = new com.bytedance.sdk.openadsdk.ys.ZAy();
                SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.5
                    @Override // com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
                    public IADTypeLoaderFactory createADTypeLoaderFactory(String str) {
                        return zAy;
                    }
                });
                if (!initConfig.isSupportMultiProcess()) {
                    ed(context, initConfig);
                } else {
                    com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy().ZAy(new com.bytedance.sdk.openadsdk.multipro.aidl.ed() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6
                        @Override // com.bytedance.sdk.openadsdk.multipro.aidl.ed
                        public void onServiceConnected() {
                            bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                    PAGSdk.ed(context, initConfig);
                                }
                            });
                        }
                    });
                    com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy().JXf();
                }
            } catch (Throwable unused) {
                ZAy(initConfig, pAGInitCallback);
            }
        } catch (Throwable unused2) {
            ed(4000, "Internal Error, setting exception. ");
        }
    }

    public static void getBiddingToken(final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.common.ys.ZAy()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            Dvk.ys(new com.bytedance.sdk.component.CjQ.CjQ("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.14
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
                    com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(false);
                }
            });
        }
    }

    private static void ZAy(InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        bzE.ZAy(2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                ed(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
            } else {
                ed(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
            }
        }
    }

    public static void getBiddingToken(final String str, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.common.ys.ZAy()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            Dvk.ys(new com.bytedance.sdk.component.CjQ.CjQ("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.15
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
                    com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ZAy(false);
                }
            });
        }
    }

    public static String getBiddingToken(Context context) {
        if (com.bytedance.sdk.openadsdk.common.ys.ZAy()) {
            return null;
        }
        uLe.ed(context);
        return getBiddingToken();
    }

    private static void ZAy(final Context context, final boolean z3, final InitConfig initConfig, final long j, final long j9) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy();
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("pangle_sdk_init", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean zJXf = JEb.ed().JXf();
                    jSONObject.put("duration", j);
                    jSONObject.put("sdk_init_time", j9);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                    jSONObject.put("is_debug", PAGSdk.ed(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", zJXf);
                    jSONObject.put("minSdkVersion", pOH.qQ(context));
                    jSONObject.put("targetSdkVersion", pOH.HFI(context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z3);
                    JEb.ed().ed(false);
                } catch (Exception e2) {
                    com.bytedance.sdk.component.utils.VN.ZAy("TTAD.PAGSdk", "run: ", e2);
                }
                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("pangle_sdk_init").ed(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pc() {
        bzE.ZAy(1);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                try {
                    Iterator<PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.success();
                        }
                    }
                } finally {
                }
            }
            JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.10
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    return N.e("init");
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
        }
    }

    public static String getBiddingToken(Context context, String str) {
        if (com.bytedance.sdk.openadsdk.common.ys.ZAy()) {
            return null;
        }
        uLe.ed(context);
        return getBiddingToken(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void JXf() {
        ShortcutManager shortcutManager;
        try {
            Context contextZAy = uLe.ZAy();
            if (contextZAy == null || (shortcutManager = (ShortcutManager) contextZAy.getSystemService(ShortcutManager.class)) == null) {
                return;
            }
            JEb.ed().ZAy(shortcutManager.isRequestPinShortcutSupported());
        } catch (Throwable unused) {
        }
    }

    public static String getBiddingToken(String str) {
        if (com.bytedance.sdk.openadsdk.common.ys.ZAy()) {
            return null;
        }
        if (uLe.ZAy() == null || RMZ.ZAy() == null) {
            return "";
        }
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        pAGBiddingRequest.setSlotId(str);
        return RMZ.ZAy().ZAy(pAGBiddingRequest);
    }

    private static void JXf(InitConfig initConfig) {
        if (initConfig == null) {
            return;
        }
        if (!TextUtils.isEmpty(initConfig.getData())) {
            JEb.ed().JXf(initConfig.getData());
        }
        JEb.ed().JXf(ed(initConfig));
    }

    public static String getBiddingToken() {
        if (com.bytedance.sdk.openadsdk.common.ys.ZAy()) {
            return null;
        }
        return (uLe.ZAy() == null || RMZ.ZAy() == null) ? "" : RMZ.ZAy().ZAy((PAGBiddingRequest) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(Context context, InitConfig initConfig) {
        long j;
        try {
        } catch (Throwable th) {
            th.getMessage();
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.PAGSdk", th.getMessage());
            long jElapsedRealtime = SystemClock.elapsedRealtime() - ZAy;
            ed(4000, th.getMessage());
            j = jElapsedRealtime;
        }
        if (isInitSuccess()) {
            pc();
            return;
        }
        ys(context, initConfig);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - ZAy;
        pc();
        HFI(context, initConfig);
        j = jElapsedRealtime2;
        ZAy(context, isInitSuccess(), initConfig, SystemClock.elapsedRealtime() - ZAy, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ed(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(int i7, String str) {
        bzE.ZAy(2);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                try {
                    Iterator<PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.fail(i7, str);
                        }
                    }
                    JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.11
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            return N.e("init");
                        }
                    });
                } finally {
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String ed(PAGBiddingRequest pAGBiddingRequest) {
        if (com.bytedance.sdk.openadsdk.common.ys.ZAy()) {
            return null;
        }
        return (uLe.ZAy() == null || RMZ.ZAy() == null) ? "" : RMZ.ZAy().ZAy(pAGBiddingRequest);
    }
}
