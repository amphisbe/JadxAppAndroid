package s2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import kotlin.jvm.internal.Intrinsics;
import q2.C4249f;

/* JADX INFO: renamed from: s2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4407a implements InterfaceC4409c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37234a = C4407a.class.getName();

    @Override // s2.InterfaceC4409c
    public final Bitmap a(Bitmap bitmap, C4249f c4249f) {
        Paint paint = new Paint(3);
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        float f5 = iMin / 2.0f;
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawCircle(f5, f5, f5, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, f5 - (bitmap.getWidth() / 2.0f), f5 - (bitmap.getHeight() / 2.0f), paint);
        return bitmapCreateBitmap;
    }

    @Override // s2.InterfaceC4409c
    public final String b() {
        return this.f37234a;
    }

    public final boolean equals(Object obj) {
        return obj instanceof C4407a;
    }

    public final int hashCode() {
        return C4407a.class.hashCode();
    }
}
