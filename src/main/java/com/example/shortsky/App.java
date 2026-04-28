package com.example.shortsky;

import E4.b0;
import F0.r;
import J9.n;
import M4.l;
import Pb.M;
import Pb.N;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.LogLevel;
import com.aliyun.aio.aio_env.AlivcEnv;
import com.aliyun.common.AlivcBase;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.applovin.impl.A;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.cicada.player.utils.Logger;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.UserData;
import com.formal.shortsky.R;
import com.hjq.gson.factory.GsonFactory;
import com.hjq.language.MultiLanguages;
import com.hjq.toast.Toaster;
import com.kwai.network.sdk.KwaiAdSDK;
import com.kwai.network.sdk.api.SdkConfig;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import com.tencent.mmkv.MMKV;
import com.vungle.ads.VungleAds;
import f2.C3428b;
import f2.InterfaceC3432f;
import f2.k;
import g2.o;
import g2.q;
import java.io.File;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.AbstractC4133C;
import r8.AbstractC4353b;
import t1.AbstractC4432a;
import vb.C4545e;
import vb.ExecutorC4544d;
import y2.t;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/App;", "Landroid/app/Application;", "Lf2/f;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/example/shortsky/App\n+ 2 ImageLoader.kt\ncoil/ImageLoader$Builder\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,247:1\n192#2:248\n256#3,2:249\n256#3,2:251\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/example/shortsky/App\n*L\n68#1:248\n120#1:249,2\n126#1:251,2\n*E\n"})
public final class App extends Application implements InterfaceC3432f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f19202a;

    public final k a() {
        Y1.h hVar = new Y1.h(this);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 28) {
            arrayList5.add(new q());
        } else {
            arrayList5.add(new o());
        }
        hVar.f8620d = new C3428b(U8.b.T(arrayList), U8.b.T(arrayList2), U8.b.T(arrayList3), U8.b.T(arrayList4), U8.b.T(arrayList5));
        return hVar.e();
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        ApplicationInfo applicationInfo;
        super.attachBaseContext(MultiLanguages.attach(context));
        HashSet hashSet = AbstractC4432a.f37415a;
        Log.i("MultiDex", "Installing application");
        try {
            if (AbstractC4432a.f37416b) {
                Log.i("MultiDex", "VM has multidex support, MultiDex support library is disabled.");
                return;
            }
            try {
                applicationInfo = getApplicationInfo();
            } catch (RuntimeException e2) {
                Log.w("MultiDex", "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e2);
                applicationInfo = null;
            }
            if (applicationInfo == null) {
                Log.i("MultiDex", "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
            } else {
                AbstractC4432a.b(this, new File(applicationInfo.sourceDir), new File(applicationInfo.dataDir));
                Log.i("MultiDex", "install done");
            }
        } catch (Exception e10) {
            Log.e("MultiDex", "MultiDex installation failure", e10);
            throw new RuntimeException("MultiDex installation failed (" + e10.getMessage() + ").");
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        int i7 = 2;
        int i9 = 15;
        super.onCreate();
        b.f19205b = this;
        f19202a = false;
        y2.g.f39271c.f39258c = false;
        try {
            MMKV.o(this);
            MultiLanguages.init(this);
            Config config = Config.INSTANCE;
            config.init(this);
            Toaster.init(this);
            Intrinsics.checkNotNullParameter(this, "context");
            l.f5694d = new S2.b(new a2.f(this));
            n nVar = V3.b.f7925a;
            Intrinsics.checkNotNullParameter(this, "context");
            GsonFactory.setParseExceptionCallback(new N6.e(i9));
            A4.e eVar = new A4.e(26);
            Intrinsics.checkNotNullParameter(eVar, "<set-?>");
            W3.d.f8091a = eVar;
            A4.e eVar2 = new A4.e(27);
            Intrinsics.checkNotNullParameter(eVar2, "<set-?>");
            W3.d.f8092b = eVar2;
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, new TrustManager[]{new vc.a()}, null);
                sSLContext.getSocketFactory();
                File file = new File(getExternalCacheDir(), "RxHttpCookie");
                File file2 = new File(getExternalCacheDir(), "RxHttpCache");
                M m3 = new M();
                oc.a cookieJar = new oc.a(file);
                Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
                m3.j = cookieJar;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                m3.b(10L, timeUnit);
                m3.d(10L, timeUnit);
                m3.f(10L, timeUnit);
                N n10 = new N(m3);
                jc.f fVar = jc.f.f33539g;
                fVar.f33540a = n10;
                nc.a aVarB = V3.b.b();
                if (aVarB == null) {
                    throw new IllegalArgumentException("converter can not be null");
                }
                fVar.f33542c = aVarB;
                lc.e eVar3 = lc.e.f34282a;
                fVar.f33544e = new lc.d(file2).f34280a;
                lc.f fVar2 = new lc.f();
                fVar2.f34289c = eVar3;
                fVar2.f34288b = 20000L;
                fVar.f33545f = fVar2;
                fVar.f33543d = Arrays.asList("qianming", "suiji_str", "shijianchuo");
                fVar.f33541b = new r(new A4.e(25), 11);
                b0 b0Var = b0.f2232a;
                UserData userData = config.getUserData();
                if (userData != null) {
                    y2.g.a("加载本地用户信息 " + userData);
                    b0.f2233b = userData;
                    b0.f2234c.setValue(userData);
                }
                D3.d.f1406e = R.layout.state_page_empty;
                D3.d.f1405d = R.layout.state_page_error;
                D3.d.f1407f = R.layout.state_page_loading;
                int[] ids = {R.id.retry};
                Intrinsics.checkNotNullParameter(ids, "ids");
                D3.d.f1402a = ids;
                B4.d block = new B4.d(8);
                Intrinsics.checkNotNullParameter(block, "block");
                D3.d.f1404c = block;
                B4.d block2 = new B4.d(9);
                Intrinsics.checkNotNullParameter(block2, "block");
                D3.d.f1403b = block2;
                com.facebook.appevents.n.f19533e = 2;
                int i10 = PageRefreshLayout.f19145i1;
                K8.h.setDefaultRefreshHeaderCreator(new A(i9));
                K8.h.setDefaultRefreshFooterCreator(new A(16));
                G8.a.f3310y = "";
                G8.a.f3311z = "";
                G8.a.f3306B = "";
                G8.a.f3305A = "";
                G8.a.f3307C = "";
                G8.a.f3308D = "";
                G8.a.f3309E = com.example.shortsky.common.language.e.a("nothing_more");
                AbstractC4353b.f36979d = 1;
                AbstractC4353b.f36978c = Color.parseColor("#E0000000");
                Intrinsics.checkNotNullParameter(this, "context");
                AppLovinSdk.getInstance(this).initialize(AppLovinSdkInitializationConfiguration.builder(Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName()) ? "05TMDQ5tZabpXQ45_UTbmEGNUtVAzSTzT6KmWQc5_CuWdzccS4DCITZoL3yIWUG3bbq60QC_d4WF28tUC4gVTF" : "5DaG0DicvOpSMLlk-yqzfVnmbgOwdlAnLH-7Iz3MRkpl9v3FM-PRVVOG1QZLc6bUipvuraeORVLXx5Zsy0fdMK").setMediationProvider(AppLovinMediationProvider.MAX).build(), new B4.b(i7));
                PAGConfig pAGConfigBuild = new PAGConfig.Builder().appId(Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName()) ? "1234567" : "8546201").appIcon(R.mipmap.ic_launcher).debugLog(false).build();
                Intrinsics.checkNotNullExpressionValue(pAGConfigBuild, "build(...)");
                PAGSdk.init(this, pAGConfigBuild, new E3.a());
                C4545e c4545e = ob.M.f35587a;
                AbstractC4133C.w(AbstractC4133C.b(ExecutorC4544d.f38378a), null, null, new E3.c(this, null), 3);
                MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
                Intrinsics.checkNotNullExpressionValue(mBridgeSDK, "getMBridgeSDK(...)");
                mBridgeSDK.init(mBridgeSDK.getMBConfigurationMap(Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName()) ? "" : "338093", Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName()) ? "" : "5578cc4a7d896fd6015a2f57901eb6d0"), (Application) this, (SDKInitStatusListener) new E3.h());
                VungleAds.INSTANCE.init(this, Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName()) ? "" : "67569d56d1fe06775a3b3683", new E3.d());
                SdkConfig sdkConfigBuild = new SdkConfig.Builder().appId(Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName()) ? "899999" : "802485").token(Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName()) ? "EaCw0AipSYyvf3E7" : "1kJoYspQYvNiExn").setInitCallback(new E3.h()).build();
                Intrinsics.checkNotNullExpressionValue(sdkConfigBuild, "build(...)");
                KwaiAdSDK.init(this, sdkConfigBuild);
                Intrinsics.checkNotNullParameter(this, "context");
                t.f39290g.f39293b.add(new O3.e());
                if (b0.l()) {
                    String uid = b0.f();
                    String pinju = config.getAuthToken();
                    Intrinsics.checkNotNullParameter(this, "context");
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    Intrinsics.checkNotNullParameter(pinju, "pinju");
                    AppLovinSdkSettings settings = AppLovinSdk.getInstance(this).getSettings();
                    settings.setUserIdentifier(uid);
                    settings.setExtraParameter("pinju", pinju);
                }
                PSSDK.Config.Builder builder = new PSSDK.Config.Builder();
                builder.appId(getString(R.string.pssdk_appid)).vodAppId(getString(R.string.pssdk_vodappid)).securityKey(getString(R.string.pssdk_securitykey)).licenseAssertPath(getString(R.string.pssdk_license_path)).debug(Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName()));
                PSSDK.init(this, builder.build(), new a());
                PSSDK.setEligibleAudience(true);
                AlivcBase.getEnvironmentManager().setGlobalEnvironment(AlivcEnv.GlobalEnv.ENV_SEA);
                AliPlayerGlobalSettings.enableLocalCache(true, this);
                Logger.getInstance(this).enableConsoleLog(false);
                if (Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName())) {
                    return;
                }
                AdjustConfig adjustConfig = new AdjustConfig(this, "6pdj7xwcqhs0", AdjustConfig.ENVIRONMENT_PRODUCTION);
                adjustConfig.setLogLevel(LogLevel.ERROR);
                adjustConfig.setOnAttributionChangedListener(new A(17));
                adjustConfig.setOnDeferredDeeplinkResponseListener(new A(18));
                Adjust.initSdk(adjustConfig);
            } catch (KeyManagementException | KeyStoreException | NoSuchAlgorithmException e2) {
                throw new AssertionError(e2);
            }
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            b.f19206c = true;
        }
    }
}
