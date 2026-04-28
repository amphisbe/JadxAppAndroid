package com.applovin.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.view.Lifecycle;
import com.applovin.impl.a7;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.k;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.WeakReference;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class MaxInterstitialAd implements MaxFullscreenAdImpl.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static WeakReference f16458b = new WeakReference(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaxFullscreenAdImpl f16459a;

    public MaxInterstitialAd(String str) {
        this(str, k.o());
    }

    public void destroy() {
        this.f16459a.logApiCall("destroy()");
        this.f16459a.destroy();
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.a
    public Activity getActivity() {
        this.f16459a.logApiCall("getActivity()");
        return (Activity) f16458b.get();
    }

    public String getAdUnitId() {
        return this.f16459a.getAdUnitId();
    }

    public boolean isReady() {
        boolean zIsReady = this.f16459a.isReady();
        this.f16459a.logApiCall("isReady() " + zIsReady + " for ad unit id " + this.f16459a.getAdUnitId());
        return zIsReady;
    }

    public void loadAd() {
        this.f16459a.logApiCall("loadAd()");
        this.f16459a.loadAd();
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f16459a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f16459a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        this.f16459a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f16459a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.f16459a.logApiCall(AbstractC4549a.i("setExtraParameter(key=", str, ", value=", str2, ")"));
        this.f16459a.setExtraParameter(str, str2);
    }

    public void setListener(MaxAdListener maxAdListener) {
        this.f16459a.logApiCall("setListener(listener=" + maxAdListener + ")");
        this.f16459a.setListener(maxAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f16459a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f16459a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f16459a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f16459a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f16459a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f16459a.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd(Activity activity) {
        showAd((String) null, activity);
    }

    public String toString() {
        return "" + this.f16459a;
    }

    @Deprecated
    public MaxInterstitialAd(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public void showAd(String str, Activity activity) {
        showAd(str, (String) null, activity);
    }

    @Deprecated
    public MaxInterstitialAd(String str, AppLovinSdk appLovinSdk, Context context) {
        a.logApiCall("MaxInterstitialAd", "MaxInterstitialAd(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
        if (str != null) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Empty ad unit ID specified");
            }
            if (context == null) {
                throw new IllegalArgumentException("No context specified");
            }
            if (appLovinSdk != null) {
                if (context instanceof Activity) {
                    f16458b = new WeakReference((Activity) context);
                }
                this.f16459a = new MaxFullscreenAdImpl(str.trim(), MaxAdFormat.INTERSTITIAL, this, "MaxInterstitialAd", appLovinSdk.a(), context);
                return;
            }
            throw new IllegalArgumentException("No sdk specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void showAd(String str, String str2, Activity activity) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.f16459a;
        StringBuilder sbQ = Z1.a.q("showAd(placement=", str, ", customData=", str2, ", activity=");
        sbQ.append(activity);
        sbQ.append(")");
        maxFullscreenAdImpl.logApiCall(sbQ.toString());
        a7.b(str2, "MaxInterstitialAd");
        this.f16459a.showAd(str, str2, activity);
    }

    public void showAd(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        showAd((String) null, viewGroup, lifecycle, activity);
    }

    public void showAd(String str, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        showAd(str, null, viewGroup, lifecycle, activity);
    }

    public void showAd(String str, String str2, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.f16459a;
        StringBuilder sbQ = Z1.a.q("showAd(placement=", str, ", customData=", str2, ", containerView=");
        sbQ.append(viewGroup);
        sbQ.append(", lifecycle=");
        sbQ.append(lifecycle);
        sbQ.append(", activity=");
        sbQ.append(activity);
        sbQ.append(")");
        maxFullscreenAdImpl.logApiCall(sbQ.toString());
        this.f16459a.showAd(str, str2, viewGroup, lifecycle, activity);
    }

    @Deprecated
    public void showAd() {
        showAd((String) null);
    }

    @Deprecated
    public void showAd(String str) {
        showAd(str, (String) null);
    }

    @Deprecated
    public void showAd(String str, String str2) {
        this.f16459a.logApiCall(AbstractC4549a.i("showAd(placement=", str, ", customData=", str2, ")"));
        a7.b(str2, "MaxInterstitialAd");
        this.f16459a.showAd(str, str2, getActivity());
    }

    @Deprecated
    public void showAd(ViewGroup viewGroup, Lifecycle lifecycle) {
        showAd((String) null, viewGroup, lifecycle);
    }

    @Deprecated
    public void showAd(String str, ViewGroup viewGroup, Lifecycle lifecycle) {
        showAd(str, (String) null, viewGroup, lifecycle);
    }

    @Deprecated
    public void showAd(String str, String str2, ViewGroup viewGroup, Lifecycle lifecycle) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.f16459a;
        StringBuilder sbQ = Z1.a.q("showAd(placement=", str, ", customData=", str2, ", containerView=");
        sbQ.append(viewGroup);
        sbQ.append(", lifecycle=");
        sbQ.append(lifecycle);
        sbQ.append(")");
        maxFullscreenAdImpl.logApiCall(sbQ.toString());
        this.f16459a.showAd(str, str2, viewGroup, lifecycle, getActivity());
    }
}
