package k5;

import android.util.Log;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import j5.InterfaceC3706b;

/* JADX INFO: renamed from: k5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3768b implements InterfaceC3706b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33878d;

    public /* synthetic */ C3768b(int i7, String str, Object obj, String str2) {
        this.f33875a = i7;
        this.f33878d = obj;
        this.f33876b = str;
        this.f33877c = str2;
    }

    @Override // j5.InterfaceC3706b
    public final void a(AdError adError) {
        switch (this.f33875a) {
            case 0:
                Log.w(PangleMediationAdapter.TAG, adError.toString());
                ((C3769c) this.f33878d).f33880b.onFailure(adError);
                break;
            case 1:
                Log.w(PangleMediationAdapter.TAG, adError.toString());
                ((C3774h) this.f33878d).f33898b.onFailure(adError);
                break;
            case 2:
                Log.w(PangleMediationAdapter.TAG, adError.toString());
                ((k) this.f33878d).f33907b.onFailure(adError);
                break;
            default:
                Log.w(PangleMediationAdapter.TAG, adError.toString());
                ((m) this.f33878d).f33915b.onFailure(adError);
                break;
        }
    }

    @Override // j5.InterfaceC3706b
    public final void b() {
        switch (this.f33875a) {
            case 0:
                C3769c c3769c = (C3769c) this.f33878d;
                c3769c.f33882d.getClass();
                PAGAppOpenRequest pAGAppOpenRequest = new PAGAppOpenRequest();
                String str = this.f33876b;
                pAGAppOpenRequest.setAdString(str);
                C8.a.A(pAGAppOpenRequest, str, c3769c.f33879a);
                j5.e eVar = c3769c.f33881c;
                C3767a c3767a = new C3767a(this);
                eVar.getClass();
                PAGAppOpenAd.loadAd(this.f33877c, pAGAppOpenRequest, c3767a);
                break;
            case 1:
                C3774h c3774h = (C3774h) this.f33878d;
                c3774h.f33900d.getClass();
                PAGInterstitialRequest pAGInterstitialRequest = new PAGInterstitialRequest();
                String str2 = this.f33876b;
                pAGInterstitialRequest.setAdString(str2);
                C8.a.A(pAGInterstitialRequest, str2, c3774h.f33897a);
                j5.e eVar2 = c3774h.f33899c;
                C3773g c3773g = new C3773g(this);
                eVar2.getClass();
                PAGInterstitialAd.loadAd(this.f33877c, pAGInterstitialRequest, c3773g);
                break;
            case 2:
                k kVar = (k) this.f33878d;
                kVar.f33910e.getClass();
                PAGNativeRequest pAGNativeRequest = new PAGNativeRequest();
                String str3 = this.f33876b;
                pAGNativeRequest.setAdString(str3);
                C8.a.A(pAGNativeRequest, str3, kVar.f33906a);
                j5.e eVar3 = kVar.f33909d;
                C3775i c3775i = new C3775i(this);
                eVar3.getClass();
                PAGNativeAd.loadAd(this.f33877c, pAGNativeRequest, c3775i);
                break;
            default:
                m mVar = (m) this.f33878d;
                mVar.f33917d.getClass();
                PAGRewardedRequest pAGRewardedRequest = new PAGRewardedRequest();
                String str4 = this.f33876b;
                pAGRewardedRequest.setAdString(str4);
                C8.a.A(pAGRewardedRequest, str4, mVar.f33914a);
                j5.e eVar4 = mVar.f33916c;
                l lVar = new l(this);
                eVar4.getClass();
                PAGRewardedAd.loadAd(this.f33877c, pAGRewardedRequest, lVar);
                break;
        }
    }
}
