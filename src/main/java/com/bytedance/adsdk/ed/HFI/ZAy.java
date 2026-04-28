package com.bytedance.adsdk.ed.HFI;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy extends ValueAnimator {
    private final Set<ValueAnimator.AnimatorUpdateListener> ZAy = new CopyOnWriteArraySet();
    private final Set<Animator.AnimatorListener> ed = new CopyOnWriteArraySet();
    private final Set<Animator.AnimatorPauseListener> JXf = new CopyOnWriteArraySet();

    public void JXf() {
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.ZAy.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }

    public void ZAy(boolean z3) {
        Iterator<Animator.AnimatorListener> it = this.ed.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(this, z3);
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.ed.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.JXf.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.ZAy.add(animatorUpdateListener);
    }

    public void ed(boolean z3) {
        Iterator<Animator.AnimatorListener> it = this.ed.iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(this, z3);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public void pc() {
        Iterator<Animator.AnimatorPauseListener> it = this.JXf.iterator();
        while (it.hasNext()) {
            it.next().onAnimationPause(this);
        }
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.ed.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.ZAy.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.ed.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.JXf.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.ZAy.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    public void ys() {
        Iterator<Animator.AnimatorPauseListener> it = this.JXf.iterator();
        while (it.hasNext()) {
            it.next().onAnimationResume(this);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    public void ZAy() {
        Iterator<Animator.AnimatorListener> it = this.ed.iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(this);
        }
    }

    public void ed() {
        Iterator<Animator.AnimatorListener> it = this.ed.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
    }
}
