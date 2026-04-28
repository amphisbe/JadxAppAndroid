package K2;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class u extends AbstractC0513d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f4665b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(B2.e.f471a);

    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f4665b);
    }

    @Override // K2.AbstractC0513d
    public final Bitmap c(E2.a aVar, Bitmap bitmap, int i7, int i9) {
        return z.b(aVar, bitmap, i7, i9);
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        return obj instanceof u;
    }

    @Override // B2.e
    public final int hashCode() {
        return 1572326941;
    }
}
