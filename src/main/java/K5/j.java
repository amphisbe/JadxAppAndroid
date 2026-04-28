package k5;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.formats.NativeAd;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends NativeAd.Image {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f33904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f33905b = 1.0d;

    public j(Uri uri) {
        this.f33904a = uri;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final Drawable getDrawable() {
        return null;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final double getScale() {
        return this.f33905b;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final Uri getUri() {
        return this.f33904a;
    }
}
