package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCode;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class t5 extends w4 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final AtomicBoolean f15985p = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f15986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MaxAdFormat f15987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final JSONObject f15988i;
    private final List j;
    private final a.InterfaceC0025a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final WeakReference f15989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f15990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f15991n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List f15992o;

    public class b extends w4 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f15993g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f15994h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final q2 f15995i;
        private final List j;

        public class a extends z2 {
            public a(a.InterfaceC0025a interfaceC0025a) {
                super(interfaceC0025a);
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoadFailed(String str, MaxError maxError) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - b.this.f15993g;
                com.applovin.impl.sdk.o unused = b.this.f16227c;
                if (com.applovin.impl.sdk.o.a()) {
                    com.applovin.impl.sdk.o oVar = b.this.f16227c;
                    String str2 = b.this.f16226b;
                    StringBuilder sbR = AbstractC3879d.r(jElapsedRealtime, "Ad failed to load in ", " ms for ");
                    sbR.append(t5.this.f15987h.getLabel());
                    sbR.append(" ad unit ");
                    sbR.append(t5.this.f15986g);
                    sbR.append(" with error: ");
                    sbR.append(maxError);
                    oVar.a(str2, sbR.toString());
                }
                b.this.b("failed to load ad: " + maxError.getCode());
                b bVar = b.this;
                bVar.a(bVar.f15995i, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, jElapsedRealtime, maxError);
                if (b.this.f15994h >= b.this.j.size() - 1) {
                    t5.this.b(new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                } else {
                    b bVar2 = b.this;
                    b.this.f16225a.q0().a((w4) new b(bVar2.f15994h + 1, b.this.j), r5.b.MEDIATION);
                }
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoaded(MaxAd maxAd) {
                b.this.b("loaded ad");
                long jElapsedRealtime = SystemClock.elapsedRealtime() - b.this.f15993g;
                com.applovin.impl.sdk.o unused = b.this.f16227c;
                if (com.applovin.impl.sdk.o.a()) {
                    com.applovin.impl.sdk.o oVar = b.this.f16227c;
                    String str = b.this.f16226b;
                    StringBuilder sbR = AbstractC3879d.r(jElapsedRealtime, "Ad loaded in ", "ms for ");
                    sbR.append(t5.this.f15987h.getLabel());
                    sbR.append(" ad unit ");
                    sbR.append(t5.this.f15986g);
                    oVar.a(str, sbR.toString());
                }
                q2 q2Var = (q2) maxAd;
                b.this.a(q2Var, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, jElapsedRealtime, null);
                int i7 = b.this.f15994h;
                while (true) {
                    i7++;
                    if (i7 >= b.this.j.size()) {
                        t5.this.b(q2Var);
                        return;
                    } else {
                        b bVar = b.this;
                        bVar.a((q2) bVar.j.get(i7), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String str) {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Loading ad " + (this.f15994h + 1) + " of " + this.j.size() + " from " + this.f15995i.c() + " for " + t5.this.f15987h.getLabel() + " ad unit " + t5.this.f15986g);
            }
            b("started to load ad");
            Context context = (Context) t5.this.f15989l.get();
            Activity activityU0 = context instanceof Activity ? (Activity) context : this.f16225a.u0();
            this.f16225a.a0().b(this.f15995i);
            this.f16225a.X().loadThirdPartyMediatedAd(t5.this.f15986g, this.f15995i, activityU0, new a(t5.this.k));
        }

        private b(int i7, List list) {
            super(t5.this.f16226b, t5.this.f16225a, t5.this.f15986g);
            this.f15993g = SystemClock.elapsedRealtime();
            this.f15994h = i7;
            this.f15995i = (q2) list.get(i7);
            this.j = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(q2 q2Var, MaxNetworkResponseInfo.AdLoadState adLoadState, long j, MaxError maxError) {
            t5.this.f15992o.add(new MaxNetworkResponseInfoImpl(adLoadState, l3.a(q2Var.b()), q2Var.F(), q2Var.T(), j, q2Var.C(), maxError));
        }
    }

    public t5(String str, MaxAdFormat maxAdFormat, Map map, JSONObject jSONObject, Context context, com.applovin.impl.sdk.k kVar, a.InterfaceC0025a interfaceC0025a) {
        super("TaskProcessMediationWaterfall", kVar, str);
        this.f15986g = str;
        this.f15987h = maxAdFormat;
        this.f15988i = jSONObject;
        this.k = interfaceC0025a;
        this.f15989l = new WeakReference(context);
        this.f15990m = JsonUtils.getString(jSONObject, "mcode", "");
        JSONArray jSONArrayU = Z1.a.u(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, jSONObject);
        this.j = new ArrayList(jSONArrayU.length());
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            this.j.add(q2.a(map, JsonUtils.getJSONObject(jSONArrayU, i7, (JSONObject) null), jSONObject, kVar));
        }
        this.f15992o = new ArrayList(this.j.size());
    }

    @Override // java.lang.Runnable
    public void run() {
        MaxErrorImpl maxErrorImpl;
        this.f15991n = SystemClock.elapsedRealtime();
        int i7 = 0;
        if (this.f15988i.optBoolean("is_testing", false) && !this.f16225a.s0().c() && f15985p.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new M(this, 9));
        }
        if (this.j.size() > 0) {
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVar = this.f16227c;
                String str = this.f16226b;
                StringBuilder sb2 = new StringBuilder("Starting waterfall for ");
                N.t(this.f15987h, sb2, " ad unit ");
                sb2.append(this.f15986g);
                sb2.append(" with ");
                sb2.append(this.j.size());
                sb2.append(" ad(s)...");
                oVar.a(str, sb2.toString());
            }
            this.f16225a.q0().a(new b(i7, this.j));
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            com.applovin.impl.sdk.o oVar2 = this.f16227c;
            String str2 = this.f16226b;
            StringBuilder sb3 = new StringBuilder("No ads were returned from the server for ");
            N.t(this.f15987h, sb3, " ad unit ");
            sb3.append(this.f15986g);
            oVar2.k(str2, sb3.toString());
        }
        a7.a(this.f15986g, this.f15987h, this.f15988i, this.f16225a);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f15988i, "settings", new JSONObject());
        long j = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
        if (l3.a(this.f15988i, this.f15986g, this.f16225a)) {
            maxErrorImpl = new MaxErrorImpl(MaxErrorCode.INVALID_AD_UNIT_ID, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("Ad Unit ID "), this.f15986g, " is invalid or disabled.\nMake sure to use an Ad Unit ID from the MAX dashboard that is enabled and configured for the current application.\nFor more information, see https://developers.applovin.com/en/getting-started#step-2-create-an-ad-unit\nNote: New ad units cannot load ads until 30-60 minutes after they are created"));
            if (a7.c(this.f16225a) && ((Boolean) this.f16225a.a(l4.f14419W5)).booleanValue()) {
                j = 0;
            }
        } else {
            maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device");
        }
        if (j <= 0) {
            b(maxErrorImpl);
            return;
        }
        long millis = TimeUnit.SECONDS.toMillis(j);
        E e2 = new E(20, this, maxErrorImpl);
        if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", Boolean.FALSE).booleanValue()) {
            C1088c0.a(millis, this.f16225a, e2);
        } else {
            AppLovinSdkUtils.runOnUiThreadDelayed(e2, millis);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        a7.a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.f16225a.u0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(q2 q2Var) {
        this.f16225a.a0().c(q2Var);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f15991n;
        if (com.applovin.impl.sdk.o.a()) {
            com.applovin.impl.sdk.o oVar = this.f16227c;
            String str = this.f16226b;
            StringBuilder sbR = AbstractC3879d.r(jElapsedRealtime, "Waterfall loaded in ", "ms from ");
            sbR.append(q2Var.c());
            sbR.append(" for ");
            N.t(this.f15987h, sbR, " ad unit ");
            sbR.append(this.f15986g);
            oVar.d(str, sbR.toString());
        }
        q2Var.a(new MaxAdWaterfallInfoImpl(q2Var, jElapsedRealtime, this.f15992o, this.f15990m));
        l2.f(this.k, q2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(MaxError maxError) {
        ArrayList arrayList = new ArrayList(this.f15992o.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.f15992o) {
            if (maxNetworkResponseInfo.getAdLoadState() == MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) {
                arrayList.add(maxNetworkResponseInfo);
            }
        }
        if (arrayList.size() > 0) {
            StringBuilder sb2 = new StringBuilder("======FAILED AD LOADS======\n");
            int i7 = 0;
            while (i7 < arrayList.size()) {
                MaxNetworkResponseInfo maxNetworkResponseInfo2 = (MaxNetworkResponseInfo) arrayList.get(i7);
                i7++;
                sb2.append(i7);
                sb2.append(") ");
                sb2.append(maxNetworkResponseInfo2.getMediatedNetwork().getName());
                sb2.append("\n..code: ");
                sb2.append(maxNetworkResponseInfo2.getError().getCode());
                sb2.append("\n..message: ");
                sb2.append(maxNetworkResponseInfo2.getError().getMessage());
                sb2.append("\n");
            }
            ((MaxErrorImpl) maxError).setAdLoadFailureInfo(sb2.toString());
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f15991n;
        if (com.applovin.impl.sdk.o.a()) {
            com.applovin.impl.sdk.o oVar = this.f16227c;
            String str = this.f16226b;
            StringBuilder sbR = AbstractC3879d.r(jElapsedRealtime, "Waterfall failed in ", "ms for ");
            N.t(this.f15987h, sbR, " ad unit ");
            sbR.append(this.f15986g);
            sbR.append(" with error: ");
            sbR.append(maxError);
            oVar.d(str, sbR.toString());
        }
        ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.f15988i, "waterfall_name", ""), JsonUtils.getString(this.f15988i, "waterfall_test_name", ""), jElapsedRealtime, this.f15992o, JsonUtils.optList(JsonUtils.getJSONArray(this.f15988i, "mwf_info_urls", null), Collections.EMPTY_LIST), this.f15990m));
        l2.a(this.k, this.f15986g, maxError);
    }
}
