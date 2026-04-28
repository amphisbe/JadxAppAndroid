package com.kwai.network.a;

import android.animation.Animator;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class go extends rm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1 f22215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ln f22216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f22217c;

    public go(ho hoVar, q1 q1Var, ln lnVar, View view) {
        this.f22215a = q1Var;
        this.f22216b = lnVar;
        this.f22217c = view;
    }

    @Override // com.kwai.network.a.rm, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (animator != null) {
            animator.removeAllListeners();
        }
        if (2 == this.f22215a.f23057c) {
            this.f22216b.a(4);
            this.f22217c.setTranslationX(0.0f);
        }
    }

    @Override // com.kwai.network.a.rm, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (1 == this.f22215a.f23057c) {
            this.f22216b.a(0);
        }
    }
}
