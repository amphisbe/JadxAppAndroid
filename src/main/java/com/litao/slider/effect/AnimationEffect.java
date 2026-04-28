package com.litao.slider.effect;

import E.a;
import E5.b;
import M.AbstractC0561e0;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import c0.RunnableC1022d;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.litao.slider.NiftySlider;
import com.litao.slider.anim.SliderValueAnimation;
import com.litao.slider.effect.AnimationEffect;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 f2\u00020\u0001:\u0002fgB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J'\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\rH\u0003¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R*\u0010)\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020(8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\"\u00102\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\"\u0010;\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00103\u001a\u0004\b<\u00105\"\u0004\b=\u00107R\"\u0010>\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00103\u001a\u0004\b?\u00105\"\u0004\b@\u00107R\"\u0010A\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00103\u001a\u0004\bB\u00105\"\u0004\bC\u00107R\"\u0010D\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u00103\u001a\u0004\bE\u00105\"\u0004\bF\u00107R\"\u0010G\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00103\u001a\u0004\bH\u00105\"\u0004\bI\u00107R\"\u0010J\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u00103\u001a\u0004\bK\u00105\"\u0004\bL\u00107R\"\u0010M\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u00103\u001a\u0004\bN\u00105\"\u0004\bO\u00107R\"\u0010P\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u00103\u001a\u0004\bQ\u00105\"\u0004\bR\u00107R\"\u0010S\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u00103\u001a\u0004\bT\u00105\"\u0004\bU\u00107R\"\u0010V\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u00103\u001a\u0004\bW\u00105\"\u0004\bX\u00107R\"\u0010Y\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u00103\u001a\u0004\bZ\u00105\"\u0004\b[\u00107R\"\u0010\\\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u00103\u001a\u0004\b]\u00105\"\u0004\b^\u00107R$\u0010`\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010e¨\u0006h"}, d2 = {"Lcom/litao/slider/effect/AnimationEffect;", "Lcom/litao/slider/effect/BaseEffect;", "Lcom/litao/slider/NiftySlider;", "slider", "<init>", "(Lcom/litao/slider/NiftySlider;)V", "LJ9/A;", "onStartTacking", "onStopTacking", "", "isReversed", "startAnim", "(Z)V", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "animationUpdate", "(F)V", "Landroid/animation/TimeInterpolator;", "interpolator", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "updateTrackHeight", "updateThumbSize", "updateThumbColor", "updateTrackColor", "updateInactiveTrackColor", "", "srcValue", "targetValue", "fraction", "getValueByFraction", "(IIF)F", "srcColor", "targetColor", "getColorByFraction", "(IIF)I", "Lcom/litao/slider/NiftySlider;", "Lcom/litao/slider/anim/SliderValueAnimation;", "sliderAnimation", "Lcom/litao/slider/anim/SliderValueAnimation;", "", "animDuration", "J", "getAnimDuration", "()J", "setAnimDuration", "(J)V", "endAnimDelay", "getEndAnimDelay", "setEndAnimDelay", "srcTrackHeight", "I", "getSrcTrackHeight", "()I", "setSrcTrackHeight", "(I)V", "srcThumbRadius", "getSrcThumbRadius", "setSrcThumbRadius", "srcThumbWidth", "getSrcThumbWidth", "setSrcThumbWidth", "srcThumbHeight", "getSrcThumbHeight", "setSrcThumbHeight", "srcThumbColor", "getSrcThumbColor", "setSrcThumbColor", "srcTrackColor", "getSrcTrackColor", "setSrcTrackColor", "srcInactiveTrackColor", "getSrcInactiveTrackColor", "setSrcInactiveTrackColor", "targetTrackHeight", "getTargetTrackHeight", "setTargetTrackHeight", "targetThumbRadius", "getTargetThumbRadius", "setTargetThumbRadius", "targetThumbWidth", "getTargetThumbWidth", "setTargetThumbWidth", "targetThumbHeight", "getTargetThumbHeight", "setTargetThumbHeight", "targetThumbColor", "getTargetThumbColor", "setTargetThumbColor", "targetTrackColor", "getTargetTrackColor", "setTargetTrackColor", "targetInactiveTrackColor", "getTargetInactiveTrackColor", "setTargetInactiveTrackColor", "Lcom/litao/slider/effect/AnimationEffect$OnAnimationChangeListener;", "animationListener", "Lcom/litao/slider/effect/AnimationEffect$OnAnimationChangeListener;", "getAnimationListener", "()Lcom/litao/slider/effect/AnimationEffect$OnAnimationChangeListener;", "setAnimationListener", "(Lcom/litao/slider/effect/AnimationEffect$OnAnimationChangeListener;)V", "Companion", "OnAnimationChangeListener", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AnimationEffect extends BaseEffect {
    public static final int UNSET = -1;
    public static final int UNSET_COLOR = Integer.MAX_VALUE;
    private long animDuration;
    private OnAnimationChangeListener animationListener;
    private long endAnimDelay;
    private final NiftySlider slider;
    private final SliderValueAnimation sliderAnimation;
    private int srcInactiveTrackColor;
    private int srcThumbColor;
    private int srcThumbHeight;
    private int srcThumbRadius;
    private int srcThumbWidth;
    private int srcTrackColor;
    private int srcTrackHeight;
    private int targetInactiveTrackColor;
    private int targetThumbColor;
    private int targetThumbHeight;
    private int targetThumbRadius;
    private int targetThumbWidth;
    private int targetTrackColor;
    private int targetTrackHeight;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/litao/slider/effect/AnimationEffect$OnAnimationChangeListener;", "", "Lcom/litao/slider/NiftySlider;", "slider", "LJ9/A;", "onEnd", "(Lcom/litao/slider/NiftySlider;)V", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnAnimationChangeListener {
        void onEnd(NiftySlider slider);
    }

    public AnimationEffect(NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        this.slider = slider;
        final SliderValueAnimation sliderValueAnimation = new SliderValueAnimation();
        this.sliderAnimation = sliderValueAnimation;
        this.animDuration = 500L;
        this.srcTrackHeight = -1;
        this.srcThumbRadius = -1;
        this.srcThumbWidth = -1;
        this.srcThumbHeight = -1;
        this.srcThumbColor = Integer.MAX_VALUE;
        this.srcTrackColor = Integer.MAX_VALUE;
        this.srcInactiveTrackColor = Integer.MAX_VALUE;
        this.targetTrackHeight = -1;
        this.targetThumbRadius = -1;
        this.targetThumbWidth = -1;
        this.targetThumbHeight = -1;
        this.targetThumbColor = Integer.MAX_VALUE;
        this.targetTrackColor = Integer.MAX_VALUE;
        this.targetInactiveTrackColor = Integer.MAX_VALUE;
        sliderValueAnimation.addUpdateListener(new b(4, this, sliderValueAnimation));
        sliderValueAnimation.addListener(new Animator.AnimatorListener() { // from class: com.litao.slider.effect.AnimationEffect$_init_$lambda$2$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                AnimationEffect.OnAnimationChangeListener animationListener;
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (sliderValueAnimation.getIsAnimReversed()) {
                    NiftySlider niftySlider = this.slider;
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    if (!niftySlider.isAttachedToWindow() || (animationListener = this.getAnimationListener()) == null) {
                        return;
                    }
                    animationListener.onEnd(this.slider);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }
        });
    }

    private final int getColorByFraction(int srcColor, int targetColor, float fraction) {
        return a.c(fraction, srcColor, targetColor);
    }

    private final float getValueByFraction(int srcValue, int targetValue, float fraction) {
        return ((targetValue - srcValue) * fraction) + srcValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lambda$2$lambda$0(AnimationEffect this$0, SliderValueAnimation this_apply, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.animationUpdate(this_apply.getAnimatedValueAbsolute());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnim$lambda$4$lambda$3(AnimationEffect this$0, SliderValueAnimation this_apply) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        NiftySlider niftySlider = this$0.slider;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (niftySlider.isAttachedToWindow()) {
            this_apply.reverse();
        }
    }

    private final void updateInactiveTrackColor(float value) {
        int i7 = this.targetInactiveTrackColor;
        if (i7 != Integer.MAX_VALUE) {
            NiftySlider niftySlider = this.slider;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(getColorByFraction(this.srcInactiveTrackColor, i7, value));
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(\n               …      )\n                )");
            niftySlider.setTrackInactiveTintList(colorStateListValueOf);
        }
    }

    private final void updateThumbColor(float value) {
        int i7 = this.targetThumbColor;
        if (i7 != Integer.MAX_VALUE) {
            NiftySlider niftySlider = this.slider;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(getColorByFraction(this.srcThumbColor, i7, value));
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(getColorByFracti…targetThumbColor, value))");
            niftySlider.setThumbTintList(colorStateListValueOf);
        }
    }

    private final void updateThumbSize(float value) {
        if (this.targetThumbWidth == -1 && this.targetThumbHeight == -1) {
            int i7 = this.targetThumbRadius;
            if (i7 != -1) {
                this.slider.setThumbRadius((int) getValueByFraction(this.srcThumbRadius, i7, value));
                return;
            }
            return;
        }
        int i9 = this.targetThumbHeight;
        int valueByFraction = i9 >= 0 ? (int) getValueByFraction(this.srcThumbHeight, i9, value) : this.srcThumbHeight;
        int i10 = this.targetThumbWidth;
        int valueByFraction2 = i10 >= 0 ? (int) getValueByFraction(this.srcThumbWidth, i10, value) : this.srcThumbWidth;
        int i11 = this.targetThumbRadius;
        this.slider.setThumbWidthAndHeight(valueByFraction2, valueByFraction, i11 >= 0 ? (int) getValueByFraction(this.srcThumbRadius, i11, value) : this.srcThumbRadius);
    }

    private final void updateTrackColor(float value) {
        int i7 = this.targetTrackColor;
        if (i7 != Integer.MAX_VALUE) {
            NiftySlider niftySlider = this.slider;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(getColorByFraction(this.srcTrackColor, i7, value));
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(getColorByFracti…targetTrackColor, value))");
            niftySlider.setTrackTintList(colorStateListValueOf);
        }
    }

    private final void updateTrackHeight(float value) {
        int i7 = this.targetTrackHeight;
        if (i7 != -1) {
            this.slider.setTrackThickness((int) getValueByFraction(this.srcTrackHeight, i7, value));
        }
    }

    public final void animationUpdate(float value) {
        updateTrackHeight(value);
        updateThumbSize(value);
        updateThumbColor(value);
        updateTrackColor(value);
        updateInactiveTrackColor(value);
        this.slider.postInvalidate();
    }

    public final long getAnimDuration() {
        return this.animDuration;
    }

    public final OnAnimationChangeListener getAnimationListener() {
        return this.animationListener;
    }

    public final long getEndAnimDelay() {
        return this.endAnimDelay;
    }

    public final int getSrcInactiveTrackColor() {
        return this.srcInactiveTrackColor;
    }

    public final int getSrcThumbColor() {
        return this.srcThumbColor;
    }

    public final int getSrcThumbHeight() {
        return this.srcThumbHeight;
    }

    public final int getSrcThumbRadius() {
        return this.srcThumbRadius;
    }

    public final int getSrcThumbWidth() {
        return this.srcThumbWidth;
    }

    public final int getSrcTrackColor() {
        return this.srcTrackColor;
    }

    public final int getSrcTrackHeight() {
        return this.srcTrackHeight;
    }

    public final int getTargetInactiveTrackColor() {
        return this.targetInactiveTrackColor;
    }

    public final int getTargetThumbColor() {
        return this.targetThumbColor;
    }

    public final int getTargetThumbHeight() {
        return this.targetThumbHeight;
    }

    public final int getTargetThumbRadius() {
        return this.targetThumbRadius;
    }

    public final int getTargetThumbWidth() {
        return this.targetThumbWidth;
    }

    public final int getTargetTrackColor() {
        return this.targetTrackColor;
    }

    public final int getTargetTrackHeight() {
        return this.targetTrackHeight;
    }

    public final void setAnimDuration(long j) {
        this.animDuration = j;
        this.sliderAnimation.setDuration(j);
    }

    public final void setAnimationListener(OnAnimationChangeListener onAnimationChangeListener) {
        this.animationListener = onAnimationChangeListener;
    }

    public final void setEndAnimDelay(long j) {
        this.endAnimDelay = j;
    }

    public final void setInterpolator(TimeInterpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.sliderAnimation.setInterpolator(interpolator);
    }

    public final void setSrcInactiveTrackColor(int i7) {
        this.srcInactiveTrackColor = i7;
    }

    public final void setSrcThumbColor(int i7) {
        this.srcThumbColor = i7;
    }

    public final void setSrcThumbHeight(int i7) {
        this.srcThumbHeight = i7;
    }

    public final void setSrcThumbRadius(int i7) {
        this.srcThumbRadius = i7;
    }

    public final void setSrcThumbWidth(int i7) {
        this.srcThumbWidth = i7;
    }

    public final void setSrcTrackColor(int i7) {
        this.srcTrackColor = i7;
    }

    public final void setSrcTrackHeight(int i7) {
        this.srcTrackHeight = i7;
    }

    public final void setTargetInactiveTrackColor(int i7) {
        this.targetInactiveTrackColor = i7;
    }

    public final void setTargetThumbColor(int i7) {
        this.targetThumbColor = i7;
    }

    public final void setTargetThumbHeight(int i7) {
        this.targetThumbHeight = i7;
    }

    public final void setTargetThumbRadius(int i7) {
        this.targetThumbRadius = i7;
    }

    public final void setTargetThumbWidth(int i7) {
        this.targetThumbWidth = i7;
    }

    public final void setTargetTrackColor(int i7) {
        this.targetTrackColor = i7;
    }

    public final void setTargetTrackHeight(int i7) {
        this.targetTrackHeight = i7;
    }

    public final void startAnim(boolean isReversed) {
        SliderValueAnimation sliderValueAnimation = this.sliderAnimation;
        if (!isReversed) {
            sliderValueAnimation.start();
            return;
        }
        long j = this.endAnimDelay;
        if (j > 0) {
            this.slider.postDelayed(new RunnableC1022d(19, this, sliderValueAnimation), j);
        } else {
            sliderValueAnimation.reverse();
        }
    }

    @Override // com.litao.slider.effect.BaseEffect, com.litao.slider.SliderEffect
    public void onStartTacking(NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        super.onStartTacking(slider);
        startAnim(false);
    }

    @Override // com.litao.slider.effect.BaseEffect, com.litao.slider.SliderEffect
    public void onStopTacking(NiftySlider slider) {
        Intrinsics.checkNotNullParameter(slider, "slider");
        super.onStopTacking(slider);
        startAnim(true);
    }
}
