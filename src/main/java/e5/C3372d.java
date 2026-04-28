package e5;

import R0.G;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: e5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3372d implements AdListener, NativeAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f31454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NativeAdBase f31455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3373e f31456c;

    public C3372d(C3373e c3373e, Context context, NativeAdBase nativeAdBase) {
        this.f31456c = c3373e;
        this.f31455b = nativeAdBase;
        this.f31454a = new WeakReference(context);
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(Ad ad) {
        C3373e c3373e = this.f31456c;
        c3373e.f31460d.reportAdClicked();
        c3373e.f31460d.onAdOpened();
        c3373e.f31460d.onAdLeftApplication();
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(Ad ad) {
        C3373e c3373e = this.f31456c;
        NativeAdBase nativeAdBase = this.f31455b;
        MediationAdLoadCallback mediationAdLoadCallback = c3373e.f31458b;
        if (ad != nativeAdBase) {
            AdError adError = new AdError(106, "Ad Loaded is not a Native Ad.", FacebookMediationAdapter.ERROR_DOMAIN);
            Log.e(FacebookMediationAdapter.TAG, adError.getMessage());
            mediationAdLoadCallback.onFailure(adError);
            return;
        }
        Context context = (Context) this.f31454a.get();
        if (context == null) {
            AdError adError2 = new AdError(107, "Context is null.", FacebookMediationAdapter.ERROR_DOMAIN);
            Log.e(FacebookMediationAdapter.TAG, adError2.getMessage());
            mediationAdLoadCallback.onFailure(adError2);
            return;
        }
        NativeAdBase nativeAdBase2 = c3373e.f31459c;
        boolean z3 = false;
        boolean z7 = (nativeAdBase2.getAdHeadline() == null || nativeAdBase2.getAdBodyText() == null || nativeAdBase2.getAdIcon() == null || nativeAdBase2.getAdCallToAction() == null) ? false : true;
        if (!(nativeAdBase2 instanceof NativeBannerAd)) {
            if (z7 && nativeAdBase2.getAdCoverImage() != null && c3373e.f31461e != null) {
                z3 = true;
            }
            z7 = z3;
        }
        if (!z7) {
            AdError adError3 = new AdError(108, "Ad from Meta Audience Network doesn't have all required assets.", FacebookMediationAdapter.ERROR_DOMAIN);
            String str = FacebookMediationAdapter.TAG;
            Log.w(str, adError3.getMessage());
            Log.w(str, adError3.getMessage());
            mediationAdLoadCallback.onFailure(adError3);
            return;
        }
        c3373e.setHeadline(c3373e.f31459c.getAdHeadline());
        if (c3373e.f31459c.getAdCoverImage() != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C3371c(Uri.parse(c3373e.f31459c.getAdCoverImage().getUrl())));
            c3373e.setImages(arrayList);
        }
        c3373e.setBody(c3373e.f31459c.getAdBodyText());
        if (c3373e.f31459c.getPreloadedIconViewDrawable() != null) {
            Drawable preloadedIconViewDrawable = c3373e.f31459c.getPreloadedIconViewDrawable();
            C3371c c3371c = new C3371c();
            c3371c.f31452a = preloadedIconViewDrawable;
            c3373e.setIcon(c3371c);
        } else if (c3373e.f31459c.getAdIcon() == null) {
            c3373e.setIcon(new C3371c());
        } else {
            c3373e.setIcon(new C3371c(Uri.parse(c3373e.f31459c.getAdIcon().getUrl())));
        }
        c3373e.setCallToAction(c3373e.f31459c.getAdCallToAction());
        c3373e.setAdvertiser(c3373e.f31459c.getAdvertiserName());
        c3373e.f31461e.setListener(new G(c3373e, 14));
        c3373e.setHasVideoContent(true);
        c3373e.setMediaView(c3373e.f31461e);
        Bundle bundle = new Bundle();
        bundle.putCharSequence("id", c3373e.f31459c.getId());
        bundle.putCharSequence(FacebookMediationAdapter.KEY_SOCIAL_CONTEXT_ASSET, c3373e.f31459c.getAdSocialContext());
        c3373e.setExtras(bundle);
        c3373e.setAdChoicesContent(new AdOptionsView(context, c3373e.f31459c, null));
        c3373e.f31460d = (MediationNativeAdCallback) mediationAdLoadCallback.onSuccess(c3373e);
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(Ad ad, com.facebook.ads.AdError adError) {
        AdError adError2 = FacebookMediationAdapter.getAdError(adError);
        Log.w(FacebookMediationAdapter.TAG, adError2.getMessage());
        this.f31456c.f31458b.onFailure(adError2);
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(Ad ad) {
    }

    @Override // com.facebook.ads.NativeAdListener
    public final void onMediaDownloaded(Ad ad) {
        Log.d(FacebookMediationAdapter.TAG, "onMediaDownloaded");
    }
}
