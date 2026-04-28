package com.google.android.material.sidesheet;

import D.m;
import F0.C0468o;
import I5.c;
import M.AbstractC0561e0;
import M.S;
import N.d;
import T5.b;
import T5.h;
import T5.i;
import Z5.g;
import Z5.j;
import Z5.k;
import a6.C0703a;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.formal.shortsky.R;
import com.mbridge.msdk.video.bt.component.e;
import d.C3281b;
import g0.C3498e;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import m.AbstractC3879d;
import u0.C4480a;
import w1.AbstractC4549a;
import w2.AbstractC4550a;
import z.AbstractC4735c;
import z.f;

/* JADX INFO: loaded from: classes3.dex */
public class SideSheetBehavior<V extends View> extends AbstractC4735c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f20296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f20297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f20298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f20299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I5.g f20300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f20301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f20302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C3498e f20304i;
    public boolean j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20305l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f20306m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f20307n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f20308o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference f20309p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public WeakReference f20310q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f20311r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public VelocityTracker f20312s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i f20313t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f20314u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinkedHashSet f20315v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c f20316w;

    public SideSheetBehavior() {
        this.f20300e = new I5.g(this);
        this.f20302g = true;
        this.f20303h = 5;
        this.k = 0.1f;
        this.f20311r = -1;
        this.f20315v = new LinkedHashSet();
        this.f20316w = new c(this, 1);
    }

    public final void A() {
        View view;
        WeakReference weakReference = this.f20309p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC0561e0.l(262144, view);
        AbstractC0561e0.i(0, view);
        AbstractC0561e0.l(1048576, view);
        AbstractC0561e0.i(0, view);
        if (this.f20303h != 5) {
            AbstractC0561e0.n(view, d.j, new C0468o(this, 5));
        }
        if (this.f20303h != 3) {
            AbstractC0561e0.n(view, d.f5835h, new C0468o(this, 3));
        }
    }

    @Override // T5.b
    public final void a(C3281b c3281b) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        i iVar = this.f20313t;
        if (iVar == null) {
            return;
        }
        a aVar = this.f20296a;
        int i7 = 5;
        if (aVar != null && aVar.C() != 0) {
            i7 = 3;
        }
        if (iVar.f7586f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C3281b c3281b2 = iVar.f7586f;
        iVar.f7586f = c3281b;
        if (c3281b2 != null) {
            iVar.a(i7, c3281b.f30898c, c3281b.f30899d == 0);
        }
        WeakReference weakReference = this.f20309p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f20309p.get();
        WeakReference weakReference2 = this.f20310q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.f20296a.R(marginLayoutParams, (int) ((view.getScaleX() * this.f20305l) + this.f20308o));
        view2.requestLayout();
    }

    @Override // T5.b
    public final void b() {
        i iVar = this.f20313t;
        if (iVar == null) {
            return;
        }
        if (iVar.f7586f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        C3281b c3281b = iVar.f7586f;
        iVar.f7586f = null;
        if (c3281b == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        View view = iVar.f7582b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i7), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(iVar.f7585e);
        animatorSet.start();
    }

    @Override // T5.b
    public final void c() {
        int i7;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        i iVar = this.f20313t;
        if (iVar == null) {
            return;
        }
        C3281b c3281b = iVar.f7586f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        iVar.f7586f = null;
        int i9 = 5;
        if (c3281b == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        a aVar = this.f20296a;
        if (aVar != null && aVar.C() != 0) {
            i9 = 3;
        }
        G5.a aVar2 = new G5.a(this, 7);
        WeakReference weakReference = this.f20310q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iT = this.f20296a.t(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: a6.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f9113a.f20296a.R(marginLayoutParams, D5.a.c(valueAnimator.getAnimatedFraction(), iT, 0));
                    view.requestLayout();
                }
            };
        }
        boolean z3 = c3281b.f30899d == 0;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        View view2 = iVar.f7582b;
        boolean z7 = (Gravity.getAbsoluteGravity(i9, view2.getLayoutDirection()) & 3) == 3;
        float scaleX = view2.getScaleX() * view2.getWidth();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i7 = z7 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i7 = 0;
        }
        float f5 = scaleX + i7;
        Property property = View.TRANSLATION_X;
        if (z7) {
            f5 = -f5;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, f5);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new C4480a(1));
        objectAnimatorOfFloat.setDuration(D5.a.c(c3281b.f30898c, iVar.f7583c, iVar.f7584d));
        objectAnimatorOfFloat.addListener(new h(iVar, z3, i9));
        objectAnimatorOfFloat.addListener(aVar2);
        objectAnimatorOfFloat.start();
    }

    @Override // T5.b
    public final void d(C3281b c3281b) {
        i iVar = this.f20313t;
        if (iVar == null) {
            return;
        }
        iVar.f7586f = c3281b;
    }

    @Override // z.AbstractC4735c
    public final void g(f fVar) {
        this.f20309p = null;
        this.f20304i = null;
        this.f20313t = null;
    }

    @Override // z.AbstractC4735c
    public final void j() {
        this.f20309p = null;
        this.f20304i = null;
        this.f20313t = null;
    }

    @Override // z.AbstractC4735c
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C3498e c3498e;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && AbstractC0561e0.e(view) == null) || !this.f20302g) {
            this.j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f20312s) != null) {
            velocityTracker.recycle();
            this.f20312s = null;
        }
        if (this.f20312s == null) {
            this.f20312s = VelocityTracker.obtain();
        }
        this.f20312s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f20314u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
            this.j = false;
            return false;
        }
        return (this.j || (c3498e = this.f20304i) == null || !c3498e.p(motionEvent)) ? false : true;
    }

    @Override // z.AbstractC4735c
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        View view2;
        View view3;
        int i9;
        View viewFindViewById;
        int iA = 0;
        int i10 = 1;
        g gVar = this.f20297b;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f20309p == null) {
            this.f20309p = new WeakReference(view);
            this.f20313t = new i(view);
            if (gVar != null) {
                view.setBackground(gVar);
                float fI = this.f20301f;
                if (fI == -1.0f) {
                    fI = S.i(view);
                }
                gVar.j(fI);
            } else {
                ColorStateList colorStateList = this.f20298c;
                if (colorStateList != null) {
                    S.q(view, colorStateList);
                }
            }
            int i11 = this.f20303h == 5 ? 4 : 0;
            if (view.getVisibility() != i11) {
                view.setVisibility(i11);
            }
            A();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (AbstractC0561e0.e(view) == null) {
                AbstractC0561e0.q(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i12 = Gravity.getAbsoluteGravity(((f) view.getLayoutParams()).f39832c, i7) == 3 ? 1 : 0;
        a aVar = this.f20296a;
        if (aVar == null || aVar.C() != i12) {
            k kVar = this.f20299d;
            f fVar = null;
            if (i12 == 0) {
                this.f20296a = new C0703a(this, i10);
                if (kVar != null) {
                    WeakReference weakReference = this.f20309p;
                    if (weakReference != null && (view3 = (View) weakReference.get()) != null && (view3.getLayoutParams() instanceof f)) {
                        fVar = (f) view3.getLayoutParams();
                    }
                    if (fVar == null || ((ViewGroup.MarginLayoutParams) fVar).rightMargin <= 0) {
                        j jVarE = kVar.e();
                        jVarE.f8810f = new Z5.a(0.0f);
                        jVarE.f8811g = new Z5.a(0.0f);
                        k kVarA = jVarE.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(kVarA);
                        }
                    }
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalArgumentException(AbstractC4549a.e(i12, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                }
                this.f20296a = new C0703a(this, iA);
                if (kVar != null) {
                    WeakReference weakReference2 = this.f20309p;
                    if (weakReference2 != null && (view2 = (View) weakReference2.get()) != null && (view2.getLayoutParams() instanceof f)) {
                        fVar = (f) view2.getLayoutParams();
                    }
                    if (fVar == null || ((ViewGroup.MarginLayoutParams) fVar).leftMargin <= 0) {
                        j jVarE2 = kVar.e();
                        jVarE2.f8809e = new Z5.a(0.0f);
                        jVarE2.f8812h = new Z5.a(0.0f);
                        k kVarA2 = jVarE2.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(kVarA2);
                        }
                    }
                }
            }
        }
        if (this.f20304i == null) {
            this.f20304i = new C3498e(coordinatorLayout.getContext(), coordinatorLayout, this.f20316w);
        }
        int iA2 = this.f20296a.A(view);
        coordinatorLayout.q(i7, view);
        this.f20306m = coordinatorLayout.getWidth();
        this.f20307n = this.f20296a.B(coordinatorLayout);
        this.f20305l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f20308o = marginLayoutParams != null ? this.f20296a.g(marginLayoutParams) : 0;
        int i13 = this.f20303h;
        if (i13 == 1 || i13 == 2) {
            iA = iA2 - this.f20296a.A(view);
        } else if (i13 != 3) {
            if (i13 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f20303h);
            }
            iA = this.f20296a.x();
        }
        view.offsetLeftAndRight(iA);
        if (this.f20310q == null && (i9 = this.f20311r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i9)) != null) {
            this.f20310q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.f20315v.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // z.AbstractC4735c
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i7, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i7, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i10, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // z.AbstractC4735c
    public final void r(View view, Parcelable parcelable) {
        a6.c cVar = (a6.c) parcelable;
        if (cVar.getSuperState() != null) {
            cVar.getSuperState();
        }
        int i7 = cVar.f9117a;
        if (i7 == 1 || i7 == 2) {
            i7 = 5;
        }
        this.f20303h = i7;
    }

    @Override // z.AbstractC4735c
    public final Parcelable s(View view) {
        return new a6.c(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // z.AbstractC4735c
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f20303h == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.f20304i.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f20312s) != null) {
            velocityTracker.recycle();
            this.f20312s = null;
        }
        if (this.f20312s == null) {
            this.f20312s = VelocityTracker.obtain();
        }
        this.f20312s.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.j && y()) {
            float fAbs = Math.abs(this.f20314u - motionEvent.getX());
            C3498e c3498e = this.f20304i;
            if (fAbs > c3498e.f32010b) {
                c3498e.b(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.j;
    }

    public final void w(int i7) {
        if (i7 == 1 || i7 == 2) {
            throw new IllegalArgumentException(e.i(new StringBuilder("STATE_"), i7 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.f20309p;
        if (weakReference == null || weakReference.get() == null) {
            x(i7);
            return;
        }
        View view = (View) this.f20309p.get();
        m mVar = new m(i7, 2, this);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (view.isAttachedToWindow()) {
                view.post(mVar);
                return;
            }
        }
        mVar.run();
    }

    public final void x(int i7) {
        View view;
        if (this.f20303h == i7) {
            return;
        }
        this.f20303h = i7;
        WeakReference weakReference = this.f20309p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i9 = this.f20303h == 5 ? 4 : 0;
        if (view.getVisibility() != i9) {
            view.setVisibility(i9);
        }
        Iterator it = this.f20315v.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        A();
    }

    public final boolean y() {
        return this.f20304i != null && (this.f20302g || this.f20303h == 1);
    }

    public final void z(View view, int i7, boolean z3) {
        int iV;
        if (i7 == 3) {
            iV = this.f20296a.v();
        } else {
            if (i7 != 5) {
                throw new IllegalArgumentException(AbstractC3879d.k(i7, "Invalid state to get outer edge offset: "));
            }
            iV = this.f20296a.x();
        }
        C3498e c3498e = this.f20304i;
        if (c3498e == null || (!z3 ? c3498e.q(view, iV, view.getTop()) : c3498e.o(iV, view.getTop()))) {
            x(i7);
        } else {
            x(2);
            this.f20300e.c(i7);
        }
    }

    public SideSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this.f20300e = new I5.g(this);
        this.f20302g = true;
        this.f20303h = 5;
        this.k = 0.1f;
        this.f20311r = -1;
        this.f20315v = new LinkedHashSet();
        this.f20316w = new c(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5.a.f920C);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f20298c = AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f20299d = k.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f20311r = resourceId;
            WeakReference weakReference = this.f20310q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f20310q = null;
            WeakReference weakReference2 = this.f20309p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        k kVar = this.f20299d;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f20297b = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.f20298c;
            if (colorStateList != null) {
                this.f20297b.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f20297b.setTint(typedValue.data);
            }
        }
        this.f20301f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f20302g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
