package androidx.fragment.app;

import M.AbstractC0561e0;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.view.Lifecycle;
import androidx.view.ViewModelStoreOwner;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import t0.C4430a;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f10133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f10134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fragment f10135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10136d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10137e = -1;

    public r0(O o9, t0 t0Var, Fragment fragment) {
        this.f10133a = o9;
        this.f10134b = t0Var;
        this.f10135c = fragment;
    }

    public final void a() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f10135c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        fragment.performActivityCreated(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f10133a.a(fragment, false);
    }

    public final void b() {
        Fragment expectedParentFragment;
        View view;
        View view2;
        int iIndexOfChild = -1;
        Fragment fragment = this.f10135c;
        View view3 = fragment.mContainer;
        while (true) {
            expectedParentFragment = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            Fragment fragment2 = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment2 != null) {
                expectedParentFragment = fragment2;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        Fragment parentFragment = fragment.getParentFragment();
        if (expectedParentFragment != null && !expectedParentFragment.equals(parentFragment)) {
            int i7 = fragment.mContainerId;
            t0.c cVar = t0.d.f37412a;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(expectedParentFragment, "expectedParentFragment");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(expectedParentFragment, "expectedParentFragment");
            StringBuilder sb2 = new StringBuilder("Attempting to nest fragment ");
            sb2.append(fragment);
            sb2.append(" within the view of parent fragment ");
            sb2.append(expectedParentFragment);
            sb2.append(" via container with ID ");
            t0.d.b(new C4430a(fragment, AbstractC3879d.p(sb2, i7, " without using parent's childFragmentManager")));
            t0.d.a(fragment).getClass();
        }
        t0 t0Var = this.f10134b;
        t0Var.getClass();
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            ArrayList arrayList = t0Var.f10147a;
            int iIndexOf = arrayList.indexOf(fragment);
            int i9 = iIndexOf - 1;
            while (true) {
                if (i9 < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= arrayList.size()) {
                            break;
                        }
                        Fragment fragment3 = (Fragment) arrayList.get(iIndexOf);
                        if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment4 = (Fragment) arrayList.get(i9);
                    if (fragment4.mContainer == viewGroup && (view2 = fragment4.mView) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i9--;
                }
            }
        }
        fragment.mContainer.addView(fragment.mView, iIndexOfChild);
    }

    public final void c() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f10135c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        r0 r0Var = null;
        t0 t0Var = this.f10134b;
        if (fragment2 != null) {
            r0 r0Var2 = (r0) t0Var.f10148b.get(fragment2.mWho);
            if (r0Var2 == null) {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
            }
            fragment.mTargetWho = fragment.mTarget.mWho;
            fragment.mTarget = null;
            r0Var = r0Var2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (r0Var = (r0) t0Var.f10148b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(fragment);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(com.mbridge.msdk.video.bt.component.e.i(sb2, fragment.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (r0Var != null) {
            r0Var.k();
        }
        AbstractC0766i0 abstractC0766i0 = fragment.mFragmentManager;
        fragment.mHost = abstractC0766i0.f10067w;
        fragment.mParentFragment = abstractC0766i0.f10069y;
        O o9 = this.f10133a;
        o9.g(fragment, false);
        fragment.performAttach();
        o9.b(fragment, false);
    }

    public final int d() {
        Fragment fragment = this.f10135c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f10137e;
        int i7 = q0.f10129a[fragment.mMaxState.ordinal()];
        if (i7 != 1) {
            iMin = i7 != 2 ? i7 != 3 ? i7 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                iMin = Math.max(this.f10137e, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f10137e < 4 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
            }
        }
        if (fragment.mInDynamicContainer && fragment.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!fragment.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            M0 m0M = M0.m(viewGroup, fragment.getParentFragmentManager());
            m0M.getClass();
            Intrinsics.checkNotNullParameter(this, "fragmentStateManager");
            Intrinsics.checkNotNullExpressionValue(fragment, "fragmentStateManager.fragment");
            I0 i0J = m0M.j(fragment);
            J0 j02 = i0J != null ? i0J.f9931b : null;
            I0 i0K = m0M.k(fragment);
            j0 = i0K != null ? i0K.f9931b : null;
            int i9 = j02 == null ? -1 : L0.f9954a[j02.ordinal()];
            if (i9 != -1 && i9 != 1) {
                j0 = j02;
            }
        }
        if (j0 == J0.f9943b) {
            iMin = Math.min(iMin, 6);
        } else if (j0 == J0.f9944c) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (fragment.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + fragment);
        }
        return iMin;
    }

    public final void e() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f10135c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            O o9 = this.f10133a;
            o9.h(fragment, false);
            fragment.performCreate(bundle2);
            o9.c(fragment, false);
        }
    }

    public final void f() {
        String resourceName;
        Fragment fragment = this.f10135c;
        if (fragment.mFromLayout) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        ViewGroup container = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            container = viewGroup;
        } else {
            int i7 = fragment.mContainerId;
            if (i7 != 0) {
                if (i7 == -1) {
                    throw new IllegalArgumentException(Z1.a.k("Cannot create fragment ", fragment, " for a container view with no id"));
                }
                container = (ViewGroup) fragment.mFragmentManager.f10068x.b(i7);
                if (container == null) {
                    if (!fragment.mRestored && !fragment.mInDynamicContainer) {
                        try {
                            resourceName = fragment.getResources().getResourceName(fragment.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                    }
                } else if (!(container instanceof FragmentContainerView)) {
                    t0.c cVar = t0.d.f37412a;
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Intrinsics.checkNotNullParameter(container, "container");
                    t0.d.b(new t0.e(fragment, container, 1));
                    t0.d.a(fragment).getClass();
                }
            }
        }
        fragment.mContainer = container;
        fragment.performCreateView(layoutInflaterPerformGetLayoutInflater, container, bundle2);
        if (fragment.mView != null) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + fragment);
            }
            fragment.mView.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
            if (container != null) {
                b();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            if (fragment.mView.isAttachedToWindow()) {
                View view = fragment.mView;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                M.P.c(view);
            } else {
                View view2 = fragment.mView;
                view2.addOnAttachStateChangeListener(new p0(view2));
            }
            fragment.performViewCreated();
            this.f10133a.m(fragment, fragment.mView, bundle2, false);
            int visibility = fragment.mView.getVisibility();
            fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
            if (fragment.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment.mView.findFocus();
                if (viewFindFocus != null) {
                    fragment.setFocusedView(viewFindFocus);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    public final void g() {
        Fragment fragmentB;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f10135c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        boolean zIsChangingConfigurations = true;
        boolean z3 = fragment.mRemoving && !fragment.isInBackStack();
        t0 t0Var = this.f10134b;
        if (z3 && !fragment.mBeingSaved) {
            t0Var.i(null, fragment.mWho);
        }
        if (!z3) {
            C0774m0 c0774m0 = t0Var.f10150d;
            if (!((c0774m0.f10085a.containsKey(fragment.mWho) && c0774m0.f10088d) ? c0774m0.f10089e : true)) {
                String str = fragment.mTargetWho;
                if (str != null && (fragmentB = t0Var.b(str)) != null && fragmentB.mRetainInstance) {
                    fragment.mTarget = fragmentB;
                }
                fragment.mState = 0;
                return;
            }
        }
        T t10 = fragment.mHost;
        if (t10 instanceof ViewModelStoreOwner) {
            zIsChangingConfigurations = t0Var.f10150d.f10089e;
        } else {
            N n10 = t10.f9971b;
            if (n10 != null) {
                zIsChangingConfigurations = true ^ n10.isChangingConfigurations();
            }
        }
        if ((z3 && !fragment.mBeingSaved) || zIsChangingConfigurations) {
            t0Var.f10150d.b(fragment, false);
        }
        fragment.performDestroy();
        this.f10133a.d(fragment, false);
        for (r0 r0Var : t0Var.d()) {
            if (r0Var != null) {
                String str2 = fragment.mWho;
                Fragment fragment2 = r0Var.f10135c;
                if (str2.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str3 = fragment.mTargetWho;
        if (str3 != null) {
            fragment.mTarget = t0Var.b(str3);
        }
        t0Var.h(this);
    }

    public final void h() {
        View view;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f10135c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.f10133a.n(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.setValue(null);
        fragment.mInLayout = false;
    }

    public final void i() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f10135c;
        if (zIsLoggable) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.performDetach();
        this.f10133a.e(fragment, false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            C0774m0 c0774m0 = this.f10134b.f10150d;
            boolean z3 = true;
            if (c0774m0.f10085a.containsKey(fragment.mWho) && c0774m0.f10088d) {
                z3 = c0774m0.f10089e;
            }
            if (!z3) {
                return;
            }
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "initState called for fragment: " + fragment);
        }
        fragment.initState();
    }

    public final void j() {
        Fragment fragment = this.f10135c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            Bundle bundle = fragment.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            fragment.performCreateView(fragment.performGetLayoutInflater(bundle2), null, bundle2);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.performViewCreated();
                this.f10133a.m(fragment, fragment.mView, bundle2, false);
                fragment.mState = 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x017f, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k() {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.r0.k():void");
    }

    public final void l(ClassLoader classLoader) {
        Fragment fragment = this.f10135c;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (fragment.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            fragment.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("viewRegistryState");
            o0 o0Var = (o0) fragment.mSavedFragmentState.getParcelable("state");
            if (o0Var != null) {
                fragment.mTargetWho = o0Var.f10108m;
                fragment.mTargetRequestCode = o0Var.f10109n;
                Boolean bool = fragment.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment.mUserVisibleHint = bool.booleanValue();
                    fragment.mSavedUserVisibleHint = null;
                } else {
                    fragment.mUserVisibleHint = o0Var.f10110o;
                }
            }
            if (fragment.mUserVisibleHint) {
                return;
            }
            fragment.mDeferStart = true;
        } catch (BadParcelableException e2) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + fragment, e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m() {
        /*
            r6 = this;
            java.lang.String r0 = "FragmentManager"
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r0, r1)
            androidx.fragment.app.Fragment r2 = r6.f10135c
            if (r1 == 0) goto L1c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "moveto RESUMED: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r0, r1)
        L1c:
            android.view.View r1 = r2.getFocusedView()
            if (r1 == 0) goto L78
            android.view.View r3 = r2.mView
            if (r1 != r3) goto L27
            goto L31
        L27:
            android.view.ViewParent r3 = r1.getParent()
        L2b:
            if (r3 == 0) goto L78
            android.view.View r4 = r2.mView
            if (r3 != r4) goto L73
        L31:
            boolean r3 = r1.requestFocus()
            r4 = 2
            boolean r4 = android.util.Log.isLoggable(r0, r4)
            if (r4 == 0) goto L78
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "requestFocus: Restoring focused view "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = " "
            r4.append(r1)
            if (r3 == 0) goto L50
            java.lang.String r1 = "succeeded"
            goto L52
        L50:
            java.lang.String r1 = "failed"
        L52:
            r4.append(r1)
            java.lang.String r1 = " on Fragment "
            r4.append(r1)
            r4.append(r2)
            java.lang.String r1 = " resulting in focused view "
            r4.append(r1)
            android.view.View r1 = r2.mView
            android.view.View r1 = r1.findFocus()
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            android.util.Log.v(r0, r1)
            goto L78
        L73:
            android.view.ViewParent r3 = r3.getParent()
            goto L2b
        L78:
            r0 = 0
            r2.setFocusedView(r0)
            r2.performResume()
            androidx.fragment.app.O r1 = r6.f10133a
            r3 = 0
            r1.i(r2, r3)
            androidx.fragment.app.t0 r1 = r6.f10134b
            java.lang.String r3 = r2.mWho
            r1.i(r0, r3)
            r2.mSavedFragmentState = r0
            r2.mSavedViewState = r0
            r2.mSavedViewRegistryState = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.r0.m():void");
    }

    public final Bundle n() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f10135c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new o0(fragment));
        if (fragment.mState > -1) {
            Bundle bundle3 = new Bundle();
            fragment.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f10133a.j(fragment, bundle3, false);
            Bundle bundle4 = new Bundle();
            fragment.mSavedStateRegistryController.c(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleZ = fragment.mChildFragmentManager.Z();
            if (!bundleZ.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleZ);
            }
            if (fragment.mView != null) {
                o();
            }
            SparseArray<Parcelable> sparseArray = fragment.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = fragment.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = fragment.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void o() {
        Fragment fragment = this.f10135c;
        if (fragment.mView == null) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + fragment + " with view " + fragment.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.mViewLifecycleOwner.f9895f.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.mSavedViewRegistryState = bundle;
    }

    public r0(O o9, t0 t0Var, ClassLoader classLoader, C0752b0 c0752b0, Bundle bundle) {
        this.f10133a = o9;
        this.f10134b = t0Var;
        o0 o0Var = (o0) bundle.getParcelable("state");
        Fragment fragmentInstantiate = Fragment.instantiate(c0752b0.f10004a.f10067w.f9971b, o0Var.f10098a, null);
        fragmentInstantiate.mWho = o0Var.f10099b;
        fragmentInstantiate.mFromLayout = o0Var.f10100c;
        fragmentInstantiate.mInDynamicContainer = o0Var.f10101d;
        fragmentInstantiate.mRestored = true;
        fragmentInstantiate.mFragmentId = o0Var.f10102e;
        fragmentInstantiate.mContainerId = o0Var.f10103f;
        fragmentInstantiate.mTag = o0Var.f10104g;
        fragmentInstantiate.mRetainInstance = o0Var.f10105h;
        fragmentInstantiate.mRemoving = o0Var.f10106i;
        fragmentInstantiate.mDetached = o0Var.j;
        fragmentInstantiate.mHidden = o0Var.k;
        fragmentInstantiate.mMaxState = Lifecycle.State.values()[o0Var.f10107l];
        fragmentInstantiate.mTargetWho = o0Var.f10108m;
        fragmentInstantiate.mTargetRequestCode = o0Var.f10109n;
        fragmentInstantiate.mUserVisibleHint = o0Var.f10110o;
        this.f10135c = fragmentInstantiate;
        fragmentInstantiate.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentInstantiate.setArguments(bundle2);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentInstantiate);
        }
    }

    public r0(O o9, t0 t0Var, Fragment fragment, Bundle bundle) {
        this.f10133a = o9;
        this.f10134b = t0Var;
        this.f10135c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }
}
