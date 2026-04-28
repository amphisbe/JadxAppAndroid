package com.applovin.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.view.Lifecycle;
import com.applovin.impl.a7;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.MaxRewardedAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.k;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class MaxRewardedAd implements MaxFullscreenAdImpl.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f16460b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f16461c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference f16462d = new WeakReference(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaxRewardedAdImpl f16463a;

    private MaxRewardedAd(String str, AppLovinSdk appLovinSdk, Context context) {
        this.f16463a = new MaxRewardedAdImpl(str.trim(), MaxAdFormat.REWARDED, this, "MaxRewardedAd", appLovinSdk.a(), context);
    }

    public static MaxRewardedAd getInstance(String str) {
        return getInstance(str, k.o());
    }

    public void destroy() {
        this.f16463a.logApiCall("destroy()");
        synchronized (f16461c) {
            f16460b.remove(this.f16463a.getAdUnitId());
        }
        this.f16463a.destroy();
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.a
    public Activity getActivity() {
        this.f16463a.logApiCall("getActivity()");
        return (Activity) f16462d.get();
    }

    public String getAdUnitId() {
        return this.f16463a.getAdUnitId();
    }

    public boolean isReady() {
        boolean zIsReady = this.f16463a.isReady();
        this.f16463a.logApiCall("isReady() " + zIsReady + " for ad unit id " + this.f16463a.getAdUnitId());
        return zIsReady;
    }

    public void loadAd() {
        this.f16463a.logApiCall("loadAd()");
        this.f16463a.loadAd();
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f16463a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f16463a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        this.f16463a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f16463a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.f16463a.logApiCall(AbstractC4549a.i("setExtraParameter(key=", str, ", value=", str2, ")"));
        this.f16463a.setExtraParameter(str, str2);
    }

    public void setListener(MaxRewardedAdListener maxRewardedAdListener) {
        this.f16463a.logApiCall("setListener(listener=" + maxRewardedAdListener + ")");
        this.f16463a.setListener(maxRewardedAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f16463a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f16463a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f16463a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f16463a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f16463a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f16463a.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd(Activity activity) {
        showAd((String) null, activity);
    }

    public String toString() {
        return "" + this.f16463a;
    }

    @Deprecated
    public static MaxRewardedAd getInstance(String str, Context context) {
        return getInstance(str, AppLovinSdk.getInstance(context), context);
    }

    public void showAd(String str, Activity activity) {
        showAd(str, (String) null, activity);
    }

    @Deprecated
    public static MaxRewardedAd getInstance(String str, AppLovinSdk appLovinSdk, Context context) {
        a.logApiCall("MaxRewardedAd", "getInstance(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
        if (str != null) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Empty ad unit ID specified");
            }
            if (context == null) {
                throw new IllegalArgumentException("No context specified");
            }
            if (appLovinSdk != null) {
                if (context instanceof Activity) {
                    f16462d = new WeakReference((Activity) context);
                }
                synchronized (f16461c) {
                    try {
                        Map map = f16460b;
                        MaxRewardedAd maxRewardedAd = (MaxRewardedAd) map.get(str);
                        if (maxRewardedAd != null) {
                            return maxRewardedAd;
                        }
                        MaxRewardedAd maxRewardedAd2 = new MaxRewardedAd(str, appLovinSdk, context);
                        map.put(str, maxRewardedAd2);
                        return maxRewardedAd2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            throw new IllegalArgumentException("No sdk specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void showAd(String str, String str2, Activity activity) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.f16463a;
        StringBuilder sbQ = Z1.a.q("showAd(placement=", str, ", customData=", str2, ", activity=");
        sbQ.append(activity);
        sbQ.append(")");
        maxRewardedAdImpl.logApiCall(sbQ.toString());
        a7.b(str2, "MaxRewardedAd");
        this.f16463a.showAd(str, str2, activity);
    }

    public void showAd(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        showAd((String) null, viewGroup, lifecycle, activity);
    }

    public void showAd(String str, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        showAd(str, null, viewGroup, lifecycle, activity);
    }

    public void showAd(String str, String str2, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.f16463a;
        StringBuilder sbQ = Z1.a.q("showAd(placement=", str, ", customData=", str2, ", containerView=");
        sbQ.append(viewGroup);
        sbQ.append(", lifecycle=");
        sbQ.append(lifecycle);
        sbQ.append(", activity=");
        sbQ.append(activity);
        sbQ.append(")");
        maxRewardedAdImpl.logApiCall(sbQ.toString());
        this.f16463a.showAd(str, str2, viewGroup, lifecycle, activity);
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
        this.f16463a.logApiCall(AbstractC4549a.i("showAd(placement=", str, ", customData=", str2, ")"));
        a7.b(str2, "MaxRewardedAd");
        this.f16463a.showAd(str, str2, getActivity());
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
        MaxRewardedAdImpl maxRewardedAdImpl = this.f16463a;
        StringBuilder sbQ = Z1.a.q("showAd(placement=", str, ", customData=", str2, ", containerView=");
        sbQ.append(viewGroup);
        sbQ.append(", lifecycle=");
        sbQ.append(lifecycle);
        sbQ.append(")");
        maxRewardedAdImpl.logApiCall(sbQ.toString());
        this.f16463a.showAd(str, str2, viewGroup, lifecycle, getActivity());
    }
}
