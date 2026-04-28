package com.applovin.impl.mediation;

import Fb.w;
import android.app.Activity;
import android.os.Handler;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.view.Lifecycle;
import com.applovin.impl.g4;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.r4;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.vungle.ads.internal.ui.VungleWebClient;
import com.vungle.ads.internal.ui.view.WebViewAPI;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f15025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f15026g;

    public /* synthetic */ j(MaxFullscreenAdImpl maxFullscreenAdImpl, String str, String str2, Activity activity, ViewGroup viewGroup, Lifecycle lifecycle) {
        this.f15020a = 1;
        this.f15022c = maxFullscreenAdImpl;
        this.f15023d = str;
        this.f15024e = str2;
        this.f15021b = activity;
        this.f15025f = viewGroup;
        this.f15026g = lifecycle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15020a) {
            case 0:
                ((MediationServiceImpl) this.f15022c).a((g4) this.f15023d, (h) this.f15024e, (MaxAdapterParametersImpl) this.f15025f, (r4) this.f15026g, (Activity) this.f15021b);
                break;
            case 1:
                ((MaxFullscreenAdImpl) this.f15022c).a((String) this.f15023d, (String) this.f15024e, (Activity) this.f15021b, (ViewGroup) this.f15025f, (Lifecycle) this.f15026g);
                break;
            case 2:
                com.applovin.impl.mediation.ads.a.a((String) this.f15022c, (String) this.f15023d, (MaxAdFormat) this.f15024e, (String) this.f15025f, (com.applovin.impl.sdk.k) this.f15026g, (String) this.f15021b);
                break;
            case 3:
                ((h) this.f15024e).a((MaxSignalProvider) this.f15022c, (MaxAdapterSignalCollectionParameters) this.f15025f, (Activity) this.f15021b, (r4) this.f15026g, (g4) this.f15023d);
                break;
            default:
                VungleWebClient.m247shouldOverrideUrlLoading$lambda6$lambda5$lambda4((WebViewAPI.MraidDelegate) this.f15022c, (String) this.f15023d, (w) this.f15024e, (Handler) this.f15025f, (VungleWebClient) this.f15026g, (WebView) this.f15021b);
                break;
        }
    }

    public /* synthetic */ j(h hVar, MaxSignalProvider maxSignalProvider, MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, r4 r4Var, g4 g4Var) {
        this.f15020a = 3;
        this.f15024e = hVar;
        this.f15022c = maxSignalProvider;
        this.f15025f = maxAdapterSignalCollectionParameters;
        this.f15021b = activity;
        this.f15026g = r4Var;
        this.f15023d = g4Var;
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i7) {
        this.f15020a = i7;
        this.f15022c = obj;
        this.f15023d = obj2;
        this.f15024e = obj3;
        this.f15025f = obj4;
        this.f15026g = obj5;
        this.f15021b = obj6;
    }
}
