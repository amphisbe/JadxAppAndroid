package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.sdk.openadsdk.core.ys.pc {
    private int ZAy;
    private int ed;

    public ZAy(Context context) {
        super(context);
        this.ZAy = 0;
        this.ed = 0;
    }

    private boolean ZAy() {
        return getDrawable() == null || getWidth() == 0 || getHeight() == 0;
    }

    private boolean ed() {
        if (getDrawable().getClass() != NinePatchDrawable.class) {
            return (getDrawable() instanceof BitmapDrawable) && ((BitmapDrawable) getDrawable()).getBitmap() == null;
        }
        return true;
    }

    private Paint getPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        return paint;
    }

    private int getRadius() {
        if (this.ZAy == 0) {
            this.ZAy = getWidth();
        }
        if (this.ed == 0) {
            this.ed = getHeight();
        }
        int i7 = this.ZAy;
        int i9 = this.ed;
        if (i7 >= i9) {
            i7 = i9;
        }
        return i7 / 2;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmapCopy;
        Bitmap bitmapZAy;
        if (ZAy()) {
            return;
        }
        measure(0, 0);
        if (ed()) {
            return;
        }
        try {
            bitmapCopy = ((BitmapDrawable) getDrawable()).getBitmap().copy(Bitmap.Config.ARGB_8888, true);
        } catch (Throwable unused) {
            bitmapCopy = null;
        }
        if (bitmapCopy == null) {
            super.onDraw(canvas);
            return;
        }
        try {
            bitmapZAy = ZAy(bitmapCopy, getRadius());
        } catch (Throwable unused2) {
            bitmapZAy = null;
        }
        if (bitmapZAy == null) {
            super.onDraw(canvas);
        } else {
            canvas.drawBitmap(bitmapZAy, (this.ZAy / 2) - r2, (this.ed / 2) - r2, (Paint) null);
        }
    }

    private Bitmap ZAy(Bitmap bitmap, int i7) {
        int i9 = i7 * 2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = height > width ? Bitmap.createBitmap(bitmap, 0, (height - width) / 2, width, width) : height < width ? Bitmap.createBitmap(bitmap, (width - height) / 2, 0, height, height) : null;
        if (bitmapCreateBitmap != null) {
            bitmap = bitmapCreateBitmap;
        }
        if (bitmap.getWidth() != i9 || bitmap.getHeight() != i9) {
            bitmap = Bitmap.createScaledBitmap(bitmap, i9, i9, true);
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = getPaint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap2;
    }
}
