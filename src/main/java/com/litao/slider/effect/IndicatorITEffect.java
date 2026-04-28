package com.litao.slider.effect;

import F.a;
import K9.s;
import K9.t;
import M.AbstractC0561e0;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.litao.slider.NiftySlider;
import com.litao.slider.Utils;
import com.litao.slider.model.IndicatorIcon;
import com.litao.slider.model.IndicatorText;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R*\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\"\u0010&\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u00105\u001a\b\u0012\u0004\u0012\u0002040,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103¨\u00068"}, d2 = {"Lcom/litao/slider/effect/IndicatorITEffect;", "Lcom/litao/slider/effect/BaseEffect;", "Lcom/litao/slider/NiftySlider;", "slider", "<init>", "(Lcom/litao/slider/NiftySlider;)V", "", TextureRenderKeys.KEY_IS_INDEX, "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/PointF;", "centrePoint", "LJ9/A;", "drawIcon", "(ILandroid/graphics/Canvas;Landroid/graphics/PointF;)V", "drawText", "Landroid/graphics/RectF;", "trackRect", "indicatorPoint", "", "dispatchDrawIndicatorBefore", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/PointF;I)Z", "Lcom/litao/slider/NiftySlider;", "Landroid/graphics/Paint;", "indicatorPaint", "Landroid/graphics/Paint;", "drawPaint", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "indicatorWidth", "F", "getIndicatorWidth", "()F", "setIndicatorWidth", "(F)V", "indicatorHeight", "getIndicatorHeight", "setIndicatorHeight", "drawSpace", "I", "getDrawSpace", "()I", "setDrawSpace", "(I)V", "", "Lcom/litao/slider/model/IndicatorIcon;", "iconDrawArray", "Ljava/util/List;", "getIconDrawArray", "()Ljava/util/List;", "setIconDrawArray", "(Ljava/util/List;)V", "Lcom/litao/slider/model/IndicatorText;", "textDrawArray", "getTextDrawArray", "setTextDrawArray", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IndicatorITEffect extends BaseEffect {
    private Paint drawPaint;
    private int drawSpace;
    private List<IndicatorIcon> iconDrawArray;
    private float indicatorHeight;
    private final Paint indicatorPaint;
    private float indicatorWidth;
    private final NiftySlider slider;
    private List<IndicatorText> textDrawArray;

    public IndicatorITEffect(final NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        this.slider = slider;
        Paint paint = new Paint(5);
        this.indicatorPaint = paint;
        this.drawPaint = new Paint(5);
        Utils utils = Utils.INSTANCE;
        this.indicatorWidth = utils.dpToPx(3);
        this.indicatorHeight = utils.dpToPx(16);
        this.drawSpace = utils.dpToPx(12);
        this.iconDrawArray = new ArrayList();
        this.textDrawArray = new ArrayList();
        paint.setStrokeWidth(this.indicatorWidth);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor("#b0bed5"));
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (!slider.isAttachedToWindow()) {
            slider.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.litao.slider.effect.IndicatorITEffect$special$$inlined$doOnAttach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    slider.removeOnAttachStateChangeListener(this);
                    if (this.slider.isRtl()) {
                        s.t0(this.getIconDrawArray());
                        s.t0(this.getTextDrawArray());
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }
            });
        } else if (this.slider.isRtl()) {
            s.t0(getIconDrawArray());
            s.t0(getTextDrawArray());
        }
    }

    private final void drawIcon(int index, Canvas canvas, PointF centrePoint) {
        IndicatorIcon indicatorIcon = (IndicatorIcon) t.F0(index, this.iconDrawArray);
        if (indicatorIcon != null) {
            Drawable icon = indicatorIcon.getIcon();
            int size = indicatorIcon.getSize();
            int tintColor = indicatorIcon.getTintColor();
            if (icon != null) {
                Drawable drawableMutate = icon.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "drawable.mutate()");
                if (tintColor != -1) {
                    a.g(drawableMutate, tintColor);
                }
                drawableMutate.setBounds(0, 0, size, size);
                float f5 = centrePoint.x - (size / 2);
                float f10 = ((centrePoint.y - size) - (this.indicatorHeight / 2)) - this.drawSpace;
                int iSave = canvas.save();
                canvas.translate(f5, f10);
                try {
                    drawableMutate.draw(canvas);
                } finally {
                    canvas.restoreToCount(iSave);
                }
            }
        }
    }

    private final void drawText(int index, Canvas canvas, PointF centrePoint) {
        IndicatorText indicatorText = (IndicatorText) t.F0(index, this.textDrawArray);
        if (indicatorText != null) {
            String text = indicatorText.getText();
            int fontColor = indicatorText.getFontColor();
            float fontSize = indicatorText.getFontSize();
            Paint paint = this.drawPaint;
            paint.setColor(fontColor);
            paint.setTextSize(fontSize);
            paint.setTextAlign(Paint.Align.CENTER);
            Paint.FontMetrics fontMetrics = this.drawPaint.getFontMetrics();
            Intrinsics.checkNotNullExpressionValue(fontMetrics, "drawPaint.getFontMetrics()");
            canvas.drawText(text, centrePoint.x, ((centrePoint.y - (this.indicatorHeight / 2)) - fontMetrics.descent) - this.drawSpace, this.drawPaint);
        }
    }

    public final int getDrawSpace() {
        return this.drawSpace;
    }

    public final List<IndicatorIcon> getIconDrawArray() {
        return this.iconDrawArray;
    }

    public final float getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public final float getIndicatorWidth() {
        return this.indicatorWidth;
    }

    public final List<IndicatorText> getTextDrawArray() {
        return this.textDrawArray;
    }

    public final void setDrawSpace(int i7) {
        this.drawSpace = i7;
    }

    public final void setIconDrawArray(List<IndicatorIcon> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.iconDrawArray = list;
    }

    public final void setIndicatorHeight(float f5) {
        this.indicatorHeight = f5;
    }

    public final void setIndicatorWidth(float f5) {
        this.indicatorPaint.setStrokeWidth(f5);
        this.indicatorWidth = f5;
    }

    public final void setTextDrawArray(List<IndicatorText> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textDrawArray = list;
    }

    @Override // com.litao.slider.effect.BaseEffect, com.litao.slider.SliderEffect
    public boolean dispatchDrawIndicatorBefore(NiftySlider slider, Canvas canvas, RectF trackRect, PointF indicatorPoint, int index) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(indicatorPoint, "indicatorPoint");
        float f5 = indicatorPoint.x;
        float f10 = indicatorPoint.y;
        float f11 = this.indicatorHeight;
        float f12 = 2;
        canvas.drawLine(f5, f10 - (f11 / f12), f5, (f11 / f12) + f10, this.indicatorPaint);
        if (!this.iconDrawArray.isEmpty()) {
            drawIcon(index, canvas, indicatorPoint);
            return true;
        }
        if (this.textDrawArray.isEmpty()) {
            return true;
        }
        drawText(index, canvas, indicatorPoint);
        return true;
    }
}
