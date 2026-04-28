package com.unity3d.scar.adapter.common;

import android.content.Context;
import com.unity3d.services.ads.gmascar.handlers.ScarBannerAdHandler;
import com.unity3d.services.ads.gmascar.handlers.ScarInterstitialAdHandler;
import com.unity3d.services.ads.gmascar.handlers.ScarRewardedAdHandler;
import com.unity3d.services.banners.BannerView;

/* JADX INFO: loaded from: classes4.dex */
public interface e {
    void a(Context context, X8.c cVar, ScarInterstitialAdHandler scarInterstitialAdHandler);

    void b(Context context, BannerView bannerView, X8.c cVar, int i7, int i9, ScarBannerAdHandler scarBannerAdHandler);

    void c(Context context, X8.c cVar, ScarRewardedAdHandler scarRewardedAdHandler);
}
