package M;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f5552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L0 f5553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L0 f5554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f5556e;

    public r0(x0 x0Var, L0 l0, L0 l02, int i7, View view) {
        this.f5552a = x0Var;
        this.f5553b = l0;
        this.f5554c = l02;
        this.f5555d = i7;
        this.f5556e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f5;
        x0 x0Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        x0 x0Var2 = this.f5552a;
        x0Var2.f5576a.d(animatedFraction);
        float fB = x0Var2.f5576a.b();
        PathInterpolator pathInterpolator = t0.f5559e;
        int i7 = Build.VERSION.SDK_INT;
        L0 l0 = this.f5553b;
        C0 b02 = i7 >= 30 ? new B0(l0) : i7 >= 29 ? new A0(l0) : new z0(l0);
        int i9 = 1;
        while (i9 <= 256) {
            int i10 = this.f5555d & i9;
            J0 j02 = l0.f5489a;
            if (i10 == 0) {
                b02.c(i9, j02.g(i9));
                f5 = fB;
                x0Var = x0Var2;
            } else {
                E.d dVarG = j02.g(i9);
                E.d dVarG2 = this.f5554c.f5489a.g(i9);
                float f10 = 1.0f - fB;
                int i11 = (int) (((double) ((dVarG.f2030a - dVarG2.f2030a) * f10)) + 0.5d);
                int i12 = (int) (((double) ((dVarG.f2031b - dVarG2.f2031b) * f10)) + 0.5d);
                f5 = fB;
                int i13 = (int) (((double) ((dVarG.f2032c - dVarG2.f2032c) * f10)) + 0.5d);
                float f11 = (dVarG.f2033d - dVarG2.f2033d) * f10;
                x0Var = x0Var2;
                b02.c(i9, L0.e(dVarG, i11, i12, i13, (int) (((double) f11) + 0.5d)));
            }
            i9 <<= 1;
            fB = f5;
            x0Var2 = x0Var;
        }
        t0.g(this.f5556e, b02.b(), Collections.singletonList(x0Var2));
    }
}
