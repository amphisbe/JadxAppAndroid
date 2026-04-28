package com.bytedance.adsdk.ugeno.JEb.pc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.ZAy.CjQ;
import com.bytedance.adsdk.ugeno.ZAy.qQ;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.pc;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends ImageView implements qQ, IAnimation {
    static final /* synthetic */ boolean ed = true;
    private float CjQ;
    private int GEA;
    private Drawable HFI;
    private ColorFilter JEb;
    private float JXf;
    private int NJ;
    private boolean QgL;
    private boolean TH;
    private pc VN;
    private Shader.TileMode YF;
    private Shader.TileMode blP;
    private boolean bzE;
    private boolean cMH;
    private CjQ nZD;
    private Drawable par;
    private ColorStateList qQ;
    private ImageView.ScaleType uLe;
    private final float[] ys;
    public static final Shader.TileMode ZAy = Shader.TileMode.CLAMP;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static final ImageView.ScaleType[] f17208pc = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.JEb.pc.ZAy$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            ZAy = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ZAy[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ZAy[ImageView.ScaleType.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ZAy[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ZAy[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ZAy(Context context) {
        super(context);
        this.ys = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.qQ = ColorStateList.valueOf(-16777216);
        this.CjQ = 0.0f;
        this.JEb = null;
        this.cMH = false;
        this.QgL = false;
        this.TH = false;
        this.bzE = false;
        Shader.TileMode tileMode = ZAy;
        this.YF = tileMode;
        this.blP = tileMode;
        this.nZD = new CjQ(this);
    }

    private void JXf() {
        ZAy(this.par, this.uLe);
    }

    private Drawable ZAy() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i7 = this.GEA;
        if (i7 != 0) {
            try {
                drawable = resources.getDrawable(i7);
            } catch (Exception e2) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.GEA, e2);
                this.GEA = 0;
            }
        }
        return ed.ZAy(drawable);
    }

    private Drawable ed() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i7 = this.NJ;
        if (i7 != 0) {
            try {
                drawable = resources.getDrawable(i7);
            } catch (Exception e2) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.NJ, e2);
                this.NJ = 0;
            }
        }
        return ed.ZAy(drawable);
    }

    private void pc() {
        Drawable drawable = this.par;
        if (drawable == null || !this.cMH) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.par = drawableMutate;
        if (this.QgL) {
            drawableMutate.setColorFilter(this.JEb);
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        pc pcVar = this.VN;
        if (pcVar != null) {
            pcVar.ed(canvas);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.qQ.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.qQ;
    }

    public float getBorderRadius() {
        return this.nZD.ZAy();
    }

    public float getBorderWidth() {
        return this.CjQ;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f5 : this.ys) {
            fMax = Math.max(f5, fMax);
        }
        return fMax;
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.JXf;
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getRubIn() {
        return this.nZD.getRubIn();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.uLe;
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getShine() {
        return this.nZD.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getStretch() {
        return this.nZD.getStretch();
    }

    public Shader.TileMode getTileModeX() {
        return this.YF;
    }

    public Shader.TileMode getTileModeY() {
        return this.blP;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pc pcVar = this.VN;
        if (pcVar != null) {
            pcVar.qQ();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pc pcVar = this.VN;
        if (pcVar != null) {
            pcVar.CjQ();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        pc pcVar = this.VN;
        if (pcVar != null) {
            pcVar.ZAy(canvas, this);
            this.VN.ZAy(canvas);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        pc pcVar = this.VN;
        if (pcVar != null) {
            pcVar.ZAy(i7, i9, i10, i11);
        }
        super.onLayout(z3, i7, i9, i10, i11);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i7, int i9) {
        pc pcVar = this.VN;
        if (pcVar == null) {
            super.onMeasure(i7, i9);
        } else {
            int[] iArrZAy = pcVar.ZAy(i7, i9);
            super.onMeasure(iArrZAy[0], iArrZAy[1]);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        pc pcVar = this.VN;
        if (pcVar != null) {
            pcVar.ed(i7, i9, i10, i10);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        ColorDrawable colorDrawable = new ColorDrawable(i7);
        this.HFI = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.HFI = drawable;
        ZAy(true);
        super.setBackgroundDrawable(this.HFI);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        if (this.NJ != i7) {
            this.NJ = i7;
            Drawable drawableEd = ed();
            this.HFI = drawableEd;
            setBackgroundDrawable(drawableEd);
        }
    }

    public void setBorderColor(int i7) {
        setBorderColor(ColorStateList.valueOf(i7));
    }

    public void setBorderRadius(float f5) {
        CjQ cjQ = this.nZD;
        if (cjQ != null) {
            cjQ.ZAy(f5);
        }
    }

    public void setBorderWidth(int i7) {
        setBorderWidth(getResources().getDimension(i7));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.JEb != colorFilter) {
            this.JEb = colorFilter;
            this.QgL = true;
            this.cMH = true;
            pc();
            invalidate();
        }
    }

    public void setCornerRadius(float f5) {
        ZAy(f5, f5, f5, f5);
    }

    public void setCornerRadiusDimen(int i7) {
        float dimension = getResources().getDimension(i7);
        ZAy(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.GEA = 0;
        this.par = ed.ZAy(bitmap);
        JXf();
        super.setImageDrawable(this.par);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.GEA = 0;
        this.par = ed.ZAy(drawable);
        JXf();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        if (this.GEA != i7) {
            this.GEA = i7;
            this.par = ZAy();
            JXf();
            super.setImageDrawable(this.par);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z3) {
        this.TH = z3;
        JXf();
        ZAy(false);
        invalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f5) {
        this.JXf = f5;
        CjQ cjQ = this.nZD;
        if (cjQ != null) {
            cjQ.ed(f5);
        }
        postInvalidate();
    }

    public void setRubIn(float f5) {
        CjQ cjQ = this.nZD;
        if (cjQ != null) {
            cjQ.ys(f5);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!ed && scaleType == null) {
            throw new AssertionError();
        }
        if (this.uLe != scaleType) {
            this.uLe = scaleType;
            int i7 = AnonymousClass1.ZAy[scaleType.ordinal()];
            if (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4) {
                super.setScaleType(scaleType);
            } else {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            JXf();
            ZAy(false);
            invalidate();
        }
    }

    public void setShine(float f5) {
        CjQ cjQ = this.nZD;
        if (cjQ != null) {
            cjQ.JXf(f5);
        }
    }

    public void setStretch(float f5) {
        CjQ cjQ = this.nZD;
        if (cjQ != null) {
            cjQ.pc(f5);
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.YF == tileMode) {
            return;
        }
        this.YF = tileMode;
        JXf();
        ZAy(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.blP == tileMode) {
            return;
        }
        this.blP = tileMode;
        JXf();
        ZAy(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.qQ.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.qQ = colorStateList;
        JXf();
        ZAy(false);
        if (this.CjQ > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f5) {
        if (this.CjQ == f5) {
            return;
        }
        this.CjQ = f5;
        JXf();
        ZAy(false);
        invalidate();
    }

    private void ZAy(boolean z3) {
        if (this.bzE) {
            if (z3) {
                this.HFI = ed.ZAy(this.HFI);
            }
            ZAy(this.HFI, ImageView.ScaleType.FIT_XY);
        }
    }

    private void ZAy(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof ed) {
            ed edVar = (ed) drawable;
            edVar.ZAy(scaleType).ZAy(this.CjQ).ZAy(this.qQ).ZAy(this.TH).ZAy(this.YF).ed(this.blP);
            float[] fArr = this.ys;
            if (fArr != null) {
                edVar.ZAy(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            pc();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i7 = 0; i7 < numberOfLayers; i7++) {
                ZAy(layerDrawable.getDrawable(i7), scaleType);
            }
        }
    }

    public void ZAy(float f5, float f10, float f11, float f12) {
        float[] fArr = this.ys;
        if (fArr[0] == f5 && fArr[1] == f10 && fArr[2] == f12 && fArr[3] == f11) {
            return;
        }
        fArr[0] = f5;
        fArr[1] = f10;
        fArr[3] = f11;
        fArr[2] = f12;
        JXf();
        ZAy(false);
        invalidate();
    }

    public void ZAy(pc pcVar) {
        this.VN = pcVar;
    }
}
