package com.litao.slider.thumb;

import F.a;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kuaishou.weapon.p0.bo;
import com.litao.slider.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u001e\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001jB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\rJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\rJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u0010J\u000f\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u0010J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010\u0014J\u001f\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010,\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u0010-\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010*R\u0014\u0010.\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R.\u00105\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u0001038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R.\u0010;\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u0001038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R\"\u0010>\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u001d\"\u0004\bA\u0010\u0018R\"\u0010B\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010H\u001a\u00020#2\u0006\u00104\u001a\u00020#8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010C\u001a\u0004\bK\u0010E\"\u0004\bL\u0010GR$\u0010N\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR*\u0010T\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u00158\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010?\u001a\u0004\bU\u0010\u001d\"\u0004\bV\u0010\u0018R*\u0010W\u001a\u00020#2\u0006\u00104\u001a\u00020#8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010C\u001a\u0004\bX\u0010E\"\u0004\bY\u0010GR*\u0010Z\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\bZ\u0010\u0010\"\u0004\b\\\u0010]R$\u0010^\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010d\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010?\u001a\u0004\be\u0010\u001d\"\u0004\bf\u0010\u0018R\"\u0010g\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010?\u001a\u0004\bh\u0010\u001d\"\u0004\bi\u0010\u0018¨\u0006k"}, d2 = {"Lcom/litao/slider/thumb/DefaultThumbDrawable;", "Landroid/graphics/drawable/Drawable;", "Lcom/litao/slider/thumb/IBaseThumbDrawable;", "<init>", "()V", "Landroid/graphics/Rect;", "bounds", "LJ9/A;", "onBoundsChange", "(Landroid/graphics/Rect;)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "", "isStateful", "()Z", "", "state", "onStateChange", "([I)Z", "", bo.f21131g, "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "drawTextIfNeed", "drawIconIfNeed", "isSupportShadow", "isSupportStroke", "updateColorsForState", "", "elevation", "radius", "calculateElevation", "(FF)F", "Landroid/graphics/Paint;", "thumbPaint", "Landroid/graphics/Paint;", "strokePaint", "shadowPaint", "thumbTextPaint", "rect", "Landroid/graphics/Rect;", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/RectF;", "Landroid/content/res/ColorStateList;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "fillColor", "Landroid/content/res/ColorStateList;", "getFillColor", "()Landroid/content/res/ColorStateList;", "setFillColor", "(Landroid/content/res/ColorStateList;)V", "strokeColor", "getStrokeColor", "setStrokeColor", "shadowColor", "I", "getShadowColor", "setShadowColor", "cornerSize", "F", "getCornerSize", "()F", "setCornerSize", "(F)V", "strokeWidth", "getStrokeWidth", "setStrokeWidth", "getElevation", "setElevation", "", "thumbText", "Ljava/lang/String;", "getThumbText", "()Ljava/lang/String;", "setThumbText", "(Ljava/lang/String;)V", "thumbTextColor", "getThumbTextColor", "setThumbTextColor", "thumbTextSize", "getThumbTextSize", "setThumbTextSize", "isThumbTextBold", "Z", "setThumbTextBold", "(Z)V", "thumbIcon", "Landroid/graphics/drawable/Drawable;", "getThumbIcon", "()Landroid/graphics/drawable/Drawable;", "setThumbIcon", "(Landroid/graphics/drawable/Drawable;)V", "thumbIconSize", "getThumbIconSize", "setThumbIconSize", "thumbIconTintColor", "getThumbIconTintColor", "setThumbIconTintColor", "Companion", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultThumbDrawable extends Drawable implements IBaseThumbDrawable {
    private static final int HIGH_QUALITY_FLAGS = 5;
    private float cornerSize;
    private float elevation;
    private ColorStateList fillColor;
    private boolean isThumbTextBold;
    private final Rect rect;
    private final RectF rectF;
    private int shadowColor;
    private final Paint shadowPaint;
    private ColorStateList strokeColor;
    private final Paint strokePaint;
    private float strokeWidth;
    private Drawable thumbIcon;
    private int thumbIconSize;
    private int thumbIconTintColor;
    private final Paint thumbPaint;
    private String thumbText;
    private int thumbTextColor;
    private Paint thumbTextPaint;
    private float thumbTextSize;

    public DefaultThumbDrawable() {
        Paint paint = new Paint(5);
        this.thumbPaint = paint;
        Paint paint2 = new Paint(5);
        this.strokePaint = paint2;
        Paint paint3 = new Paint(5);
        this.shadowPaint = paint3;
        this.thumbTextPaint = new Paint(5);
        this.rect = new Rect();
        this.rectF = new RectF();
        this.cornerSize = -1.0f;
        this.thumbTextSize = Utils.INSTANCE.dpToPx(14);
        this.thumbIconSize = -1;
        this.thumbIconTintColor = -1;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        Paint paint4 = this.thumbTextPaint;
        paint4.setStyle(style);
        paint4.setTextAlign(Paint.Align.CENTER);
        int[] state = getState();
        Intrinsics.checkNotNullExpressionValue(state, "state");
        updateColorsForState(state);
    }

    private final float calculateElevation(float elevation, float radius) {
        return Math.min(elevation, radius);
    }

    private final void drawIconIfNeed(Canvas canvas) {
        Drawable drawable = this.thumbIcon;
        if (drawable != null) {
            RectF rectF = this.rectF;
            Rect rect = new Rect();
            rectF.roundOut(rect);
            int iMin = Math.min(rect.width(), rect.height());
            int i7 = this.thumbIconSize;
            if (i7 == -1) {
                i7 = iMin / 2;
            }
            if (i7 <= iMin) {
                int i9 = (iMin - i7) / 2;
                rect.set(rect.left + i9, rect.top + i9, rect.right - i9, rect.bottom - i9);
            }
            drawable.setBounds(rect);
            int i10 = this.thumbIconTintColor;
            if (i10 != -1) {
                a.g(drawable, i10);
            }
            drawable.draw(canvas);
        }
    }

    private final void drawTextIfNeed(Canvas canvas) {
        String str = this.thumbText;
        if (str != null) {
            float f5 = 2;
            canvas.drawText(str, this.rectF.width() / f5, (this.rectF.height() / f5) - ((this.thumbTextPaint.getFontMetricsInt().bottom + this.thumbTextPaint.getFontMetricsInt().top) / 2), this.thumbTextPaint);
        }
    }

    private final boolean isSupportShadow() {
        if (this.elevation > 0.0f && this.shadowColor != 0) {
            float fWidth = this.rectF.width();
            Utils utils = Utils.INSTANCE;
            if (fWidth > utils.dpToPx(3) && this.rectF.height() > utils.dpToPx(3)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isSupportStroke() {
        if (this.strokeWidth > 0.0f) {
            float f5 = 2;
            if (this.rectF.width() > this.strokeWidth * f5 && this.rectF.height() > this.strokeWidth * f5) {
                return true;
            }
        }
        return false;
    }

    private final boolean updateColorsForState(int[] state) {
        int color;
        int colorForState;
        ColorStateList colorStateList = this.fillColor;
        boolean z3 = true;
        boolean z7 = false;
        if (colorStateList != null && color != (colorForState = colorStateList.getColorForState(state, (color = this.thumbPaint.getColor())))) {
            this.thumbPaint.setColor(colorForState);
            z7 = true;
        }
        ColorStateList colorStateList2 = this.strokeColor;
        if (colorStateList2 == null) {
            return z7;
        }
        int color2 = this.strokePaint.getColor();
        int colorForState2 = colorStateList2.getColorForState(state, color2);
        if (color2 != colorForState2) {
            this.strokePaint.setColor(colorForState2);
        } else {
            z3 = z7;
        }
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        copyBounds(this.rect);
        this.rectF.set(this.rect);
        if (this.cornerSize == -1.0f) {
            this.cornerSize = this.rectF.width() / 2.0f;
        }
        float fMin = Math.min(this.cornerSize, this.rectF.width() / 2.0f);
        float fDpToPx = Utils.INSTANCE.dpToPx(1);
        if (isSupportShadow()) {
            this.shadowPaint.setColor(this.shadowColor);
            this.shadowPaint.setShadowLayer(calculateElevation(this.elevation + fDpToPx, fMin), 0.0f, 0.0f, this.shadowColor);
            this.rectF.inset(fDpToPx, fDpToPx);
            canvas.drawRoundRect(this.rectF, fMin, fMin, this.shadowPaint);
            float f5 = -fDpToPx;
            this.rectF.inset(f5, f5);
        }
        canvas.drawRoundRect(this.rectF, fMin, fMin, this.thumbPaint);
        if (isSupportStroke()) {
            canvas.drawRoundRect(this.rectF, fMin, fMin, this.strokePaint);
        }
        drawTextIfNeed(canvas);
        drawIconIfNeed(canvas);
    }

    public final float getCornerSize() {
        return this.cornerSize;
    }

    public final float getElevation() {
        return this.elevation;
    }

    public final ColorStateList getFillColor() {
        return this.fillColor;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final int getShadowColor() {
        return this.shadowColor;
    }

    public final ColorStateList getStrokeColor() {
        return this.strokeColor;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final Drawable getThumbIcon() {
        return this.thumbIcon;
    }

    public final int getThumbIconSize() {
        return this.thumbIconSize;
    }

    public final int getThumbIconTintColor() {
        return this.thumbIconTintColor;
    }

    public final String getThumbText() {
        return this.thumbText;
    }

    public final int getThumbTextColor() {
        return this.thumbTextColor;
    }

    public final float getThumbTextSize() {
        return this.thumbTextSize;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.fillColor;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.strokeColor;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    /* JADX INFO: renamed from: isThumbTextBold, reason: from getter */
    public final boolean getIsThumbTextBold() {
        return this.isThumbTextBold;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return updateColorsForState(state);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int p02) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter p02) {
    }

    public final void setCornerSize(float f5) {
        this.cornerSize = f5;
    }

    public final void setElevation(float f5) {
        this.elevation = f5;
    }

    public final void setFillColor(ColorStateList colorStateList) {
        if (Intrinsics.areEqual(colorStateList, this.fillColor)) {
            return;
        }
        this.fillColor = colorStateList;
        int[] state = getState();
        Intrinsics.checkNotNullExpressionValue(state, "state");
        onStateChange(state);
    }

    public final void setShadowColor(int i7) {
        this.shadowColor = i7;
    }

    public final void setStrokeColor(ColorStateList colorStateList) {
        if (Intrinsics.areEqual(colorStateList, this.strokeColor)) {
            return;
        }
        this.strokeColor = colorStateList;
        int[] state = getState();
        Intrinsics.checkNotNullExpressionValue(state, "state");
        onStateChange(state);
    }

    public final void setStrokeWidth(float f5) {
        this.strokeWidth = f5;
        this.strokePaint.setStrokeWidth(f5);
    }

    public final void setThumbIcon(Drawable drawable) {
        this.thumbIcon = drawable;
    }

    public final void setThumbIconSize(int i7) {
        this.thumbIconSize = i7;
    }

    public final void setThumbIconTintColor(int i7) {
        this.thumbIconTintColor = i7;
    }

    public final void setThumbText(String str) {
        this.thumbText = str;
    }

    public final void setThumbTextBold(boolean z3) {
        this.isThumbTextBold = z3;
        this.thumbTextPaint.setFakeBoldText(z3);
    }

    public final void setThumbTextColor(int i7) {
        this.thumbTextColor = i7;
        this.thumbTextPaint.setColor(i7);
    }

    public final void setThumbTextSize(float f5) {
        this.thumbTextSize = f5;
        this.thumbTextPaint.setTextSize(f5);
    }
}
