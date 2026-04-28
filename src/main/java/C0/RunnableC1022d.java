package c0;

import D2.y;
import I5.n;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.Surface;
import android.webkit.WebView;
import android.widget.ImageView;
import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.AdjustThirdPartySharing;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.h2;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.mediation.adapters.AppLovinAdapterAdViewListener;
import com.applovin.sdk.AppLovinAd;
import com.facebook.C1135a;
import com.facebook.C2988d;
import com.facebook.C2990f;
import com.facebook.E;
import com.facebook.EnumC2991g;
import com.facebook.F;
import com.facebook.appevents.h;
import com.facebook.appevents.i;
import com.facebook.appevents.j;
import com.facebook.appevents.k;
import com.facebook.appevents.o;
import com.facebook.appevents.s;
import com.facebook.login.w;
import com.facebook.z;
import com.kwai.network.a.ll;
import com.kwai.network.a.ln;
import com.kwai.network.a.mn;
import com.litao.slider.anim.SliderValueAnimation;
import com.litao.slider.effect.AnimationEffect;
import com.pandora.ttlicense2.loader.LicenseReader;
import com.ss.ttvideoengine.SubDesInfoModelProvider;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.log.EventSaver;
import com.ss.ttvideoengine.preRender.PreRenderController;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.UnityAdsImplementation;
import com.unity3d.services.ads.gmascar.managers.BiddingBaseManager;
import com.unity3d.services.ads.gmascar.models.BiddingSignals;
import com.unity3d.services.ads.operation.show.ShowOperationState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1022d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11927c;

    public /* synthetic */ RunnableC1022d(int i7, Object obj, Object obj2) {
        this.f11925a = i7;
        this.f11926b = obj;
        this.f11927c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it;
        E e2;
        HashSet hashSet;
        HashSet hashSet2;
        Date date;
        switch (this.f11925a) {
            case 0:
                C1023e this$0 = (C1023e) this.f11926b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                U.c e10 = (U.c) this.f11927c;
                Intrinsics.checkNotNullParameter(e10, "$e");
                ((T.d) this$0.g()).a(e10);
                return;
            case 1:
                ((ActivityHandler) this.f11926b).lambda$trackThirdPartySharing$37((AdjustThirdPartySharing) this.f11927c);
                return;
            case 2:
                ((ActivityHandler) this.f11926b).lambda$new$2((AdjustConfig) this.f11927c);
                return;
            case 3:
                ((AppLovinFullscreenActivity) this.f11926b).a((Long) this.f11927c);
                return;
            case 4:
                ((AppLovinFullscreenActivity) this.f11926b).a((h2) this.f11927c);
                return;
            case 5:
                ((com.applovin.impl.adview.a) this.f11926b).b((MotionEvent) this.f11927c);
                return;
            case 6:
                ((com.applovin.impl.adview.a) this.f11926b).b((WebView) this.f11927c);
                return;
            case 7:
                ((com.applovin.impl.adview.a) this.f11926b).a((AppLovinAd) this.f11927c);
                return;
            case 8:
                ((com.applovin.impl.sdk.nativeAd.b) this.f11926b).b((AppLovinNativeAdImpl) this.f11927c);
                return;
            case 9:
                ((ImageView) this.f11926b).setImageBitmap((Bitmap) this.f11927c);
                return;
            case 10:
                ((AppLovinAdapterAdViewListener) this.f11926b).lambda$adReceived$0((AppLovinAd) this.f11927c);
                return;
            case 11:
                ArrayList<Pair> callbacks = (ArrayList) this.f11926b;
                Intrinsics.checkNotNullParameter(callbacks, "$callbacks");
                E it2 = (E) this.f11927c;
                Intrinsics.checkNotNullParameter(it2, "$requests");
                for (Pair pair : callbacks) {
                    z zVar = (z) pair.first;
                    Object obj = pair.second;
                    Intrinsics.checkNotNullExpressionValue(obj, "pair.second");
                    zVar.a((F) obj);
                }
                Iterator it3 = it2.f19413d.iterator();
                while (it3.hasNext()) {
                    C2988d c2988d = (C2988d) it3.next();
                    C1135a c1135a = c2988d.f19567b;
                    n refreshResult = c2988d.f19566a;
                    Intrinsics.checkNotNullParameter(refreshResult, "$refreshResult");
                    AtomicBoolean permissionsCallSucceeded = c2988d.f19568c;
                    Intrinsics.checkNotNullParameter(permissionsCallSucceeded, "$permissionsCallSucceeded");
                    HashSet permissions = c2988d.f19569d;
                    Intrinsics.checkNotNullParameter(permissions, "$permissions");
                    HashSet declinedPermissions = c2988d.f19570e;
                    Intrinsics.checkNotNullParameter(declinedPermissions, "$declinedPermissions");
                    Collection expiredPermissions = c2988d.f19571f;
                    Intrinsics.checkNotNullParameter(expiredPermissions, "$expiredPermissions");
                    C2990f this$02 = c2988d.f19572g;
                    Intrinsics.checkNotNullParameter(this$02, "this$0");
                    Intrinsics.checkNotNullParameter(it2, "it");
                    String str = (String) refreshResult.f4070c;
                    int i7 = refreshResult.f4068a;
                    Long l9 = (Long) refreshResult.f4071d;
                    String str2 = (String) refreshResult.f4072e;
                    try {
                        Rb.c cVar = C2990f.f19573f;
                        if (cVar.F().f19577c != null) {
                            C1135a c1135a2 = cVar.F().f19577c;
                            it = it3;
                            if ((c1135a2 == null ? null : c1135a2.f19464i) == c1135a.f19464i) {
                                if (!permissionsCallSucceeded.get() && str == null && i7 == 0) {
                                    this$02.f19578d.set(false);
                                    e2 = it2;
                                    it3 = it;
                                    it2 = e2;
                                } else {
                                    Date date2 = c1135a.f19456a;
                                    if (refreshResult.f4068a != 0) {
                                        hashSet = permissions;
                                        hashSet2 = declinedPermissions;
                                        date = new Date(((long) refreshResult.f4068a) * 1000);
                                        e2 = it2;
                                    } else {
                                        hashSet = permissions;
                                        hashSet2 = declinedPermissions;
                                        if (refreshResult.f4069b != 0) {
                                            e2 = it2;
                                            date2 = new Date((((long) refreshResult.f4069b) * 1000) + new Date().getTime());
                                        } else {
                                            e2 = it2;
                                        }
                                        date = date2;
                                    }
                                    if (str == null) {
                                        str = c1135a.f19460e;
                                    }
                                    String str3 = str;
                                    String str4 = c1135a.f19463h;
                                    String str5 = c1135a.f19464i;
                                    Set set = permissionsCallSucceeded.get() ? hashSet : c1135a.f19457b;
                                    Set set2 = permissionsCallSucceeded.get() ? hashSet2 : c1135a.f19458c;
                                    if (!permissionsCallSucceeded.get()) {
                                        expiredPermissions = c1135a.f19459d;
                                    }
                                    Collection collection = expiredPermissions;
                                    EnumC2991g enumC2991g = c1135a.f19461f;
                                    Date date3 = new Date();
                                    Date date4 = l9 != null ? new Date(l9.longValue() * 1000) : c1135a.j;
                                    if (str2 == null) {
                                        str2 = c1135a.k;
                                    }
                                    cVar.F().c(new C1135a(str3, str4, str5, set, set2, collection, enumC2991g, date, date3, date4, str2), true);
                                }
                            }
                            it3 = it;
                            it2 = e2;
                        } else {
                            it = it3;
                        }
                        e2 = it2;
                        it3 = it;
                        it2 = e2;
                    } finally {
                        this$02.f19578d.set(false);
                    }
                }
                return;
            case 12:
                com.facebook.appevents.b accessTokenAppIdPair = (com.facebook.appevents.b) this.f11926b;
                com.facebook.appevents.e appEvent = (com.facebook.appevents.e) this.f11927c;
                if (Y4.a.b(h.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "$accessTokenAppId");
                    Intrinsics.checkNotNullParameter(appEvent, "$appEvent");
                    y yVar = h.f19512a;
                    synchronized (yVar) {
                        Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
                        Intrinsics.checkNotNullParameter(appEvent, "appEvent");
                        s sVarD = yVar.d(accessTokenAppIdPair);
                        if (sVarD != null) {
                            sVarD.a(appEvent);
                            break;
                        }
                    }
                    if (Rb.c.D() != j.f19520b && h.f19512a.c() > 100) {
                        h.d(o.f19536c);
                        return;
                    } else {
                        if (h.f19514c == null) {
                            h.f19514c = h.f19513b.schedule(h.f19515d, 15L, TimeUnit.SECONDS);
                            return;
                        }
                        return;
                    }
                } catch (Throwable th) {
                    Y4.a.a(h.class, th);
                    return;
                }
            case 13:
                com.facebook.appevents.b accessTokenAppId = (com.facebook.appevents.b) this.f11926b;
                s appEvents = (s) this.f11927c;
                if (Y4.a.b(h.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(accessTokenAppId, "$accessTokenAppId");
                    Intrinsics.checkNotNullParameter(appEvents, "$appEvents");
                    i.r(accessTokenAppId, appEvents);
                    return;
                } catch (Throwable th2) {
                    Y4.a.a(h.class, th2);
                    return;
                }
            case 14:
                Context context = (Context) this.f11926b;
                Intrinsics.checkNotNullParameter(context, "$context");
                k logger = (k) this.f11927c;
                Intrinsics.checkNotNullParameter(logger, "$logger");
                Bundle bundle = new Bundle();
                String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
                String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    int i11 = i9 + 1;
                    String str6 = strArr[i9];
                    String str7 = strArr2[i9];
                    try {
                        Class.forName(str6);
                        bundle.putInt(str7, 1);
                        i10 |= 1 << i9;
                    } catch (ClassNotFoundException unused) {
                    }
                    if (i11 > 10) {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
                        if (sharedPreferences.getInt("kitsBitmask", 0) != i10) {
                            sharedPreferences.edit().putInt("kitsBitmask", i10).apply();
                            logger.f(bundle, "fb_sdk_initialize");
                            return;
                        }
                        return;
                    }
                    i9 = i11;
                }
                break;
            case 15:
                w this$03 = (w) this.f11926b;
                Bundle bundle2 = (Bundle) this.f11927c;
                if (Y4.a.b(w.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(this$03, "this$0");
                    Intrinsics.checkNotNullParameter(bundle2, "$bundle");
                    this$03.f19927b.G(bundle2, "fb_mobile_login_heartbeat");
                    return;
                } catch (Throwable th3) {
                    Y4.a.a(w.class, th3);
                    return;
                }
            case 16:
                ((ll) this.f11926b).b((Runnable) this.f11927c);
                return;
            case 17:
                ((ll) this.f11926b).a((Bitmap) this.f11927c);
                return;
            case 18:
                ((mn) this.f11926b).b((ln.a) this.f11927c);
                return;
            case 19:
                AnimationEffect.startAnim$lambda$4$lambda$3((AnimationEffect) this.f11926b, (SliderValueAnimation) this.f11927c);
                return;
            case 20:
                ((LicenseReader.Callback) this.f11926b).onReadStart((LicenseReader.Request) this.f11927c);
                return;
            case 21:
                ((TTVideoEngineImpl) this.f11926b).lambda$_setSurfaceSync$4((Surface) this.f11927c);
                return;
            case 22:
                ((TTVideoEngineImpl) this.f11926b).lambda$setSubDesInfoModel$3((SubDesInfoModelProvider) this.f11927c);
                return;
            case 23:
                ((EventSaver) this.f11926b).lambda$remove$0((String) this.f11927c);
                return;
            case 24:
                ((PreRenderController) this.f11926b).lambda$callbackSuccess$1((TTVideoEngine) this.f11927c);
                return;
            case 25:
                UnityAdsImplementation.lambda$load$1((IUnityAdsLoadListener) this.f11926b, (String) this.f11927c);
                return;
            case 26:
                ((BiddingBaseManager) this.f11926b).lambda$uploadSignals$2((BiddingSignals) this.f11927c);
                return;
            case 27:
                ((BiddingBaseManager) this.f11926b).lambda$onUnityAdsTokenReady$0((String) this.f11927c);
                return;
            case 28:
                ((ShowOperationState) this.f11926b).lambda$onUnityAdsShowStart$2((String) this.f11927c);
                return;
            default:
                ((ShowOperationState) this.f11926b).lambda$onUnityAdsShowComplete$3((UnityAds.UnityAdsShowCompletionState) this.f11927c);
                return;
        }
    }
}
