package com.bytedance.adsdk.ugeno.JEb.pc;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import android.widget.ImageView;
import com.google.android.gms.internal.consent_sdk.a;
import java.util.HashSet;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class ed extends Drawable {
    private final RectF CjQ;
    private float GEA;
    private final int HFI;
    private final Paint JEb;
    private final RectF JXf;
    private final boolean[] NJ;
    private Shader.TileMode QgL;
    private Shader.TileMode TH;
    private ImageView.ScaleType VN;
    private float YF;
    private ColorStateList blP;
    private boolean bzE;
    private final Matrix cMH;
    private final RectF par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Bitmap f17209pc;
    private final int qQ;
    private boolean uLe;
    private final Paint ys;
    private final RectF ZAy = new RectF();
    private final RectF ed = new RectF();

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.JEb.pc.ed$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            ZAy = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ZAy[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ZAy[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ZAy[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ZAy[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ed(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.JXf = rectF;
        this.CjQ = new RectF();
        this.cMH = new Matrix();
        this.par = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.QgL = tileMode;
        this.TH = tileMode;
        this.bzE = true;
        this.GEA = 0.0f;
        this.NJ = new boolean[]{true, true, true, true};
        this.uLe = false;
        this.YF = 0.0f;
        this.blP = ColorStateList.valueOf(-16777216);
        this.VN = ImageView.ScaleType.FIT_CENTER;
        this.f17209pc = bitmap;
        int width = bitmap.getWidth();
        this.HFI = width;
        int height = bitmap.getHeight();
        this.qQ = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.ys = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.JEb = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.blP.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.YF);
    }

    public static ed ZAy(Bitmap bitmap) {
        if (bitmap != null) {
            return new ed(bitmap);
        }
        return null;
    }

    public static Bitmap ed(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.bzE) {
            BitmapShader bitmapShader = new BitmapShader(this.f17209pc, this.QgL, this.TH);
            Shader.TileMode tileMode = this.QgL;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.TH == tileMode2) {
                bitmapShader.setLocalMatrix(this.cMH);
            }
            this.ys.setShader(bitmapShader);
            this.bzE = false;
        }
        if (this.uLe) {
            if (this.YF <= 0.0f) {
                canvas.drawOval(this.ed, this.ys);
                return;
            } else {
                canvas.drawOval(this.ed, this.ys);
                canvas.drawOval(this.CjQ, this.JEb);
                return;
            }
        }
        if (!ZAy(this.NJ)) {
            canvas.drawRect(this.ed, this.ys);
            if (this.YF > 0.0f) {
                canvas.drawRect(this.CjQ, this.JEb);
                return;
            }
            return;
        }
        float f5 = this.GEA;
        if (this.YF <= 0.0f) {
            canvas.drawRoundRect(this.ed, f5, f5, this.ys);
            ZAy(canvas);
        } else {
            canvas.drawRoundRect(this.ed, f5, f5, this.ys);
            canvas.drawRoundRect(this.CjQ, f5, f5, this.JEb);
            ZAy(canvas);
            ed(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.ys.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.ys.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.qQ;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.HFI;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.blP.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.ZAy.set(rect);
        ZAy();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState = this.blP.getColorForState(iArr, 0);
        if (this.JEb.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.JEb.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.ys.setAlpha(i7);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ys.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z3) {
        this.ys.setDither(z3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z3) {
        this.ys.setFilterBitmap(z3);
        invalidateSelf();
    }

    public static Drawable ZAy(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof ed) {
                return drawable;
            }
            if (Build.VERSION.SDK_INT >= 28 && a.s(drawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i7 = 0; i7 < numberOfLayers; i7++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i7), ZAy(layerDrawable.getDrawable(i7)));
                }
                return layerDrawable;
            }
        }
        Bitmap bitmapEd = ed(drawable);
        return bitmapEd != null ? new ed(bitmapEd) : drawable;
    }

    private void ed(Canvas canvas) {
        float f5;
        if (ed(this.NJ) || this.GEA == 0.0f) {
            return;
        }
        RectF rectF = this.ed;
        float f10 = rectF.left;
        float f11 = rectF.top;
        float fWidth = rectF.width() + f10;
        float fHeight = this.ed.height() + f11;
        float f12 = this.GEA;
        float f13 = this.YF / 2.0f;
        if (!this.NJ[0]) {
            canvas.drawLine(f10 - f13, f11, f10 + f12, f11, this.JEb);
            canvas.drawLine(f10, f11 - f13, f10, f11 + f12, this.JEb);
        }
        if (!this.NJ[1]) {
            canvas.drawLine((fWidth - f12) - f13, f11, fWidth, f11, this.JEb);
            canvas.drawLine(fWidth, f11 - f13, fWidth, f11 + f12, this.JEb);
        }
        if (this.NJ[2]) {
            f5 = f12;
        } else {
            f5 = f12;
            canvas.drawLine((fWidth - f12) - f13, fHeight, fWidth + f13, fHeight, this.JEb);
            canvas.drawLine(fWidth, fHeight - f5, fWidth, fHeight, this.JEb);
        }
        if (this.NJ[3]) {
            return;
        }
        canvas.drawLine(f10 - f13, fHeight, f10 + f5, fHeight, this.JEb);
        canvas.drawLine(f10, fHeight - f5, f10, fHeight, this.JEb);
    }

    private void ZAy() {
        float fWidth;
        float fHeight;
        int i7 = AnonymousClass1.ZAy[this.VN.ordinal()];
        if (i7 == 1) {
            this.CjQ.set(this.ZAy);
            RectF rectF = this.CjQ;
            float f5 = this.YF;
            rectF.inset(f5 / 2.0f, f5 / 2.0f);
            this.cMH.reset();
            this.cMH.setTranslate((int) AbstractC3879d.e(this.CjQ.width(), this.HFI, 0.5f, 0.5f), (int) AbstractC3879d.e(this.CjQ.height(), this.qQ, 0.5f, 0.5f));
        } else if (i7 == 2) {
            this.CjQ.set(this.ZAy);
            RectF rectF2 = this.CjQ;
            float f10 = this.YF;
            rectF2.inset(f10 / 2.0f, f10 / 2.0f);
            this.cMH.reset();
            float fWidth2 = 0.0f;
            if (this.CjQ.height() * this.HFI > this.CjQ.width() * this.qQ) {
                fWidth = this.CjQ.height() / this.qQ;
                fHeight = 0.0f;
                fWidth2 = (this.CjQ.width() - (this.HFI * fWidth)) * 0.5f;
            } else {
                fWidth = this.CjQ.width() / this.HFI;
                fHeight = (this.CjQ.height() - (this.qQ * fWidth)) * 0.5f;
            }
            this.cMH.setScale(fWidth, fWidth);
            Matrix matrix = this.cMH;
            float f11 = this.YF;
            matrix.postTranslate((f11 / 2.0f) + ((int) (fWidth2 + 0.5f)), (f11 / 2.0f) + ((int) (fHeight + 0.5f)));
        } else if (i7 == 3) {
            this.cMH.reset();
            float fMin = (((float) this.HFI) > this.ZAy.width() || ((float) this.qQ) > this.ZAy.height()) ? Math.min(this.ZAy.width() / this.HFI, this.ZAy.height() / this.qQ) : 1.0f;
            float fWidth3 = (int) (((this.ZAy.width() - (this.HFI * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.ZAy.height() - (this.qQ * fMin)) * 0.5f) + 0.5f);
            this.cMH.setScale(fMin, fMin);
            this.cMH.postTranslate(fWidth3, fHeight2);
            this.CjQ.set(this.JXf);
            this.cMH.mapRect(this.CjQ);
            RectF rectF3 = this.CjQ;
            float f12 = this.YF;
            rectF3.inset(f12 / 2.0f, f12 / 2.0f);
            this.cMH.setRectToRect(this.JXf, this.CjQ, Matrix.ScaleToFit.FILL);
        } else if (i7 == 5) {
            this.CjQ.set(this.JXf);
            this.cMH.setRectToRect(this.JXf, this.ZAy, Matrix.ScaleToFit.END);
            this.cMH.mapRect(this.CjQ);
            RectF rectF4 = this.CjQ;
            float f13 = this.YF;
            rectF4.inset(f13 / 2.0f, f13 / 2.0f);
            this.cMH.setRectToRect(this.JXf, this.CjQ, Matrix.ScaleToFit.FILL);
        } else if (i7 == 6) {
            this.CjQ.set(this.JXf);
            this.cMH.setRectToRect(this.JXf, this.ZAy, Matrix.ScaleToFit.START);
            this.cMH.mapRect(this.CjQ);
            RectF rectF5 = this.CjQ;
            float f14 = this.YF;
            rectF5.inset(f14 / 2.0f, f14 / 2.0f);
            this.cMH.setRectToRect(this.JXf, this.CjQ, Matrix.ScaleToFit.FILL);
        } else if (i7 != 7) {
            this.CjQ.set(this.JXf);
            this.cMH.setRectToRect(this.JXf, this.ZAy, Matrix.ScaleToFit.CENTER);
            this.cMH.mapRect(this.CjQ);
            RectF rectF6 = this.CjQ;
            float f15 = this.YF;
            rectF6.inset(f15 / 2.0f, f15 / 2.0f);
            this.cMH.setRectToRect(this.JXf, this.CjQ, Matrix.ScaleToFit.FILL);
        } else {
            this.CjQ.set(this.ZAy);
            RectF rectF7 = this.CjQ;
            float f16 = this.YF;
            rectF7.inset(f16 / 2.0f, f16 / 2.0f);
            this.cMH.reset();
            this.cMH.setRectToRect(this.JXf, this.CjQ, Matrix.ScaleToFit.FILL);
        }
        this.ed.set(this.CjQ);
        this.bzE = true;
    }

    public ed ed(Shader.TileMode tileMode) {
        if (this.TH != tileMode) {
            this.TH = tileMode;
            this.bzE = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean ed(boolean[] zArr) {
        for (boolean z3 : zArr) {
            if (z3) {
                return false;
            }
        }
        return true;
    }

    private void ZAy(Canvas canvas) {
        if (ed(this.NJ) || this.GEA == 0.0f) {
            return;
        }
        RectF rectF = this.ed;
        float f5 = rectF.left;
        float f10 = rectF.top;
        float fWidth = rectF.width() + f5;
        float fHeight = this.ed.height() + f10;
        float f11 = this.GEA;
        if (!this.NJ[0]) {
            this.par.set(f5, f10, f5 + f11, f10 + f11);
            canvas.drawRect(this.par, this.ys);
        }
        if (!this.NJ[1]) {
            this.par.set(fWidth - f11, f10, fWidth, f11);
            canvas.drawRect(this.par, this.ys);
        }
        if (!this.NJ[2]) {
            this.par.set(fWidth - f11, fHeight - f11, fWidth, fHeight);
            canvas.drawRect(this.par, this.ys);
        }
        if (this.NJ[3]) {
            return;
        }
        this.par.set(f5, fHeight - f11, f11 + f5, fHeight);
        canvas.drawRect(this.par, this.ys);
    }

    public ed ZAy(float f5, float f10, float f11, float f12) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f5));
        hashSet.add(Float.valueOf(f10));
        hashSet.add(Float.valueOf(f11));
        hashSet.add(Float.valueOf(f12));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (!hashSet.isEmpty()) {
                float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue) && fFloatValue >= 0.0f) {
                    this.GEA = fFloatValue;
                } else {
                    throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(fFloatValue)));
                }
            } else {
                this.GEA = 0.0f;
            }
            boolean[] zArr = this.NJ;
            zArr[0] = f5 > 0.0f;
            zArr[1] = f10 > 0.0f;
            zArr[2] = f11 > 0.0f;
            zArr[3] = f12 > 0.0f;
            return this;
        }
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public ed ZAy(float f5) {
        this.YF = f5;
        this.JEb.setStrokeWidth(f5);
        return this;
    }

    public ed ZAy(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.blP = colorStateList;
        this.JEb.setColor(colorStateList.getColorForState(getState(), -16777216));
        return this;
    }

    public ed ZAy(boolean z3) {
        this.uLe = z3;
        return this;
    }

    public ed ZAy(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.VN != scaleType) {
            this.VN = scaleType;
            ZAy();
        }
        return this;
    }

    public ed ZAy(Shader.TileMode tileMode) {
        if (this.QgL != tileMode) {
            this.QgL = tileMode;
            this.bzE = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean ZAy(boolean[] zArr) {
        for (boolean z3 : zArr) {
            if (z3) {
                return true;
            }
        }
        return false;
    }
}
