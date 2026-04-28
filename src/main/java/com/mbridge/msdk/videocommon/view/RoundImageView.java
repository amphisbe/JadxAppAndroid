package com.mbridge.msdk.videocommon.view;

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
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.widget.MBImageView;

/* JADX INFO: loaded from: classes3.dex */
public class RoundImageView extends MBImageView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f30513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Matrix f30515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BitmapShader f30516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30517i;
    private RectF j;

    public RoundImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f30515g = new Matrix();
        Paint paint = new Paint();
        this.f30513e = paint;
        paint.setAntiAlias(true);
        this.f30512d = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f30511c = 1;
    }

    private Bitmap a(Drawable drawable) {
        try {
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            p0.b("View", th.getMessage());
            return null;
        }
    }

    private void b() {
        Bitmap bitmapA;
        try {
            Drawable drawable = getDrawable();
            if (drawable == null || (bitmapA = a(drawable)) == null || bitmapA.isRecycled()) {
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f30516h = new BitmapShader(bitmapA, tileMode, tileMode);
            int i7 = this.f30511c;
            float fMax = 1.0f;
            if (i7 == 0) {
                fMax = (this.f30517i * 1.0f) / Math.min(bitmapA.getWidth(), bitmapA.getHeight());
            } else if (i7 == 1) {
                fMax = Math.max((getWidth() * 1.0f) / bitmapA.getWidth(), (getHeight() * 1.0f) / bitmapA.getHeight());
            }
            this.f30515g.setScale(fMax, fMax);
            this.f30516h.setLocalMatrix(this.f30515g);
            this.f30513e.setShader(this.f30516h);
        } catch (Throwable th) {
            p0.b("RoundImageView", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.widget.MBImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            if (getDrawable() == null) {
                return;
            }
            b();
            if (this.f30511c == 1) {
                RectF rectF = this.j;
                float f5 = this.f30512d;
                canvas.drawRoundRect(rectF, f5, f5, this.f30513e);
            } else {
                float f10 = this.f30514f;
                canvas.drawCircle(f10, f10, f10, this.f30513e);
            }
        } catch (Throwable th) {
            p0.b("RoundImageView", th.getMessage());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        if (this.f30511c == 0) {
            int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
            this.f30517i = iMin;
            this.f30514f = iMin / 2;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("state_instance"));
        this.f30511c = bundle.getInt("state_type");
        this.f30512d = bundle.getInt("state_border_radius");
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("state_instance", super.onSaveInstanceState());
        bundle.putInt("state_type", this.f30511c);
        bundle.putInt("state_border_radius", this.f30512d);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        if (this.f30511c == 1) {
            this.j = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public void setBorderRadius(int i7) {
        int iA = u0.a(getContext(), i7);
        if (this.f30512d != iA) {
            this.f30512d = iA;
            invalidate();
        }
    }

    public void setType(int i7) {
        if (this.f30511c != i7) {
            this.f30511c = i7;
            if (i7 != 1 && i7 != 0) {
                this.f30511c = 0;
            }
            requestLayout();
        }
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30515g = new Matrix();
        Paint paint = new Paint();
        this.f30513e = paint;
        paint.setAntiAlias(true);
        this.f30512d = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f30511c = 1;
    }

    public RoundImageView(Context context) {
        super(context);
        this.f30515g = new Matrix();
        Paint paint = new Paint();
        this.f30513e = paint;
        paint.setAntiAlias(true);
        this.f30512d = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f30511c = 1;
    }
}
