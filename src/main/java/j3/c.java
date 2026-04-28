package J3;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements N3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaxNativeAdLoader f4337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaxNativeAdView f4338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaxAd f4339c;

    @Override // N3.c
    public final void destroy() {
        MaxNativeAdLoader maxNativeAdLoader = null;
        if (this.f4339c != null) {
            MaxNativeAdLoader maxNativeAdLoader2 = this.f4337a;
            if (maxNativeAdLoader2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nativeAdLoader");
                maxNativeAdLoader2 = null;
            }
            maxNativeAdLoader2.destroy(this.f4339c);
        }
        MaxNativeAdLoader maxNativeAdLoader3 = this.f4337a;
        if (maxNativeAdLoader3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeAdLoader");
        } else {
            maxNativeAdLoader = maxNativeAdLoader3;
        }
        maxNativeAdLoader.destroy();
    }
}
