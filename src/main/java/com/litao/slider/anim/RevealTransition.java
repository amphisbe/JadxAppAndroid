package com.litao.slider.anim;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import androidx.transition.I;
import androidx.transition.W;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0003$#%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\r\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u000f\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0012\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001b¨\u0006&"}, d2 = {"Lcom/litao/slider/anim/RevealTransition;", "Landroidx/transition/W;", "Lcom/litao/slider/anim/ITipTransition;", "<init>", "()V", "Landroid/view/ViewGroup;", "sceneRoot", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroidx/transition/I;", "startValues", "endValues", "Landroid/animation/Animator;", "onAppear", "(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/I;Landroidx/transition/I;)Landroid/animation/Animator;", "onDisappear", "", "sliderViewY", "tipViewBottomY", "LJ9/A;", "updateLocation", "(FF)V", "centerX", "F", "getCenterX", "()F", "setCenterX", "(F)V", "centerY", "getCenterY", "setCenterY", "getTipViewBottomY", "setTipViewBottomY", "getSliderViewY", "setSliderViewY", "Companion", "AnimatorListenerWrapper", "NoPauseAnimator", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RevealTransition extends W implements ITipTransition {
    private static final float DEFAULT_CENTER = 0.5f;
    private static final String TAG = "RevealTransition";
    private float centerX = DEFAULT_CENTER;
    private float centerY = DEFAULT_CENTER;
    private float sliderViewY;
    private float tipViewBottomY;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/litao/slider/anim/RevealTransition$AnimatorListenerWrapper;", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "mAnimator", "mListener", "<init>", "(Landroid/animation/Animator;Landroid/animation/Animator$AnimatorListener;)V", "animation", "", "isReverse", "LJ9/A;", "onAnimationStart", "(Landroid/animation/Animator;Z)V", "onAnimationEnd", "animator", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationRepeat", "Landroid/animation/Animator;", "Landroid/animation/Animator$AnimatorListener;", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AnimatorListenerWrapper implements Animator.AnimatorListener {
        private final Animator mAnimator;
        private final Animator.AnimatorListener mListener;

        public AnimatorListenerWrapper(Animator mAnimator, Animator.AnimatorListener mListener) {
            Intrinsics.checkNotNullParameter(mAnimator, "mAnimator");
            Intrinsics.checkNotNullParameter(mListener, "mListener");
            this.mAnimator = mAnimator;
            this.mListener = mListener;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.mListener.onAnimationCancel(this.mAnimator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation, boolean isReverse) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation, isReverse);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.mListener.onAnimationRepeat(this.mAnimator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation, boolean isReverse) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationStart(animation, isReverse);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.mListener.onAnimationEnd(this.mAnimator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.mListener.onAnimationStart(this.mAnimator);
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0013j\b\u0012\u0004\u0012\u00020\u0005`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u000bJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\tJ\u0017\u0010 \u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u000bJ\u000f\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010\u000bJ\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010/R \u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/litao/slider/anim/RevealTransition$NoPauseAnimator;", "Landroid/animation/Animator;", "mAnimator", "<init>", "(Landroid/animation/Animator;)V", "Landroid/animation/Animator$AnimatorListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LJ9/A;", "addListener", "(Landroid/animation/Animator$AnimatorListener;)V", "cancel", "()V", "end", "", "getDuration", "()J", "Landroid/animation/TimeInterpolator;", "getInterpolator", "()Landroid/animation/TimeInterpolator;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getListeners", "()Ljava/util/ArrayList;", "getStartDelay", "", "isPaused", "()Z", "isRunning", "isStarted", "removeAllListeners", "removeListener", "durationMS", "setDuration", "(J)Landroid/animation/Animator;", "timeInterpolator", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "delayMS", "setStartDelay", "(J)V", "", "target", "setTarget", "(Ljava/lang/Object;)V", "setupEndValues", "setupStartValues", "start", "Landroid/animation/Animator;", "Landroid/util/ArrayMap;", "mListeners", "Landroid/util/ArrayMap;", "slider_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class NoPauseAnimator extends Animator {
        private final Animator mAnimator;
        private final ArrayMap<Animator.AnimatorListener, Animator.AnimatorListener> mListeners;

        public NoPauseAnimator(Animator mAnimator) {
            Intrinsics.checkNotNullParameter(mAnimator, "mAnimator");
            this.mAnimator = mAnimator;
            this.mListeners = new ArrayMap<>();
        }

        @Override // android.animation.Animator
        public void addListener(Animator.AnimatorListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            AnimatorListenerWrapper animatorListenerWrapper = new AnimatorListenerWrapper(this, listener);
            if (this.mListeners.containsKey(listener)) {
                return;
            }
            this.mListeners.put(listener, animatorListenerWrapper);
            this.mAnimator.addListener(animatorListenerWrapper);
        }

        @Override // android.animation.Animator
        public void cancel() {
            this.mAnimator.cancel();
        }

        @Override // android.animation.Animator
        public void end() {
            this.mAnimator.end();
        }

        @Override // android.animation.Animator
        public long getDuration() {
            return this.mAnimator.getDuration();
        }

        @Override // android.animation.Animator
        public TimeInterpolator getInterpolator() {
            TimeInterpolator interpolator = this.mAnimator.getInterpolator();
            Intrinsics.checkNotNullExpressionValue(interpolator, "mAnimator.interpolator");
            return interpolator;
        }

        @Override // android.animation.Animator
        public ArrayList<Animator.AnimatorListener> getListeners() {
            return new ArrayList<>(this.mListeners.keySet());
        }

        @Override // android.animation.Animator
        public long getStartDelay() {
            return this.mAnimator.getStartDelay();
        }

        @Override // android.animation.Animator
        public boolean isPaused() {
            return this.mAnimator.isPaused();
        }

        @Override // android.animation.Animator
        public boolean isRunning() {
            return this.mAnimator.isRunning();
        }

        @Override // android.animation.Animator
        public boolean isStarted() {
            return this.mAnimator.isStarted();
        }

        @Override // android.animation.Animator
        public void removeAllListeners() {
            super.removeAllListeners();
            this.mListeners.clear();
            this.mAnimator.removeAllListeners();
        }

        @Override // android.animation.Animator
        public void removeListener(Animator.AnimatorListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            Animator.AnimatorListener animatorListener = this.mListeners.get(listener);
            if (animatorListener != null) {
                this.mListeners.remove(listener);
                this.mAnimator.removeListener(animatorListener);
            }
        }

        @Override // android.animation.Animator
        public Animator setDuration(long durationMS) {
            this.mAnimator.setDuration(durationMS);
            return this;
        }

        @Override // android.animation.Animator
        public void setInterpolator(TimeInterpolator timeInterpolator) {
            Intrinsics.checkNotNullParameter(timeInterpolator, "timeInterpolator");
            this.mAnimator.setInterpolator(timeInterpolator);
        }

        @Override // android.animation.Animator
        public void setStartDelay(long delayMS) {
            this.mAnimator.setStartDelay(delayMS);
        }

        @Override // android.animation.Animator
        public void setTarget(Object target) {
            this.mAnimator.setTarget(target);
        }

        @Override // android.animation.Animator
        public void setupEndValues() {
            this.mAnimator.setupEndValues();
        }

        @Override // android.animation.Animator
        public void setupStartValues() {
            this.mAnimator.setupStartValues();
        }

        @Override // android.animation.Animator
        public void start() {
            this.mAnimator.start();
        }
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final float getSliderViewY() {
        return this.sliderViewY;
    }

    public final float getTipViewBottomY() {
        return this.tipViewBottomY;
    }

    @Override // androidx.transition.W
    public Animator onAppear(ViewGroup sceneRoot, View view, I startValues, I endValues) {
        Intrinsics.checkNotNullParameter(view, "view");
        int width = view.getWidth();
        int height = view.getHeight();
        int i7 = (int) (width * this.centerX);
        float f5 = height;
        int i9 = (int) (this.centerY * f5);
        int iMax = width > height ? Math.max(width - i7, i7) : Math.max(height - i9, i9);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, TextureRenderKeys.KEY_IS_Y, this.sliderViewY, this.tipViewBottomY - f5);
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i7, i9, 0.0f, iMax);
        objectAnimatorOfFloat2.setDuration(animatorCreateCircularReveal.getDuration());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, animatorCreateCircularReveal);
        return new NoPauseAnimator(animatorSet);
    }

    @Override // androidx.transition.W
    public Animator onDisappear(ViewGroup sceneRoot, View view, I startValues, I endValues) {
        Intrinsics.checkNotNullParameter(view, "view");
        int width = view.getWidth();
        int height = view.getHeight();
        int i7 = (int) (width * this.centerX);
        float f5 = height;
        int i9 = (int) (this.centerY * f5);
        int iMax = width > height ? Math.max(width - i7, i7) : Math.max(height - i9, i9);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, TextureRenderKeys.KEY_IS_Y, this.tipViewBottomY - f5, this.sliderViewY);
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i7, i9, iMax, 0.0f);
        objectAnimatorOfFloat2.setDuration(animatorCreateCircularReveal.getDuration());
        objectAnimatorOfFloat.setDuration(animatorCreateCircularReveal.getDuration());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, animatorCreateCircularReveal);
        return new NoPauseAnimator(animatorSet);
    }

    public final void setCenterX(float f5) {
        this.centerX = f5;
    }

    public final void setCenterY(float f5) {
        this.centerY = f5;
    }

    public final void setSliderViewY(float f5) {
        this.sliderViewY = f5;
    }

    public final void setTipViewBottomY(float f5) {
        this.tipViewBottomY = f5;
    }

    @Override // com.litao.slider.anim.ITipTransition
    public void updateLocation(float sliderViewY, float tipViewBottomY) {
        this.tipViewBottomY = tipViewBottomY;
        this.sliderViewY = sliderViewY;
    }
}
