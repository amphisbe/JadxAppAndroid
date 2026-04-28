package com.litao.slider.effect;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.litao.slider.NiftySlider;
import com.litao.slider.SliderEffect;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\bJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010 \u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010#J7\u0010$\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010\u001bJ7\u0010%\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010\u001dJ'\u0010&\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J'\u0010(\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010'J/\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0018J7\u0010.\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J7\u00100\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u00101J/\u00102\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0016J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0004¨\u00065"}, d2 = {"Lcom/litao/slider/effect/BaseEffect;", "Lcom/litao/slider/SliderEffect;", "Lcom/litao/slider/NiftySlider;", "<init>", "()V", "slider", "LJ9/A;", "onStartTacking", "(Lcom/litao/slider/NiftySlider;)V", "onStopTacking", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "fromUser", "onValueChanged", "(Lcom/litao/slider/NiftySlider;FZ)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/RectF;", "trackRect", "trackCenter", "dispatchDrawInactiveTrackBefore", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;F)Z", "drawInactiveTrackAfter", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;F)V", "inactiveTrackRect", "dispatchDrawTrackBefore", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/RectF;F)Z", "drawTrackAfter", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/RectF;F)V", "cx", "cy", "dispatchDrawThumbBefore", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;FF)Z", "drawThumbAfter", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;FF)V", "dispatchDrawSecondaryTrackBefore", "drawSecondaryTrackAfter", "onDrawBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;F)V", "onDrawAfter", "drawIndicatorsAfter", "Landroid/graphics/PointF;", "indicatorPoint", "", TextureRenderKeys.KEY_IS_INDEX, "drawIndicatorAfter", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/PointF;I)V", "dispatchDrawIndicatorBefore", "(Lcom/litao/slider/NiftySlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/PointF;I)Z", "dispatchDrawIndicatorsBefore", "updateDirtyData", "Companion", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BaseEffect implements SliderEffect<NiftySlider> {
    public static final int HIGH_QUALITY_FLAGS = 5;

    @Override // com.litao.slider.SliderEffect
    public boolean dispatchDrawInactiveTrackBefore(NiftySlider slider, Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        return false;
    }

    @Override // com.litao.slider.SliderEffect
    public boolean dispatchDrawIndicatorBefore(NiftySlider slider, Canvas canvas, RectF trackRect, PointF indicatorPoint, int index) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(indicatorPoint, "indicatorPoint");
        return false;
    }

    @Override // com.litao.slider.SliderEffect
    public boolean dispatchDrawIndicatorsBefore(NiftySlider slider, Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        return false;
    }

    @Override // com.litao.slider.SliderEffect
    public boolean dispatchDrawSecondaryTrackBefore(NiftySlider slider, Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(inactiveTrackRect, "inactiveTrackRect");
        return false;
    }

    @Override // com.litao.slider.SliderEffect
    public boolean dispatchDrawThumbBefore(NiftySlider slider, Canvas canvas, float cx, float cy) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        return false;
    }

    @Override // com.litao.slider.SliderEffect
    public boolean dispatchDrawTrackBefore(NiftySlider slider, Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(inactiveTrackRect, "inactiveTrackRect");
        return false;
    }

    @Override // com.litao.slider.SliderEffect
    public void drawInactiveTrackAfter(NiftySlider slider, Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
    }

    @Override // com.litao.slider.SliderEffect
    public void drawIndicatorAfter(NiftySlider slider, Canvas canvas, RectF trackRect, PointF indicatorPoint, int index) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(indicatorPoint, "indicatorPoint");
    }

    @Override // com.litao.slider.SliderEffect
    public void drawIndicatorsAfter(NiftySlider slider, Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
    }

    @Override // com.litao.slider.SliderEffect
    public void drawSecondaryTrackAfter(NiftySlider slider, Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(inactiveTrackRect, "inactiveTrackRect");
    }

    @Override // com.litao.slider.SliderEffect
    public void drawThumbAfter(NiftySlider slider, Canvas canvas, float cx, float cy) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // com.litao.slider.SliderEffect
    public void drawTrackAfter(NiftySlider slider, Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(inactiveTrackRect, "inactiveTrackRect");
    }

    @Override // com.litao.slider.SliderEffect
    public void onDrawAfter(Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
    }

    @Override // com.litao.slider.SliderEffect
    public void onDrawBefore(Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
    }

    @Override // com.litao.slider.SliderEffect
    public void onStartTacking(NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
    }

    @Override // com.litao.slider.SliderEffect
    public void onStopTacking(NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
    }

    @Override // com.litao.slider.SliderEffect
    public void onValueChanged(NiftySlider slider, float value, boolean fromUser) {
        Intrinsics.checkNotNullParameter(slider, "slider");
    }

    @Override // com.litao.slider.SliderEffect
    public void updateDirtyData() {
    }
}
