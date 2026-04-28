package com.kwai.network.a;

import android.animation.Animator;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class tm extends rm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f23347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float[] f23348b;

    public tm(View view, float[] fArr) {
        this.f23347a = view;
        this.f23348b = fArr;
    }

    @Override // com.kwai.network.a.rm, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f23347a.setVisibility(this.f23348b[0] != 0.0f ? 4 : 0);
    }
}
