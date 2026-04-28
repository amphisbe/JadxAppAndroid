package com.litao.slider.anim;

import android.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/litao/slider/anim/SliderValueAnimation;", "Landroid/animation/ValueAnimator;", "<init>", "()V", "", "getAnimatedValue", "()Ljava/lang/Object;", "", "getAnimatedValueAbsolute", "()F", "LJ9/A;", "start", "reverse", "", "isReversed", "()Z", "isAnimReversed", "Z", "Companion", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SliderValueAnimation extends ValueAnimator {
    public static final long DEFAULT_DURATION = 500;
    private boolean isAnimReversed;

    public SliderValueAnimation() {
        setFloatValues(0.0f, 1.0f);
        setDuration(500L);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        Object animatedValue = super.getAnimatedValue();
        Intrinsics.checkNotNullExpressionValue(animatedValue, "super.getAnimatedValue()");
        return animatedValue;
    }

    public final float getAnimatedValueAbsolute() {
        return Float.parseFloat(getAnimatedValue().toString());
    }

    /* JADX INFO: renamed from: isReversed, reason: from getter */
    public final boolean getIsAnimReversed() {
        return this.isAnimReversed;
    }

    @Override // android.animation.ValueAnimator
    public void reverse() {
        this.isAnimReversed = true;
        super.reverse();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void start() {
        this.isAnimReversed = false;
        super.start();
    }
}
