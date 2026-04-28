package com.litao.slider;

import W9.l;
import W9.q;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001:\u0003jklB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J/\u0010!\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010\"J/\u0010$\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010%J'\u0010'\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b'\u0010\u001eJ/\u0010+\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010,J/\u0010-\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b/\u0010\u0016J'\u00102\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0013H\u0016¢\u0006\u0004\b2\u00103J'\u00104\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0013H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\n2\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\n2\u0006\u00107\u001a\u00020:H\u0007¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\n2\u0006\u00107\u001a\u00020=H\u0007¢\u0006\u0004\b>\u0010?J-\u0010A\u001a\u00020\n2\u001e\u00107\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0@¢\u0006\u0004\bA\u0010BJ-\u0010C\u001a\u00020\n2\u001e\u00107\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0@¢\u0006\u0004\bC\u0010BJ-\u0010D\u001a\u00020\n2\u001e\u00107\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0@¢\u0006\u0004\bD\u0010BJ-\u0010E\u001a\u00020\n2\u001e\u00107\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0@¢\u0006\u0004\bE\u0010BJ-\u0010F\u001a\u00020\n2\u001e\u00107\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0@¢\u0006\u0004\bF\u0010BJ-\u0010G\u001a\u00020\n2\u001e\u00107\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0@¢\u0006\u0004\bG\u0010BJ!\u0010I\u001a\u00020\n2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u00020\n2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H¢\u0006\u0004\bK\u0010JJ!\u0010L\u001a\u00020\n2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H¢\u0006\u0004\bL\u0010JJ!\u0010M\u001a\u00020\n2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H¢\u0006\u0004\bM\u0010JJ!\u0010N\u001a\u00020\n2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H¢\u0006\u0004\bN\u0010JJ!\u0010O\u001a\u00020\n2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H¢\u0006\u0004\bO\u0010JJ!\u0010P\u001a\u00020\n2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H¢\u0006\u0004\bP\u0010JJ!\u0010Q\u001a\u00020\n2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H¢\u0006\u0004\bQ\u0010JJ!\u0010R\u001a\u00020\n2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H¢\u0006\u0004\bR\u0010JJ\u000f\u0010S\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010\fR\u0018\u0010T\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010X\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR4\u0010[\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0@0Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R4\u0010]\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0@0Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\\R(\u0010^\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H0Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R(\u0010_\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H0Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010\\R(\u0010`\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0H0Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\\R*\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006m"}, d2 = {"Lcom/litao/slider/NiftySlider;", "Lcom/litao/slider/BaseSlider;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LJ9/A;", "updateDirtyData", "()V", "onStartTacking", "onStopTacking", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/RectF;", "trackRect", "", "trackCenter", "onDrawBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;F)V", "onDrawAfter", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "fromUser", "onValueChanged", "(FZ)V", "dispatchDrawInactiveTrackBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;F)Z", "drawInactiveTrackAfter", "inactiveTrackRect", "dispatchDrawTrackBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/RectF;F)Z", "dispatchDrawSecondaryTrackBefore", "drawTrackAfter", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/RectF;F)V", "drawSecondaryTrackAfter", "dispatchDrawIndicatorsBefore", "Landroid/graphics/PointF;", "indicatorPoint", TextureRenderKeys.KEY_IS_INDEX, "dispatchDrawIndicatorBefore", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/PointF;I)Z", "drawIndicatorAfter", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/PointF;I)V", "drawIndicatorsAfter", "cx", "cy", "dispatchDrawThumbBefore", "(Landroid/graphics/Canvas;FF)Z", "drawThumbAfter", "(Landroid/graphics/Canvas;FF)V", "Lcom/litao/slider/NiftySlider$OnValueChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnValueChangeListener", "(Lcom/litao/slider/NiftySlider$OnValueChangeListener;)V", "Lcom/litao/slider/NiftySlider$OnIntValueChangeListener;", "setOnIntValueChangeListener", "(Lcom/litao/slider/NiftySlider$OnIntValueChangeListener;)V", "Lcom/litao/slider/NiftySlider$OnSliderTouchListener;", "setOnSliderTouchListener", "(Lcom/litao/slider/NiftySlider$OnSliderTouchListener;)V", "Lkotlin/Function3;", "addOnValueChangeListener", "(LW9/q;)V", "removeOnValueChangeListener", "clearOnValueChangeListener", "addOnIntValueChangeListener", "removeOnIntValueChangeListener", "clearOnIntValueChangeListener", "Lkotlin/Function1;", "addOnSliderTouchStartListener", "(LW9/l;)V", "removeOnSliderTouchStartListener", "clearOnSliderTouchStartListener", "addOnSliderTouchStopListener", "removeOnSliderTouchStopListener", "clearOnSliderTouchStopListener", "addOnProgressAnimEndListener", "removeOnProgressAnimEndListener", "clearOnProgressAnimEndListener", "onProgressAnimEnd", "valueChangeListener", "Lcom/litao/slider/NiftySlider$OnValueChangeListener;", "intValueChangeListener", "Lcom/litao/slider/NiftySlider$OnIntValueChangeListener;", "sliderTouchListener", "Lcom/litao/slider/NiftySlider$OnSliderTouchListener;", "", "valueChangeListeners", "Ljava/util/List;", "intValueChangeListeners", "sliderTouchStartListeners", "sliderTouchStopListeners", "onProgressAnimEndListener", "Lcom/litao/slider/SliderEffect;", "effect", "Lcom/litao/slider/SliderEffect;", "getEffect", "()Lcom/litao/slider/SliderEffect;", "setEffect", "(Lcom/litao/slider/SliderEffect;)V", "lastChangedValue", "I", "OnIntValueChangeListener", "OnSliderTouchListener", "OnValueChangeListener", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class NiftySlider extends BaseSlider {
    private SliderEffect<NiftySlider> effect;
    private OnIntValueChangeListener intValueChangeListener;
    private List<q> intValueChangeListeners;
    private int lastChangedValue;
    private List<l> onProgressAnimEndListener;
    private OnSliderTouchListener sliderTouchListener;
    private List<l> sliderTouchStartListeners;
    private List<l> sliderTouchStopListeners;
    private OnValueChangeListener valueChangeListener;
    private List<q> valueChangeListeners;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/litao/slider/NiftySlider$OnIntValueChangeListener;", "", "Lcom/litao/slider/NiftySlider;", "slider", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "fromUser", "LJ9/A;", "onValueChange", "(Lcom/litao/slider/NiftySlider;IZ)V", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnIntValueChangeListener {
        void onValueChange(NiftySlider slider, int value, boolean fromUser);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/litao/slider/NiftySlider$OnSliderTouchListener;", "", "Lcom/litao/slider/NiftySlider;", "slider", "LJ9/A;", "onStartTrackingTouch", "(Lcom/litao/slider/NiftySlider;)V", "onStopTrackingTouch", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnSliderTouchListener {
        void onStartTrackingTouch(NiftySlider slider);

        void onStopTrackingTouch(NiftySlider slider);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/litao/slider/NiftySlider$OnValueChangeListener;", "", "Lcom/litao/slider/NiftySlider;", "slider", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "fromUser", "LJ9/A;", "onValueChange", "(Lcom/litao/slider/NiftySlider;FZ)V", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnValueChangeListener {
        void onValueChange(NiftySlider slider, float value, boolean fromUser);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NiftySlider(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void addOnIntValueChangeListener(q listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.intValueChangeListeners.add(listener);
    }

    public final void addOnProgressAnimEndListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onProgressAnimEndListener.add(listener);
    }

    public final void addOnSliderTouchStartListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.sliderTouchStartListeners.add(listener);
    }

    public final void addOnSliderTouchStopListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.sliderTouchStopListeners.add(listener);
    }

    public final void addOnValueChangeListener(q listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.valueChangeListeners.add(listener);
    }

    public final void clearOnIntValueChangeListener(q listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.intValueChangeListeners.add(listener);
    }

    public final void clearOnProgressAnimEndListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onProgressAnimEndListener.clear();
    }

    public final void clearOnSliderTouchStartListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.sliderTouchStartListeners.clear();
    }

    public final void clearOnSliderTouchStopListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.sliderTouchStopListeners.clear();
    }

    public final void clearOnValueChangeListener(q listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.valueChangeListeners.add(listener);
    }

    @Override // com.litao.slider.BaseSlider
    public boolean dispatchDrawInactiveTrackBefore(Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            return sliderEffect.dispatchDrawInactiveTrackBefore(this, canvas, trackRect, trackCenter);
        }
        return false;
    }

    @Override // com.litao.slider.BaseSlider
    public boolean dispatchDrawIndicatorBefore(Canvas canvas, RectF trackRect, PointF indicatorPoint, int index) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(indicatorPoint, "indicatorPoint");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            return sliderEffect.dispatchDrawIndicatorBefore(this, canvas, trackRect, indicatorPoint, index);
        }
        return false;
    }

    @Override // com.litao.slider.BaseSlider
    public boolean dispatchDrawIndicatorsBefore(Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            return sliderEffect.dispatchDrawIndicatorsBefore(this, canvas, trackRect, trackCenter);
        }
        return false;
    }

    @Override // com.litao.slider.BaseSlider
    public boolean dispatchDrawSecondaryTrackBefore(Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(inactiveTrackRect, "inactiveTrackRect");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            return sliderEffect.dispatchDrawSecondaryTrackBefore(this, canvas, trackRect, inactiveTrackRect, trackCenter);
        }
        return false;
    }

    @Override // com.litao.slider.BaseSlider
    public boolean dispatchDrawThumbBefore(Canvas canvas, float cx, float cy) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            return sliderEffect.dispatchDrawThumbBefore(this, canvas, cx, cy);
        }
        return false;
    }

    @Override // com.litao.slider.BaseSlider
    public boolean dispatchDrawTrackBefore(Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(inactiveTrackRect, "inactiveTrackRect");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            return sliderEffect.dispatchDrawTrackBefore(this, canvas, trackRect, inactiveTrackRect, trackCenter);
        }
        return false;
    }

    @Override // com.litao.slider.BaseSlider
    public void drawInactiveTrackAfter(Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.drawInactiveTrackAfter(this, canvas, trackRect, trackCenter);
        }
    }

    @Override // com.litao.slider.BaseSlider
    public void drawIndicatorAfter(Canvas canvas, RectF trackRect, PointF indicatorPoint, int index) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(indicatorPoint, "indicatorPoint");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.drawIndicatorAfter(this, canvas, trackRect, indicatorPoint, index);
        }
    }

    @Override // com.litao.slider.BaseSlider
    public void drawIndicatorsAfter(Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.drawIndicatorsAfter(this, canvas, trackRect, trackCenter);
        }
    }

    @Override // com.litao.slider.BaseSlider
    public void drawSecondaryTrackAfter(Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(inactiveTrackRect, "inactiveTrackRect");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.drawSecondaryTrackAfter(this, canvas, trackRect, inactiveTrackRect, trackCenter);
        }
    }

    @Override // com.litao.slider.BaseSlider
    public void drawThumbAfter(Canvas canvas, float cx, float cy) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.drawThumbAfter(this, canvas, cx, cy);
        }
    }

    @Override // com.litao.slider.BaseSlider
    public void drawTrackAfter(Canvas canvas, RectF trackRect, RectF inactiveTrackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        Intrinsics.checkNotNullParameter(inactiveTrackRect, "inactiveTrackRect");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.drawTrackAfter(this, canvas, trackRect, inactiveTrackRect, trackCenter);
        }
    }

    public final SliderEffect<NiftySlider> getEffect() {
        return this.effect;
    }

    @Override // com.litao.slider.BaseSlider
    public void onDrawAfter(Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.onDrawAfter(canvas, trackRect, trackCenter);
        }
    }

    @Override // com.litao.slider.BaseSlider
    public void onDrawBefore(Canvas canvas, RectF trackRect, float trackCenter) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(trackRect, "trackRect");
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.onDrawBefore(canvas, trackRect, trackCenter);
        }
    }

    @Override // com.litao.slider.BaseSlider
    public void onProgressAnimEnd() {
        super.onProgressAnimEnd();
        Iterator<T> it = this.onProgressAnimEndListener.iterator();
        while (it.hasNext()) {
            ((l) it.next()).invoke(this);
        }
    }

    @Override // com.litao.slider.BaseSlider
    public void onStartTacking() {
        OnSliderTouchListener onSliderTouchListener = this.sliderTouchListener;
        if (onSliderTouchListener != null) {
            onSliderTouchListener.onStartTrackingTouch(this);
        }
        Iterator<T> it = this.sliderTouchStartListeners.iterator();
        while (it.hasNext()) {
            ((l) it.next()).invoke(this);
        }
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.onStartTacking(this);
        }
    }

    @Override // com.litao.slider.BaseSlider
    public void onStopTacking() {
        OnSliderTouchListener onSliderTouchListener = this.sliderTouchListener;
        if (onSliderTouchListener != null) {
            onSliderTouchListener.onStopTrackingTouch(this);
        }
        Iterator<T> it = this.sliderTouchStopListeners.iterator();
        while (it.hasNext()) {
            ((l) it.next()).invoke(this);
        }
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.onStopTacking(this);
        }
    }

    @Override // com.litao.slider.BaseSlider
    public void onValueChanged(float value, boolean fromUser) {
        if (getEnableHapticFeedback() && fromUser && enableStepMode()) {
            if (!getIgnoreGlobalHapticFeedbackSetting() || Build.VERSION.SDK_INT >= 33) {
                performHapticFeedback(1);
            } else {
                performHapticFeedback(1, 2);
            }
        }
        int iB = M4.l.B(value);
        if (this.lastChangedValue != iB) {
            this.lastChangedValue = iB;
            OnIntValueChangeListener onIntValueChangeListener = this.intValueChangeListener;
            if (onIntValueChangeListener != null) {
                onIntValueChangeListener.onValueChange(this, iB, fromUser);
            }
            Iterator<T> it = this.intValueChangeListeners.iterator();
            while (it.hasNext()) {
                ((q) it.next()).invoke(this, Integer.valueOf(iB), Boolean.valueOf(fromUser));
            }
        }
        OnValueChangeListener onValueChangeListener = this.valueChangeListener;
        if (onValueChangeListener != null) {
            onValueChangeListener.onValueChange(this, value, fromUser);
        }
        Iterator<T> it2 = this.valueChangeListeners.iterator();
        while (it2.hasNext()) {
            ((q) it2.next()).invoke(this, Float.valueOf(value), Boolean.valueOf(fromUser));
        }
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.onValueChanged(this, value, fromUser);
        }
    }

    public final void removeOnIntValueChangeListener(q listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.intValueChangeListeners.add(listener);
    }

    public final void removeOnProgressAnimEndListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onProgressAnimEndListener.remove(listener);
    }

    public final void removeOnSliderTouchStartListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.sliderTouchStartListeners.remove(listener);
    }

    public final void removeOnSliderTouchStopListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.sliderTouchStopListeners.remove(listener);
    }

    public final void removeOnValueChangeListener(q listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.valueChangeListeners.add(listener);
    }

    public final void setEffect(SliderEffect<NiftySlider> sliderEffect) {
        this.effect = sliderEffect;
    }

    public final void setOnIntValueChangeListener(OnIntValueChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.intValueChangeListener = listener;
    }

    public final void setOnSliderTouchListener(OnSliderTouchListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.sliderTouchListener = listener;
    }

    public final void setOnValueChangeListener(OnValueChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.valueChangeListener = listener;
    }

    @Override // com.litao.slider.BaseSlider
    public void updateDirtyData() {
        SliderEffect<NiftySlider> sliderEffect = this.effect;
        if (sliderEffect != null) {
            sliderEffect.updateDirtyData();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NiftySlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ NiftySlider(Context context, AttributeSet attributeSet, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? null : attributeSet, (i9 & 4) != 0 ? 0 : i7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NiftySlider(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.checkNotNullParameter(context, "context");
        this.valueChangeListeners = new ArrayList();
        this.intValueChangeListeners = new ArrayList();
        this.sliderTouchStartListeners = new ArrayList();
        this.sliderTouchStopListeners = new ArrayList();
        this.onProgressAnimEndListener = new ArrayList();
        this.lastChangedValue = -1;
    }
}
