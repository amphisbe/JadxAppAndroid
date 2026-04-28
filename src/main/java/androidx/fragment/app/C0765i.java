package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import d.C3281b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0765i extends H0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0761g f10030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AnimatorSet f10031d;

    public C0765i(C0761g animatorInfo) {
        Intrinsics.checkNotNullParameter(animatorInfo, "animatorInfo");
        this.f10030c = animatorInfo;
    }

    @Override // androidx.fragment.app.H0
    public final void b(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        AnimatorSet animatorSet = this.f10031d;
        C0761g c0761g = this.f10030c;
        if (animatorSet == null) {
            c0761g.f10081a.c(this);
            return;
        }
        I0 i02 = c0761g.f10081a;
        if (i02.f9936g) {
            C0769k.f10072a.a(animatorSet);
        } else {
            animatorSet.end();
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            StringBuilder sb2 = new StringBuilder("Animator from operation ");
            sb2.append(i02);
            sb2.append(" has been canceled");
            sb2.append(i02.f9936g ? " with seeking." : ".");
            sb2.append(' ');
            Log.v("FragmentManager", sb2.toString());
        }
    }

    @Override // androidx.fragment.app.H0
    public final void c(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        I0 i02 = this.f10030c.f10081a;
        AnimatorSet animatorSet = this.f10031d;
        if (animatorSet == null) {
            i02.c(this);
            return;
        }
        animatorSet.start();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animator from operation " + i02 + " has started.");
        }
    }

    @Override // androidx.fragment.app.H0
    public final void d(C3281b backEvent, ViewGroup container) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        Intrinsics.checkNotNullParameter(container, "container");
        I0 i02 = this.f10030c.f10081a;
        AnimatorSet animatorSet = this.f10031d;
        if (animatorSet == null) {
            i02.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !i02.f9932c.mTransitioning) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + i02);
        }
        long jA = C0767j.f10071a.a(animatorSet);
        long j = (long) (backEvent.f30898c * jA);
        if (j == 0) {
            j = 1;
        }
        if (j == jA) {
            j = jA - 1;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + i02);
        }
        C0769k.f10072a.b(animatorSet, j);
    }

    @Override // androidx.fragment.app.H0
    public final void e(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C0761g c0761g = this.f10030c;
        if (c0761g.a()) {
            return;
        }
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        O oB = c0761g.b(context);
        this.f10031d = oB != null ? (AnimatorSet) oB.f9963b : null;
        I0 i02 = c0761g.f10081a;
        Fragment fragment = i02.f9932c;
        boolean z3 = i02.f9930a == K0.f9950c;
        View view = fragment.mView;
        container.startViewTransition(view);
        AnimatorSet animatorSet = this.f10031d;
        if (animatorSet != null) {
            animatorSet.addListener(new C0763h(container, view, z3, i02, this));
        }
        AnimatorSet animatorSet2 = this.f10031d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
