package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class p2 extends MaxNativeAdListener implements MaxAdRevenueListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MaxNativeAdLoader f15187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue f15188c = new LinkedList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15189d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f15190e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f15191f;

    public interface a {
        void onAdRevenuePaid(MaxAd maxAd);

        void onNativeAdClicked(MaxAd maxAd);

        void onNativeAdLoadFailed(String str, MaxError maxError);

        void onNativeAdLoaded();
    }

    public p2(MaxAdPlacerSettings maxAdPlacerSettings, Context context, a aVar) {
        this.f15186a = maxAdPlacerSettings.getMaxPreloadedAdCount();
        this.f15191f = aVar;
        MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(maxAdPlacerSettings.getAdUnitId(), context);
        this.f15187b = maxNativeAdLoader;
        maxNativeAdLoader.setNativeAdListener(this);
        maxNativeAdLoader.setRevenueListener(this);
        maxNativeAdLoader.setPlacement(maxAdPlacerSettings.getPlacement());
        maxNativeAdLoader.setLocalExtraParameter(MaxNativeAdLoaderImpl.KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE, EnumC1097h.NATIVE_AD_PLACER);
    }

    public void a(MaxAd maxAd) {
        this.f15187b.destroy(maxAd);
    }

    public MaxAd b() {
        MaxAd maxAd;
        synchronized (this.f15190e) {
            maxAd = null;
            while (!this.f15188c.isEmpty() && (maxAd == null || maxAd.getNativeAd().isExpired())) {
                try {
                    maxAd = (MaxAd) this.f15188c.remove();
                } catch (Throwable th) {
                    throw th;
                }
            }
            e();
        }
        return maxAd;
    }

    public void c() {
        this.f15191f = null;
        a();
        this.f15187b.destroy();
    }

    public boolean d() {
        boolean z3;
        synchronized (this.f15190e) {
            z3 = !this.f15188c.isEmpty();
        }
        return z3;
    }

    public void e() {
        synchronized (this.f15190e) {
            try {
                if (!this.f15189d && this.f15188c.size() < this.f15186a) {
                    this.f15189d = true;
                    this.f15187b.loadAd();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        a aVar = this.f15191f;
        if (aVar != null) {
            aVar.onAdRevenuePaid(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdClicked(MaxAd maxAd) {
        a aVar = this.f15191f;
        if (aVar != null) {
            aVar.onNativeAdClicked(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        a aVar = this.f15191f;
        if (aVar != null) {
            aVar.onNativeAdLoadFailed(str, maxError);
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        synchronized (this.f15190e) {
            this.f15188c.add(maxAd);
            this.f15189d = false;
            e();
        }
        a aVar = this.f15191f;
        if (aVar != null) {
            aVar.onNativeAdLoaded();
        }
    }

    public void a() {
        synchronized (this.f15190e) {
            try {
                Iterator it = this.f15188c.iterator();
                while (it.hasNext()) {
                    a((MaxAd) it.next());
                }
                this.f15188c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean a(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        return this.f15187b.render(maxNativeAdView, maxAd);
    }
}
