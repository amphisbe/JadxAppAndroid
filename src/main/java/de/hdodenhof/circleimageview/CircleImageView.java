package de.hdodenhof.circleimageview;

import B9.a;
import B9.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public class CircleImageView extends ImageView {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ImageView.ScaleType f31266u = ImageView.ScaleType.CENTER_CROP;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Bitmap.Config f31267v = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f31268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f31269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f31270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f31271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f31272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f31273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f31274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f31275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f31276i;
    public Bitmap j;
    public BitmapShader k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f31277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f31278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f31279n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f31280o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorFilter f31281p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f31282q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f31283r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f31284s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f31285t;

    public CircleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f31268a = new RectF();
        this.f31269b = new RectF();
        this.f31270c = new Matrix();
        this.f31271d = new Paint();
        this.f31272e = new Paint();
        this.f31273f = new Paint();
        this.f31274g = -16777216;
        this.f31275h = 0;
        this.f31276i = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f581a, 0, 0);
        this.f31275h = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f31274g = typedArrayObtainStyledAttributes.getColor(0, -16777216);
        this.f31284s = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.f31276i = typedArrayObtainStyledAttributes.getColor(3, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setScaleType(f31266u);
        this.f31282q = true;
        setOutlineProvider(new a(0, this));
        if (this.f31283r) {
            b();
            this.f31283r = false;
        }
    }

    public final void a() {
        Bitmap bitmap = null;
        if (this.f31285t) {
            this.j = null;
        } else {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                if (drawable instanceof BitmapDrawable) {
                    bitmap = ((BitmapDrawable) drawable).getBitmap();
                } else {
                    try {
                        boolean z3 = drawable instanceof ColorDrawable;
                        Bitmap.Config config = f31267v;
                        Bitmap bitmapCreateBitmap = z3 ? Bitmap.createBitmap(2, 2, config) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), config);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        drawable.draw(canvas);
                        bitmap = bitmapCreateBitmap;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
            this.j = bitmap;
        }
        b();
    }

    public final void b() {
        float fWidth;
        float fHeight;
        int i7;
        if (!this.f31282q) {
            this.f31283r = true;
            return;
        }
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        if (this.j == null) {
            invalidate();
            return;
        }
        Bitmap bitmap = this.j;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.k = new BitmapShader(bitmap, tileMode, tileMode);
        Paint paint = this.f31271d;
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        paint.setShader(this.k);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint2 = this.f31272e;
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f31274g);
        paint2.setStrokeWidth(this.f31275h);
        Paint.Style style2 = Paint.Style.FILL;
        Paint paint3 = this.f31273f;
        paint3.setStyle(style2);
        paint3.setAntiAlias(true);
        paint3.setColor(this.f31276i);
        this.f31278m = this.j.getHeight();
        this.f31277l = this.j.getWidth();
        int iMin = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = ((r1 - iMin) / 2.0f) + getPaddingLeft();
        float paddingTop = ((r2 - iMin) / 2.0f) + getPaddingTop();
        float f5 = iMin;
        RectF rectF = new RectF(paddingLeft, paddingTop, paddingLeft + f5, f5 + paddingTop);
        RectF rectF2 = this.f31269b;
        rectF2.set(rectF);
        this.f31280o = Math.min((rectF2.height() - this.f31275h) / 2.0f, (rectF2.width() - this.f31275h) / 2.0f);
        RectF rectF3 = this.f31268a;
        rectF3.set(rectF2);
        if (!this.f31284s && (i7 = this.f31275h) > 0) {
            float f10 = i7 - 1.0f;
            rectF3.inset(f10, f10);
        }
        this.f31279n = Math.min(rectF3.height() / 2.0f, rectF3.width() / 2.0f);
        if (paint != null) {
            paint.setColorFilter(this.f31281p);
        }
        Matrix matrix = this.f31270c;
        matrix.set(null);
        float fWidth2 = 0.0f;
        if (rectF3.height() * this.f31277l > rectF3.width() * this.f31278m) {
            fWidth = rectF3.height() / this.f31278m;
            fHeight = 0.0f;
            fWidth2 = (rectF3.width() - (this.f31277l * fWidth)) * 0.5f;
        } else {
            fWidth = rectF3.width() / this.f31277l;
            fHeight = (rectF3.height() - (this.f31278m * fWidth)) * 0.5f;
        }
        matrix.setScale(fWidth, fWidth);
        matrix.postTranslate(((int) (fWidth2 + 0.5f)) + rectF3.left, ((int) (fHeight + 0.5f)) + rectF3.top);
        this.k.setLocalMatrix(matrix);
        invalidate();
    }

    public int getBorderColor() {
        return this.f31274g;
    }

    public int getBorderWidth() {
        return this.f31275h;
    }

    public int getCircleBackgroundColor() {
        return this.f31276i;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f31281p;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f31266u;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f31285t) {
            super.onDraw(canvas);
            return;
        }
        if (this.j == null) {
            return;
        }
        int i7 = this.f31276i;
        RectF rectF = this.f31268a;
        if (i7 != 0) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), this.f31279n, this.f31273f);
        }
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), this.f31279n, this.f31271d);
        if (this.f31275h > 0) {
            RectF rectF2 = this.f31269b;
            canvas.drawCircle(rectF2.centerX(), rectF2.centerY(), this.f31280o, this.f31272e);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.f31285t
            if (r0 == 0) goto L9
            boolean r8 = super.onTouchEvent(r8)
            return r8
        L9:
            float r0 = r8.getX()
            float r1 = r8.getY()
            android.graphics.RectF r2 = r7.f31269b
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L1a
            goto L3c
        L1a:
            float r3 = r2.centerX()
            float r0 = r0 - r3
            double r3 = (double) r0
            r5 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r3 = java.lang.Math.pow(r3, r5)
            float r0 = r2.centerY()
            float r1 = r1 - r0
            double r0 = (double) r1
            double r0 = java.lang.Math.pow(r0, r5)
            double r0 = r0 + r3
            float r2 = r7.f31280o
            double r2 = (double) r2
            double r2 = java.lang.Math.pow(r2, r5)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L44
        L3c:
            boolean r8 = super.onTouchEvent(r8)
            if (r8 == 0) goto L44
            r8 = 1
            goto L45
        L44:
            r8 = 0
        L45:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: de.hdodenhof.circleimageview.CircleImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z3) {
        if (z3) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(int i7) {
        if (i7 == this.f31274g) {
            return;
        }
        this.f31274g = i7;
        this.f31272e.setColor(i7);
        invalidate();
    }

    public void setBorderOverlay(boolean z3) {
        if (z3 == this.f31284s) {
            return;
        }
        this.f31284s = z3;
        b();
    }

    public void setBorderWidth(int i7) {
        if (i7 == this.f31275h) {
            return;
        }
        this.f31275h = i7;
        b();
    }

    public void setCircleBackgroundColor(int i7) {
        if (i7 == this.f31276i) {
            return;
        }
        this.f31276i = i7;
        this.f31273f.setColor(i7);
        invalidate();
    }

    public void setCircleBackgroundColorResource(int i7) {
        setCircleBackgroundColor(getContext().getResources().getColor(i7));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.f31281p) {
            return;
        }
        this.f31281p = colorFilter;
        Paint paint = this.f31271d;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
        invalidate();
    }

    public void setDisableCircularTransformation(boolean z3) {
        if (this.f31285t == z3) {
            return;
        }
        this.f31285t = z3;
        a();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        a();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        a();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        super.setImageResource(i7);
        a();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        a();
    }

    @Override // android.view.View
    public final void setPadding(int i7, int i9, int i10, int i11) {
        super.setPadding(i7, i9, i10, i11);
        b();
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i7, int i9, int i10, int i11) {
        super.setPaddingRelative(i7, i9, i10, i11);
        b();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == f31266u) {
            return;
        }
        throw new IllegalArgumentException("ScaleType " + scaleType + " not supported.");
    }
}
