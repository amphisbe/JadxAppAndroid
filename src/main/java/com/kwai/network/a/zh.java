package com.kwai.network.a;

import android.animation.Animator;

/* JADX INFO: loaded from: classes3.dex */
public interface zh extends Animator.AnimatorListener {
    @Override // android.animation.Animator.AnimatorListener
    default void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    default void onAnimationRepeat(Animator animator) {
    }
}
