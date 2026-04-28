package g5;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.appevents.g;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeAdWithCodeListener;
import com.mbridge.msdk.widget.MBAdChoice;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends NativeAdWithCodeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MediationAdLoadCallback f32324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediationNativeAdCallback f32325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractC3514c f32326c;

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public final void onAdClick(Campaign campaign) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f32325b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
            this.f32325b.onAdLeftApplication();
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public final void onAdFramesLoaded(List list) {
    }

    @Override // com.mbridge.msdk.out.NativeAdWithCodeListener
    public final void onAdLoadErrorWithCode(int i7, String str) {
        AdError adErrorJ = g.j(i7, str);
        Log.w(MintegralMediationAdapter.TAG, adErrorJ.toString());
        this.f32324a.onFailure(adErrorJ);
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public final void onAdLoaded(List list, int i7) {
        MediationAdLoadCallback mediationAdLoadCallback = this.f32324a;
        if (list == null || list.size() == 0) {
            AdError adErrorH = g.h(104, "Mintegral SDK failed to return a native ad.");
            Log.w(MintegralMediationAdapter.TAG, adErrorH.toString());
            mediationAdLoadCallback.onFailure(adErrorH);
            return;
        }
        Campaign campaign = (Campaign) list.get(0);
        AbstractC3514c abstractC3514c = this.f32326c;
        abstractC3514c.f32320a = campaign;
        if (campaign.getAppName() != null) {
            abstractC3514c.setHeadline(abstractC3514c.f32320a.getAppName());
        }
        if (abstractC3514c.f32320a.getAppDesc() != null) {
            abstractC3514c.setBody(abstractC3514c.f32320a.getAppDesc());
        }
        if (abstractC3514c.f32320a.getAdCall() != null) {
            abstractC3514c.setCallToAction(abstractC3514c.f32320a.getAdCall());
        }
        abstractC3514c.setStarRating(Double.valueOf(abstractC3514c.f32320a.getRating()));
        if (!TextUtils.isEmpty(abstractC3514c.f32320a.getIconUrl())) {
            abstractC3514c.setIcon(new C3513b(Uri.parse(abstractC3514c.f32320a.getIconUrl())));
        }
        MediationNativeAdConfiguration mediationNativeAdConfiguration = abstractC3514c.f32321b;
        MBMediaView mBMediaView = new MBMediaView(mediationNativeAdConfiguration.getContext());
        mBMediaView.setVideoSoundOnOff(!mediationNativeAdConfiguration.getMediationExtras().getBoolean("mute_audio"));
        mBMediaView.setNativeAd(abstractC3514c.f32320a);
        abstractC3514c.setMediaView(mBMediaView);
        MBAdChoice mBAdChoice = new MBAdChoice(mediationNativeAdConfiguration.getContext());
        mBAdChoice.setCampaign(abstractC3514c.f32320a);
        abstractC3514c.setAdChoicesContent(mBAdChoice);
        abstractC3514c.setOverrideClickHandling(true);
        this.f32325b = (MediationNativeAdCallback) mediationAdLoadCallback.onSuccess(abstractC3514c);
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public final void onLoggingImpression(int i7) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f32325b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }
}
