package com.litao.slider;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.litao.slider.BaseSlider;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\u0007J'\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0016\u0010\u0015J/\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b \u0010\u001dJ7\u0010!\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b!\u0010\u001fJ/\u0010$\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\tH&¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\tH&¢\u0006\u0004\b&\u0010'J/\u0010(\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b(\u0010\u0018J7\u0010-\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010.J7\u0010/\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b/\u00100J/\u00101\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b1\u0010\u001aJ\u000f\u00102\u001a\u00020\u0005H&¢\u0006\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/litao/slider/SliderEffect;", "Lcom/litao/slider/BaseSlider;", "T", "", "slider", "LJ9/A;", "onStartTacking", "(Lcom/litao/slider/BaseSlider;)V", "onStopTacking", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "fromUser", "onValueChanged", "(Lcom/litao/slider/BaseSlider;FZ)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/RectF;", "trackRect", "trackCenter", "onDrawBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;F)V", "onDrawAfter", "dispatchDrawInactiveTrackBefore", "(Lcom/litao/slider/BaseSlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;F)Z", "drawInactiveTrackAfter", "(Lcom/litao/slider/BaseSlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;F)V", "inactiveTrackRect", "dispatchDrawTrackBefore", "(Lcom/litao/slider/BaseSlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/RectF;F)Z", "drawTrackAfter", "(Lcom/litao/slider/BaseSlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/RectF;F)V", "dispatchDrawSecondaryTrackBefore", "drawSecondaryTrackAfter", "cx", "cy", "dispatchDrawThumbBefore", "(Lcom/litao/slider/BaseSlider;Landroid/graphics/Canvas;FF)Z", "drawThumbAfter", "(Lcom/litao/slider/BaseSlider;Landroid/graphics/Canvas;FF)V", "dispatchDrawIndicatorsBefore", "Landroid/graphics/PointF;", "indicatorPoint", "", TextureRenderKeys.KEY_IS_INDEX, "dispatchDrawIndicatorBefore", "(Lcom/litao/slider/BaseSlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/PointF;I)Z", "drawIndicatorAfter", "(Lcom/litao/slider/BaseSlider;Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/PointF;I)V", "drawIndicatorsAfter", "updateDirtyData", "()V", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface SliderEffect<T extends BaseSlider> {
    boolean dispatchDrawInactiveTrackBefore(T slider, Canvas canvas, RectF trackRect, float trackCenter);

    boolean dispatchDrawIndicatorBefore(T slider, Canvas canvas, RectF trackRect, PointF indicatorPoint, int index);

    boolean dispatchDrawIndicatorsBefore(T slider, Canvas canvas, RectF trackRect, float trackCenter);

    boolean dispatchDrawSecondaryTrackBefore(T slider, Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter);

    boolean dispatchDrawThumbBefore(T slider, Canvas canvas, float cx, float cy);

    boolean dispatchDrawTrackBefore(T slider, Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter);

    void drawInactiveTrackAfter(T slider, Canvas canvas, RectF trackRect, float trackCenter);

    void drawIndicatorAfter(T slider, Canvas canvas, RectF trackRect, PointF indicatorPoint, int index);

    void drawIndicatorsAfter(T slider, Canvas canvas, RectF trackRect, float trackCenter);

    void drawSecondaryTrackAfter(T slider, Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter);

    void drawThumbAfter(T slider, Canvas canvas, float cx, float cy);

    void drawTrackAfter(T slider, Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter);

    void onDrawAfter(Canvas canvas, RectF trackRect, float trackCenter);

    void onDrawBefore(Canvas canvas, RectF trackRect, float trackCenter);

    void onStartTacking(T slider);

    void onStopTacking(T slider);

    void onValueChanged(T slider, float value, boolean fromUser);

    void updateDirtyData();
}
