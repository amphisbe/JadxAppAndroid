package com.google.android.material.bottomsheet;

import A0.o;
import D2.F;
import I5.c;
import I5.d;
import I5.g;
import I5.n;
import M.AbstractC0561e0;
import M.C0552a;
import M.C0554b;
import M.P;
import M.S;
import M.s0;
import M.t0;
import M.u0;
import R5.m;
import T5.b;
import Z1.a;
import Z5.k;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.formal.shortsky.R;
import com.mbridge.msdk.video.bt.component.e;
import d.C3281b;
import g0.C3498e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import m.AbstractC3879d;
import u0.C4480a;
import w2.AbstractC4550a;
import z.AbstractC4735c;
import z.f;

/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetBehavior<V extends View> extends AbstractC4735c implements b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final g f20095A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ValueAnimator f20096B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f20097C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f20098D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f20099E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final float f20100F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f20101G;
    public final float H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f20102I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f20103J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final boolean f20104K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f20105L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C3498e f20106M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f20107N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f20108O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f20109P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final float f20110Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f20111R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f20112S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f20113T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public WeakReference f20114U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public WeakReference f20115V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final ArrayList f20116W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public VelocityTracker f20117X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public T5.g f20118Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f20119Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20120a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f20121a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20122b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f20123b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f20124c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public HashMap f20125c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20126d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final SparseIntArray f20127d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20128e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c f20129e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Z5.g f20133i;
    public final ColorStateList j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f20134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f20135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f20136n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f20137o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f20138p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f20139q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f20140r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f20141s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f20142t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f20143u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f20144v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f20145w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f20146x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final k f20147y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f20148z;

    public BottomSheetBehavior() {
        this.f20120a = 0;
        this.f20122b = true;
        this.k = -1;
        this.f20134l = -1;
        this.f20095A = new g(this);
        this.f20100F = 0.5f;
        this.H = -1.0f;
        this.f20104K = true;
        this.f20105L = 4;
        this.f20110Q = 0.1f;
        this.f20116W = new ArrayList();
        this.f20121a0 = -1;
        this.f20127d0 = new SparseIntArray();
        this.f20129e0 = new c(this, 0);
    }

    public static View A(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (S.p(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View viewA = A(viewGroup.getChildAt(i7));
                if (viewA != null) {
                    return viewA;
                }
            }
        }
        return null;
    }

    public static BottomSheetBehavior B(FrameLayout frameLayout) {
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (!(layoutParams instanceof f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        AbstractC4735c abstractC4735c = ((f) layoutParams).f39830a;
        if (abstractC4735c instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) abstractC4735c;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public static int C(int i7, int i9, int i10, int i11) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, i9, i11);
        if (i10 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i10), 1073741824);
        }
        if (size != 0) {
            i10 = Math.min(size, i10);
        }
        return View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE);
    }

    public final int D() {
        if (this.f20122b) {
            return this.f20098D;
        }
        return Math.max(this.f20097C, this.f20140r ? 0 : this.f20145w);
    }

    public final int E(int i7) {
        if (i7 == 3) {
            return D();
        }
        if (i7 == 4) {
            return this.f20101G;
        }
        if (i7 == 5) {
            return this.f20113T;
        }
        if (i7 == 6) {
            return this.f20099E;
        }
        throw new IllegalArgumentException(AbstractC3879d.k(i7, "Invalid state to get top offset: "));
    }

    public final boolean F() {
        WeakReference weakReference = this.f20114U;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        ((View) this.f20114U.get()).getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    public final void G(boolean z3) {
        if (this.f20102I != z3) {
            this.f20102I = z3;
            if (!z3 && this.f20105L == 5) {
                I(4);
            }
            M();
        }
    }

    public final void H(int i7) {
        if (i7 == -1) {
            if (this.f20130f) {
                return;
            } else {
                this.f20130f = true;
            }
        } else {
            if (!this.f20130f && this.f20128e == i7) {
                return;
            }
            this.f20130f = false;
            this.f20128e = Math.max(0, i7);
        }
        P();
    }

    public final void I(int i7) {
        if (i7 == 1 || i7 == 2) {
            throw new IllegalArgumentException(e.i(new StringBuilder("STATE_"), i7 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.f20102I && i7 == 5) {
            a.w(i7, "Cannot set state: ", "BottomSheetBehavior");
            return;
        }
        int i9 = (i7 == 6 && this.f20122b && E(i7) <= this.f20098D) ? 3 : i7;
        WeakReference weakReference = this.f20114U;
        if (weakReference == null || weakReference.get() == null) {
            J(i7);
            return;
        }
        View view = (View) this.f20114U.get();
        I5.a aVar = new I5.a(this, view, i9);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (view.isAttachedToWindow()) {
                view.post(aVar);
                return;
            }
        }
        aVar.run();
    }

    public final void J(int i7) {
        View view;
        if (this.f20105L == i7) {
            return;
        }
        this.f20105L = i7;
        if (i7 != 4 && i7 != 3 && i7 != 6) {
            boolean z3 = this.f20102I;
        }
        WeakReference weakReference = this.f20114U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i9 = 0;
        if (i7 == 3) {
            O(true);
        } else if (i7 == 6 || i7 == 5 || i7 == 4) {
            O(false);
        }
        N(i7, true);
        while (true) {
            ArrayList arrayList = this.f20116W;
            if (i9 >= arrayList.size()) {
                M();
                return;
            } else {
                ((d) arrayList.get(i9)).c(i7, view);
                i9++;
            }
        }
    }

    public final boolean K(View view, float f5) {
        if (this.f20103J) {
            return true;
        }
        if (view.getTop() < this.f20101G) {
            return false;
        }
        return Math.abs(((f5 * this.f20110Q) + ((float) view.getTop())) - ((float) this.f20101G)) / ((float) y()) > 0.5f;
    }

    public final void L(View view, int i7, boolean z3) {
        int iE = E(i7);
        C3498e c3498e = this.f20106M;
        if (c3498e == null || (!z3 ? c3498e.q(view, view.getLeft(), iE) : c3498e.o(view.getLeft(), iE))) {
            J(i7);
            return;
        }
        J(2);
        N(i7, true);
        this.f20095A.c(i7);
    }

    public final void M() {
        View view;
        int iA;
        WeakReference weakReference = this.f20114U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC0561e0.l(524288, view);
        AbstractC0561e0.i(0, view);
        AbstractC0561e0.l(262144, view);
        AbstractC0561e0.i(0, view);
        AbstractC0561e0.l(1048576, view);
        AbstractC0561e0.i(0, view);
        SparseIntArray sparseIntArray = this.f20127d0;
        int i7 = sparseIntArray.get(0, -1);
        if (i7 != -1) {
            AbstractC0561e0.l(i7, view);
            AbstractC0561e0.i(0, view);
            sparseIntArray.delete(0);
        }
        if (!this.f20122b && this.f20105L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            o oVar = new o(i, 5, this);
            ArrayList arrayListF = AbstractC0561e0.f(view);
            int i9 = 0;
            while (true) {
                if (i9 >= arrayListF.size()) {
                    int i10 = -1;
                    for (int i11 = 0; i11 < 32 && i10 == -1; i11++) {
                        int i12 = AbstractC0561e0.f5517d[i11];
                        boolean z3 = true;
                        for (int i13 = 0; i13 < arrayListF.size(); i13++) {
                            z3 &= ((N.d) arrayListF.get(i13)).a() != i12;
                        }
                        if (z3) {
                            i10 = i12;
                        }
                    }
                    iA = i10;
                } else {
                    if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((N.d) arrayListF.get(i9)).f5838a).getLabel())) {
                        iA = ((N.d) arrayListF.get(i9)).a();
                        break;
                    }
                    i9++;
                }
            }
            if (iA != -1) {
                N.d dVar = new N.d(null, iA, string, oVar, null);
                View.AccessibilityDelegate accessibilityDelegateD = AbstractC0561e0.d(view);
                C0554b c0554b = accessibilityDelegateD == null ? null : accessibilityDelegateD instanceof C0552a ? ((C0552a) accessibilityDelegateD).f5502a : new C0554b(accessibilityDelegateD);
                if (c0554b == null) {
                    c0554b = new C0554b();
                }
                AbstractC0561e0.p(view, c0554b);
                AbstractC0561e0.l(dVar.a(), view);
                AbstractC0561e0.f(view).add(dVar);
                AbstractC0561e0.i(0, view);
            }
            sparseIntArray.put(0, iA);
        }
        if (this.f20102I) {
            int i14 = 5;
            if (this.f20105L != 5) {
                AbstractC0561e0.n(view, N.d.j, new o(i14, 5, this));
            }
        }
        int i15 = this.f20105L;
        int i16 = 4;
        int i17 = 3;
        if (i15 == 3) {
            AbstractC0561e0.n(view, N.d.f5836i, new o(this.f20122b ? 4 : 6, 5, this));
            return;
        }
        if (i15 == 4) {
            AbstractC0561e0.n(view, N.d.f5835h, new o(this.f20122b ? 3 : 6, 5, this));
        } else {
            if (i15 != 6) {
                return;
            }
            AbstractC0561e0.n(view, N.d.f5836i, new o(i16, 5, this));
            AbstractC0561e0.n(view, N.d.f5835h, new o(i17, 5, this));
        }
    }

    public final void N(int i7, boolean z3) {
        Z5.g gVar = this.f20133i;
        ValueAnimator valueAnimator = this.f20096B;
        if (i7 == 2) {
            return;
        }
        boolean z7 = this.f20105L == 3 && (this.f20146x || F());
        if (this.f20148z == z7 || gVar == null) {
            return;
        }
        this.f20148z = z7;
        if (z3 && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(gVar.f8783a.f8776i, z7 ? x() : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float fX = this.f20148z ? x() : 1.0f;
        Z5.f fVar = gVar.f8783a;
        if (fVar.f8776i != fX) {
            fVar.f8776i = fX;
            gVar.f8787e = true;
            gVar.invalidateSelf();
        }
    }

    public final void O(boolean z3) {
        WeakReference weakReference = this.f20114U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z3) {
                if (this.f20125c0 != null) {
                    return;
                } else {
                    this.f20125c0 = new HashMap(childCount);
                }
            }
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = coordinatorLayout.getChildAt(i7);
                if (childAt != this.f20114U.get() && z3) {
                    this.f20125c0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z3) {
                return;
            }
            this.f20125c0 = null;
        }
    }

    public final void P() {
        View view;
        if (this.f20114U != null) {
            w();
            if (this.f20105L != 4 || (view = (View) this.f20114U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // T5.b
    public final void a(C3281b c3281b) {
        T5.g gVar = this.f20118Y;
        if (gVar == null) {
            return;
        }
        if (gVar.f7586f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C3281b c3281b2 = gVar.f7586f;
        gVar.f7586f = c3281b;
        if (c3281b2 == null) {
            return;
        }
        gVar.b(c3281b.f30898c);
    }

    @Override // T5.b
    public final void b() {
        T5.g gVar = this.f20118Y;
        if (gVar == null) {
            return;
        }
        if (gVar.f7586f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        C3281b c3281b = gVar.f7586f;
        gVar.f7586f = null;
        if (c3281b == null) {
            return;
        }
        AnimatorSet animatorSetA = gVar.a();
        animatorSetA.setDuration(gVar.f7585e);
        animatorSetA.start();
    }

    @Override // T5.b
    public final void c() {
        T5.g gVar = this.f20118Y;
        if (gVar == null) {
            return;
        }
        C3281b c3281b = gVar.f7586f;
        gVar.f7586f = null;
        if (c3281b == null || Build.VERSION.SDK_INT < 34) {
            I(this.f20102I ? 5 : 4);
            return;
        }
        boolean z3 = this.f20102I;
        int i7 = gVar.f7584d;
        int i9 = gVar.f7583c;
        float f5 = c3281b.f30898c;
        if (!z3) {
            AnimatorSet animatorSetA = gVar.a();
            animatorSetA.setDuration(D5.a.c(f5, i9, i7));
            animatorSetA.start();
            I(4);
            return;
        }
        G5.a aVar = new G5.a(this, 1);
        View view = gVar.f7582b;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
        objectAnimatorOfFloat.setInterpolator(new C4480a(1));
        objectAnimatorOfFloat.setDuration(D5.a.c(f5, i9, i7));
        objectAnimatorOfFloat.addListener(new G5.a(gVar, 6));
        objectAnimatorOfFloat.addListener(aVar);
        objectAnimatorOfFloat.start();
    }

    @Override // T5.b
    public final void d(C3281b c3281b) {
        T5.g gVar = this.f20118Y;
        if (gVar == null) {
            return;
        }
        gVar.f7586f = c3281b;
    }

    @Override // z.AbstractC4735c
    public final void g(f fVar) {
        this.f20114U = null;
        this.f20106M = null;
        this.f20118Y = null;
    }

    @Override // z.AbstractC4735c
    public final void j() {
        this.f20114U = null;
        this.f20106M = null;
        this.f20118Y = null;
    }

    @Override // z.AbstractC4735c
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i7;
        C3498e c3498e;
        if (!view.isShown() || !this.f20104K) {
            this.f20107N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f20119Z = -1;
            this.f20121a0 = -1;
            VelocityTracker velocityTracker = this.f20117X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f20117X = null;
            }
        }
        if (this.f20117X == null) {
            this.f20117X = VelocityTracker.obtain();
        }
        this.f20117X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x3 = (int) motionEvent.getX();
            this.f20121a0 = (int) motionEvent.getY();
            if (this.f20105L != 2) {
                WeakReference weakReference = this.f20115V;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.o(view2, x3, this.f20121a0)) {
                    this.f20119Z = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f20123b0 = true;
                }
            }
            this.f20107N = this.f20119Z == -1 && !coordinatorLayout.o(view, x3, this.f20121a0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f20123b0 = false;
            this.f20119Z = -1;
            if (this.f20107N) {
                this.f20107N = false;
                return false;
            }
        }
        if (!this.f20107N && (c3498e = this.f20106M) != null && c3498e.p(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.f20115V;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.f20107N || this.f20105L == 1 || coordinatorLayout.o(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f20106M == null || (i7 = this.f20121a0) == -1 || Math.abs(((float) i7) - motionEvent.getY()) <= ((float) this.f20106M.f32010b)) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [int[], java.io.Serializable] */
    @Override // z.AbstractC4735c
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        int i9 = this.f20134l;
        Z5.g gVar = this.f20133i;
        int i10 = 0;
        int i11 = 2;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f20114U == null) {
            this.f20131g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i12 = Build.VERSION.SDK_INT;
            boolean z3 = (i12 < 29 || this.f20136n || this.f20130f) ? false : true;
            if (this.f20137o || this.f20138p || this.f20139q || this.f20141s || this.f20142t || this.f20143u || z3) {
                F f5 = new F(i11, this, z3);
                int paddingStart = view.getPaddingStart();
                view.getPaddingTop();
                int paddingEnd = view.getPaddingEnd();
                int paddingBottom = view.getPaddingBottom();
                P0.f fVar = new P0.f();
                fVar.f6200a = paddingStart;
                fVar.f6201b = paddingEnd;
                fVar.f6202c = paddingBottom;
                S.u(view, new qc.c(20, f5, fVar));
                if (view.isAttachedToWindow()) {
                    P.c(view);
                } else {
                    view.addOnAttachStateChangeListener(new m(i10));
                }
            }
            n nVar = new n();
            nVar.f4072e = new int[2];
            nVar.f4071d = view;
            if (i12 >= 30) {
                view.setWindowInsetsAnimationCallback(new u0(nVar));
            } else {
                PathInterpolator pathInterpolator = t0.f5559e;
                Object tag = view.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener s0Var = new s0(view, nVar);
                view.setTag(R.id.tag_window_insets_animation_callback, s0Var);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(s0Var);
                }
            }
            this.f20114U = new WeakReference(view);
            this.f20118Y = new T5.g(view);
            if (gVar != null) {
                view.setBackground(gVar);
                float fI = this.H;
                if (fI == -1.0f) {
                    fI = S.i(view);
                }
                gVar.j(fI);
            } else {
                ColorStateList colorStateList = this.j;
                if (colorStateList != null) {
                    S.q(view, colorStateList);
                }
            }
            M();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f20106M == null) {
            this.f20106M = new C3498e(coordinatorLayout.getContext(), coordinatorLayout, this.f20129e0);
        }
        int top = view.getTop();
        coordinatorLayout.q(i7, view);
        this.f20112S = coordinatorLayout.getWidth();
        this.f20113T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f20111R = height;
        int iMin = this.f20113T;
        int i13 = iMin - height;
        int i14 = this.f20145w;
        if (i13 < i14) {
            if (this.f20140r) {
                if (i9 != -1) {
                    iMin = Math.min(iMin, i9);
                }
                this.f20111R = iMin;
            } else {
                int iMin2 = iMin - i14;
                if (i9 != -1) {
                    iMin2 = Math.min(iMin2, i9);
                }
                this.f20111R = iMin2;
            }
        }
        this.f20098D = Math.max(0, this.f20113T - this.f20111R);
        this.f20099E = (int) ((1.0f - this.f20100F) * this.f20113T);
        w();
        int i15 = this.f20105L;
        if (i15 == 3) {
            view.offsetTopAndBottom(D());
        } else if (i15 == 6) {
            view.offsetTopAndBottom(this.f20099E);
        } else if (this.f20102I && i15 == 5) {
            view.offsetTopAndBottom(this.f20113T);
        } else if (i15 == 4) {
            view.offsetTopAndBottom(this.f20101G);
        } else if (i15 == 1 || i15 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        N(this.f20105L, false);
        this.f20115V = new WeakReference(A(view));
        while (true) {
            ArrayList arrayList = this.f20116W;
            if (i10 >= arrayList.size()) {
                return true;
            }
            ((d) arrayList.get(i10)).a(view);
            i10++;
        }
    }

    @Override // z.AbstractC4735c
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i7, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(C(i7, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, this.k, marginLayoutParams.width), C(i10, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f20134l, marginLayoutParams.height));
        return true;
    }

    @Override // z.AbstractC4735c
    public final boolean n(View view) {
        WeakReference weakReference = this.f20115V;
        return (weakReference == null || view != weakReference.get() || this.f20105L == 3) ? false : true;
    }

    @Override // z.AbstractC4735c
    public final void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i9, int[] iArr, int i10) {
        boolean z3 = this.f20104K;
        if (i10 == 1) {
            return;
        }
        WeakReference weakReference = this.f20115V;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i11 = top - i9;
        if (i9 > 0) {
            if (i11 < D()) {
                int iD = top - D();
                iArr[1] = iD;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                view.offsetTopAndBottom(-iD);
                J(3);
            } else {
                if (!z3) {
                    return;
                }
                iArr[1] = i9;
                WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
                view.offsetTopAndBottom(-i9);
                J(1);
            }
        } else if (i9 < 0 && !view2.canScrollVertically(-1)) {
            int i12 = this.f20101G;
            if (i11 > i12 && !this.f20102I) {
                int i13 = top - i12;
                iArr[1] = i13;
                WeakHashMap weakHashMap3 = AbstractC0561e0.f5514a;
                view.offsetTopAndBottom(-i13);
                J(4);
            } else {
                if (!z3) {
                    return;
                }
                iArr[1] = i9;
                WeakHashMap weakHashMap4 = AbstractC0561e0.f5514a;
                view.offsetTopAndBottom(-i9);
                J(1);
            }
        }
        z(view.getTop());
        this.f20108O = i9;
        this.f20109P = true;
    }

    @Override // z.AbstractC4735c
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i7, int i9, int i10, int[] iArr) {
    }

    @Override // z.AbstractC4735c
    public final void r(View view, Parcelable parcelable) {
        I5.f fVar = (I5.f) parcelable;
        fVar.getSuperState();
        int i7 = this.f20120a;
        if (i7 != 0) {
            if (i7 == -1 || (i7 & 1) == 1) {
                this.f20128e = fVar.f4039b;
            }
            if (i7 == -1 || (i7 & 2) == 2) {
                this.f20122b = fVar.f4040c;
            }
            if (i7 == -1 || (i7 & 4) == 4) {
                this.f20102I = fVar.f4041d;
            }
            if (i7 == -1 || (i7 & 8) == 8) {
                this.f20103J = fVar.f4042e;
            }
        }
        int i9 = fVar.f4038a;
        if (i9 == 1 || i9 == 2) {
            this.f20105L = 4;
        } else {
            this.f20105L = i9;
        }
    }

    @Override // z.AbstractC4735c
    public final Parcelable s(View view) {
        return new I5.f(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // z.AbstractC4735c
    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i9) {
        this.f20108O = 0;
        this.f20109P = false;
        return (i7 & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // z.AbstractC4735c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.D()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.J(r0)
            return
        Lf:
            java.lang.ref.WeakReference r3 = r2.f20115V
            if (r3 == 0) goto Lb5
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto Lb5
            boolean r3 = r2.f20109P
            if (r3 != 0) goto L1f
            goto Lb5
        L1f:
            int r3 = r2.f20108O
            r5 = 6
            if (r3 <= 0) goto L34
            boolean r3 = r2.f20122b
            if (r3 == 0) goto L2a
            goto Laf
        L2a:
            int r3 = r4.getTop()
            int r6 = r2.f20099E
            if (r3 <= r6) goto Laf
            goto Lae
        L34:
            boolean r3 = r2.f20102I
            if (r3 == 0) goto L55
            android.view.VelocityTracker r3 = r2.f20117X
            if (r3 != 0) goto L3e
            r3 = 0
            goto L4d
        L3e:
            r6 = 1000(0x3e8, float:1.401E-42)
            float r1 = r2.f20124c
            r3.computeCurrentVelocity(r6, r1)
            android.view.VelocityTracker r3 = r2.f20117X
            int r6 = r2.f20119Z
            float r3 = r3.getYVelocity(r6)
        L4d:
            boolean r3 = r2.K(r4, r3)
            if (r3 == 0) goto L55
            r0 = 5
            goto Laf
        L55:
            int r3 = r2.f20108O
            r6 = 4
            if (r3 != 0) goto L93
            int r3 = r4.getTop()
            boolean r1 = r2.f20122b
            if (r1 == 0) goto L74
            int r5 = r2.f20098D
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.f20101G
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L97
            goto Laf
        L74:
            int r1 = r2.f20099E
            if (r3 >= r1) goto L83
            int r6 = r2.f20101G
            int r6 = r3 - r6
            int r6 = java.lang.Math.abs(r6)
            if (r3 >= r6) goto Lae
            goto Laf
        L83:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f20101G
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
            goto Lae
        L93:
            boolean r3 = r2.f20122b
            if (r3 == 0) goto L99
        L97:
            r0 = r6
            goto Laf
        L99:
            int r3 = r4.getTop()
            int r0 = r2.f20099E
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f20101G
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
        Lae:
            r0 = r5
        Laf:
            r3 = 0
            r2.L(r4, r0, r3)
            r2.f20109P = r3
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.u(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // z.AbstractC4735c
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i7 = this.f20105L;
        if (i7 == 1 && actionMasked == 0) {
            return true;
        }
        C3498e c3498e = this.f20106M;
        if (c3498e != null && (this.f20104K || i7 == 1)) {
            c3498e.j(motionEvent);
        }
        if (actionMasked == 0) {
            this.f20119Z = -1;
            this.f20121a0 = -1;
            VelocityTracker velocityTracker = this.f20117X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f20117X = null;
            }
        }
        if (this.f20117X == null) {
            this.f20117X = VelocityTracker.obtain();
        }
        this.f20117X.addMovement(motionEvent);
        if (this.f20106M != null && ((this.f20104K || this.f20105L == 1) && actionMasked == 2 && !this.f20107N)) {
            float fAbs = Math.abs(this.f20121a0 - motionEvent.getY());
            C3498e c3498e2 = this.f20106M;
            if (fAbs > c3498e2.f32010b) {
                c3498e2.b(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.f20107N;
    }

    public final void w() {
        int iY = y();
        if (this.f20122b) {
            this.f20101G = Math.max(this.f20113T - iY, this.f20098D);
        } else {
            this.f20101G = this.f20113T - iY;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float x() {
        /*
            r5 = this;
            Z5.g r0 = r5.f20133i
            r1 = 0
            if (r0 == 0) goto L79
            java.lang.ref.WeakReference r0 = r5.f20114U
            if (r0 == 0) goto L79
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L79
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L79
            java.lang.ref.WeakReference r0 = r5.f20114U
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.F()
            if (r2 == 0) goto L79
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L79
            Z5.g r2 = r5.f20133i
            Z5.f r3 = r2.f8783a
            Z5.k r3 = r3.f8768a
            Z5.c r3 = r3.f8819e
            android.graphics.RectF r2 = r2.g()
            float r2 = r3.a(r2)
            android.view.RoundedCorner r3 = C0.AbstractC0352d.q(r0)
            if (r3 == 0) goto L4e
            int r3 = C0.AbstractC0352d.e(r3)
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L4e
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L4e
            float r3 = r3 / r2
            goto L4f
        L4e:
            r3 = r1
        L4f:
            Z5.g r2 = r5.f20133i
            Z5.f r4 = r2.f8783a
            Z5.k r4 = r4.f8768a
            Z5.c r4 = r4.f8820f
            android.graphics.RectF r2 = r2.g()
            float r2 = r4.a(r2)
            android.view.RoundedCorner r0 = C0.AbstractC0352d.A(r0)
            if (r0 == 0) goto L74
            int r0 = C0.AbstractC0352d.e(r0)
            float r0 = (float) r0
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 <= 0) goto L74
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L74
            float r1 = r0 / r2
        L74:
            float r0 = java.lang.Math.max(r3, r1)
            return r0
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.x():float");
    }

    public final int y() {
        int i7;
        return this.f20130f ? Math.min(Math.max(this.f20131g, this.f20113T - ((this.f20112S * 9) / 16)), this.f20111R) + this.f20144v : (this.f20136n || this.f20137o || (i7 = this.f20135m) <= 0) ? this.f20128e + this.f20144v : Math.max(this.f20128e, i7 + this.f20132h);
    }

    public final void z(int i7) {
        View view = (View) this.f20114U.get();
        if (view != null) {
            ArrayList arrayList = this.f20116W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i9 = this.f20101G;
            if (i7 <= i9 && i9 != D()) {
                D();
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((d) arrayList.get(i10)).b(view);
            }
        }
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i7;
        int i9 = 0;
        this.f20120a = 0;
        this.f20122b = true;
        this.k = -1;
        this.f20134l = -1;
        this.f20095A = new g(this);
        this.f20100F = 0.5f;
        this.H = -1.0f;
        this.f20104K = true;
        this.f20105L = 4;
        this.f20110Q = 0.1f;
        this.f20116W = new ArrayList();
        this.f20121a0 = -1;
        this.f20127d0 = new SparseIntArray();
        this.f20129e0 = new c(this, i9);
        this.f20132h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5.a.f930e);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.j = AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f20147y = k.b(context, attributeSet, R.attr.bottomSheetStyle, 2131952479).a();
        }
        k kVar = this.f20147y;
        if (kVar != null) {
            Z5.g gVar = new Z5.g(kVar);
            this.f20133i = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.j;
            if (colorStateList != null) {
                this.f20133i.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f20133i.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(x(), 1.0f);
        this.f20096B = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f20096B.addUpdateListener(new I5.b(this, i9));
        this.H = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f20134l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i7 = typedValuePeekValue.data) == -1) {
            H(i7);
        } else {
            H(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        G(typedArrayObtainStyledAttributes.getBoolean(8, false));
        this.f20136n = typedArrayObtainStyledAttributes.getBoolean(13, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f20122b != z3) {
            this.f20122b = z3;
            if (this.f20114U != null) {
                w();
            }
            J((this.f20122b && this.f20105L == 6) ? 3 : this.f20105L);
            N(this.f20105L, true);
            M();
        }
        this.f20103J = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.f20104K = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f20120a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f5 = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f5 > 0.0f && f5 < 1.0f) {
            this.f20100F = f5;
            if (this.f20114U != null) {
                this.f20099E = (int) ((1.0f - f5) * this.f20113T);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i10 = typedValuePeekValue2.data;
                if (i10 >= 0) {
                    this.f20097C = i10;
                    N(this.f20105L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f20097C = dimensionPixelOffset;
                    N(this.f20105L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f20126d = typedArrayObtainStyledAttributes.getInt(11, 500);
            this.f20137o = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.f20138p = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.f20139q = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.f20140r = typedArrayObtainStyledAttributes.getBoolean(20, true);
            this.f20141s = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f20142t = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.f20143u = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f20146x = typedArrayObtainStyledAttributes.getBoolean(23, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f20124c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
