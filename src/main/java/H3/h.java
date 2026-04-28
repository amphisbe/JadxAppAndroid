package H3;

import A0.s;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.zzf;
import com.google.android.gms.ads.formats.zzg;
import com.google.android.gms.ads.formats.zzi;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.internal.ads.zzbhk;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends AdListener implements zzi, zzg, zzf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3821a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3823c;

    public h(AbstractAdViewAdapter abstractAdViewAdapter, MediationNativeListener mediationNativeListener) {
        this.f3822b = abstractAdViewAdapter;
        this.f3823c = mediationNativeListener;
    }

    private final void a() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClicked() {
        switch (this.f3821a) {
            case 0:
                ((s) this.f3823c).w((AdInfoModel) this.f3822b);
                break;
            default:
                ((MediationNativeListener) this.f3823c).onAdClicked((AbstractAdViewAdapter) this.f3822b);
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        switch (this.f3821a) {
            case 0:
                ((s) this.f3823c).w((AdInfoModel) this.f3822b);
                break;
            default:
                ((MediationNativeListener) this.f3823c).onAdClosed((AbstractAdViewAdapter) this.f3822b);
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError adError) {
        switch (this.f3821a) {
            case 0:
                Intrinsics.checkNotNullParameter(adError, "adError");
                StringBuilder sbP = Z1.a.p(adError.getCode(), "code=", " msg=", adError.getMessage(), " - ");
                AdInfoModel adInfoModel = (AdInfoModel) this.f3822b;
                sbP.append(adInfoModel);
                String msg = sbP.toString();
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
                s sVar = (s) this.f3823c;
                StringBuilder sbP2 = Z1.a.p(adError.getCode(), "code=", " msg=", adError.getMessage(), " - ");
                sbP2.append(adInfoModel);
                sVar.q(adInfoModel, sbP2.toString());
                break;
            default:
                ((MediationNativeListener) this.f3823c).onAdFailedToLoad((AbstractAdViewAdapter) this.f3822b, adError);
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdImpression() {
        switch (this.f3821a) {
            case 1:
                ((MediationNativeListener) this.f3823c).onAdImpression((AbstractAdViewAdapter) this.f3822b);
                break;
            default:
                super.onAdImpression();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdLoaded() {
        switch (this.f3821a) {
            case 1:
                break;
            default:
                super.onAdLoaded();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdOpened() {
        switch (this.f3821a) {
            case 1:
                ((MediationNativeListener) this.f3823c).onAdOpened((AbstractAdViewAdapter) this.f3822b);
                break;
            default:
                super.onAdOpened();
                break;
        }
    }

    @Override // com.google.android.gms.ads.formats.zzi
    public void zza(UnifiedNativeAd unifiedNativeAd) {
        com.google.ads.mediation.a aVar = new com.google.ads.mediation.a();
        aVar.setHeadline(unifiedNativeAd.zzh());
        aVar.setImages(unifiedNativeAd.zzk());
        aVar.setBody(unifiedNativeAd.zzf());
        aVar.setIcon(unifiedNativeAd.zzb());
        aVar.setCallToAction(unifiedNativeAd.zzg());
        aVar.setAdvertiser(unifiedNativeAd.zze());
        aVar.setStarRating(unifiedNativeAd.zzc());
        aVar.setStore(unifiedNativeAd.zzj());
        aVar.setPrice(unifiedNativeAd.zzi());
        aVar.zzd(unifiedNativeAd.zzd());
        aVar.setOverrideImpressionRecording(true);
        aVar.setOverrideClickHandling(true);
        aVar.zze(unifiedNativeAd.zza());
        ((MediationNativeListener) this.f3823c).onAdLoaded((AbstractAdViewAdapter) this.f3822b, aVar);
    }

    @Override // com.google.android.gms.ads.formats.zzf
    public void zzb(zzbhk zzbhkVar, String str) {
        ((MediationNativeListener) this.f3823c).zze((AbstractAdViewAdapter) this.f3822b, zzbhkVar, str);
    }

    @Override // com.google.android.gms.ads.formats.zzg
    public void zzc(zzbhk zzbhkVar) {
        ((MediationNativeListener) this.f3823c).zzd((AbstractAdViewAdapter) this.f3822b, zzbhkVar);
    }

    public h(AdInfoModel adInfoModel, s sVar) {
        this.f3822b = adInfoModel;
        this.f3823c = sVar;
    }
}
