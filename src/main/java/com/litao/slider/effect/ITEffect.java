package com.litao.slider.effect;

import C.h;
import F.a;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.litao.slider.NiftySlider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J'\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b#\u0010\"J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b'\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R.\u00101\u001a\u0004\u0018\u00010$2\b\u00100\u001a\u0004\u0018\u00010$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010&\"\u0004\b4\u00105R.\u00106\u001a\u0004\u0018\u00010$2\b\u00100\u001a\u0004\u0018\u00010$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b7\u0010&\"\u0004\b8\u00105R*\u00109\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010?\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010:\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R.\u0010B\u001a\u0004\u0018\u00010\u001b2\b\u00100\u001a\u0004\u0018\u00010\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010\"\"\u0004\b\u0012\u0010ER.\u0010F\u001a\u0004\u0018\u00010\u001b2\b\u00100\u001a\u0004\u0018\u00010\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010C\u001a\u0004\bG\u0010\"\"\u0004\b\u0014\u0010ER.\u0010I\u001a\u0004\u0018\u00010H2\b\u00100\u001a\u0004\u0018\u00010H8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR.\u0010O\u001a\u0004\u0018\u00010H2\b\u00100\u001a\u0004\u0018\u00010H8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010J\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010NR*\u0010R\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010\u0013R*\u0010W\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010S\u001a\u0004\bX\u0010U\"\u0004\bY\u0010\u0013R*\u0010Z\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010S\u001a\u0004\b[\u0010U\"\u0004\b\\\u0010\u0013R*\u0010]\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010S\u001a\u0004\b^\u0010U\"\u0004\b_\u0010\u0013¨\u0006`"}, d2 = {"Lcom/litao/slider/effect/ITEffect;", "Lcom/litao/slider/effect/BaseEffect;", "Lcom/litao/slider/NiftySlider;", "slider", "<init>", "(Lcom/litao/slider/NiftySlider;)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/RectF;", "trackRect", "inactiveTrackRect", "", "trackCenter", "LJ9/A;", "drawTrackAfter", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/RectF;F)V", "", "drawableResId", "setStartIcon", "(I)V", "setEndIcon", "yCenter", "drawStartIcon", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;F)V", "drawEndIcon", "drawStartText", "drawEndText", "Landroid/graphics/drawable/Drawable;", "originalDrawable", "initializeCustomIconDrawable", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "baseline", "(F)F", "getStartIconInRtl", "()Landroid/graphics/drawable/Drawable;", "getEndIconInRtl", "", "getStartTextInRtl", "()Ljava/lang/String;", "getEndTextInRtl", "Lcom/litao/slider/NiftySlider;", "Landroid/graphics/Rect;", "startTextBounds", "Landroid/graphics/Rect;", "endTextBounds", "Landroid/graphics/Paint;", "textPaint", "Landroid/graphics/Paint;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "startText", "Ljava/lang/String;", "getStartText", "setStartText", "(Ljava/lang/String;)V", "endText", "getEndText", "setEndText", "startTextSize", "F", "getStartTextSize", "()F", "setStartTextSize", "(F)V", "endTextSize", "getEndTextSize", "setEndTextSize", "startIcon", "Landroid/graphics/drawable/Drawable;", "getStartIcon", "(Landroid/graphics/drawable/Drawable;)V", "endIcon", "getEndIcon", "Landroid/content/res/ColorStateList;", "startTintList", "Landroid/content/res/ColorStateList;", "getStartTintList", "()Landroid/content/res/ColorStateList;", "setStartTintList", "(Landroid/content/res/ColorStateList;)V", "endTintList", "getEndTintList", "setEndTintList", "startIconSize", "I", "getStartIconSize", "()I", "setStartIconSize", "endIconSize", "getEndIconSize", "setEndIconSize", "startPadding", "getStartPadding", "setStartPadding", "endPadding", "getEndPadding", "setEndPadding", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ITEffect extends BaseEffect {
    private Drawable endIcon;
    private int endIconSize;
    private int endPadding;
    private String endText;
    private Rect endTextBounds;
    private float endTextSize;
    private ColorStateList endTintList;
    private final NiftySlider slider;
    private Drawable startIcon;
    private int startIconSize;
    private int startPadding;
    private String startText;
    private Rect startTextBounds;
    private float startTextSize;
    private ColorStateList startTintList;
    private Paint textPaint;

    public ITEffect(NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        this.slider = slider;
        this.startTextBounds = new Rect();
        this.endTextBounds = new Rect();
        Paint paint = new Paint(5);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        this.textPaint = paint;
        this.startTextSize = 20.0f;
        this.endTextSize = 20.0f;
    }

    private final float baseline(float yCenter) {
        return yCenter - ((this.textPaint.getFontMetricsInt().bottom + this.textPaint.getFontMetricsInt().top) / 2);
    }

    private final void drawEndIcon(Canvas canvas, RectF trackRect, float yCenter) {
        Drawable endIconInRtl = getEndIconInRtl();
        if (endIconInRtl != null) {
            int iSave = canvas.save();
            canvas.translate(((this.slider.getTrackWidth() + trackRect.left) - this.endPadding) - endIconInRtl.getBounds().width(), yCenter - (endIconInRtl.getBounds().height() / 2.0f));
            try {
                endIconInRtl.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private final void drawEndText(Canvas canvas, RectF trackRect, float yCenter) {
        String endTextInRtl = getEndTextInRtl();
        if (endTextInRtl != null) {
            ColorStateList colorStateList = this.endTintList;
            if (colorStateList != null) {
                this.textPaint.setColor(this.slider.getColorForState(colorStateList));
            }
            this.textPaint.setTextSize(this.endTextSize);
            this.textPaint.getTextBounds(endTextInRtl, 0, endTextInRtl.length(), this.endTextBounds);
            canvas.drawText(endTextInRtl, ((this.slider.getTrackWidth() + trackRect.left) - this.endPadding) - (this.endTextBounds.width() / 2), baseline(yCenter), this.textPaint);
        }
    }

    private final void drawStartIcon(Canvas canvas, RectF trackRect, float yCenter) {
        Drawable startIconInRtl = getStartIconInRtl();
        if (startIconInRtl != null) {
            int iSave = canvas.save();
            canvas.translate(trackRect.left + this.startPadding, yCenter - (startIconInRtl.getBounds().height() / 2.0f));
            try {
                startIconInRtl.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private final void drawStartText(Canvas canvas, RectF trackRect, float yCenter) {
        String startTextInRtl = getStartTextInRtl();
        if (startTextInRtl != null) {
            ColorStateList colorStateList = this.startTintList;
            if (colorStateList != null) {
                this.textPaint.setColor(this.slider.getColorForState(colorStateList));
            }
            this.textPaint.setTextSize(this.startTextSize);
            this.textPaint.getTextBounds(startTextInRtl, 0, startTextInRtl.length(), this.startTextBounds);
            canvas.drawText(startTextInRtl, trackRect.left + this.startPadding + (this.startTextBounds.width() / 2), baseline(yCenter), this.textPaint);
        }
    }

    private final Drawable getEndIconInRtl() {
        return this.slider.isRtl() ? this.startIcon : this.endIcon;
    }

    private final String getEndTextInRtl() {
        return this.slider.isRtl() ? this.startText : this.endText;
    }

    private final Drawable getStartIconInRtl() {
        return this.slider.isRtl() ? this.endIcon : this.startIcon;
    }

    private final String getStartTextInRtl() {
        return this.slider.isRtl() ? this.endText : this.startText;
    }

    private final Drawable initializeCustomIconDrawable(Drawable originalDrawable) {
        Drawable.ConstantState constantState = originalDrawable.mutate().getConstantState();
        if (constantState != null) {
            return constantState.newDrawable();
        }
        return null;
    }

    public final Drawable getEndIcon() {
        return this.endIcon;
    }

    public final int getEndIconSize() {
        return this.endIconSize;
    }

    public final int getEndPadding() {
        return this.endPadding;
    }

    public final String getEndText() {
        return this.endText;
    }

    public final float getEndTextSize() {
        return this.endTextSize;
    }

    public final ColorStateList getEndTintList() {
        return this.endTintList;
    }

    public final Drawable getStartIcon() {
        return this.startIcon;
    }

    public final int getStartIconSize() {
        return this.startIconSize;
    }

    public final int getStartPadding() {
        return this.startPadding;
    }

    public final String getStartText() {
        return this.startText;
    }

    public final float getStartTextSize() {
        return this.startTextSize;
    }

    public final ColorStateList getStartTintList() {
        return this.startTintList;
    }

    public final void setEndIcon(int drawableResId) {
        setEndIcon(h.getDrawable(this.slider.getContext(), drawableResId));
    }

    public final void setEndIconSize(int i7) {
        this.endIconSize = i7;
        Drawable drawable = this.endIcon;
        if (drawable != null) {
            drawable.setBounds(0, 0, i7, i7);
        }
        this.slider.postInvalidate();
    }

    public final void setEndPadding(int i7) {
        this.endPadding = i7;
        this.slider.postInvalidate();
    }

    public final void setEndText(String str) {
        if (str != null) {
            this.endText = str;
            this.slider.postInvalidate();
        }
    }

    public final void setEndTextSize(float f5) {
        this.endTextSize = f5;
        this.slider.postInvalidate();
    }

    public final void setEndTintList(ColorStateList colorStateList) {
        this.endTintList = colorStateList;
        Drawable drawable = this.endIcon;
        if (drawable != null) {
            a.h(drawable, colorStateList);
        }
    }

    public final void setStartIcon(int drawableResId) {
        setStartIcon(h.getDrawable(this.slider.getContext(), drawableResId));
    }

    public final void setStartIconSize(int i7) {
        this.startIconSize = i7;
        Drawable drawable = this.startIcon;
        if (drawable != null) {
            drawable.setBounds(0, 0, i7, i7);
        }
        this.slider.postInvalidate();
    }

    public final void setStartPadding(int i7) {
        this.startPadding = i7;
        this.slider.postInvalidate();
    }

    public final void setStartText(String str) {
        if (str != null) {
            this.startText = str;
            this.slider.postInvalidate();
        }
    }

    public final void setStartTextSize(float f5) {
        this.startTextSize = f5;
        this.slider.postInvalidate();
    }

    public final void setStartTintList(ColorStateList colorStateList) {
        this.startTintList = colorStateList;
        Drawable drawable = this.startIcon;
        if (drawable != null) {
            a.h(drawable, colorStateList);
        }
    }

    @Override // com.litao.slider.effect.BaseEffect, com.litao.slider.SliderEffect
    public void drawTrackAfter(NiftySlider slider, Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(inactiveTrackRect, "inactiveTrackRect");
        drawStartIcon(canvas, inactiveTrackRect, trackCenter);
        drawEndIcon(canvas, inactiveTrackRect, trackCenter);
        drawStartText(canvas, inactiveTrackRect, trackCenter);
        drawEndText(canvas, inactiveTrackRect, trackCenter);
    }

    public final void setEndIcon(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableInitializeCustomIconDrawable = initializeCustomIconDrawable(drawable);
            if (drawableInitializeCustomIconDrawable != null) {
                a.h(drawableInitializeCustomIconDrawable, this.endTintList);
                int i7 = this.endIconSize;
                if (i7 > 0) {
                    drawableInitializeCustomIconDrawable.setBounds(0, 0, i7, i7);
                }
            } else {
                drawableInitializeCustomIconDrawable = null;
            }
            this.endIcon = drawableInitializeCustomIconDrawable;
            this.slider.postInvalidate();
        }
    }

    public final void setStartIcon(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableInitializeCustomIconDrawable = initializeCustomIconDrawable(drawable);
            if (drawableInitializeCustomIconDrawable != null) {
                a.h(drawableInitializeCustomIconDrawable, this.startTintList);
                int i7 = this.startIconSize;
                if (i7 > 0) {
                    drawableInitializeCustomIconDrawable.setBounds(0, 0, i7, i7);
                }
            } else {
                drawableInitializeCustomIconDrawable = null;
            }
            this.startIcon = drawableInitializeCustomIconDrawable;
            this.slider.postInvalidate();
        }
    }
}
