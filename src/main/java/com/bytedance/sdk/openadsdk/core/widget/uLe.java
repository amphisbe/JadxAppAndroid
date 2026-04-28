package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import com.google.android.gms.internal.consent_sdk.a;

/* JADX INFO: loaded from: classes.dex */
public class uLe extends com.bytedance.sdk.openadsdk.core.ys.pc {
    private BitmapShader HFI;
    private int JXf;
    private final Paint ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Matrix f18611pc;
    private final RectF ys;

    public uLe(Context context) {
        this(context, null);
    }

    private Bitmap ZAy(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmapZAy;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28 && a.s(drawable)) {
            super.onDraw(canvas);
            return;
        }
        if (this.HFI == null && (bitmapZAy = ZAy(drawable)) != null) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.HFI = new BitmapShader(bitmapZAy, tileMode, tileMode);
            float fMax = (bitmapZAy.getWidth() == getWidth() && bitmapZAy.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / bitmapZAy.getWidth(), (getHeight() * 1.0f) / bitmapZAy.getHeight());
            this.f18611pc.setScale(fMax, fMax);
            this.HFI.setLocalMatrix(this.f18611pc);
        }
        BitmapShader bitmapShader = this.HFI;
        if (bitmapShader == null) {
            super.onDraw(canvas);
        } else {
            this.ZAy.setShader(bitmapShader);
            canvas.drawRoundRect(this.ys, this.ed, this.JXf, this.ZAy);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.ys.set(0.0f, 0.0f, i7, i9);
    }

    public void setXRound(int i7) {
        this.ed = i7;
        postInvalidate();
    }

    public void setYRound(int i7) {
        this.JXf = i7;
        postInvalidate();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        this.HFI = null;
    }

    public uLe(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public uLe(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.ed = 25;
        this.JXf = 25;
        this.ys = new RectF();
        Paint paint = new Paint();
        this.ZAy = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.f18611pc = new Matrix();
    }
}
