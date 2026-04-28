package com.applovin.impl.sdk;

import M.N0;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.AbstractC1110n0;
import com.applovin.impl.C1091e;
import com.applovin.impl.C1101j;
import com.applovin.impl.C1120t;
import com.applovin.impl.a7;
import com.applovin.impl.g2;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.m5;
import com.applovin.impl.n4;
import com.applovin.impl.o1;
import com.applovin.impl.o5;
import com.applovin.impl.r1;
import com.applovin.impl.r5;
import com.applovin.impl.r7;
import com.applovin.impl.s5;
import com.applovin.impl.sdk.a;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.d;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.impl.x6;
import com.applovin.impl.y1;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdServiceImpl implements AppLovinAdService, a.InterfaceC0029a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f15477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f15478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f15479d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f15480e = Z1.a.s();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference f15481f = new AtomicReference();

    public class a implements ArrayService.DirectDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r1 f15482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.sdk.ad.b f15483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Uri f15484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f15485d;

        public a(r1 r1Var, com.applovin.impl.sdk.ad.b bVar, Uri uri, Context context) {
            this.f15482a = r1Var;
            this.f15483b = bVar;
            this.f15484c = uri;
            this.f15485d = context;
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onEvent(String str, Bundle bundle) {
            if (ArrayService.DIRECT_DOWNLOAD_EVENT_APP_DETAILS_SHOWN.equals(str)) {
                AppLovinAdServiceImpl.this.f15476a.m0().pauseForClick();
            } else if (ArrayService.DIRECT_DOWNLOAD_EVENT_APP_DETAILS_DISMISSED.equals(str)) {
                AppLovinAdServiceImpl.this.f15476a.m0().resumeForClick();
            }
            if (this.f15482a != null) {
                this.f15482a.e(AppLovinAdServiceImpl.this.f15476a.p().getJavaScript(str, bundle));
            }
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onFailure() {
            o unused = AppLovinAdServiceImpl.this.f15477b;
            if (o.a()) {
                AppLovinAdServiceImpl.this.f15477b.a("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
            }
            AppLovinAdServiceImpl.this.a(this.f15483b, this.f15484c, this.f15485d);
        }
    }

    public class b implements ArrayService.DirectDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.adview.a f15487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.sdk.ad.b f15488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AppLovinAdView f15489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Uri f15490d;

        public b(com.applovin.impl.adview.a aVar, com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, Uri uri) {
            this.f15487a = aVar;
            this.f15488b = bVar;
            this.f15489c = appLovinAdView;
            this.f15490d = uri;
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onEvent(String str, Bundle bundle) {
            com.applovin.impl.adview.b bVarF;
            if (ArrayService.DIRECT_DOWNLOAD_EVENT_APP_DETAILS_SHOWN.equals(str)) {
                AppLovinAdServiceImpl.this.f15476a.m0().pauseForClick();
                com.applovin.impl.adview.a aVar = this.f15487a;
                if (aVar != null) {
                    aVar.w();
                    l2.c(this.f15487a.e(), this.f15488b, this.f15489c);
                }
            } else if (ArrayService.DIRECT_DOWNLOAD_EVENT_APP_DETAILS_DISMISSED.equals(str) && this.f15487a != null) {
                AppLovinAdServiceImpl.this.f15476a.m0().resumeForClick();
                l2.a(this.f15487a.e(), this.f15488b, this.f15489c);
            }
            com.applovin.impl.adview.a aVar2 = this.f15487a;
            if (aVar2 == null || (bVarF = aVar2.f()) == null) {
                return;
            }
            bVarF.a(AppLovinAdServiceImpl.this.f15476a.p().getJavaScript(str, bundle));
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onFailure() {
            o unused = AppLovinAdServiceImpl.this.f15477b;
            if (o.a()) {
                AppLovinAdServiceImpl.this.f15477b.a("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
            }
            AppLovinAdServiceImpl.this.a(this.f15488b, this.f15489c, this.f15487a, this.f15490d);
        }
    }

    public class c implements g2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f15492a;

        public /* synthetic */ c(AppLovinAdServiceImpl appLovinAdServiceImpl, d dVar, a aVar) {
            this(dVar);
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            if (!(appLovinAd instanceof com.applovin.impl.sdk.ad.c)) {
                AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
                AppLovinAdServiceImpl.this.f15476a.i().a(appLovinAdImpl);
                if (appLovinAdImpl.canExpire()) {
                    AppLovinAdServiceImpl.this.f15476a.f().a(appLovinAdImpl, AppLovinAdServiceImpl.this);
                }
                appLovinAd = new com.applovin.impl.sdk.ad.c(appLovinAdImpl.getAdZone(), AppLovinAdServiceImpl.this.f15476a);
            }
            Collection collectionEmptySet = Collections.emptySet();
            synchronized (this.f15492a.f15494a) {
                try {
                    if (!this.f15492a.f15496c) {
                        collectionEmptySet = new HashSet(this.f15492a.f15497d);
                        this.f15492a.f15497d.clear();
                    }
                    d dVar = this.f15492a;
                    dVar.f15495b = false;
                    dVar.f15496c = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = collectionEmptySet.iterator();
            while (it.hasNext()) {
                AppLovinAdServiceImpl.this.a(appLovinAd, (AppLovinAdLoadListener) it.next());
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i7) {
            failedToReceiveAdV2(new AppLovinError(i7, ""));
        }

        @Override // com.applovin.impl.g2
        public void failedToReceiveAdV2(AppLovinError appLovinError) {
            Collection collectionEmptySet = Collections.emptySet();
            synchronized (this.f15492a.f15494a) {
                try {
                    if (!this.f15492a.f15496c) {
                        collectionEmptySet = new HashSet(this.f15492a.f15497d);
                        this.f15492a.f15497d.clear();
                    }
                    d dVar = this.f15492a;
                    dVar.f15495b = false;
                    dVar.f15496c = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = collectionEmptySet.iterator();
            while (it.hasNext()) {
                AppLovinAdServiceImpl.this.b(appLovinError, (AppLovinAdLoadListener) it.next());
            }
        }

        private c(d dVar) {
            this.f15492a = dVar;
        }
    }

    public AppLovinAdServiceImpl(k kVar) {
        this.f15476a = kVar;
        this.f15477b = kVar.O();
        HashMap map = new HashMap(6);
        this.f15478c = map;
        a aVar = null;
        map.put(C1120t.c(), new d(aVar));
        map.put(C1120t.k(), new d(aVar));
        map.put(C1120t.j(), new d(aVar));
        map.put(C1120t.m(), new d(aVar));
        map.put(C1120t.b(), new d(aVar));
        map.put(C1120t.h(), new d(aVar));
    }

    public void addCustomQueryParams(Map<String, String> map) {
        this.f15480e.putAll(map);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void collectBidToken(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "collectBidToken(listener=" + appLovinBidTokenCollectionListener + ")");
        }
        this.f15476a.B().a(appLovinBidTokenCollectionListener);
    }

    public AppLovinAd dequeueAd(C1120t c1120t) {
        AppLovinAdImpl appLovinAdImplA = this.f15476a.i().a(c1120t);
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Dequeued ad: " + appLovinAdImplA + " for zone: " + c1120t + "...");
        }
        return appLovinAdImplA;
    }

    public JSONObject getAndResetCustomPostBody() {
        return (JSONObject) this.f15481f.getAndSet(null);
    }

    public Map<String, String> getAndResetCustomQueryParams() {
        Map<String, String> map;
        synchronized (this.f15480e) {
            map = CollectionUtils.map(this.f15480e);
            this.f15480e.clear();
        }
        return map;
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public String getBidToken() {
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "getBidToken()");
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        String strF = this.f15476a.B().F();
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        if (StringUtils.isValidString(strF) && o.a()) {
            this.f15477b.a("AppLovinAdService", "Successfully retrieved bid token");
        }
        return strF;
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAd(AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        a(C1120t.a(appLovinAdSize, AppLovinAdType.REGULAR), appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForAdToken(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        String strTrim = str != null ? str.trim() : null;
        if (TextUtils.isEmpty(strTrim)) {
            o.h("AppLovinAdService", "Empty ad token");
            c(new AppLovinError(-8, "Empty ad token"), appLovinAdLoadListener);
            return;
        }
        C1101j c1101j = new C1101j(strTrim, this.f15476a);
        if (c1101j.c() == C1101j.a.REGULAR) {
            if (o.a()) {
                this.f15477b.a("AppLovinAdService", "Loading next ad for token: " + c1101j);
            }
            a(new o5(c1101j, appLovinAdLoadListener, this.f15476a));
            return;
        }
        if (c1101j.c() != C1101j.a.AD_RESPONSE_JSON) {
            AppLovinError appLovinError = new AppLovinError(-8, "Invalid token type");
            o.h("AppLovinAdService", "Invalid token type");
            c(appLovinError, appLovinAdLoadListener);
            return;
        }
        JSONObject jSONObjectA = c1101j.a();
        if (jSONObjectA == null) {
            String str2 = "Unable to retrieve ad response JSON from token: " + c1101j.b();
            AppLovinError appLovinError2 = new AppLovinError(-8, str2);
            o.h("AppLovinAdService", str2);
            c(appLovinError2, appLovinAdLoadListener);
            return;
        }
        AbstractC1110n0.c(jSONObjectA, this.f15476a);
        AbstractC1110n0.b(jSONObjectA, this.f15476a);
        AbstractC1110n0.a(jSONObjectA, this.f15476a);
        this.f15476a.m().a();
        if (JsonUtils.getJSONArray(jSONObjectA, com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, new JSONArray()).length() <= 0) {
            if (o.a()) {
                this.f15477b.b("AppLovinAdService", "No ad returned from the server for token: " + c1101j);
            }
            c(AppLovinError.NO_FILL, appLovinAdLoadListener);
            return;
        }
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Rendering ad for token: " + c1101j);
        }
        C1120t c1120tA = a7.a(jSONObjectA, this.f15476a);
        MaxAdFormat maxAdFormatD = c1120tA.d();
        if (((Boolean) this.f15476a.a(l4.f14393T0)).booleanValue() && maxAdFormatD != null && maxAdFormatD.isFullscreenAd()) {
            this.f15476a.h().a(c1120tA, new Y.b(this, appLovinAdLoadListener, jSONObjectA, c1120tA));
        } else {
            a(new s5(jSONObjectA, c1120tA, appLovinAdLoadListener, this.f15476a));
        }
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForZoneId(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No zone id specified");
        }
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Loading next ad of zone {" + str + "}");
        }
        a(C1120t.a(str), appLovinAdLoadListener);
    }

    public void loadNextIncentivizedAd(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Loading next incentivized ad of zone {" + str + "}");
        }
        a(C1120t.b(str), appLovinAdLoadListener);
    }

    public void maybeFireAppKilledWhilePlayingAdPostback() {
        Long l9;
        if (((Boolean) this.f15476a.a(l4.f14422X1)).booleanValue() && (l9 = (Long) this.f15476a.b(n4.f15097J)) != null && System.currentTimeMillis() - l9.longValue() <= ((Long) this.f15476a.a(l4.f14448b2)).longValue()) {
            if (((Boolean) this.f15476a.a(l4.f14442a2)).booleanValue() || b()) {
                a();
            }
        }
    }

    public void maybeSubmitPersistentPostbacks(List<C1091e> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<C1091e> it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    @Override // com.applovin.impl.sdk.a.InterfaceC0029a
    public void onAdExpired(o1 o1Var) {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) o1Var;
        C1120t adZone = appLovinAdImpl.getAdZone();
        if (o.a()) {
            this.f15477b.k("AppLovinAdService", "Ad expired for zone: " + adZone);
        }
        this.f15476a.i().b(appLovinAdImpl);
        if (this.f15476a.G0() || !((Boolean) this.f15476a.a(l4.f14435Z0)).booleanValue()) {
            return;
        }
        d dVarA = a(adZone);
        synchronized (dVarA.f15494a) {
            try {
                if (!dVarA.f15495b) {
                    this.f15476a.O();
                    if (o.a()) {
                        this.f15476a.O().a("AppLovinAdService", "Reloading ad after expiration for zone {" + adZone + "}...");
                    }
                    dVarA.f15495b = true;
                    dVarA.f15496c = true;
                    a(adZone, new c(this, dVarA, null));
                } else if (o.a()) {
                    this.f15477b.a("AppLovinAdService", "Cancelled expired ad reload. Already waiting on an ad load...");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setCustomPostBody(JSONObject jSONObject) {
        this.f15481f.set(jSONObject);
    }

    public String toString() {
        return "AppLovinAdService{adLoadStates=" + this.f15478c + '}';
    }

    public void trackAndLaunchClick(com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.a aVar, Uri uri, MotionEvent motionEvent, Bundle bundle) {
        if (bVar == null) {
            if (o.a()) {
                this.f15477b.b("AppLovinAdService", "Unable to track ad view click. No ad specified");
                return;
            }
            return;
        }
        if (bundle == null || !Boolean.parseBoolean(bundle.getString("skip_click_tracking"))) {
            if (o.a()) {
                this.f15477b.a("AppLovinAdService", "Tracking click on an ad...");
            }
            boolean z3 = bundle != null && Boolean.parseBoolean(bundle.getString("install_click"));
            maybeSubmitPersistentPostbacks(bVar.a(motionEvent, z3));
            if (this.f15476a.g0() != null) {
                this.f15476a.g0().b(bVar.d(motionEvent, false, z3), motionEvent);
            }
        } else if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Skipping tracking for click on an ad...");
        }
        if (appLovinAdView == null || uri == null) {
            if (o.a()) {
                this.f15477b.b("AppLovinAdService", "Unable to launch click - adView has been prematurely destroyed");
            }
        } else if (bVar.isDirectDownloadEnabled()) {
            this.f15476a.p().startDirectInstallOrDownloadProcess(bVar, bundle, new b(aVar, bVar, appLovinAdView, uri));
        } else {
            a(bVar, appLovinAdView, aVar, uri);
        }
    }

    public void trackAndLaunchVideoClick(com.applovin.impl.sdk.ad.b bVar, Uri uri, MotionEvent motionEvent, Bundle bundle, r1 r1Var, Context context) {
        if (bVar == null) {
            if (o.a()) {
                this.f15477b.b("AppLovinAdService", "Unable to track video click. No ad specified");
                return;
            }
            return;
        }
        if (bundle == null || !Boolean.parseBoolean(bundle.getString("skip_click_tracking"))) {
            if (o.a()) {
                this.f15477b.a("AppLovinAdService", "Tracking VIDEO click on an ad...");
            }
            boolean z3 = bundle != null && Boolean.parseBoolean(bundle.getString("install_click"));
            maybeSubmitPersistentPostbacks(bVar.b(motionEvent, z3));
            if (this.f15476a.g0() != null) {
                this.f15476a.g0().b(bVar.d(motionEvent, true, z3), motionEvent);
            }
        } else if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Skipping tracking for VIDEO click on an ad...");
        }
        if (bVar.isDirectDownloadEnabled()) {
            this.f15476a.p().startDirectInstallOrDownloadProcess(bVar, bundle, new a(r1Var, bVar, uri, context));
        } else {
            a(bVar, uri, context);
        }
    }

    public void trackCustomTabsNavigationAborted(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Tracking Custom Tabs navigation aborted on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.w());
    }

    public void trackCustomTabsNavigationFailed(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Tracking Custom Tabs navigation failed on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.x());
    }

    public void trackCustomTabsNavigationFinished(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Tracking Custom Tabs navigation finished on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.y());
    }

    public void trackCustomTabsNavigationStarted(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Tracking Custom Tabs navigation started on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.z());
    }

    public void trackCustomTabsTabHidden(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Tracking Custom Tabs tab hidden on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.B());
    }

    public void trackCustomTabsTabShown(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Tracking Custom Tabs tab shown on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.C());
    }

    public void trackFullScreenAdClosed(com.applovin.impl.sdk.ad.b bVar, long j, List<Long> list, long j9, boolean z3, int i7) {
        if (bVar == null) {
            if (o.a()) {
                this.f15477b.b("AppLovinAdService", "Unable to track ad closed. No ad specified.");
                return;
            }
            return;
        }
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Tracking ad closed...");
        }
        List<C1091e> listE = bVar.e();
        if (listE == null || listE.isEmpty()) {
            if (o.a()) {
                this.f15477b.k("AppLovinAdService", "Unable to track ad closed for AD #" + bVar.getAdIdNumber() + ". Missing ad close tracking URL." + bVar.getAdIdNumber());
                return;
            }
            return;
        }
        for (C1091e c1091e : listE) {
            String strA = a(c1091e.c(), j, j9, list, bVar.F(), z3, i7);
            String strA2 = a(c1091e.a(), j, j9, list, bVar.F(), z3, i7);
            if (StringUtils.isValidString(strA)) {
                a(new C1091e(strA, strA2));
            } else if (o.a()) {
                this.f15477b.b("AppLovinAdService", "Failed to parse url: " + c1091e.c());
            }
        }
    }

    public void trackImpression(com.applovin.impl.sdk.ad.b bVar) {
        if (bVar == null) {
            if (o.a()) {
                this.f15477b.b("AppLovinAdService", "Unable to track impression click. No ad specified");
            }
        } else {
            if (o.a()) {
                this.f15477b.a("AppLovinAdService", "Tracking impression on ad...");
            }
            maybeSubmitPersistentPostbacks(bVar.J());
            if (this.f15476a.g0() != null) {
                this.f15476a.g0().b(bVar.getPrivacySandboxImpressionAttributionUrls());
            }
        }
    }

    public void trackVideoEnd(com.applovin.impl.sdk.ad.b bVar, long j, int i7, boolean z3) {
        if (bVar == null) {
            if (o.a()) {
                this.f15477b.b("AppLovinAdService", "Unable to track video end. No ad specified");
                return;
            }
            return;
        }
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Tracking video end on ad...");
        }
        List<C1091e> listR0 = bVar.r0();
        if (listR0 == null || listR0.isEmpty()) {
            if (o.a()) {
                this.f15477b.k("AppLovinAdService", "Unable to submit persistent postback for AD #" + bVar.getAdIdNumber() + ". Missing video end tracking URL.");
                return;
            }
            return;
        }
        String string = Long.toString(System.currentTimeMillis());
        for (C1091e c1091e : listR0) {
            if (StringUtils.isValidString(c1091e.c())) {
                String strA = a(c1091e.c(), j, i7, string, z3);
                String strA2 = a(c1091e.a(), j, i7, string, z3);
                if (strA != null) {
                    a(new C1091e(strA, strA2));
                } else if (o.a()) {
                    this.f15477b.b("AppLovinAdService", "Failed to parse url: " + c1091e.c());
                }
            } else if (o.a()) {
                this.f15477b.k("AppLovinAdService", "Requested a postback dispatch for an empty video end URL; nothing to do...");
            }
        }
    }

    private void c(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (appLovinAdLoadListener instanceof g2) {
            ((g2) appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
        } else {
            appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
        }
    }

    public void loadNextAd(String str, AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Loading next ad of zone {" + str + "} with size " + appLovinAdSize);
        }
        a(C1120t.a(appLovinAdSize, AppLovinAdType.REGULAR, str), appLovinAdLoadListener);
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f15494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f15495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f15496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Collection f15497d;

        private d() {
            this.f15494a = new Object();
            this.f15497d = new HashSet();
        }

        public String toString() {
            return "AdLoadState{, isWaitingForAd=" + this.f15495b + ", isReloadingExpiredAd=" + this.f15496c + ", pendingAdListeners=" + this.f15497d + '}';
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinSdkUtils.runOnUiThread(true, new s(this, appLovinError, appLovinAdLoadListener));
    }

    private Uri b(Uri uri, String str) {
        try {
            return Uri.parse(uri.getQueryParameter(str));
        } catch (Throwable th) {
            this.f15476a.O();
            if (o.a()) {
                this.f15476a.O().k("AppLovinAdService", "Unable to parse query parameter into Uri: " + str);
            }
            this.f15476a.E().a("AppLovinAdService", "buildDeepLinkPlusUrl", th);
            return null;
        }
    }

    private boolean b() {
        if (Build.VERSION.SDK_INT < 30) {
            return true;
        }
        Context contextO = k.o();
        ApplicationExitInfo applicationExitInfoD = N0.d(((ActivityManager) contextO.getSystemService("activity")).getHistoricalProcessExitReasons(contextO.getPackageName(), 0, 1).get(0));
        return applicationExitInfoD.getReason() == 10 || applicationExitInfoD.getReason() == 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinAdLoadListener appLovinAdLoadListener, JSONObject jSONObject, C1120t c1120t, com.applovin.impl.sdk.ad.b bVar) {
        if (bVar != null) {
            AppLovinSdkUtils.runOnUiThread(new u(1, appLovinAdLoadListener, bVar));
        } else {
            a(new s5(jSONObject, c1120t, appLovinAdLoadListener, this.f15476a));
        }
    }

    private void a(C1120t c1120t, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (c1120t == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        if (appLovinAdLoadListener != null) {
            this.f15476a.O();
            if (o.a()) {
                this.f15476a.O().a("AppLovinAdService", "Loading next ad of zone {" + c1120t + "}...");
            }
            d dVarA = a(c1120t);
            synchronized (dVarA.f15494a) {
                try {
                    dVarA.f15497d.add(appLovinAdLoadListener);
                    if (!dVarA.f15495b) {
                        dVarA.f15495b = true;
                        a(c1120t, new c(this, dVarA, null));
                    } else if (o.a()) {
                        this.f15477b.a("AppLovinAdService", "Already waiting on an ad load...");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        throw new IllegalArgumentException("No callback specified");
    }

    private void a(w4 w4Var) {
        if (!this.f15476a.B0()) {
            o.j("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        this.f15476a.c();
        this.f15476a.q0().a(w4Var, r5.b.CORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppLovinAd appLovinAd, AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinSdkUtils.runOnUiThread(true, new s(0, this, appLovinAdLoadListener, appLovinAd));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinAdLoadListener appLovinAdLoadListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdLoadListener.adReceived(appLovinAd);
        } catch (Throwable th) {
            o.c("AppLovinAdService", "Unable to notify listener about a newly loaded ad", th);
            this.f15476a.E().a("AppLovinAdService", "notifyAdLoadedCallback", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        try {
            c(appLovinError, appLovinAdLoadListener);
        } catch (Throwable th) {
            o.c("AppLovinAdService", "Unable to notify listener about ad load failure", th);
            this.f15476a.E().a("AppLovinAdService", "notifyAdLoadFailedCallback".concat(appLovinAdLoadListener instanceof g2 ? "V2" : ""), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.applovin.impl.sdk.ad.b bVar, Uri uri, Context context) {
        if (x6.b(uri)) {
            a(uri, bVar, null, null, context, this.f15476a);
        } else {
            x6.b(uri, bVar, context, this.f15476a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.a aVar, Uri uri) {
        Context context;
        if (!((Boolean) this.f15476a.a(l4.f14612x)).booleanValue() || (context = r7.b(appLovinAdView, this.f15476a)) == null) {
            context = appLovinAdView.getContext();
        }
        Context context2 = context;
        if (x6.b(uri)) {
            a(uri, bVar, appLovinAdView, aVar, context2, this.f15476a);
        } else {
            a(uri, bVar, appLovinAdView, aVar, context2);
        }
    }

    private String a(String str, long j, int i7, String str2, boolean z3) {
        try {
            if (!StringUtils.isValidString(str)) {
                return null;
            }
            if (i7 < 0 || i7 > 100) {
                i7 = 0;
            }
            return Uri.parse(str).buildUpon().appendQueryParameter("et_s", Long.toString(j)).appendQueryParameter("pv", Integer.toString(i7)).appendQueryParameter("vid_ts", str2).appendQueryParameter("uvs", Boolean.toString(z3)).build().toString();
        } catch (Throwable th) {
            if (o.a()) {
                this.f15477b.a("AppLovinAdService", "Unknown error parsing the video end url: " + str, th);
            }
            this.f15476a.E().a("AppLovinAdService", "buildVideoEndUrl", th);
            return null;
        }
    }

    private void a(Uri uri, com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.a aVar, Context context) {
        if (x6.b(uri, bVar, context, this.f15476a)) {
            l2.b(aVar.e(), bVar, appLovinAdView);
        }
        aVar.w();
    }

    private void a(Uri uri, com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.a aVar, Context context, k kVar) {
        if (uri != null && StringUtils.isValidString(uri.getQuery())) {
            Uri uriB = b(uri, "primaryUrl");
            List listA = a(uri, "primaryTrackingUrl");
            Uri uriB2 = b(uri, "fallbackUrl");
            List listA2 = a(uri, "fallbackTrackingUrl");
            if (uriB == null && uriB2 == null) {
                kVar.O();
                if (o.a()) {
                    kVar.O().b("AppLovinAdService", "Failed to parse both primary and backup URLs for Deep Link+ command");
                    return;
                }
                return;
            }
            if (!a(uriB, "primary", listA, bVar, appLovinAdView, aVar, context, kVar)) {
                a(uriB2, "backup", listA2, bVar, appLovinAdView, aVar, context, kVar);
            }
            if (aVar != null) {
                aVar.w();
                return;
            }
            return;
        }
        kVar.O();
        if (o.a()) {
            kVar.O().b("AppLovinAdService", "Failed to execute Deep Link+ command - no query parameters found");
        }
    }

    private boolean a(Uri uri, String str, List list, com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.a aVar, Context context, k kVar) {
        kVar.O();
        if (o.a()) {
            kVar.O().a("AppLovinAdService", "Opening " + str + " URL: " + uri);
        }
        boolean zB = x6.b(uri, bVar, context, kVar);
        if (zB) {
            kVar.O();
            if (o.a()) {
                kVar.O().a("AppLovinAdService", "URL opened successfully, dispatching tracking URLs: " + list);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                kVar.f0().dispatchPostbackAsync(((Uri) it.next()).toString(), null);
            }
            if (aVar != null) {
                l2.b(aVar.e(), bVar, appLovinAdView);
            }
        } else {
            kVar.O();
            if (o.a()) {
                kVar.O().b("AppLovinAdService", "URL failed to open");
            }
        }
        return zB;
    }

    private List a(Uri uri, String str) {
        List<String> queryParameters = uri.getQueryParameters(str);
        ArrayList arrayList = new ArrayList(queryParameters.size());
        Iterator<String> it = queryParameters.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Uri.parse(it.next()));
            } catch (Throwable th) {
                this.f15476a.O();
                if (o.a()) {
                    this.f15476a.O().k("AppLovinAdService", "Unable to parse query parameter into Uri: " + str);
                }
                this.f15476a.E().a("AppLovinAdService", "buildDeepLinkPlusUrlList", th);
            }
        }
        return arrayList;
    }

    private String a(String str, long j, long j9, List list, String str2, boolean z3, int i7) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("et_ms", Long.toString(j)).appendQueryParameter("vs_ms", Long.toString(j9));
        if (list != null && list.size() > 0) {
            builderAppendQueryParameter.appendQueryParameter("ec_ms", list.toString());
        }
        if (StringUtils.isValidString(str2)) {
            builderAppendQueryParameter.appendQueryParameter("ds", str2);
        }
        if (i7 != i.f15673h) {
            builderAppendQueryParameter.appendQueryParameter("musw_ch", Boolean.toString(z3));
            builderAppendQueryParameter.appendQueryParameter("musw_st", Boolean.toString(i.a(i7)));
        }
        return builderAppendQueryParameter.build().toString();
    }

    private void a() {
        Map<String, String> mapTryToStringMap;
        if (o.a()) {
            this.f15477b.a("AppLovinAdService", "Tracking app killed during ad from previous run.");
        }
        String str = (String) this.f15476a.b(n4.f15100M);
        if (TextUtils.isEmpty(str)) {
            if (o.a()) {
                this.f15477b.a("AppLovinAdService", "Couldn't get last ad data. Tracking event with empty data.");
            }
            mapTryToStringMap = null;
        } else {
            mapTryToStringMap = JsonUtils.tryToStringMap(JsonUtils.jsonObjectFromJsonString(str, new JSONObject()));
        }
        this.f15476a.E().d(y1.f16341o0, mapTryToStringMap);
        String str2 = (String) this.f15476a.b(n4.f15099L);
        if (str2 != null) {
            JSONObject jSONObjectJsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(str2, null);
            String string = JsonUtils.getString(jSONObjectJsonObjectFromJsonString, "app_killed_postback_url", null);
            String string2 = JsonUtils.getString(jSONObjectJsonObjectFromJsonString, "app_killed_postback_backup_url", null);
            Long l9 = (Long) this.f15476a.b(n4.f15098K);
            if (l9 != null) {
                string = StringUtils.appendQueryParameter(string, "imp_duration_ms", String.valueOf(l9));
                string2 = StringUtils.appendQueryParameter(string2, "imp_duration_ms", String.valueOf(l9));
            }
            a(new C1091e(string, string2));
            return;
        }
        if (o.a()) {
            this.f15477b.k("AppLovinAdService", "Unable to track app killed during ad from previous run. Missing app killed tracking URLs.");
        }
    }

    private void a(C1091e c1091e) {
        if (StringUtils.isValidString(c1091e.c())) {
            this.f15476a.e0().e(com.applovin.impl.sdk.network.d.b().d(c1091e.c()).a(StringUtils.isValidString(c1091e.a()) ? c1091e.a() : null).a(c1091e.b()).a(false).b(c1091e.d()).a());
        } else if (o.a()) {
            this.f15477b.k("AppLovinAdService", "Requested a postback dispatch for a null URL; nothing to do...");
        }
    }

    private void a(final C1120t c1120t, final c cVar) {
        AppLovinAdImpl appLovinAdImplE = this.f15476a.i().e(c1120t);
        if (appLovinAdImplE != null && !appLovinAdImplE.isExpired()) {
            if (o.a()) {
                this.f15477b.a("AppLovinAdService", "Using pre-loaded ad: " + appLovinAdImplE + " for " + c1120t);
            }
            cVar.adReceived(appLovinAdImplE);
            return;
        }
        MaxAdFormat maxAdFormatD = c1120t.d();
        if (((Boolean) this.f15476a.a(l4.f14393T0)).booleanValue() && maxAdFormatD != null && maxAdFormatD.isFullscreenAd()) {
            this.f15476a.h().a(c1120t, new d.a() { // from class: com.applovin.impl.sdk.t
                @Override // com.applovin.impl.sdk.d.a
                public final void a(com.applovin.impl.sdk.ad.b bVar) {
                    this.f15946a.a(cVar, c1120t, bVar);
                }
            });
        } else {
            a(new m5(c1120t, cVar, this.f15476a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c cVar, C1120t c1120t, com.applovin.impl.sdk.ad.b bVar) {
        if (bVar != null) {
            AppLovinSdkUtils.runOnUiThread(new u(0, cVar, bVar));
        } else {
            a(new m5(c1120t, cVar, this.f15476a));
        }
    }

    private d a(C1120t c1120t) {
        d dVar;
        synchronized (this.f15479d) {
            try {
                dVar = (d) this.f15478c.get(c1120t);
                if (dVar == null) {
                    dVar = new d(null);
                    this.f15478c.put(c1120t, dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }
}
