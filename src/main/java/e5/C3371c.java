package e5;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.formats.NativeAd;

/* JADX INFO: renamed from: e5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3371c extends NativeAd.Image {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f31452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f31453b;

    public C3371c(Uri uri) {
        this.f31453b = uri;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final Drawable getDrawable() {
        return this.f31452a;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final double getScale() {
        return 1.0d;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final Uri getUri() {
        return this.f31453b;
    }
}
