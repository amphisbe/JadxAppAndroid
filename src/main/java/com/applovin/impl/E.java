package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.hardware.SensorEventListener;
import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.b2;
import com.applovin.impl.g4;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.q3;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinPostbackListener;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13391c;

    public /* synthetic */ E(int i7, Object obj, Object obj2) {
        this.f13389a = i7;
        this.f13390b = obj;
        this.f13391c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13389a) {
            case 0:
                ((b2.b) this.f13390b).a((AppLovinAd) this.f13391c);
                break;
            case 1:
                q3.b.a((q3.c) this.f13390b, (q3.d) this.f13391c);
                break;
            case 2:
                ((ScheduledThreadPoolExecutor) this.f13390b).execute((r5.d) this.f13391c);
                break;
            case 3:
                a7.a((Context) this.f13390b, (String) this.f13391c);
                break;
            case 4:
                ((C1086b0) this.f13390b).a((SensorEventListener) this.f13391c);
                break;
            case 5:
                ((c3) this.f13390b).a((Context) this.f13391c);
                break;
            case 6:
                ((C1090d0) this.f13390b).a((View) this.f13391c);
                break;
            case 7:
                ((g4) this.f13390b).a((g4.b) this.f13391c);
                break;
            case 8:
                ((h2) this.f13390b).a((AppLovinAd) this.f13391c);
                break;
            case 9:
                ((h2) this.f13390b).a((com.applovin.impl.sdk.ad.b) this.f13391c);
                break;
            case 10:
                ((h2) this.f13390b).a((Context) this.f13391c);
                break;
            case 11:
                l2.b((AppLovinPostbackListener) this.f13390b, (String) this.f13391c);
                break;
            case 12:
                l2.a((AppLovinNativeAdLoadListener) this.f13390b, (AppLovinError) this.f13391c);
                break;
            case 13:
                l2.b((AppLovinAdClickListener) this.f13390b, (AppLovinAd) this.f13391c);
                break;
            case 14:
                l2.b((AppLovinAdVideoPlaybackListener) this.f13390b, (AppLovinAd) this.f13391c);
                break;
            case 15:
                l2.b((AppLovinAdDisplayListener) this.f13390b, (String) this.f13391c);
                break;
            case 16:
                l2.a((AppLovinNativeAdEventListener) this.f13390b, (AppLovinNativeAd) this.f13391c);
                break;
            case 17:
                ((C1114p0) this.f13390b).a((Activity) this.f13391c);
                break;
            case 18:
                ((s3) this.f13390b).a((String) this.f13391c);
                break;
            case 19:
                ((s3) this.f13390b).b((WebView) this.f13391c);
                break;
            case 20:
                ((t5) this.f13390b).b((MaxErrorImpl) this.f13391c);
                break;
            case 21:
                ((t7) this.f13390b).a((WeakReference) this.f13391c);
                break;
            case 22:
                ((v1) this.f13390b).h((String) this.f13391c);
                break;
            case 23:
                ((y4) this.f13390b).a((a3) this.f13391c);
                break;
            case 24:
                ((y7) this.f13390b).c((String) this.f13391c);
                break;
            default:
                ((y7) this.f13390b).b((WebView) this.f13391c);
                break;
        }
    }
}
