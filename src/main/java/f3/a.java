package F3;

import A0.s;
import Aa.t;
import G0.m;
import G3.d;
import G3.e;
import H3.f;
import H3.i;
import H3.j;
import I2.b;
import Y1.h;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.example.shortsky.ad.model.AdInfoModel;
import com.formal.shortsky.R;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.kwai.network.sdk.KwaiAdSDK;
import com.kwai.network.sdk.api.KwaiAdLoaderManager;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.vungle.ads.Ad;
import com.vungle.ads.AdConfig;
import j8.C3711b;
import j8.C3712c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import l8.C3852b;
import l8.C3853c;
import mb.u;
import n3.C4015c;
import p8.c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2921c;

    public a(Activity activity, AdInfoModel ad, int i7) {
        this.f2921c = i7;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad, "ad");
        this.f3896a = activity;
        this.f3897b = ad;
    }

    @Override // I2.b
    public N3.b f() {
        switch (this.f2921c) {
            case 1:
                return new f();
            case 2:
            default:
                return super.f();
            case 3:
                return new t();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
    @Override // I2.b
    public final void h(M3.a aVar) {
        switch (this.f2921c) {
            case 0:
                Activity context = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context, "context");
                AdInfoModel adInfo = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo, "adInfo");
                PAGInterstitialAd.loadAd(adInfo.getCode(), new PAGInterstitialRequest(), new G3.b(aVar, adInfo, context, 0));
                break;
            case 1:
                Activity context2 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context2, "context");
                AdInfoModel adInfo2 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo2, "adInfo");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = adInfo2.getCode();
                AdRequest adRequestBuild = new AdRequest.Builder().build();
                Intrinsics.checkNotNullExpressionValue(adRequestBuild, "build(...)");
                InterstitialAd.load(context2.getApplicationContext(), (String) objectRef.element, adRequestBuild, new H3.b(aVar, adInfo2, context2, objectRef));
                break;
            case 2:
                Activity context3 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context3, "context");
                AdInfoModel adInfo3 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo3, "adInfo");
                KwaiAdLoaderManager kwaiAdLoaderManager = KwaiAdSDK.getKwaiAdLoaderManager();
                if (kwaiAdLoaderManager != null) {
                    com.facebook.applinks.a aVar2 = new com.facebook.applinks.a(9, adInfo3, aVar, context3);
                    G3.a aVar3 = new G3.a(aVar, adInfo3);
                    C3711b c3711b = new C3711b(aVar2);
                    c3711b.f33443b = aVar3;
                    c cVarBuildInterstitialAdLoader = kwaiAdLoaderManager.buildInterstitialAdLoader(c3711b);
                    Intrinsics.checkNotNullExpressionValue(cVarBuildInterstitialAdLoader, "buildInterstitialAdLoader(...)");
                    cVarBuildInterstitialAdLoader.loadAd(new C3712c(adInfo3.getCode()));
                } else {
                    aVar.q(null, "loaderManager is null");
                }
                break;
            case 3:
                Activity context4 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context4, "context");
                AdInfoModel adInfo4 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo4, "adInfo");
                MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(adInfo4.getCode());
                maxInterstitialAd.setRevenueListener(new J3.a(adInfo4, 0));
                maxInterstitialAd.setListener(new h(8, aVar, adInfo4, maxInterstitialAd, context4));
                maxInterstitialAd.loadAd();
                break;
            case 4:
                Activity context5 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context5, "context");
                AdInfoModel adInfo5 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo5, "adInfo");
                String code = adInfo5.getCode();
                if (!u.F(code, "@", false)) {
                    aVar.q(adInfo5, "mintegral adId is error =".concat(code));
                } else {
                    List listD0 = u.d0(code, new String[]{"@"}, 0, 6);
                    if (listD0.size() >= 2) {
                        MBNewInterstitialHandler mBNewInterstitialHandler = new MBNewInterstitialHandler(context5, (String) listD0.get(0), (String) listD0.get(1));
                        mBNewInterstitialHandler.setInterstitialVideoListener(new com.facebook.applinks.a(17, aVar, adInfo5, mBNewInterstitialHandler));
                        mBNewInterstitialHandler.load();
                    } else {
                        aVar.q(adInfo5, "mintegral adId is error =".concat(code));
                    }
                }
                break;
            default:
                Activity context6 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context6, "context");
                AdInfoModel adInfo6 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo6, "adInfo");
                com.vungle.ads.InterstitialAd interstitialAd = new com.vungle.ads.InterstitialAd(context6, adInfo6.getCode(), new AdConfig());
                interstitialAd.setAdListener(new L3.a(aVar, adInfo6, interstitialAd));
                Ad.DefaultImpls.load$default(interstitialAd, null, 1, null);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    @Override // I2.b
    public void i(final FrameLayout root, final s sVar) {
        switch (this.f2921c) {
            case 1:
                Intrinsics.checkNotNullParameter(root, "root");
                final i iVar = new i();
                final Activity context = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context, "context");
                final AdInfoModel adInfo = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo, "adInfo");
                Intrinsics.checkNotNullParameter(root, "root");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? code = adInfo.getCode();
                objectRef.element = code;
                AdLoader.Builder builder = new AdLoader.Builder(context, code);
                builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() { // from class: H3.g
                    @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
                    public final void onNativeAdLoaded(NativeAd nativeAd) {
                        int i7;
                        int i9;
                        Activity context2 = context;
                        Intrinsics.checkNotNullParameter(context2, "$context");
                        i this$0 = iVar;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        AdInfoModel adInfo2 = adInfo;
                        Intrinsics.checkNotNullParameter(adInfo2, "$adInfo");
                        ViewGroup root2 = root;
                        Intrinsics.checkNotNullParameter(root2, "$root");
                        Ref.ObjectRef adUnitID = objectRef;
                        Intrinsics.checkNotNullParameter(adUnitID, "$adUnitID");
                        Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
                        if (context2.isDestroyed() || context2.isFinishing() || context2.isChangingConfigurations()) {
                            nativeAd.destroy();
                            return;
                        }
                        NativeAd nativeAd2 = this$0.f3824a;
                        if (nativeAd2 != null) {
                            nativeAd2.destroy();
                        }
                        this$0.f3824a = nativeAd;
                        s sVar2 = sVar;
                        sVar2.v(adInfo2);
                        View viewInflate = LayoutInflater.from(context2).inflate(adInfo2.getLayoutId(), root2, false);
                        NativeAdView nativeAdView = (NativeAdView) viewInflate.findViewById(R.id.native_ad_view);
                        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ad_app_icon);
                        TextView textView = (TextView) viewInflate.findViewById(R.id.ad_headline);
                        TextView textView2 = (TextView) viewInflate.findViewById(R.id.ad_advertiser);
                        RatingBar ratingBar = (RatingBar) viewInflate.findViewById(R.id.ad_stars);
                        TextView textView3 = (TextView) viewInflate.findViewById(R.id.ad_body);
                        MediaView mediaView = (MediaView) viewInflate.findViewById(R.id.ad_media);
                        TextView textView4 = (TextView) viewInflate.findViewById(R.id.ad_price);
                        TextView textView5 = (TextView) viewInflate.findViewById(R.id.ad_store);
                        Button button = (Button) viewInflate.findViewById(R.id.ad_call_to_action);
                        nativeAdView.setIconView(imageView);
                        nativeAdView.setHeadlineView(textView);
                        nativeAdView.setAdvertiserView(textView2);
                        nativeAdView.setStarRatingView(ratingBar);
                        nativeAdView.setBodyView(textView3);
                        nativeAdView.setMediaView(mediaView);
                        nativeAdView.setStoreView(textView5);
                        nativeAdView.setPriceView(textView4);
                        nativeAdView.setCallToActionView(button);
                        textView.setText(nativeAd.getHeadline());
                        MediaContent mediaContent = nativeAd.getMediaContent();
                        if (mediaContent != null) {
                            mediaView.setMediaContent(mediaContent);
                        }
                        if (textView3 == null) {
                            i7 = 0;
                        } else if (nativeAd.getBody() == null) {
                            textView3.setVisibility(4);
                            i7 = 0;
                        } else {
                            i7 = 0;
                            textView3.setVisibility(0);
                            textView3.setText(nativeAd.getBody());
                        }
                        if (button != null) {
                            if (nativeAd.getCallToAction() == null) {
                                button.setVisibility(4);
                            } else {
                                button.setVisibility(i7);
                                button.setText(nativeAd.getCallToAction());
                            }
                        }
                        if (imageView == null) {
                            i9 = 0;
                        } else if (nativeAd.getIcon() == null) {
                            imageView.setVisibility(8);
                            i9 = 0;
                        } else {
                            NativeAd.Image icon = nativeAd.getIcon();
                            imageView.setImageDrawable(icon != null ? icon.getDrawable() : null);
                            i9 = 0;
                            imageView.setVisibility(0);
                        }
                        if (textView2 != null) {
                            if (nativeAd.getAdvertiser() == null) {
                                textView2.setVisibility(4);
                            } else {
                                textView2.setText(nativeAd.getAdvertiser());
                                textView2.setVisibility(i9);
                            }
                        }
                        if (textView4 != null) {
                            if (nativeAd.getPrice() == null) {
                                textView4.setVisibility(4);
                            } else {
                                textView4.setVisibility(i9);
                                textView4.setText(nativeAd.getPrice());
                            }
                        }
                        if (textView5 != null) {
                            if (nativeAd.getStore() == null) {
                                textView5.setVisibility(4);
                            } else {
                                textView5.setVisibility(i9);
                                textView5.setText(nativeAd.getStore());
                            }
                        }
                        if (ratingBar != null) {
                            if (nativeAd.getStarRating() == null) {
                                ratingBar.setVisibility(4);
                            } else {
                                Double starRating = nativeAd.getStarRating();
                                Intrinsics.checkNotNull(starRating);
                                ratingBar.setRating((float) starRating.doubleValue());
                                ratingBar.setVisibility(0);
                            }
                        }
                        nativeAdView.setNativeAd(nativeAd);
                        root2.removeAllViews();
                        root2.addView(nativeAdView);
                        sVar2.f(adInfo2);
                        nativeAd.setOnPaidEventListener(new m(3, adInfo2, nativeAd, adUnitID));
                    }
                });
                VideoOptions videoOptionsBuild = new VideoOptions.Builder().setStartMuted(true).build();
                Intrinsics.checkNotNullExpressionValue(videoOptionsBuild, "build(...)");
                NativeAdOptions nativeAdOptionsBuild = new NativeAdOptions.Builder().setVideoOptions(videoOptionsBuild).build();
                Intrinsics.checkNotNullExpressionValue(nativeAdOptionsBuild, "build(...)");
                builder.withNativeAdOptions(nativeAdOptionsBuild);
                AdLoader adLoaderBuild = builder.withAdListener(new H3.h(adInfo, sVar)).build();
                Intrinsics.checkNotNullExpressionValue(adLoaderBuild, "build(...)");
                adLoaderBuild.loadAd(new AdRequest.Builder().build());
                break;
            case 2:
            default:
                super.i(root, sVar);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(root, "root");
                J3.c cVar = new J3.c();
                Activity context2 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context2, "context");
                AdInfoModel adInfo2 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo2, "adInfo");
                Intrinsics.checkNotNullParameter(root, "root");
                MaxNativeAdViewBinder.Builder builder2 = new MaxNativeAdViewBinder.Builder(adInfo2.getLayoutId());
                builder2.setTitleTextViewId(R.id.title_text_view);
                builder2.setBodyTextViewId(R.id.body_text_view);
                builder2.setIconImageViewId(R.id.icon_image_view);
                builder2.setMediaContentViewGroupId(R.id.media_view_container);
                builder2.setOptionsContentViewGroupId(R.id.options_view);
                builder2.setCallToActionButtonId(R.id.cta_button);
                MaxNativeAdViewBinder maxNativeAdViewBinderBuild = builder2.build();
                Intrinsics.checkNotNullExpressionValue(maxNativeAdViewBinderBuild, "build(...)");
                cVar.f4338b = new MaxNativeAdView(maxNativeAdViewBinderBuild, context2);
                MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(adInfo2.getCode());
                cVar.f4337a = maxNativeAdLoader;
                maxNativeAdLoader.setPlacement(adInfo2.getPosition());
                MaxNativeAdLoader maxNativeAdLoader2 = cVar.f4337a;
                MaxNativeAdView maxNativeAdView = null;
                if (maxNativeAdLoader2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nativeAdLoader");
                    maxNativeAdLoader2 = null;
                }
                maxNativeAdLoader2.setRevenueListener(new J3.a(adInfo2, 3));
                MaxNativeAdLoader maxNativeAdLoader3 = cVar.f4337a;
                if (maxNativeAdLoader3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nativeAdLoader");
                    maxNativeAdLoader3 = null;
                }
                maxNativeAdLoader3.setNativeAdListener(new J3.b(sVar, adInfo2, cVar, root));
                try {
                    MaxNativeAdLoader maxNativeAdLoader4 = cVar.f4337a;
                    if (maxNativeAdLoader4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nativeAdLoader");
                        maxNativeAdLoader4 = null;
                    }
                    MaxNativeAdView maxNativeAdView2 = cVar.f4338b;
                    if (maxNativeAdView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nativeAdView");
                    } else {
                        maxNativeAdView = maxNativeAdView2;
                    }
                    maxNativeAdLoader4.loadAd(maxNativeAdView);
                } catch (ClassCastException e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    @Override // I2.b
    public final void j(J0.c cVar) {
        switch (this.f2921c) {
            case 0:
                Activity context = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context, "context");
                AdInfoModel adInfo = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo, "adInfo");
                PAGRewardedAd.loadAd(adInfo.getCode(), new PAGRewardedRequest(), new e(cVar, adInfo, context));
                break;
            case 1:
                Activity context2 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context2, "context");
                AdInfoModel adInfo2 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo2, "adInfo");
                AdRequest adRequestBuild = new AdRequest.Builder().build();
                Intrinsics.checkNotNullExpressionValue(adRequestBuild, "build(...)");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = adInfo2.getCode();
                RewardedAd.load(context2.getApplicationContext(), (String) objectRef.element, adRequestBuild, new j(cVar, adInfo2, context2, objectRef));
                break;
            case 2:
                Activity context3 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context3, "context");
                AdInfoModel adInfo3 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo3, "adInfo");
                KwaiAdLoaderManager kwaiAdLoaderManager = KwaiAdSDK.getKwaiAdLoaderManager();
                if (kwaiAdLoaderManager != null) {
                    com.facebook.applinks.a aVar = new com.facebook.applinks.a(11, adInfo3, cVar, context3);
                    d dVar = new d(cVar, adInfo3);
                    C3852b c3852b = new C3852b(aVar);
                    c3852b.f34161b = dVar;
                    c cVarBuildRewardAdLoader = kwaiAdLoaderManager.buildRewardAdLoader(c3852b);
                    Intrinsics.checkNotNullExpressionValue(cVarBuildRewardAdLoader, "buildRewardAdLoader(...)");
                    cVarBuildRewardAdLoader.loadAd(new C3853c(adInfo3.getCode()));
                } else {
                    cVar.q(null, "loaderManager is null");
                }
                break;
            case 3:
                Activity context4 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context4, "context");
                AdInfoModel adInfo4 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo4, "adInfo");
                MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(adInfo4.getCode());
                maxRewardedAd.setRevenueListener(new J3.a(adInfo4, 4));
                maxRewardedAd.setListener(new J3.d(cVar, adInfo4, context4, maxRewardedAd));
                maxRewardedAd.loadAd();
                break;
            case 4:
                Activity context5 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context5, "context");
                AdInfoModel adInfo5 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo5, "adInfo");
                String code = adInfo5.getCode();
                if (!u.F(code, "@", false)) {
                    cVar.q(adInfo5, "mintegral adId is error =".concat(code));
                } else {
                    List listD0 = u.d0(code, new String[]{"@"}, 0, 6);
                    if (listD0.size() >= 2) {
                        MBRewardVideoHandler mBRewardVideoHandler = new MBRewardVideoHandler(context5, (String) listD0.get(0), (String) listD0.get(1));
                        mBRewardVideoHandler.setRewardVideoListener(new com.facebook.applinks.a(18, cVar, adInfo5, mBRewardVideoHandler));
                        mBRewardVideoHandler.load();
                    } else {
                        cVar.q(adInfo5, "mintegral adId is error =".concat(code));
                    }
                }
                break;
            default:
                Activity context6 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context6, "context");
                AdInfoModel adInfo6 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo6, "adInfo");
                com.vungle.ads.RewardedAd rewardedAd = new com.vungle.ads.RewardedAd(context6, adInfo6.getCode(), new AdConfig());
                rewardedAd.setAdListener(new L3.b(cVar, adInfo6, rewardedAd));
                Ad.DefaultImpls.load$default(rewardedAd, null, 1, null);
                break;
        }
    }

    @Override // I2.b
    public void l(M3.a aVar) {
        switch (this.f2921c) {
            case 0:
                G3.c cVar = new G3.c();
                Activity context = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context, "context");
                AdInfoModel adInfo = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo, "adInfo");
                PAGInterstitialAd.loadAd(adInfo.getCode(), new PAGInterstitialRequest(), new G3.b(aVar, adInfo, cVar, 1));
                break;
            case 1:
                new H3.d().b((Activity) this.f3896a, (AdInfoModel) this.f3897b, aVar);
                break;
            case 2:
                I3.a aVar2 = new I3.a(0);
                Activity context2 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context2, "context");
                AdInfoModel adInfo2 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo2, "adInfo");
                KwaiAdLoaderManager kwaiAdLoaderManager = KwaiAdSDK.getKwaiAdLoaderManager();
                if (kwaiAdLoaderManager != null) {
                    com.facebook.applinks.a aVar3 = new com.facebook.applinks.a(10, adInfo2, aVar, aVar2);
                    C4015c c4015c = new C4015c(15, aVar2, adInfo2, false);
                    C3711b c3711b = new C3711b(aVar3);
                    c3711b.f33443b = c4015c;
                    c cVarBuildInterstitialAdLoader = kwaiAdLoaderManager.buildInterstitialAdLoader(c3711b);
                    Intrinsics.checkNotNullExpressionValue(cVarBuildInterstitialAdLoader, "buildInterstitialAdLoader(...)");
                    cVarBuildInterstitialAdLoader.loadAd(new C3712c(adInfo2.getCode()));
                } else {
                    aVar.q(null, "loaderManager is null");
                }
                break;
            case 3:
                I3.a aVar4 = new I3.a(1);
                Activity context3 = (Activity) this.f3896a;
                Intrinsics.checkNotNullParameter(context3, "context");
                AdInfoModel adInfo3 = (AdInfoModel) this.f3897b;
                Intrinsics.checkNotNullParameter(adInfo3, "adInfo");
                MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(adInfo3.getCode());
                aVar4.f3914d = maxInterstitialAd;
                maxInterstitialAd.setRevenueListener(new J3.a(adInfo3, 1));
                MaxInterstitialAd maxInterstitialAd2 = (MaxInterstitialAd) aVar4.f3914d;
                if (maxInterstitialAd2 != null) {
                    maxInterstitialAd2.setListener(new com.facebook.applinks.a(13, aVar, adInfo3, aVar4));
                }
                MaxInterstitialAd maxInterstitialAd3 = (MaxInterstitialAd) aVar4.f3914d;
                if (maxInterstitialAd3 != null) {
                    maxInterstitialAd3.loadAd();
                }
                break;
            default:
                super.l(aVar);
                break;
        }
    }
}
