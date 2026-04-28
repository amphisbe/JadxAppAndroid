package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Cloneable f9963b;

    public O(AbstractC0766i0 fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.f9962a = fragmentManager;
        this.f9963b = new CopyOnWriteArrayList();
    }

    public void a(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Fragment fragment = ((AbstractC0766i0) this.f9962a).f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.a(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public void b(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        AbstractC0766i0 abstractC0766i0 = (AbstractC0766i0) this.f9962a;
        N n10 = abstractC0766i0.f10067w.f9971b;
        Fragment fragment = abstractC0766i0.f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.b(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                w9.f9977a.s(abstractC0766i0, f5, n10);
            }
        }
    }

    public void c(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Fragment fragment = ((AbstractC0766i0) this.f9962a).f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.c(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public void d(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Fragment fragment = ((AbstractC0766i0) this.f9962a).f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.d(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public void e(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        AbstractC0766i0 abstractC0766i0 = (AbstractC0766i0) this.f9962a;
        Fragment fragment = abstractC0766i0.f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.e(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                w9.f9977a.t(abstractC0766i0, f5);
            }
        }
    }

    public void f(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Fragment fragment = ((AbstractC0766i0) this.f9962a).f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.f(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public void g(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        AbstractC0766i0 abstractC0766i0 = (AbstractC0766i0) this.f9962a;
        N n10 = abstractC0766i0.f10067w.f9971b;
        Fragment fragment = abstractC0766i0.f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.g(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public void h(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Fragment fragment = ((AbstractC0766i0) this.f9962a).f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.h(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public void i(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Fragment fragment = ((AbstractC0766i0) this.f9962a).f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.i(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public void j(Fragment f5, Bundle outState, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Intrinsics.checkNotNullParameter(outState, "outState");
        Fragment fragment = ((AbstractC0766i0) this.f9962a).f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.j(f5, outState, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public void k(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Fragment fragment = ((AbstractC0766i0) this.f9962a).f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.k(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public void l(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Fragment fragment = ((AbstractC0766i0) this.f9962a).f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.l(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public void m(Fragment f5, View v10, Bundle bundle, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Intrinsics.checkNotNullParameter(v10, "v");
        AbstractC0766i0 abstractC0766i0 = (AbstractC0766i0) this.f9962a;
        Fragment fragment = abstractC0766i0.f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.m(f5, v10, bundle, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                w9.f9977a.u(abstractC0766i0, f5, v10);
            }
        }
    }

    public void n(Fragment f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "f");
        Fragment fragment = ((AbstractC0766i0) this.f9962a).f10069y;
        if (fragment != null) {
            AbstractC0766i0 parentFragmentManager = fragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f10059o.n(f5, true);
        }
        for (W w9 : (CopyOnWriteArrayList) this.f9963b) {
            if (!z3 || w9.f9978b) {
                com.facebook.appevents.n nVar = w9.f9977a;
            }
        }
    }

    public O(Animation animation) {
        this.f9962a = animation;
        this.f9963b = null;
    }

    public O(Animator animator) {
        this.f9962a = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f9963b = animatorSet;
        animatorSet.play(animator);
    }
}
