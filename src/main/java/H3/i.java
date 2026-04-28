package H3;

import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements N3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NativeAd f3824a;

    @Override // N3.c
    public final void destroy() {
        NativeAd nativeAd = this.f3824a;
        if (nativeAd != null) {
            nativeAd.destroy();
        }
        this.f3824a = null;
    }
}
