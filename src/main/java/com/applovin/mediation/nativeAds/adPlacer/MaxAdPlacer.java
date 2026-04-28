package com.applovin.mediation.nativeAds.adPlacer;

import A0.j;
import B.RunnableC0324a;
import D.m;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.o2;
import com.applovin.impl.p2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.u2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdPlacer implements p2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppLovinSdkUtils.Size f16503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MaxNativeAdViewBinder f16504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o2 f16505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p2 f16506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Listener f16507e;
    protected final o logger;
    protected final k sdk;

    public interface Listener {
        void onAdClicked(MaxAd maxAd);

        void onAdLoaded(int i7);

        void onAdRemoved(int i7);

        void onAdRevenuePaid(MaxAd maxAd);
    }

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings) {
        this(maxAdPlacerSettings, k.o());
    }

    public void clearAds() {
        a(this.f16505c.b(), new RunnableC0324a(this, 22));
    }

    public Collection<Integer> clearTrailingAds(int i7) {
        Collection<Integer> collectionE = this.f16505c.e(i7);
        if (!collectionE.isEmpty()) {
            a(collectionE, new j(this, i7, 2, collectionE));
        }
        return collectionE;
    }

    public void destroy() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Destroying ad placer");
        }
        clearAds();
        this.f16506d.c();
    }

    public long getAdItemId(int i7) {
        if (isFilledPosition(i7)) {
            return -System.identityHashCode(this.f16505c.a(i7));
        }
        return 0L;
    }

    public AppLovinSdkUtils.Size getAdSize(int i7, int i9) {
        if (isFilledPosition(i7)) {
            AppLovinSdkUtils.Size size = this.f16503a;
            boolean z3 = size != AppLovinSdkUtils.Size.ZERO;
            int iMin = Math.min(z3 ? size.getWidth() : 360, i9);
            u2 u2Var = (u2) this.f16505c.a(i7);
            if ("small_template_1".equalsIgnoreCase(u2Var.o0())) {
                return new AppLovinSdkUtils.Size(iMin, z3 ? this.f16503a.getHeight() : 120);
            }
            if (MaxNativeAdView.MEDIUM_TEMPLATE_1.equalsIgnoreCase(u2Var.o0())) {
                return new AppLovinSdkUtils.Size(iMin, (int) (((double) iMin) / (z3 ? ((double) this.f16503a.getWidth()) / ((double) this.f16503a.getHeight()) : 1.2d)));
            }
            if (z3) {
                return this.f16503a;
            }
            if (u2Var.l0() != null) {
                View mainView = u2Var.l0().getMainView();
                return new AppLovinSdkUtils.Size(mainView.getMeasuredWidth(), mainView.getMeasuredHeight());
            }
        }
        return AppLovinSdkUtils.Size.ZERO;
    }

    public int getAdjustedCount(int i7) {
        return this.f16505c.b(i7);
    }

    public int getAdjustedPosition(int i7) {
        return this.f16505c.c(i7);
    }

    public int getOriginalPosition(int i7) {
        return this.f16505c.d(i7);
    }

    public void insertItem(int i7) {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Inserting item at position: " + i7);
        }
        this.f16505c.f(i7);
    }

    public boolean isAdPosition(int i7) {
        return this.f16505c.g(i7);
    }

    public boolean isFilledPosition(int i7) {
        return this.f16505c.h(i7);
    }

    public void loadAds() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Loading ads");
        }
        this.f16506d.e();
    }

    public void moveItem(int i7, int i9) {
        this.f16505c.b(i7, i9);
    }

    @Override // com.applovin.impl.p2.a
    public void onAdRevenuePaid(MaxAd maxAd) {
        Listener listener = this.f16507e;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    @Override // com.applovin.impl.p2.a
    public void onNativeAdClicked(MaxAd maxAd) {
        Listener listener = this.f16507e;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    @Override // com.applovin.impl.p2.a
    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        if (o.a()) {
            this.logger.b("MaxAdPlacer", "Native ad failed to load: " + maxError);
        }
    }

    @Override // com.applovin.impl.p2.a
    public void onNativeAdLoaded() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Native ad enqueued");
        }
        a();
    }

    public void removeItem(int i7) {
        a(isFilledPosition(i7) ? Collections.singletonList(Integer.valueOf(i7)) : Collections.emptyList(), new m(i7, 5, this));
    }

    public void renderAd(int i7, ViewGroup viewGroup) {
        MaxAd maxAdA = this.f16505c.a(i7);
        if (maxAdA == null) {
            if (o.a()) {
                this.logger.a("MaxAdPlacer", "An ad is not available for position: " + i7);
                return;
            }
            return;
        }
        MaxNativeAdView maxNativeAdViewL0 = ((u2) maxAdA).l0();
        if (maxNativeAdViewL0 == null) {
            if (this.f16504b == null) {
                if (o.a()) {
                    this.logger.b("MaxAdPlacer", "Unable to render ad at position: " + i7 + ". If you're using a custom ad template, check that nativeAdViewBinder is set.");
                    return;
                }
                return;
            }
            maxNativeAdViewL0 = new MaxNativeAdView(this.f16504b, viewGroup.getContext());
            if (this.f16506d.a(maxNativeAdViewL0, maxAdA)) {
                if (o.a()) {
                    this.logger.a("MaxAdPlacer", "Rendered ad at position: " + i7);
                }
            } else if (o.a()) {
                this.logger.b("MaxAdPlacer", "Unable to render ad at position: " + i7);
            }
        } else if (o.a()) {
            this.logger.a("MaxAdPlacer", "Using pre-rendered ad at position: " + i7);
        }
        for (int childCount = viewGroup.getChildCount(); childCount >= 0; childCount--) {
            if (viewGroup.getChildAt(childCount) instanceof MaxNativeAdView) {
                viewGroup.removeViewAt(childCount);
            }
        }
        if (maxNativeAdViewL0.getParent() != null) {
            ((ViewGroup) maxNativeAdViewL0.getParent()).removeView(maxNativeAdViewL0);
        }
        viewGroup.addView(maxNativeAdViewL0, -1, -1);
    }

    public void setAdSize(int i7, int i9) {
        this.f16503a = new AppLovinSdkUtils.Size(i7, i9);
    }

    public void setListener(Listener listener) {
        this.f16507e = listener;
    }

    public void setNativeAdViewBinder(MaxNativeAdViewBinder maxNativeAdViewBinder) {
        this.f16504b = maxNativeAdViewBinder;
    }

    public void updateFillablePositions(int i7, int i9) {
        this.f16505c.c(i7, i9);
        if (i7 == -1 || i9 == -1) {
            return;
        }
        a();
    }

    @Deprecated
    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, Context context) {
        this(maxAdPlacerSettings, AppLovinSdk.getInstance(context), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i7, Collection collection) {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Clearing trailing ads after position " + i7);
        }
        this.f16505c.a(collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Clearing all cached ads");
        }
        this.f16505c.a();
        this.f16506d.a();
    }

    @Deprecated
    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, AppLovinSdk appLovinSdk, Context context) {
        this.f16503a = AppLovinSdkUtils.Size.ZERO;
        k kVarA = appLovinSdk.a();
        this.sdk = kVarA;
        o oVarO = kVarA.O();
        this.logger = oVarO;
        this.f16505c = new o2(maxAdPlacerSettings);
        this.f16506d = new p2(maxAdPlacerSettings, context, this);
        if (o.a()) {
            oVarO.a("MaxAdPlacer", "Initializing ad placer with settings: " + maxAdPlacerSettings);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i7) {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Removing item at position: " + i7);
        }
        this.f16505c.i(i7);
    }

    private void a() {
        int iC;
        while (this.f16506d.d() && (iC = this.f16505c.c()) != -1) {
            if (o.a()) {
                this.logger.a("MaxAdPlacer", "Placing ad at position: " + iC);
            }
            this.f16505c.a(this.f16506d.b(), iC);
            Listener listener = this.f16507e;
            if (listener != null) {
                listener.onAdLoaded(iC);
            }
        }
    }

    private void a(Collection collection, Runnable runnable) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.f16506d.a(this.f16505c.a(((Integer) it.next()).intValue()));
        }
        runnable.run();
        if (collection.isEmpty()) {
            return;
        }
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Removed " + collection.size() + " ads from stream: " + collection);
        }
        if (this.f16507e != null) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                this.f16507e.onAdRemoved(((Integer) it2.next()).intValue());
            }
        }
    }
}
