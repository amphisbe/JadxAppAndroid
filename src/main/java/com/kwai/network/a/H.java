package com.kwai.network.a;

import android.animation.ValueAnimator;
import com.yy.mobile.rollingtextview.RollingTextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class H implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21696b;

    public /* synthetic */ H(Object obj, int i7) {
        this.f21695a = i7;
        this.f21696b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f21695a) {
            case 0:
                ((um) this.f21696b).a(valueAnimator);
                break;
            case 1:
                RollingTextView._init_$lambda$0((RollingTextView) this.f21696b, valueAnimator);
                break;
            default:
                d6.i iVar = (d6.i) this.f21696b;
                iVar.getClass();
                iVar.f31101d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
