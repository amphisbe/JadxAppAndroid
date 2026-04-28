package com.kwai.network.a;

import android.animation.ValueAnimator;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import com.kwai.network.sdk.api.KwaiInitCallback;
import com.litao.slider.widget.TipViewContainer;
import com.ss.ttvideoengine.TTVideoEngineMonitor;
import com.ss.ttvideoengine.TTVideoEnginePool;
import com.ss.ttvideoengine.log.ContentDataReporter;
import com.ss.ttvideoengine.log.VideoEventLoggerV2;
import com.ss.ttvideoengine.preRender.PreRenderController;
import com.ss.ttvideoengine.preRender.TimerDefault;
import com.ss.ttvideoengine.strategy.utils.BufferCheckUtil;
import com.ss.ttvideoengine.utils.DisplayMode;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.services.ads.gmascar.managers.BiddingBaseManager;
import com.unity3d.services.ads.operation.show.ShowOperationState;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.view.ScarBannerContainer;
import com.vungle.ads.internal.VungleInitializer;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.omsdk.OMInjector;
import com.vungle.ads.internal.session.UnclosedAdDetector;
import d.ViewTreeObserverOnDrawListenerC3292m;
import d6.C3319d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21680b;

    public /* synthetic */ B(Object obj, int i7) {
        this.f21679a = i7;
        this.f21680b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21679a) {
            case 0:
                ((ll) this.f21680b).f();
                break;
            case 1:
                ((KwaiInitCallback) this.f21680b).onSuccess();
                break;
            case 2:
                ((ro) this.f21680b).d();
                break;
            case 3:
                xo.b((AllianceSwitchModel) this.f21680b);
                break;
            case 4:
                ((xo) this.f21680b).b();
                break;
            case 5:
                y7.a((Throwable) this.f21680b);
                break;
            case 6:
                ((yl) this.f21680b).d();
                break;
            case 7:
                TipViewContainer.showRunnable$lambda$0((TipViewContainer) this.f21680b);
                break;
            case 8:
                ((TTVideoEngineMonitor) this.f21680b).crosstalkCheck();
                break;
            case 9:
                ((TTVideoEnginePool) this.f21680b).doReleaseCoreEnginesAndCodecAsync();
                break;
            case 10:
                ((ContentDataReporter) this.f21680b).lambda$readRequestUrlFromAsserts$0();
                break;
            case 11:
                ((VideoEventLoggerV2) this.f21680b).lambda$saveEvent$0();
                break;
            case 12:
                ((PreRenderController) this.f21680b).lambda$callbackPreRenderStart$0();
                break;
            case 13:
                ((TimerDefault) this.f21680b).run();
                break;
            case 14:
                ((BufferCheckUtil) this.f21680b).checkBuffer();
                break;
            case 15:
                ((DisplayMode) this.f21680b).applyDisplayMode();
                break;
            case 16:
                ((IUnityAdsTokenListener) this.f21680b).onUnityAdsTokenReady(null);
                break;
            case 17:
                ((BiddingBaseManager) this.f21680b).lambda$fetchSignals$1();
                break;
            case 18:
                ((ShowOperationState) this.f21680b).lambda$onUnityAdsShowClick$1();
                break;
            case 19:
                ((BannerView) this.f21680b).lambda$addScarContainer$0();
                break;
            case 20:
                ScarBannerContainer.lambda$destroy$0((ScarBannerContainer) this.f21680b);
                break;
            case 21:
                VungleInitializer.m184init$lambda3((VungleInitializer) this.f21680b);
                break;
            case 22:
                BaseAdLoader.m203loadAd$lambda0((BaseAdLoader) this.f21680b);
                break;
            case 23:
                OMInjector.m216init$lambda2((OMInjector) this.f21680b);
                break;
            case 24:
                UnclosedAdDetector.m233retrieveUnclosedAd$lambda3((UnclosedAdDetector) this.f21680b);
                break;
            case 25:
                ((ValueAnimator) this.f21680b).start();
                break;
            case 26:
                ViewTreeObserverOnDrawListenerC3292m this$0 = (ViewTreeObserverOnDrawListenerC3292m) this.f21680b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Runnable runnable = this$0.f30911b;
                if (runnable != null) {
                    Intrinsics.checkNotNull(runnable);
                    runnable.run();
                    this$0.f30911b = null;
                }
                break;
            case 27:
                d.q.a((d.q) this.f21680b);
                break;
            case 28:
                ((C3319d) this.f21680b).t(true);
                break;
            default:
                d6.i iVar = (d6.i) this.f21680b;
                boolean zIsPopupShowing = iVar.f31065h.isPopupShowing();
                iVar.t(zIsPopupShowing);
                iVar.f31068m = zIsPopupShowing;
                break;
        }
    }
}
