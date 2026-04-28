package androidx.transition;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.D0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.RunnableC0755d;
import androidx.fragment.app.RunnableC0773m;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.transition.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0808l extends D0 {
    public static boolean z(x xVar) {
        return (D0.k(xVar.getTargetIds()) && D0.k(xVar.getTargetNames()) && D0.k(xVar.getTargetTypes())) ? false : true;
    }

    public final void A(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        x xVar = (x) obj;
        int i7 = 0;
        if (xVar instanceof F) {
            F f5 = (F) xVar;
            int size = f5.f10240a.size();
            while (i7 < size) {
                A(f5.g(i7), arrayList, arrayList2);
                i7++;
            }
            return;
        }
        if (z(xVar)) {
            return;
        }
        List<View> targets = xVar.getTargets();
        if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size2 = arrayList2 == null ? 0 : arrayList2.size();
            while (i7 < size2) {
                xVar.addTarget((View) arrayList2.get(i7));
                i7++;
            }
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                xVar.removeTarget((View) arrayList.get(size3));
            }
        }
    }

    @Override // androidx.fragment.app.D0
    public final void a(View view, Object obj) {
        ((x) obj).addTarget(view);
    }

    @Override // androidx.fragment.app.D0
    public final void b(ArrayList arrayList, Object obj) {
        x xVar = (x) obj;
        if (xVar == null) {
            return;
        }
        int i7 = 0;
        if (xVar instanceof F) {
            F f5 = (F) xVar;
            int size = f5.f10240a.size();
            while (i7 < size) {
                b(arrayList, f5.g(i7));
                i7++;
            }
            return;
        }
        if (z(xVar) || !D0.k(xVar.getTargets())) {
            return;
        }
        int size2 = arrayList.size();
        while (i7 < size2) {
            xVar.addTarget((View) arrayList.get(i7));
            i7++;
        }
    }

    @Override // androidx.fragment.app.D0
    public final void c(Object obj) {
        C0816u c0816u = (C0816u) ((D) obj);
        c0816u.g();
        c0816u.f10315d.a(c0816u.f10318g.getTotalDurationMillis() + 1);
    }

    @Override // androidx.fragment.app.D0
    public final void d(Object obj, RunnableC0755d runnableC0755d) {
        C0816u c0816u = (C0816u) ((D) obj);
        c0816u.f10317f = runnableC0755d;
        c0816u.g();
        c0816u.f10315d.a(0.0f);
    }

    @Override // androidx.fragment.app.D0
    public final void e(ViewGroup viewGroup, Object obj) {
        B.a(viewGroup, (x) obj);
    }

    @Override // androidx.fragment.app.D0
    public final boolean g(Object obj) {
        return obj instanceof x;
    }

    @Override // androidx.fragment.app.D0
    public final Object h(Object obj) {
        if (obj != null) {
            return ((x) obj).mo12clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.D0
    public final Object i(ViewGroup viewGroup, Object obj) {
        x xVar = (x) obj;
        ArrayList arrayList = B.f10237c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!xVar.isSeekingSupported()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        arrayList.add(viewGroup);
        x xVarMo12clone = xVar.mo12clone();
        F f5 = new F();
        f5.f(xVarMo12clone);
        B.c(viewGroup, f5);
        viewGroup.setTag(R.id.transition_current_scene, null);
        A a3 = new A();
        a3.f10233a = f5;
        a3.f10234b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(a3);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(a3);
        viewGroup.invalidate();
        return f5.createSeekController();
    }

    @Override // androidx.fragment.app.D0
    public final boolean l() {
        return true;
    }

    @Override // androidx.fragment.app.D0
    public final boolean m(Object obj) {
        boolean zIsSeekingSupported = ((x) obj).isSeekingSupported();
        if (!zIsSeekingSupported) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return zIsSeekingSupported;
    }

    @Override // androidx.fragment.app.D0
    public final Object n(Object obj, Object obj2, Object obj3) {
        x xVar = (x) obj;
        x xVar2 = (x) obj2;
        x xVar3 = (x) obj3;
        if (xVar != null && xVar2 != null) {
            F f5 = new F();
            f5.f(xVar);
            f5.f(xVar2);
            f5.f10241b = false;
            xVar = f5;
        } else if (xVar == null) {
            xVar = xVar2 != null ? xVar2 : null;
        }
        if (xVar3 == null) {
            return xVar;
        }
        F f10 = new F();
        if (xVar != null) {
            f10.f(xVar);
        }
        f10.f(xVar3);
        return f10;
    }

    @Override // androidx.fragment.app.D0
    public final Object o(Object obj, Object obj2) {
        F f5 = new F();
        if (obj != null) {
            f5.f((x) obj);
        }
        f5.f((x) obj2);
        return f5;
    }

    @Override // androidx.fragment.app.D0
    public final void p(Object obj, View view, ArrayList arrayList) {
        ((x) obj).addListener(new C0805i(view, arrayList));
    }

    @Override // androidx.fragment.app.D0
    public final void q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((x) obj).addListener(new C0806j(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.D0
    public final void r(Object obj, float f5) {
        C0816u c0816u = (C0816u) ((D) obj);
        if (c0816u.f10313b) {
            x xVar = c0816u.f10318g;
            long totalDurationMillis = (long) (f5 * xVar.getTotalDurationMillis());
            if (totalDurationMillis == 0) {
                totalDurationMillis = 1;
            }
            if (totalDurationMillis == xVar.getTotalDurationMillis()) {
                totalDurationMillis = xVar.getTotalDurationMillis() - 1;
            }
            if (c0816u.f10315d != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            long j = c0816u.f10312a;
            if (totalDurationMillis == j || !c0816u.f10313b) {
                return;
            }
            if (!c0816u.f10314c) {
                if (totalDurationMillis != 0 || j <= 0) {
                    long totalDurationMillis2 = xVar.getTotalDurationMillis();
                    if (totalDurationMillis == totalDurationMillis2 && c0816u.f10312a < totalDurationMillis2) {
                        totalDurationMillis = totalDurationMillis2 + 1;
                    }
                } else {
                    totalDurationMillis = -1;
                }
                long j9 = c0816u.f10312a;
                if (totalDurationMillis != j9) {
                    xVar.setCurrentPlayTimeMillis(totalDurationMillis, j9);
                    c0816u.f10312a = totalDurationMillis;
                }
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            B8.d dVar = c0816u.f10316e;
            int i7 = (dVar.f576b + 1) % 20;
            dVar.f576b = i7;
            ((long[]) dVar.f577c)[i7] = jCurrentAnimationTimeMillis;
            ((float[]) dVar.f578d)[i7] = totalDurationMillis;
        }
    }

    @Override // androidx.fragment.app.D0
    public final void s(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            D0.j(rect, view);
            ((x) obj).setEpicenterCallback(new C0804h(0, rect));
        }
    }

    @Override // androidx.fragment.app.D0
    public final void t(Object obj, Rect rect) {
        ((x) obj).setEpicenterCallback(new C0804h(1, rect));
    }

    @Override // androidx.fragment.app.D0
    public final void u(Fragment fragment, Object obj, I.e eVar, Runnable runnable) {
        v(obj, eVar, null, runnable);
    }

    @Override // androidx.fragment.app.D0
    public final void v(Object obj, I.e eVar, RunnableC0773m runnableC0773m, Runnable runnable) {
        x xVar = (x) obj;
        G0.m mVar = new G0.m(5, runnableC0773m, xVar, runnable);
        synchronized (eVar) {
            while (eVar.f3870b) {
                try {
                    try {
                        eVar.wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (((G0.m) eVar.f3871c) != mVar) {
                eVar.f3871c = mVar;
                if (eVar.f3869a) {
                    RunnableC0773m runnableC0773m2 = (RunnableC0773m) mVar.f3178b;
                    if (runnableC0773m2 == null) {
                        ((x) mVar.f3179c).cancel();
                        ((Runnable) mVar.f3180d).run();
                    } else {
                        runnableC0773m2.run();
                    }
                }
            }
        }
        xVar.addListener(new C0807k(runnable));
    }

    @Override // androidx.fragment.app.D0
    public final void w(Object obj, View view, ArrayList arrayList) {
        F f5 = (F) obj;
        List<View> targets = f5.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            D0.f((View) arrayList.get(i7), targets);
        }
        targets.add(view);
        arrayList.add(view);
        b(arrayList, f5);
    }

    @Override // androidx.fragment.app.D0
    public final void x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        F f5 = (F) obj;
        if (f5 != null) {
            f5.getTargets().clear();
            f5.getTargets().addAll(arrayList2);
            A(f5, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.D0
    public final Object y(Object obj) {
        if (obj == null) {
            return null;
        }
        F f5 = new F();
        f5.f((x) obj);
        return f5;
    }
}
