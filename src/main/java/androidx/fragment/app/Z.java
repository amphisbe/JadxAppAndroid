package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9983a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f9984b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FunctionReferenceImpl f9985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC0766i0 f9986d;

    public Z(AbstractC0766i0 abstractC0766i0) {
        this.f9986d = abstractC0766i0;
    }

    public final void a() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractC0766i0 abstractC0766i0 = this.f9986d;
        if (zIsLoggable) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + abstractC0766i0);
        }
        abstractC0766i0.getClass();
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + abstractC0766i0.f10054h);
        }
        C0749a c0749a = abstractC0766i0.f10054h;
        if (c0749a != null) {
            c0749a.f9988r = false;
            c0749a.f();
            C0749a c0749a2 = abstractC0766i0.f10054h;
            RunnableC0773m runnableC0773m = new RunnableC0773m(abstractC0766i0, 4);
            if (c0749a2.f10175p == null) {
                c0749a2.f10175p = new ArrayList();
            }
            c0749a2.f10175p.add(runnableC0773m);
            abstractC0766i0.f10054h.g();
            abstractC0766i0.f10055i = true;
            abstractC0766i0.z(true);
            abstractC0766i0.E();
            abstractC0766i0.f10055i = false;
            abstractC0766i0.f10054h = null;
        }
    }

    public final void b() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractC0766i0 abstractC0766i0 = this.f9986d;
        if (zIsLoggable) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + abstractC0766i0);
        }
        abstractC0766i0.f10055i = true;
        abstractC0766i0.z(true);
        abstractC0766i0.f10055i = false;
        C0749a c0749a = abstractC0766i0.f10054h;
        Z z3 = abstractC0766i0.j;
        if (c0749a == null) {
            if (z3.f9983a) {
                if (Log.isLoggable("FragmentManager", 3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                abstractC0766i0.R();
                return;
            } else {
                if (Log.isLoggable("FragmentManager", 3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                abstractC0766i0.f10053g.b();
                return;
            }
        }
        ArrayList arrayList = abstractC0766i0.f10058n;
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC0766i0.F(abstractC0766i0.f10054h));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
            }
        }
        Iterator it3 = abstractC0766i0.f10054h.f10162a.iterator();
        while (it3.hasNext()) {
            Fragment fragment = ((u0) it3.next()).f10153b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        for (M0 m02 : abstractC0766i0.f(new ArrayList(Collections.singletonList(abstractC0766i0.f10054h)), 0, 1)) {
            m02.getClass();
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            ArrayList arrayList2 = m02.f9958c;
            m02.p(arrayList2);
            m02.c(arrayList2);
        }
        Iterator it4 = abstractC0766i0.f10054h.f10162a.iterator();
        while (it4.hasNext()) {
            Fragment fragment2 = ((u0) it4.next()).f10153b;
            if (fragment2 != null && fragment2.mContainer == null) {
                abstractC0766i0.g(fragment2).k();
            }
        }
        abstractC0766i0.f10054h = null;
        abstractC0766i0.i0();
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + z3.f9983a + " for  FragmentManager " + abstractC0766i0);
        }
    }
}
