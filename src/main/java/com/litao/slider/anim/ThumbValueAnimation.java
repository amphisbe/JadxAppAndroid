package com.litao.slider.anim;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/litao/slider/anim/ThumbValueAnimation;", "Landroid/animation/ValueAnimator;", "<init>", "()V", "", "animated", "LJ9/A;", "executeHide", "(Z)V", "executeShow", "", "getAnimatedValue", "()Ljava/lang/Object;", "", "getAnimatedValueAbsolute", "()F", "", "delayMillis", "hide", "(ZJ)V", "show", "toggle", "isThumbHidden", "()Z", "Z", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Companion", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ThumbValueAnimation extends ValueAnimator {
    public static final long DEFAULT_DURATION = 300;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean isThumbHidden;

    public ThumbValueAnimation() {
        setFloatValues(1.0f, 0.0f);
        setDuration(300L);
    }

    private final void executeHide(boolean animated) {
        this.isThumbHidden = true;
        if (animated) {
            start();
        } else {
            setCurrentPlayTime(getDuration());
        }
    }

    private final void executeShow(boolean animated) {
        this.isThumbHidden = false;
        if (animated) {
            reverse();
        } else {
            setCurrentPlayTime(0L);
        }
    }

    public static /* synthetic */ void hide$default(ThumbValueAnimation thumbValueAnimation, boolean z3, long j, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z3 = true;
        }
        if ((i7 & 2) != 0) {
            j = 0;
        }
        thumbValueAnimation.hide(z3, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hide$lambda$0(ThumbValueAnimation this$0, boolean z3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.executeHide(z3);
    }

    public static /* synthetic */ void show$default(ThumbValueAnimation thumbValueAnimation, boolean z3, long j, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z3 = true;
        }
        if ((i7 & 2) != 0) {
            j = 0;
        }
        thumbValueAnimation.show(z3, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$1(ThumbValueAnimation this$0, boolean z3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.executeShow(z3);
    }

    public static /* synthetic */ void toggle$default(ThumbValueAnimation thumbValueAnimation, boolean z3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z3 = true;
        }
        thumbValueAnimation.toggle(z3);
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

    public final void hide(boolean animated, long delayMillis) {
        this.handler.removeCallbacksAndMessages(null);
        if (isRunning()) {
            end();
        }
        if (this.isThumbHidden) {
            cancel();
        } else {
            this.handler.postDelayed(new a(this, animated, 1), delayMillis);
        }
    }

    public final boolean isThumbHidden() {
        return this.isThumbHidden && !isRunning();
    }

    public final void show(boolean animated, long delayMillis) {
        this.handler.removeCallbacksAndMessages(null);
        if (isRunning()) {
            end();
        }
        if (this.isThumbHidden) {
            this.handler.postDelayed(new a(this, animated, 0), delayMillis);
        } else {
            cancel();
        }
    }

    public final void toggle(boolean animated) {
        if (this.isThumbHidden) {
            show$default(this, animated, 0L, 2, null);
        } else {
            hide$default(this, animated, 0L, 2, null);
        }
    }
}
