package B;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public final class E extends L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IconCompat f344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f345d;

    @Override // B.L
    public final void v0(Y1.h hVar) {
        Bitmap bitmap;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle((Notification.Builder) hVar.f8619c).setBigContentTitle(null);
        IconCompat iconCompat = this.f343b;
        Context context = (Context) hVar.f8618b;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                D.a(bigContentTitle, F.c.g(iconCompat, context));
            } else {
                int iD = iconCompat.f9683a;
                if (iD == -1) {
                    iD = F.c.d(iconCompat.f9684b);
                }
                if (iD == 1) {
                    IconCompat iconCompat2 = this.f343b;
                    int i7 = iconCompat2.f9683a;
                    if (i7 == -1) {
                        Object obj = iconCompat2.f9684b;
                        bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
                    } else if (i7 == 1) {
                        bitmap = (Bitmap) iconCompat2.f9684b;
                    } else {
                        if (i7 != 5) {
                            throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                        }
                        Bitmap bitmap2 = (Bitmap) iconCompat2.f9684b;
                        int iMin = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.6666667f);
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        Paint paint = new Paint(3);
                        float f5 = iMin;
                        float f10 = 0.5f * f5;
                        float f11 = 0.9166667f * f10;
                        float f12 = 0.010416667f * f5;
                        paint.setColor(0);
                        paint.setShadowLayer(f12, 0.0f, f5 * 0.020833334f, 1023410176);
                        canvas.drawCircle(f10, f10, f11, paint);
                        paint.setShadowLayer(f12, 0.0f, 0.0f, 503316480);
                        canvas.drawCircle(f10, f10, f11, paint);
                        paint.clearShadowLayer();
                        paint.setColor(-16777216);
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                        Matrix matrix = new Matrix();
                        matrix.setTranslate((-(bitmap2.getWidth() - iMin)) / 2.0f, (-(bitmap2.getHeight() - iMin)) / 2.0f);
                        bitmapShader.setLocalMatrix(matrix);
                        paint.setShader(bitmapShader);
                        canvas.drawCircle(f10, f10, f11, paint);
                        canvas.setBitmap(null);
                        bitmap = bitmapCreateBitmap;
                    }
                    bigContentTitle = bigContentTitle.bigPicture(bitmap);
                }
            }
        }
        if (this.f345d) {
            IconCompat iconCompat3 = this.f344c;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                C.a(bigContentTitle, F.c.g(iconCompat3, context));
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            D.c(bigContentTitle, false);
            D.b(bigContentTitle, null);
        }
    }

    @Override // B.L
    public final String w0() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
