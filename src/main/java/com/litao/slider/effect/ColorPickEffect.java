package com.litao.slider.effect;

import E.a;
import K9.AbstractC0528l;
import M.AbstractC0561e0;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.litao.slider.BaseSlider;
import com.litao.slider.NiftySlider;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 /2\u00020\u0001:\u0002/0B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/litao/slider/effect/ColorPickEffect;", "Lcom/litao/slider/effect/BaseEffect;", "Lcom/litao/slider/NiftySlider;", "slider", "<init>", "(Lcom/litao/slider/NiftySlider;)V", "Landroid/graphics/RectF;", "trackRect", "LJ9/A;", "maybeCreateShader", "(Landroid/graphics/RectF;)V", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "calculateColor", "(F)I", "", "fromUser", "onValueChanged", "(Lcom/litao/slider/NiftySlider;FZ)V", "Landroid/graphics/Canvas;", "canvas", "inactiveTrackRect", "trackCenter", "dispatchDrawTrackBefore", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/RectF;F)Z", "dispatchDrawInactiveTrackBefore", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;F)Z", "", "colors", "updateColors", "([I)V", "Lcom/litao/slider/NiftySlider;", "Landroid/graphics/Paint;", "colorTrackPaint", "Landroid/graphics/Paint;", "Landroid/graphics/LinearGradient;", "colorShader", "Landroid/graphics/LinearGradient;", "[I", "Lcom/litao/slider/effect/ColorPickEffect$OnColorValueChangeListener;", "colorValueChangeListener", "Lcom/litao/slider/effect/ColorPickEffect$OnColorValueChangeListener;", "getColorValueChangeListener", "()Lcom/litao/slider/effect/ColorPickEffect$OnColorValueChangeListener;", "setColorValueChangeListener", "(Lcom/litao/slider/effect/ColorPickEffect$OnColorValueChangeListener;)V", "Companion", "OnColorValueChangeListener", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ColorPickEffect extends BaseEffect {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int[] DEFAULT_COLORS = {-65536, -65281, -16776961, -16711681, -16711936, -256, -65536};
    private LinearGradient colorShader;
    private final Paint colorTrackPaint;
    private OnColorValueChangeListener colorValueChangeListener;
    private int[] colors;
    private final NiftySlider slider;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/litao/slider/effect/ColorPickEffect$Companion;", "", "()V", "DEFAULT_COLORS", "", "getDEFAULT_COLORS", "()[I", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int[] getDEFAULT_COLORS() {
            return ColorPickEffect.DEFAULT_COLORS;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/litao/slider/effect/ColorPickEffect$OnColorValueChangeListener;", "", "Lcom/litao/slider/NiftySlider;", "slider", "", TtmlNode.ATTR_TTS_COLOR, "", "fromUser", "LJ9/A;", "onColorValueChange", "(Lcom/litao/slider/NiftySlider;IZ)V", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnColorValueChangeListener {
        void onColorValueChange(NiftySlider slider, int color, boolean fromUser);
    }

    public ColorPickEffect(final NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        this.slider = slider;
        Paint paint = new Paint(5);
        this.colorTrackPaint = paint;
        this.colors = DEFAULT_COLORS;
        paint.setStyle(Paint.Style.FILL);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (!slider.isAttachedToWindow()) {
            slider.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.litao.slider.effect.ColorPickEffect$special$$inlined$doOnAttach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    slider.removeOnAttachStateChangeListener(this);
                    if (this.slider.isRtl()) {
                        AbstractC0528l.B0(this.colors);
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }
            });
        } else if (this.slider.isRtl()) {
            AbstractC0528l.B0(this.colors);
        }
    }

    private final int calculateColor(float value) {
        int[] iArr = this.colors;
        int length = iArr.length - 1;
        float f5 = 1.0f / length;
        int i7 = (int) (value / f5);
        return i7 >= length ? iArr[i7] : a.c((value % f5) / f5, iArr[i7], iArr[i7 + 1]);
    }

    private final void maybeCreateShader(RectF trackRect) {
        LinearGradient linearGradient;
        if (this.colorShader == null) {
            if (this.slider.isVertical()) {
                float f5 = 2;
                linearGradient = new LinearGradient(trackRect.width() / f5, trackRect.bottom, trackRect.width() / f5, trackRect.top, this.colors, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                linearGradient = new LinearGradient(0.0f, 0.0f, trackRect.width(), 0.0f, this.colors, (float[]) null, Shader.TileMode.CLAMP);
            }
            this.colorShader = linearGradient;
            this.colorTrackPaint.setShader(linearGradient);
        }
    }

    @Override // com.litao.slider.effect.BaseEffect, com.litao.slider.SliderEffect
    public boolean dispatchDrawTrackBefore(NiftySlider slider, Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(inactiveTrackRect, "inactiveTrackRect");
        return true;
    }

    public final OnColorValueChangeListener getColorValueChangeListener() {
        return this.colorValueChangeListener;
    }

    public final void setColorValueChangeListener(OnColorValueChangeListener onColorValueChangeListener) {
        this.colorValueChangeListener = onColorValueChangeListener;
    }

    public final void updateColors(int[] colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        if (this.slider.isRtl()) {
            AbstractC0528l.B0(colors);
        }
        this.colors = colors;
        this.colorShader = null;
        this.slider.invalidate();
    }

    @Override // com.litao.slider.effect.BaseEffect, com.litao.slider.SliderEffect
    public boolean dispatchDrawInactiveTrackBefore(NiftySlider slider, Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        maybeCreateShader(trackRect);
        canvas.drawRoundRect(trackRect, trackRect.height() / 2.0f, trackRect.height() / 2.0f, this.colorTrackPaint);
        return true;
    }

    @Override // com.litao.slider.effect.BaseEffect, com.litao.slider.SliderEffect
    public void onValueChanged(NiftySlider slider, float value, boolean fromUser) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        super.onValueChanged(slider, value, fromUser);
        OnColorValueChangeListener onColorValueChangeListener = this.colorValueChangeListener;
        if (onColorValueChangeListener != null) {
            onColorValueChangeListener.onColorValueChange(slider, calculateColor(BaseSlider.percentValue$default(slider, 0.0f, 1, null)), fromUser);
        }
    }
}
