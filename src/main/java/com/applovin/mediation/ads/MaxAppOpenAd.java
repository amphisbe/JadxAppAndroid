package com.applovin.mediation.ads;

import android.content.Context;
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
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class MaxAppOpenAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaxFullscreenAdImpl f16457a;

    public MaxAppOpenAd(String str) {
        this(str, k.o());
    }

    public void destroy() {
        this.f16457a.logApiCall("destroy()");
        this.f16457a.destroy();
    }

    public String getAdUnitId() {
        return this.f16457a.getAdUnitId();
    }

    public boolean isReady() {
        boolean zIsReady = this.f16457a.isReady();
        this.f16457a.logApiCall("isReady() " + zIsReady + " for ad unit id " + this.f16457a.getAdUnitId());
        return zIsReady;
    }

    public void loadAd() {
        this.f16457a.logApiCall("loadAd()");
        this.f16457a.loadAd();
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f16457a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f16457a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        this.f16457a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f16457a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.f16457a.logApiCall(AbstractC4549a.i("setExtraParameter(key=", str, ", value=", str2, ")"));
        this.f16457a.setExtraParameter(str, str2);
    }

    public void setListener(MaxAdListener maxAdListener) {
        this.f16457a.logApiCall("setListener(listener=" + maxAdListener + ")");
        this.f16457a.setListener(maxAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f16457a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f16457a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f16457a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f16457a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f16457a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f16457a.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd() {
        showAd(null);
    }

    public String toString() {
        return "" + this.f16457a;
    }

    @Deprecated
    public MaxAppOpenAd(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public void showAd(String str) {
        showAd(str, null);
    }

    @Deprecated
    public MaxAppOpenAd(String str, AppLovinSdk appLovinSdk) {
        this(str, appLovinSdk, k.o());
    }

    public void showAd(String str, String str2) {
        this.f16457a.logApiCall(AbstractC4549a.i("showAd(placement=", str, ", customData=", str2, ")"));
        a7.b(str2, "MaxAppOpenAd");
        this.f16457a.showAd(str, str2, null);
    }

    private MaxAppOpenAd(String str, AppLovinSdk appLovinSdk, Context context) {
        a.logApiCall("MaxAppOpenAd", "MaxAppOpenAd(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
        this.f16457a = new MaxFullscreenAdImpl(str.trim(), MaxAdFormat.APP_OPEN, null, "MaxAppOpenAd", appLovinSdk.a(), context);
    }
}
