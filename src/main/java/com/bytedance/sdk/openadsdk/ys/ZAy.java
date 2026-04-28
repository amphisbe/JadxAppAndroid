package com.bytedance.sdk.openadsdk.ys;

import android.text.TextUtils;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.component.JXf.ed;
import com.bytedance.sdk.openadsdk.component.reward.TH;
import com.bytedance.sdk.openadsdk.component.reward.ys;
import com.bytedance.sdk.openadsdk.core.CjQ.qQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.pOH;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy implements IADTypeLoaderFactory {
    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.ys.ZAy.2
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, final PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(str, pAGBannerRequest, pAGBannerAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(codeId, pAGBannerRequest);
                if (!TextUtils.isEmpty(pAGBannerRequest.getAdString())) {
                    codeId.withBid(pAGBannerRequest.getAdString());
                }
                final PAGBannerSize adSize = pAGBannerRequest.getAdSize();
                if (adSize != null) {
                    if (adSize.getType() == 3) {
                        codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getMaxHeight());
                    } else {
                        codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getHeight());
                    }
                    codeId.setBannerType(adSize.getType());
                }
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy zAy = new com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(pAGBannerAdLoadListener);
                com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(new CjQ("loadBannerExpressAd") { // from class: com.bytedance.sdk.openadsdk.ys.ZAy.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!uLe.pc().bzE() && pOH.uH()) {
                            zAy.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(zAy)) {
                            return;
                        }
                        PAGBannerSize pAGBannerSize = adSize;
                        if (pAGBannerSize != null && ((pAGBannerSize.getType() == 2 || adSize.getType() == 3) && TextUtils.isEmpty(pAGBannerRequest.getAdString()))) {
                            int iPc = DZJ.pc(uLe.ZAy());
                            int iQQ = DZJ.qQ(uLe.ZAy());
                            int height = adSize.getType() == 2 ? adSize.getHeight() : adSize.getMaxHeight();
                            if (adSize.getWidth() > iPc || adSize.getWidth() <= 0 || height > iQQ || height < 0) {
                                zAy.onError(-19, "The banner size invalid width=" + adSize.getWidth() + ",height=" + height);
                                return;
                            }
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            zAy.onError(-4, "adslot is null");
                        } else {
                            adSlot.setDurationSlotType(1);
                            qQ.ZAy(uLe.ZAy()).ZAy(adSlotBuild, 1, zAy);
                        }
                    }
                }, zAy, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.ys.ZAy.5
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(str, pAGInterstitialRequest, pAGInterstitialAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(str);
                com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(codeId, pAGInterstitialRequest);
                if (!TextUtils.isEmpty(pAGInterstitialRequest.getAdString())) {
                    codeId.withBid(pAGInterstitialRequest.getAdString());
                }
                final AdSlot adSlotBuild = codeId.build();
                final com.bytedance.sdk.openadsdk.ZAy.JXf.ZAy zAy = new com.bytedance.sdk.openadsdk.ZAy.JXf.ZAy(pAGInterstitialAdLoadListener);
                com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(new CjQ("loadInterstitialAd") { // from class: com.bytedance.sdk.openadsdk.ys.ZAy.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!uLe.pc().bzE() && pOH.uH()) {
                            zAy.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(zAy)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            zAy.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(8);
                            ys.ZAy(uLe.ZAy()).ZAy(adSlotBuild, new ed(zAy));
                        } catch (Throwable unused) {
                        }
                    }
                }, zAy, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.ys.ZAy.3
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(str, pAGNativeRequest, pAGNativeAdLoadListener)) {
                    return;
                }
                final com.bytedance.sdk.openadsdk.ZAy.ed.ys ysVar = new com.bytedance.sdk.openadsdk.ZAy.ed.ys(pAGNativeAdLoadListener);
                AdSlot.Builder builderWithBid = new AdSlot.Builder().setCodeId(str).withBid(pAGNativeRequest != null ? pAGNativeRequest.getAdString() : null);
                com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(builderWithBid, pAGNativeRequest);
                final AdSlot adSlotBuild = builderWithBid.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(new CjQ("loadFeedAd") { // from class: com.bytedance.sdk.openadsdk.ys.ZAy.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!uLe.pc().bzE() && pOH.uH()) {
                            ysVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(ysVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            ysVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(5);
                            com.bytedance.sdk.openadsdk.component.ed.ZAy.ZAy().ZAy(uLe.ZAy(), adSlotBuild, ysVar);
                        } catch (Throwable unused) {
                        }
                    }
                }, ysVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.ys.ZAy.1
            private int ed;

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(str, pAGAppOpenRequest, pAGAppOpenAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder();
                com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(builder, pAGAppOpenRequest);
                if (!TextUtils.isEmpty(pAGAppOpenRequest.getAdString())) {
                    builder.withBid(pAGAppOpenRequest.getAdString());
                }
                final AdSlot adSlotBuild = builder.setCodeId(str).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                this.ed = pAGAppOpenRequest.getTimeout();
                final com.bytedance.sdk.openadsdk.ZAy.pc.ZAy zAy = new com.bytedance.sdk.openadsdk.ZAy.pc.ZAy(pAGAppOpenAdLoadListener);
                com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(new CjQ("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.ys.ZAy.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!uLe.pc().bzE() && pOH.uH()) {
                                zAy.onError(-18, "Blind mode does not allow requesting ads");
                                return;
                            }
                            if (com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(zAy)) {
                                return;
                            }
                            AdSlot adSlot = adSlotBuild;
                            if (adSlot == null) {
                                zAy.onError(-4, "adslot is null");
                            } else {
                                adSlot.setDurationSlotType(3);
                                com.bytedance.sdk.openadsdk.component.qQ.ZAy(uLe.ZAy()).ZAy(adSlotBuild, zAy, AnonymousClass1.this.ed);
                            }
                        } catch (Throwable th) {
                            VN.ZAy("ADNFactory", "open component maybe not exist, please check", th);
                        }
                    }
                }, zAy, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.ys.ZAy.4
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(str, pAGRewardedRequest, pAGRewardedAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (!TextUtils.isEmpty(pAGRewardedRequest.getAdString())) {
                    codeId.withBid(pAGRewardedRequest.getAdString());
                }
                com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(codeId, pAGRewardedRequest);
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.ZAy.ys.ed edVar = new com.bytedance.sdk.openadsdk.ZAy.ys.ed(pAGRewardedAdLoadListener);
                com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(new CjQ("loadRewardVideoAd") { // from class: com.bytedance.sdk.openadsdk.ys.ZAy.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!uLe.pc().bzE() && pOH.uH()) {
                            edVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.ZAy.ZAy.ZAy(edVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            edVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(7);
                            TH.ZAy(uLe.ZAy()).ZAy(adSlotBuild, new com.bytedance.sdk.openadsdk.component.reward.qQ(edVar));
                        } catch (Throwable unused) {
                        }
                    }
                }, edVar, adSlotBuild);
            }
        };
    }
}
