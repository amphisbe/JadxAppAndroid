package k5;

import android.content.Context;
import android.util.Log;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import j5.InterfaceC3706b;
import y6.u0;

/* JADX INFO: renamed from: k5.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3771e implements InterfaceC3706b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f33886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3772f f33889d;

    public C3771e(C3772f c3772f, Context context, String str, String str2) {
        this.f33889d = c3772f;
        this.f33886a = context;
        this.f33887b = str;
        this.f33888c = str2;
    }

    @Override // j5.InterfaceC3706b
    public final void a(AdError adError) {
        Log.w(PangleMediationAdapter.TAG, adError.toString());
        this.f33889d.f33891b.onFailure(adError);
    }

    @Override // j5.InterfaceC3706b
    public final void b() {
        PAGBannerSize currentOrientationAnchoredAdaptiveBannerAdSize;
        C3772f c3772f = this.f33889d;
        AdSize adSize = c3772f.f33890a.getAdSize();
        Context context = this.f33886a;
        if (adSize != null) {
            int width = adSize.getWidth();
            currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.BANNER_W_320_H_50;
            if (width != currentOrientationAnchoredAdaptiveBannerAdSize.getWidth() || adSize.getHeight() != currentOrientationAnchoredAdaptiveBannerAdSize.getHeight()) {
                int width2 = adSize.getWidth();
                currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.BANNER_W_300_H_250;
                if (width2 != currentOrientationAnchoredAdaptiveBannerAdSize.getWidth() || adSize.getHeight() != currentOrientationAnchoredAdaptiveBannerAdSize.getHeight()) {
                    int width3 = adSize.getWidth();
                    currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.BANNER_W_728_H_90;
                    if (width3 != currentOrientationAnchoredAdaptiveBannerAdSize.getWidth() || adSize.getHeight() != currentOrientationAnchoredAdaptiveBannerAdSize.getHeight()) {
                        currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adSize.getWidth());
                        if (adSize.getWidth() != currentOrientationAnchoredAdaptiveBannerAdSize.getWidth() || adSize.getHeight() != currentOrientationAnchoredAdaptiveBannerAdSize.getHeight()) {
                            currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.getInlineAdaptiveBannerAdSize(adSize.getWidth(), adSize.getHeight());
                        }
                    }
                }
            }
        } else {
            currentOrientationAnchoredAdaptiveBannerAdSize = null;
        }
        if (currentOrientationAnchoredAdaptiveBannerAdSize == null) {
            AdError adErrorG = u0.g(102, "Failed to request banner ad from Pangle. Invalid banner size.");
            Log.w(PangleMediationAdapter.TAG, adErrorG.toString());
            c3772f.f33891b.onFailure(adErrorG);
            return;
        }
        c3772f.f33895f = new FrameLayout(context);
        c3772f.f33893d.getClass();
        PAGBannerRequest pAGBannerRequest = new PAGBannerRequest(currentOrientationAnchoredAdaptiveBannerAdSize);
        String str = this.f33887b;
        pAGBannerRequest.setAdString(str);
        C8.a.A(pAGBannerRequest, str, c3772f.f33890a);
        j5.e eVar = c3772f.f33892c;
        C3770d c3770d = new C3770d(this);
        eVar.getClass();
        PAGBannerAd.loadAd(this.f33888c, pAGBannerRequest, c3770d);
    }
}
