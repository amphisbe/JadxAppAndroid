package androidx.fragment.app;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0759f extends H0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0761g f10018c;

    public C0759f(C0761g animationInfo) {
        Intrinsics.checkNotNullParameter(animationInfo, "animationInfo");
        this.f10018c = animationInfo;
    }

    @Override // androidx.fragment.app.H0
    public final void b(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C0761g c0761g = this.f10018c;
        I0 i02 = c0761g.f10081a;
        View view = i02.f9932c.mView;
        view.clearAnimation();
        container.endViewTransition(view);
        c0761g.f10081a.c(this);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + i02 + " has been cancelled.");
        }
    }

    @Override // androidx.fragment.app.H0
    public final void c(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C0761g c0761g = this.f10018c;
        if (c0761g.a()) {
            c0761g.f10081a.c(this);
            return;
        }
        Context context = container.getContext();
        I0 i02 = c0761g.f10081a;
        View view = i02.f9932c.mView;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        O oB = c0761g.b(context);
        if (oB == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Animation animation = (Animation) oB.f9962a;
        if (animation == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (i02.f9930a != K0.f9948a) {
            view.startAnimation(animation);
            c0761g.f10081a.c(this);
            return;
        }
        container.startViewTransition(view);
        P p7 = new P(animation, container, view);
        p7.setAnimationListener(new AnimationAnimationListenerC0757e(i02, container, view, this));
        view.startAnimation(p7);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + i02 + " has started.");
        }
    }
}
