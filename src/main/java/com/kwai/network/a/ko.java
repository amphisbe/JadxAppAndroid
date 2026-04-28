package com.kwai.network.a;

import android.animation.Animator;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class ko extends rm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e2 f22547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ln f22548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f22549c;

    public ko(lo loVar, e2 e2Var, ln lnVar, View view) {
        this.f22547a = e2Var;
        this.f22548b = lnVar;
        this.f22549c = view;
    }

    @Override // com.kwai.network.a.rm, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (animator != null) {
            animator.removeAllListeners();
        }
        if (this.f22547a.f21981e) {
            this.f22548b.a(4);
            this.f22549c.setAlpha(1.0f);
        }
    }

    @Override // com.kwai.network.a.rm, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (this.f22547a.f21981e) {
            return;
        }
        this.f22548b.a(0);
    }
}
