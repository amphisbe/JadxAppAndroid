package com.bytedance.sdk.component.adexpress.HFI;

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
import android.widget.ImageView;
import com.google.android.gms.internal.consent_sdk.a;

/* JADX INFO: loaded from: classes.dex */
public class zJF extends ImageView {
    private int JXf;
    private Paint ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Matrix f18180pc;

    public zJF(Context context) {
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
        Drawable drawable = getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && a.s(drawable)) {
            super.onDraw(canvas);
            return;
        }
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        Bitmap bitmapZAy = ZAy(drawable);
        if (bitmapZAy == null) {
            super.onDraw(canvas);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        BitmapShader bitmapShader = new BitmapShader(bitmapZAy, tileMode, tileMode);
        float fMax = (bitmapZAy.getWidth() == getWidth() && bitmapZAy.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / bitmapZAy.getWidth(), (getHeight() * 1.0f) / bitmapZAy.getHeight());
        this.f18180pc.setScale(fMax, fMax);
        bitmapShader.setLocalMatrix(this.f18180pc);
        this.ZAy.setShader(bitmapShader);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.ed, this.JXf, this.ZAy);
    }

    public void setXRound(int i7) {
        this.ed = i7;
        postInvalidate();
    }

    public void setYRound(int i7) {
        this.JXf = i7;
        postInvalidate();
    }

    public zJF(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public zJF(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.ed = 25;
        this.JXf = 25;
        Paint paint = new Paint();
        this.ZAy = paint;
        paint.setAntiAlias(true);
        this.ZAy.setFilterBitmap(true);
        this.f18180pc = new Matrix();
    }
}
