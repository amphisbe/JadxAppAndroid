package g5;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.formats.NativeAd;

/* JADX INFO: renamed from: g5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3513b extends NativeAd.Image {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f32318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f32319b = 1.0d;

    public C3513b(Uri uri) {
        this.f32318a = uri;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final Drawable getDrawable() {
        return null;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final double getScale() {
        return this.f32319b;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final Uri getUri() {
        return this.f32318a;
    }
}
