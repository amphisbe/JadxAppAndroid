package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import r6.C4350b;

/* JADX INFO: loaded from: classes.dex */
public abstract class M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f9956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f9958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9961f;

    public M0(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f9956a = container;
        this.f9957b = new ArrayList();
        this.f9958c = new ArrayList();
    }

    public static final M0 m(ViewGroup container, AbstractC0766i0 fragmentManager) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        C4350b factory = fragmentManager.J();
        Intrinsics.checkNotNullExpressionValue(factory, "fragmentManager.specialEffectsControllerFactory");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Object tag = container.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof M0) {
            return (M0) tag;
        }
        factory.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        C0780s c0780s = new C0780s(container);
        Intrinsics.checkNotNullExpressionValue(c0780s, "factory.createController(container)");
        container.setTag(R.id.special_effects_controller_view_tag, c0780s);
        return c0780s;
    }

    public static boolean n(ArrayList arrayList) {
        boolean z3;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            z3 = true;
            while (it.hasNext()) {
                I0 i02 = (I0) it.next();
                if (!i02.k.isEmpty()) {
                    ArrayList arrayList2 = i02.k;
                    if (arrayList2 == null || !arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            if (!((H0) it2.next()).a()) {
                                break;
                            }
                        }
                    }
                }
                z3 = false;
            }
            break loop0;
        }
        if (z3) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                K9.r.o0(((I0) it3.next()).k, arrayList3);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void a(I0 operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (operation.f9938i) {
            K0 k02 = operation.f9930a;
            View viewRequireView = operation.f9932c.requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "operation.fragment.requireView()");
            k02.a(viewRequireView, this.f9956a);
            operation.f9938i = false;
        }
    }

    public abstract void b(ArrayList arrayList, boolean z3);

    public final void c(ArrayList operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = operations.iterator();
        while (it.hasNext()) {
            K9.r.o0(((I0) it.next()).k, arrayList);
        }
        List listC1 = K9.t.c1(K9.t.g1(arrayList));
        int size = listC1.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((H0) listC1.get(i7)).c(this.f9956a);
        }
        int size2 = operations.size();
        for (int i9 = 0; i9 < size2; i9++) {
            a((I0) operations.get(i9));
        }
        List listC12 = K9.t.c1(operations);
        int size3 = listC12.size();
        for (int i10 = 0; i10 < size3; i10++) {
            I0 i02 = (I0) listC12.get(i10);
            if (i02.k.isEmpty()) {
                i02.b();
            }
        }
    }

    public final void d(K0 k02, J0 j02, r0 r0Var) {
        synchronized (this.f9957b) {
            try {
                Fragment fragment = r0Var.f10135c;
                Intrinsics.checkNotNullExpressionValue(fragment, "fragmentStateManager.fragment");
                I0 i0J = j(fragment);
                if (i0J == null) {
                    Fragment fragment2 = r0Var.f10135c;
                    if (fragment2.mTransitioning) {
                        Intrinsics.checkNotNullExpressionValue(fragment2, "fragmentStateManager.fragment");
                        i0J = k(fragment2);
                    } else {
                        i0J = null;
                    }
                }
                if (i0J != null) {
                    i0J.d(k02, j02);
                    return;
                }
                final I0 i02 = new I0(k02, j02, r0Var);
                this.f9957b.add(i02);
                final int i7 = 0;
                Runnable listener = new Runnable(this) { // from class: androidx.fragment.app.G0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ M0 f9925b;

                    {
                        this.f9925b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                M0 this$0 = this.f9925b;
                                Intrinsics.checkNotNullParameter(this$0, "this$0");
                                I0 operation = i02;
                                Intrinsics.checkNotNullParameter(operation, "$operation");
                                if (this$0.f9957b.contains(operation)) {
                                    K0 k03 = operation.f9930a;
                                    View view = operation.f9932c.mView;
                                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                                    k03.a(view, this$0.f9956a);
                                }
                                break;
                            default:
                                M0 this$02 = this.f9925b;
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                I0 operation2 = i02;
                                Intrinsics.checkNotNullParameter(operation2, "$operation");
                                this$02.f9957b.remove(operation2);
                                this$02.f9958c.remove(operation2);
                                break;
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(listener, "listener");
                i02.f9933d.add(listener);
                final int i9 = 1;
                Runnable listener2 = new Runnable(this) { // from class: androidx.fragment.app.G0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ M0 f9925b;

                    {
                        this.f9925b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                M0 this$0 = this.f9925b;
                                Intrinsics.checkNotNullParameter(this$0, "this$0");
                                I0 operation = i02;
                                Intrinsics.checkNotNullParameter(operation, "$operation");
                                if (this$0.f9957b.contains(operation)) {
                                    K0 k03 = operation.f9930a;
                                    View view = operation.f9932c.mView;
                                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                                    k03.a(view, this$0.f9956a);
                                }
                                break;
                            default:
                                M0 this$02 = this.f9925b;
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                I0 operation2 = i02;
                                Intrinsics.checkNotNullParameter(operation2, "$operation");
                                this$02.f9957b.remove(operation2);
                                this$02.f9958c.remove(operation2);
                                break;
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(listener2, "listener");
                i02.f9933d.add(listener2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(K0 finalState, r0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(finalState, "finalState");
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragmentStateManager.f10135c);
        }
        d(finalState, J0.f9943b, fragmentStateManager);
    }

    public final void f(r0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragmentStateManager.f10135c);
        }
        d(K0.f9950c, J0.f9942a, fragmentStateManager);
    }

    public final void g(r0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragmentStateManager.f10135c);
        }
        d(K0.f9948a, J0.f9944c, fragmentStateManager);
    }

    public final void h(r0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragmentStateManager.f10135c);
        }
        d(K0.f9949b, J0.f9942a, fragmentStateManager);
    }

    public final void i() {
        boolean z3;
        if (this.f9961f) {
            return;
        }
        if (!this.f9956a.isAttachedToWindow()) {
            l();
            this.f9960e = false;
            return;
        }
        synchronized (this.f9957b) {
            try {
                ArrayList<I0> arrayListD1 = K9.t.d1(this.f9958c);
                this.f9958c.clear();
                Iterator it = arrayListD1.iterator();
                while (true) {
                    z3 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    I0 i02 = (I0) it.next();
                    if (this.f9957b.isEmpty() || !i02.f9932c.mTransitioning) {
                        z3 = false;
                    }
                    i02.f9936g = z3;
                }
                for (I0 i03 : arrayListD1) {
                    if (this.f9959d) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + i03);
                        }
                        i03.b();
                    } else {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + i03);
                        }
                        i03.a(this.f9956a);
                    }
                    this.f9959d = false;
                    if (!i03.f9935f) {
                        this.f9958c.add(i03);
                    }
                }
                if (!this.f9957b.isEmpty()) {
                    q();
                    ArrayList arrayListD12 = K9.t.d1(this.f9957b);
                    if (arrayListD12.isEmpty()) {
                        return;
                    }
                    this.f9957b.clear();
                    this.f9958c.addAll(arrayListD12);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    b(arrayListD12, this.f9960e);
                    boolean zN = n(arrayListD12);
                    Iterator it2 = arrayListD12.iterator();
                    boolean z7 = true;
                    while (it2.hasNext()) {
                        if (!((I0) it2.next()).f9932c.mTransitioning) {
                            z7 = false;
                        }
                    }
                    if (!z7 || zN) {
                        z3 = false;
                    }
                    this.f9959d = z3;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + zN + " \ntransition = " + z7);
                    }
                    if (!z7) {
                        p(arrayListD12);
                        c(arrayListD12);
                    } else if (zN) {
                        p(arrayListD12);
                        int size = arrayListD12.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            a((I0) arrayListD12.get(i7));
                        }
                    }
                    this.f9960e = false;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final I0 j(Fragment fragment) {
        Object next;
        Iterator it = this.f9957b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            I0 i02 = (I0) next;
            if (Intrinsics.areEqual(i02.f9932c, fragment) && !i02.f9934e) {
                break;
            }
        }
        return (I0) next;
    }

    public final I0 k(Fragment fragment) {
        Object next;
        Iterator it = this.f9958c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            I0 i02 = (I0) next;
            if (Intrinsics.areEqual(i02.f9932c, fragment) && !i02.f9934e) {
                break;
            }
        }
        return (I0) next;
    }

    public final void l() {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.f9956a.isAttachedToWindow();
        synchronized (this.f9957b) {
            try {
                q();
                p(this.f9957b);
                ArrayList<I0> arrayListD1 = K9.t.d1(this.f9958c);
                Iterator it = arrayListD1.iterator();
                while (it.hasNext()) {
                    ((I0) it.next()).f9936g = false;
                }
                for (I0 i02 : arrayListD1) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f9956a + " is not attached to window. ") + "Cancelling running operation " + i02);
                    }
                    i02.a(this.f9956a);
                }
                ArrayList<I0> arrayListD12 = K9.t.d1(this.f9957b);
                Iterator it2 = arrayListD12.iterator();
                while (it2.hasNext()) {
                    ((I0) it2.next()).f9936g = false;
                }
                for (I0 i03 : arrayListD12) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f9956a + " is not attached to window. ") + "Cancelling pending operation " + i03);
                    }
                    i03.a(this.f9956a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        Object objPrevious;
        synchronized (this.f9957b) {
            try {
                q();
                ArrayList arrayList = this.f9957b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    I0 i02 = (I0) objPrevious;
                    View view = i02.f9932c.mView;
                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                    K0 k0C = fc.a.c(view);
                    K0 k02 = i02.f9930a;
                    K0 k03 = K0.f9949b;
                    if (k02 == k03 && k0C != k03) {
                        break;
                    }
                }
                I0 i03 = (I0) objPrevious;
                Fragment fragment = i03 != null ? i03.f9932c : null;
                this.f9961f = fragment != null ? fragment.isPostponed() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            I0 i02 = (I0) arrayList.get(i7);
            if (!i02.f9937h) {
                i02.f9937h = true;
                J0 j02 = i02.f9931b;
                J0 j03 = J0.f9943b;
                r0 r0Var = i02.f9939l;
                if (j02 == j03) {
                    Fragment fragment = r0Var.f10135c;
                    Intrinsics.checkNotNullExpressionValue(fragment, "fragmentStateManager.fragment");
                    View viewFindFocus = fragment.mView.findFocus();
                    if (viewFindFocus != null) {
                        fragment.setFocusedView(viewFindFocus);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                        }
                    }
                    View viewRequireView = i02.f9932c.requireView();
                    Intrinsics.checkNotNullExpressionValue(viewRequireView, "this.fragment.requireView()");
                    if (viewRequireView.getParent() == null) {
                        r0Var.b();
                        viewRequireView.setAlpha(0.0f);
                    }
                    if (viewRequireView.getAlpha() == 0.0f && viewRequireView.getVisibility() == 0) {
                        viewRequireView.setVisibility(4);
                    }
                    viewRequireView.setAlpha(fragment.getPostOnViewCreatedAlpha());
                } else if (j02 == J0.f9944c) {
                    Fragment fragment2 = r0Var.f10135c;
                    Intrinsics.checkNotNullExpressionValue(fragment2, "fragmentStateManager.fragment");
                    View viewRequireView2 = fragment2.requireView();
                    Intrinsics.checkNotNullExpressionValue(viewRequireView2, "fragment.requireView()");
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView2.findFocus() + " on view " + viewRequireView2 + " for Fragment " + fragment2);
                    }
                    viewRequireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            K9.r.o0(((I0) it.next()).k, arrayList2);
        }
        List listC1 = K9.t.c1(K9.t.g1(arrayList2));
        int size2 = listC1.size();
        for (int i9 = 0; i9 < size2; i9++) {
            H0 h02 = (H0) listC1.get(i9);
            h02.getClass();
            ViewGroup container = this.f9956a;
            Intrinsics.checkNotNullParameter(container, "container");
            if (!h02.f9927a) {
                h02.e(container);
            }
            h02.f9927a = true;
        }
    }

    public final void q() {
        K0 k02;
        for (I0 i02 : this.f9957b) {
            if (i02.f9931b == J0.f9943b) {
                View viewRequireView = i02.f9932c.requireView();
                Intrinsics.checkNotNullExpressionValue(viewRequireView, "fragment.requireView()");
                int visibility = viewRequireView.getVisibility();
                if (visibility == 0) {
                    k02 = K0.f9949b;
                } else if (visibility == 4) {
                    k02 = K0.f9951d;
                } else {
                    if (visibility != 8) {
                        throw new IllegalArgumentException(AbstractC3879d.k(visibility, "Unknown visibility "));
                    }
                    k02 = K0.f9950c;
                }
                i02.d(k02, J0.f9942a);
            }
        }
    }
}
