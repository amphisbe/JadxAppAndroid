package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K0 f9930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J0 f9931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fragment f9932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f9933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9938i;
    public final ArrayList j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r0 f9939l;

    public I0(K0 finalState, J0 lifecycleImpact, r0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(finalState, "finalState");
        Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        Fragment fragment = fragmentStateManager.f10135c;
        Intrinsics.checkNotNullExpressionValue(fragment, "fragmentStateManager.fragment");
        Intrinsics.checkNotNullParameter(finalState, "finalState");
        Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f9930a = finalState;
        this.f9931b = lifecycleImpact;
        this.f9932c = fragment;
        this.f9933d = new ArrayList();
        this.f9938i = true;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.k = arrayList;
        this.f9939l = fragmentStateManager;
    }

    public final void a(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f9937h = false;
        if (this.f9934e) {
            return;
        }
        this.f9934e = true;
        if (this.j.isEmpty()) {
            b();
            return;
        }
        for (H0 h02 : K9.t.c1(this.k)) {
            h02.getClass();
            Intrinsics.checkNotNullParameter(container, "container");
            if (!h02.f9928b) {
                h02.b(container);
            }
            h02.f9928b = true;
        }
    }

    public final void b() {
        this.f9937h = false;
        if (!this.f9935f) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f9935f = true;
            Iterator it = this.f9933d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f9932c.mTransitioning = false;
        this.f9939l.k();
    }

    public final void c(H0 effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        ArrayList arrayList = this.j;
        if (arrayList.remove(effect) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(K0 finalState, J0 lifecycleImpact) {
        Intrinsics.checkNotNullParameter(finalState, "finalState");
        Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
        int iOrdinal = lifecycleImpact.ordinal();
        K0 k02 = K0.f9948a;
        Fragment fragment = this.f9932c;
        if (iOrdinal == 0) {
            if (this.f9930a != k02) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.f9930a + " -> " + finalState + '.');
                }
                this.f9930a = finalState;
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            if (this.f9930a == k02) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f9931b + " to ADDING.");
                }
                this.f9930a = K0.f9949b;
                this.f9931b = J0.f9943b;
                this.f9938i = true;
                return;
            }
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.f9930a + " -> REMOVED. mLifecycleImpact  = " + this.f9931b + " to REMOVING.");
        }
        this.f9930a = k02;
        this.f9931b = J0.f9944c;
        this.f9938i = true;
    }

    public final String toString() {
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        sbK.append(this.f9930a);
        sbK.append(" lifecycleImpact = ");
        sbK.append(this.f9931b);
        sbK.append(" fragment = ");
        sbK.append(this.f9932c);
        sbK.append('}');
        return sbK.toString();
    }
}
