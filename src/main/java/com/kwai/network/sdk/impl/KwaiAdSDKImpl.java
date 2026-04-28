package com.kwai.network.sdk.impl;

import android.content.Context;
import android.text.TextUtils;
import com.kwai.network.a.c9;
import com.kwai.network.a.d9;
import com.kwai.network.a.gc;
import com.kwai.network.a.ms;
import com.kwai.network.a.n5;
import com.kwai.network.a.ns;
import com.kwai.network.a.o;
import com.kwai.network.a.ps;
import com.kwai.network.a.pt;
import com.kwai.network.a.ss;
import com.kwai.network.a.ts;
import com.kwai.network.a.us;
import com.kwai.network.a.vs;
import com.kwai.network.a.yr;
import com.kwai.network.framework.adRequest.info.AppInfo;
import com.kwai.network.maxadapter.BuildConfig;
import com.kwai.network.sdk.annotations.KsAdSdkImpl;
import com.kwai.network.sdk.api.KwaiAdLoaderManager;
import com.kwai.network.sdk.api.KwaiInitCallback;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.core.IKwaiAdSDK;
import i8.AbstractC3683a;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@KsAdSdkImpl(IKwaiAdSDK.class)
public class KwaiAdSDKImpl implements IKwaiAdSDK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public pt f24171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SdkConfig f24172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f24173c;

    @KsAdSdkImpl(IKwaiAdSDK.class)
    public static KwaiAdSDKImpl get() {
        return AbstractC3683a.f33237a;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final KwaiAdLoaderManager getAdManager() {
        if (this.f24171a == null) {
            this.f24171a = new pt();
        }
        return this.f24171a;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final String getAppId() {
        SdkConfig sdkConfig = this.f24172b;
        return sdkConfig != null ? sdkConfig.appId : "";
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final JSONObject getAppInfo() {
        return AppInfo.a();
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final String getAppName() {
        SdkConfig sdkConfig = this.f24172b;
        return sdkConfig != null ? sdkConfig.appName : "";
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final Context getContext() {
        return this.f24173c;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final JSONObject getDeviceInfo() {
        return null;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final String getDid() {
        String strB = n5.b();
        return TextUtils.isEmpty(strB) ? "" : strB;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final JSONObject getNetworkInfo() {
        return null;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final int getSDKType() {
        return 0;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final String getSDKVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final int getSDKVersionCode() {
        return BuildConfig.VERSION_CODE;
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDKInit
    public final void init(Context context, SdkConfig sdkConfig, KwaiInitCallback kwaiInitCallback) {
        try {
            ((d9) c9.f21864d).a("alliance_sdk_init_start", "");
            KwaiInitCallback kwaiInitCallback2 = sdkConfig.ksInitCallback;
            if (!(kwaiInitCallback2 instanceof ms)) {
                sdkConfig.ksInitCallback = new ms(kwaiInitCallback2);
            }
            this.f24173c = context;
            this.f24172b = sdkConfig;
            o oVar = new o(new yr());
            oVar.a(new ts());
            oVar.a(new us());
            oVar.a(new ss());
            oVar.a(new vs());
            ps context2 = new ps(context, sdkConfig);
            ns callback = new ns(kwaiInitCallback);
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            oVar.f22877c = context2;
            oVar.a(oVar.f22875a.iterator(), context2, callback);
        } catch (Throwable th) {
            sdkConfig.ksInitCallback.onFail(1001000, "sdk init error.");
            gc.a(th);
        }
    }

    @Override // com.kwai.network.sdk.core.IKwaiAdSDK
    public final boolean isDebugLogEnable() {
        SdkConfig sdkConfig = this.f24172b;
        if (sdkConfig != null) {
            return sdkConfig.enableDebug;
        }
        return false;
    }
}
