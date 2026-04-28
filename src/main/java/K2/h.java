package K2;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC0513d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f4640b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(B2.e.f471a);

    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f4640b);
    }

    @Override // K2.AbstractC0513d
    public final Bitmap c(E2.a aVar, Bitmap bitmap, int i7, int i9) {
        Paint paint = z.f4681a;
        if (bitmap.getWidth() > i7 || bitmap.getHeight() > i9) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return z.b(aVar, bitmap, i7, i9);
        }
        if (!Log.isLoggable("TransformationUtils", 2)) {
            return bitmap;
        }
        Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        return bitmap;
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        return obj instanceof h;
    }

    @Override // B2.e
    public final int hashCode() {
        return -670243078;
    }
}
