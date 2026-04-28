package F0;

import L0.C0546s;
import L0.C0549v;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.B0;
import androidx.fragment.app.C0759f;
import androidx.fragment.app.C0779q;
import androidx.fragment.app.D0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.I0;
import androidx.fragment.app.w0;
import b4.l3;
import com.applovin.impl.AbstractC1085b;
import com.applovin.impl.C1116q0;
import com.applovin.impl.C1123u0;
import com.applovin.impl.EnumC1097h;
import com.applovin.impl.a1;
import com.applovin.impl.d5;
import com.applovin.impl.g4;
import com.applovin.impl.l2;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.q4;
import com.applovin.impl.r1;
import com.applovin.impl.r4;
import com.applovin.impl.s3;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.x6;
import com.applovin.impl.y1;
import com.applovin.impl.y7;
import com.applovin.impl.z1;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinPostbackListener;
import com.example.shortsky.model.TopTabModel;
import com.facebook.login.C3018c;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.operation.load.LoadOperationState;
import com.unity3d.services.core.webview.WebView;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import y0.C4655q;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2636d;

    public /* synthetic */ F(int i7, Object obj, Object obj2, Object obj3) {
        this.f2633a = i7;
        this.f2634b = obj;
        this.f2635c = obj2;
        this.f2636d = obj3;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [L0.A, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Object obj = this.f2634b;
        Object obj2 = this.f2636d;
        ?? r52 = this.f2635c;
        switch (this.f2633a) {
            case 0:
                G g10 = (G) obj;
                g10.getClass();
                g10.f2639c.updateMediaPeriodQueueInfo(((h6.H) r52).f(), (C0549v) obj2);
                break;
            case 1:
                H0.l lVar = (H0.l) obj;
                lVar.getClass();
                int i7 = A0.A.f7a;
                V v10 = lVar.f3628b.f2706a;
                v10.getClass();
                v10.f2714g.onAudioInputFormatChanged((C4655q) r52, (C0460g) obj2);
                break;
            case 2:
                I0.d dVar = (I0.d) obj;
                r52.onDownstreamFormatChanged(dVar.f3883a, dVar.f3884b, (C0546s) obj2);
                break;
            case 3:
                H0.l lVar2 = (H0.l) obj;
                lVar2.getClass();
                int i9 = A0.A.f7a;
                V v11 = lVar2.f3628b.f2706a;
                v11.getClass();
                v11.f2714g.onVideoInputFormatChanged((C4655q) r52, (C0460g) obj2);
                break;
            case 4:
                MagicIndicator this_createTopIndicator2 = (MagicIndicator) obj;
                Intrinsics.checkNotNullParameter(this_createTopIndicator2, "$this_createTopIndicator2");
                TopTabModel tab = (TopTabModel) obj2;
                Intrinsics.checkNotNullParameter(tab, "$tab");
                ViewParent parent = this_createTopIndicator2.getParent();
                ViewGroup endView = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                l3 l3Var = (l3) r52;
                if (endView != null) {
                    TextView tagTv = l3Var.f11401s;
                    Intrinsics.checkNotNullExpressionValue(tagTv, "tagTv");
                    Intrinsics.checkNotNullParameter(tagTv, "<this>");
                    Intrinsics.checkNotNullParameter(endView, "endView");
                    ViewParent parent2 = tagTv.getParent();
                    while (parent2 instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) parent2;
                        viewGroup.setClipChildren(false);
                        viewGroup.setClipToPadding(false);
                        if (!Intrinsics.areEqual(parent2, endView)) {
                            parent2 = viewGroup.getParent();
                        }
                    }
                }
                TextView tagTv2 = l3Var.f11401s;
                Intrinsics.checkNotNullExpressionValue(tagTv2, "tagTv");
                tagTv2.setMinWidth(AbstractC4667b.p(10) + com.facebook.appevents.n.o(tagTv2, tab.getTag()));
                break;
            case 5:
                ViewGroup container = (ViewGroup) obj;
                Intrinsics.checkNotNullParameter(container, "$container");
                C0759f this$0 = (C0759f) obj2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                container.endViewTransition((View) r52);
                this$0.f10018c.f10081a.c(this$0);
                break;
            case 6:
                C0779q this$02 = (C0779q) obj2;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Fragment inFragment = ((I0) obj).f9932c;
                Fragment outFragment = ((I0) r52).f9932c;
                boolean z3 = this$02.f10126o;
                r.e sharedElements = this$02.f10125n;
                B0 b02 = w0.f10177a;
                Intrinsics.checkNotNullParameter(inFragment, "inFragment");
                Intrinsics.checkNotNullParameter(outFragment, "outFragment");
                Intrinsics.checkNotNullParameter(sharedElements, "sharedElements");
                if (!z3) {
                    inFragment.getEnterTransitionCallback();
                } else {
                    outFragment.getEnterTransitionCallback();
                }
                break;
            case 7:
                D0 impl = (D0) obj;
                Intrinsics.checkNotNullParameter(impl, "$impl");
                Rect lastInEpicenterRect = (Rect) obj2;
                Intrinsics.checkNotNullParameter(lastInEpicenterRect, "$lastInEpicenterRect");
                D0.j(lastInEpicenterRect, (View) r52);
                break;
            case 8:
                ((a1) obj).a((com.applovin.impl.sdk.ad.b) r52, (o.r) obj2);
                break;
            case 9:
                ((a1) obj).a((List) r52, (o.r) obj2);
                break;
            case 10:
                ((com.applovin.impl.adview.a) obj).a((String) r52, (String) obj2);
                break;
            case 11:
                ((d5) obj).b((r4) r52, (q4.a) obj2);
                break;
            case 12:
                ((g4) obj).b((Executor) r52, (g4.b) obj2);
                break;
            case 13:
                l2.a((MaxAdReviewListener) obj, (String) r52, (MaxAd) obj2);
                break;
            case 14:
                ((MaxAdViewImpl) obj).a((a.InterfaceC0025a) r52, (EnumC1097h) obj2);
                break;
            case 15:
                ((MaxFullscreenAdImpl.b) obj).a((String) r52, (MaxError) obj2);
                break;
            case 16:
                ((r1) obj).a((AbstractC1085b) r52, (g4) obj2);
                break;
            case 17:
                ((s3) obj).a((String) r52, (Runnable) obj2);
                break;
            case 18:
                ((s3) obj).a((View) r52, (List) obj2);
                break;
            case 19:
                ((com.applovin.impl.sdk.network.b) obj).b((com.applovin.impl.sdk.network.d) r52, (AppLovinPostbackListener) obj2);
                break;
            case 20:
                ImageViewUtils.a((com.applovin.impl.sdk.k) obj, (Bitmap) r52, (ImageView) obj2);
                break;
            case 21:
                ((C1123u0) obj).a((C1116q0) r52, (Activity) obj2);
                break;
            case 22:
                x6.a((com.applovin.impl.sdk.k) obj, (String) r52, (com.applovin.impl.sdk.ad.b) obj2);
                break;
            case 23:
                ((y7) obj).b((com.applovin.impl.sdk.network.e) r52, (AppLovinPostbackListener) obj2);
                break;
            case 24:
                ((z1) obj).b((y1) r52, (List) obj2);
                break;
            case 25:
                C3018c this$03 = (C3018c) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                com.facebook.login.r request = (com.facebook.login.r) r52;
                Intrinsics.checkNotNullParameter(request, "$request");
                Bundle values = (Bundle) obj2;
                Intrinsics.checkNotNullParameter(values, "$values");
                try {
                    this$03.i(request, values);
                    this$03.A(request, values, null);
                } catch (com.facebook.p e2) {
                    this$03.A(request, null, e2);
                    return;
                }
                break;
            case 26:
                com.facebook.login.E this$04 = (com.facebook.login.E) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                com.facebook.login.r request2 = (com.facebook.login.r) r52;
                Intrinsics.checkNotNullParameter(request2, "$request");
                Bundle extras = (Bundle) obj2;
                Intrinsics.checkNotNullParameter(extras, "$extras");
                try {
                    this$04.i(request2, extras);
                    this$04.z(request2, extras);
                } catch (com.facebook.x e10) {
                    com.facebook.t tVar = e10.f19969a;
                    this$04.y(request2, tVar.f19945d, tVar.a(), String.valueOf(tVar.f19943b));
                    return;
                } catch (com.facebook.p e11) {
                    this$04.y(request2, null, e11.getMessage(), null);
                    return;
                }
                break;
            case 27:
                ((LoadOperationState) obj).lambda$onUnityAdsFailedToLoad$0((UnityAds.UnityAdsLoadError) r52, (String) obj2);
                break;
            case 28:
                ((IUnityAdsInitializationListener) obj).onInitializationFailed((UnityAds.UnityAdsInitializationError) r52, (String) obj2);
                break;
            default:
                WebView.evaluateJavascript$lambda$1((WebView) obj, (String) r52, (ValueCallback) obj2);
                break;
        }
    }
}
