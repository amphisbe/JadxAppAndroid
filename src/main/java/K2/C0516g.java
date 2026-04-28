package K2;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;

/* JADX INFO: renamed from: K2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0516g extends AbstractC0513d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f4639b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(B2.e.f471a);

    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f4639b);
    }

    @Override // K2.AbstractC0513d
    public final Bitmap c(E2.a aVar, Bitmap bitmap, int i7, int i9) {
        float width;
        float height;
        Paint paint = z.f4681a;
        if (bitmap.getWidth() == i7 && bitmap.getHeight() == i9) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i9 > bitmap.getHeight() * i7) {
            width = i9 / bitmap.getHeight();
            width2 = (i7 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i7 / bitmap.getWidth();
            height = (i9 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapE = aVar.e(i7, i9, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapE.setHasAlpha(bitmap.hasAlpha());
        z.a(bitmap, bitmapE, matrix);
        return bitmapE;
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        return obj instanceof C0516g;
    }

    @Override // B2.e
    public final int hashCode() {
        return -599754482;
    }
}
