package com.google.android.material.appbar;

import C.h;
import E5.e;
import E5.f;
import E5.i;
import M.AbstractC0561e0;
import M.InterfaceC0586t;
import M.L0;
import M.S;
import R5.k;
import Yb.l;
import Z5.g;
import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.formal.shortsky.R;
import com.google.android.material.appbar.AppBarLayout;
import f0.AbstractC3419b;
import f6.AbstractC3470a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import k6.AbstractC3777b;
import n3.C4015c;
import w2.AbstractC4550a;
import z.AbstractC4735c;
import z.InterfaceC4734b;

/* JADX INFO: loaded from: classes3.dex */
public class AppBarLayout extends LinearLayout implements InterfaceC4734b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f20035z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public L0 f20042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f20043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20044i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f20045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f20046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public WeakReference f20047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f20048o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f20049p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f20050q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f20051r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f20052s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TimeInterpolator f20053t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f20054u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f20055v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Integer f20056w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f20057x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Behavior f20058y;

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends f {
        public ScrollingViewBehavior() {
        }

        public static AppBarLayout z(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                View view = (View) arrayList.get(i7);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // z.AbstractC4735c
        public final boolean f(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // z.AbstractC4735c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC4735c abstractC4735c = ((z.f) view2.getLayoutParams()).f39830a;
            if (abstractC4735c instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC4735c).j) + this.f2359e) - y(view2);
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.f20045l) {
                return false;
            }
            appBarLayout.g(appBarLayout.h(view));
            return false;
        }

        @Override // z.AbstractC4735c
        public final void i(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                AbstractC0561e0.p(coordinatorLayout, null);
            }
        }

        @Override // z.AbstractC4735c
        public final boolean q(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z3) {
            AppBarLayout appBarLayoutZ = z(coordinatorLayout.j(view));
            if (appBarLayoutZ != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.f2357c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayoutZ.f(false, !z3, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5.a.f918A);
            this.f2360f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Finally extract failed */
    public AppBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        Integer numValueOf;
        super(AbstractC3470a.a(context, attributeSet, R.attr.appBarLayoutStyle, 2131952477), attributeSet, R.attr.appBarLayoutStyle);
        int i7 = 7;
        int i9 = 0;
        this.f20037b = -1;
        this.f20038c = -1;
        this.f20039d = -1;
        this.f20041f = 0;
        this.f20051r = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayG = k.g(context3, attributeSet, i.f2367a, R.attr.appBarLayoutStyle, 2131952477, new int[0]);
        try {
            if (typedArrayG.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayG.getResourceId(0, 0)));
            }
            typedArrayG.recycle();
            TypedArray typedArrayG2 = k.g(context2, attributeSet, C5.a.f926a, R.attr.appBarLayoutStyle, 2131952477, new int[0]);
            Drawable drawable = typedArrayG2.getDrawable(0);
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            setBackground(drawable);
            final ColorStateList colorStateListL = AbstractC4550a.l(context2, typedArrayG2, 6);
            this.f20048o = colorStateListL != null;
            final ColorStateList colorStateListM = AbstractC4550a.m(getBackground());
            if (colorStateListM != null) {
                final g gVar = new g();
                gVar.k(colorStateListM);
                if (colorStateListL != null) {
                    Context context4 = getContext();
                    TypedValue typedValueV = AbstractC3777b.v(context4, R.attr.colorSurface);
                    if (typedValueV != null) {
                        int i10 = typedValueV.resourceId;
                        numValueOf = Integer.valueOf(i10 != 0 ? h.getColor(context4, i10) : typedValueV.data);
                    } else {
                        numValueOf = null;
                    }
                    final Integer num = numValueOf;
                    this.f20050q = new ValueAnimator.AnimatorUpdateListener() { // from class: E5.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num2;
                            int i11 = AppBarLayout.f20035z;
                            AppBarLayout appBarLayout = this.f2339a;
                            appBarLayout.getClass();
                            int iT = com.facebook.appevents.g.t(((Float) valueAnimator.getAnimatedValue()).floatValue(), colorStateListM.getDefaultColor(), colorStateListL.getDefaultColor());
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iT);
                            Z5.g gVar2 = gVar;
                            gVar2.k(colorStateListValueOf);
                            if (appBarLayout.f20055v != null && (num2 = appBarLayout.f20056w) != null && num2.equals(num)) {
                                F.a.g(appBarLayout.f20055v, iT);
                            }
                            ArrayList arrayList = appBarLayout.f20051r;
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (it.next() != null) {
                                    throw new ClassCastException();
                                }
                                if (gVar2.f8783a.f8770c != null) {
                                    throw null;
                                }
                            }
                        }
                    };
                    setBackground(gVar);
                } else {
                    gVar.i(context2);
                    this.f20050q = new E5.b(i9, this, gVar);
                    setBackground(gVar);
                }
            }
            this.f20052s = AbstractC3777b.x(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f20053t = AbstractC3777b.y(context2, R.attr.motionEasingStandardInterpolator, D5.a.f1465a);
            if (typedArrayG2.hasValue(4)) {
                f(typedArrayG2.getBoolean(4, false), false, false);
            }
            if (typedArrayG2.hasValue(3)) {
                i.a(this, typedArrayG2.getDimensionPixelSize(3, 0));
            }
            if (typedArrayG2.hasValue(2)) {
                setKeyboardNavigationCluster(typedArrayG2.getBoolean(2, false));
            }
            if (typedArrayG2.hasValue(1)) {
                setTouchscreenBlocksFocus(typedArrayG2.getBoolean(1, false));
            }
            this.f20057x = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.f20045l = typedArrayG2.getBoolean(5, false);
            this.f20046m = typedArrayG2.getResourceId(7, -1);
            setStatusBarForeground(typedArrayG2.getDrawable(8));
            typedArrayG2.recycle();
            S.u(this, new A4.i(this, i7));
        } catch (Throwable th) {
            typedArrayG.recycle();
            throw th;
        }
    }

    public static E5.c c(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            E5.c cVar = new E5.c((LinearLayout.LayoutParams) layoutParams);
            cVar.f2347a = 1;
            return cVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            E5.c cVar2 = new E5.c((ViewGroup.MarginLayoutParams) layoutParams);
            cVar2.f2347a = 1;
            return cVar2;
        }
        E5.c cVar3 = new E5.c(layoutParams);
        cVar3.f2347a = 1;
        return cVar3;
    }

    public final void a(E5.d dVar) {
        if (this.f20043h == null) {
            this.f20043h = new ArrayList();
        }
        if (this.f20043h.contains(dVar)) {
            return;
        }
        this.f20043h.add(dVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final E5.c generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        E5.c cVar = new E5.c(context, attributeSet);
        cVar.f2347a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5.a.f927b);
        cVar.f2347a = typedArrayObtainStyledAttributes.getInt(1, 0);
        cVar.f2348b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new C4015c(8);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            cVar.f2349c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return cVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof E5.c;
    }

    public final void d() {
        Behavior behavior = this.f20058y;
        d dVarF = (behavior == null || this.f20037b == -1 || this.f20041f != 0) ? null : behavior.F(AbstractC3419b.EMPTY_STATE, this);
        this.f20037b = -1;
        this.f20038c = -1;
        this.f20039d = -1;
        if (dVarF != null) {
            Behavior behavior2 = this.f20058y;
            if (behavior2.f20060m != null) {
                return;
            }
            behavior2.f20060m = dVarF;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f20055v == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.f20036a);
        this.f20055v.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f20055v;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final void e(int i7) {
        this.f20036a = i7;
        if (!willNotDraw()) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            postInvalidateOnAnimation();
        }
        ArrayList arrayList = this.f20043h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                E5.d dVar = (E5.d) this.f20043h.get(i9);
                if (dVar != null) {
                    dVar.a(this, i7);
                }
            }
        }
    }

    public final void f(boolean z3, boolean z7, boolean z10) {
        this.f20041f = (z3 ? 1 : 2) | (z7 ? 4 : 0) | (z10 ? 8 : 0);
        requestLayout();
    }

    public final boolean g(boolean z3) {
        if (this.f20044i || this.k == z3) {
            return false;
        }
        this.k = z3;
        refreshDrawableState();
        if (getBackground() instanceof g) {
            if (this.f20048o) {
                j(z3 ? 0.0f : 1.0f, z3 ? 1.0f : 0.0f);
            } else if (this.f20045l) {
                float f5 = this.f20057x;
                j(z3 ? 0.0f : f5, z3 ? f5 : 0.0f);
            }
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        E5.c cVar = new E5.c(-1, -2);
        cVar.f2347a = 1;
        return cVar;
    }

    @Override // z.InterfaceC4734b
    @NonNull
    public AbstractC4735c getBehavior() {
        Behavior behavior = new Behavior();
        this.f20058y = behavior;
        return behavior;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getDownNestedPreScrollRange() {
        /*
            r11 = this;
            r0 = 5
            r1 = 8
            int r2 = r11.f20038c
            r3 = -1
            if (r2 == r3) goto L9
            return r2
        L9:
            int r2 = r11.getChildCount()
            int r2 = r2 + (-1)
            r4 = 0
            r5 = r4
        L11:
            if (r2 < 0) goto L68
            android.view.View r6 = r11.getChildAt(r2)
            int r7 = r6.getVisibility()
            if (r7 != r1) goto L1e
            goto L66
        L1e:
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            E5.c r7 = (E5.c) r7
            int r8 = r6.getMeasuredHeight()
            int r9 = r7.f2347a
            r10 = r9 & 5
            if (r10 != r0) goto L63
            int r10 = r7.topMargin
            int r7 = r7.bottomMargin
            int r10 = r10 + r7
            r7 = r9 & 8
            if (r7 == 0) goto L3f
            java.util.WeakHashMap r7 = M.AbstractC0561e0.f5514a
            int r7 = r6.getMinimumHeight()
        L3d:
            int r7 = r7 + r10
            goto L4e
        L3f:
            r7 = r9 & 2
            if (r7 == 0) goto L4c
            java.util.WeakHashMap r7 = M.AbstractC0561e0.f5514a
            int r7 = r6.getMinimumHeight()
            int r7 = r8 - r7
            goto L3d
        L4c:
            int r7 = r10 + r8
        L4e:
            if (r2 != 0) goto L61
            java.util.WeakHashMap r9 = M.AbstractC0561e0.f5514a
            boolean r6 = r6.getFitsSystemWindows()
            if (r6 == 0) goto L61
            int r6 = r11.getTopInset()
            int r8 = r8 - r6
            int r7 = java.lang.Math.min(r7, r8)
        L61:
            int r5 = r5 + r7
            goto L66
        L63:
            if (r5 <= 0) goto L66
            goto L68
        L66:
            int r2 = r2 + r3
            goto L11
        L68:
            int r0 = java.lang.Math.max(r4, r5)
            r11.f20038c = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.getDownNestedPreScrollRange():int");
    }

    public int getDownNestedScrollRange() {
        int i7 = this.f20039d;
        if (i7 != -1) {
            return i7;
        }
        int childCount = getChildCount();
        int i9 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                E5.c cVar = (E5.c) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin + childAt.getMeasuredHeight();
                int i10 = cVar.f2347a;
                if ((i10 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i10 & 2) != 0) {
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
            i9++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.f20039d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f20046m;
    }

    @Nullable
    public g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof g) {
            return (g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f20041f;
    }

    @Nullable
    public Drawable getStatusBarForeground() {
        return this.f20055v;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        L0 l0 = this.f20042g;
        if (l0 != null) {
            return l0.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i7 = this.f20037b;
        if (i7 != -1) {
            return i7;
        }
        int childCount = getChildCount();
        int i9 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                E5.c cVar = (E5.c) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i10 = cVar.f2347a;
                if ((i10 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin + minimumHeight;
                if (i9 == 0) {
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= getTopInset();
                    }
                }
                minimumHeight = topInset;
                if ((i10 & 2) != 0) {
                    WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
            i9++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.f20037b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final boolean h(View view) {
        int i7;
        if (this.f20047n == null && (i7 = this.f20046m) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i7) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f20046m);
            }
            if (viewFindViewById != null) {
                this.f20047n = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.f20047n;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    public final boolean i() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        return !childAt.getFitsSystemWindows();
    }

    public final void j(float f5, float f10) {
        ValueAnimator valueAnimator = this.f20049p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f5, f10);
        this.f20049p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f20052s);
        this.f20049p.setInterpolator(this.f20053t);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f20050q;
        if (animatorUpdateListener != null) {
            this.f20049p.addUpdateListener(animatorUpdateListener);
        }
        this.f20049p.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof g) {
            l.a0(this, (g) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        if (this.f20054u == null) {
            this.f20054u = new int[4];
        }
        int[] iArr = this.f20054u;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + iArr.length);
        boolean z3 = this.j;
        iArr[0] = z3 ? R.attr.state_liftable : -2130904332;
        iArr[1] = (z3 && this.k) ? R.attr.state_lifted : -2130904333;
        iArr[2] = z3 ? R.attr.state_collapsible : -2130904328;
        iArr[3] = (z3 && this.k) ? R.attr.state_collapsed : -2130904327;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.f20047n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f20047n = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        boolean z7 = true;
        super.onLayout(z3, i7, i9, i10, i11);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (getFitsSystemWindows() && i()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                getChildAt(childCount).offsetTopAndBottom(topInset);
            }
        }
        d();
        this.f20040e = false;
        int childCount2 = getChildCount();
        int i12 = 0;
        while (true) {
            if (i12 >= childCount2) {
                break;
            }
            if (((E5.c) getChildAt(i12).getLayoutParams()).f2349c != null) {
                this.f20040e = true;
                break;
            }
            i12++;
        }
        Drawable drawable = this.f20055v;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f20044i) {
            return;
        }
        if (!this.f20045l) {
            int childCount3 = getChildCount();
            int i13 = 0;
            while (true) {
                if (i13 >= childCount3) {
                    z7 = false;
                    break;
                }
                int i14 = ((E5.c) getChildAt(i13).getLayoutParams()).f2347a;
                if ((i14 & 1) == 1 && (i14 & 10) != 0) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        if (this.j != z7) {
            this.j = z7;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        int mode = View.MeasureSpec.getMode(i9);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (getFitsSystemWindows() && i()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = android.support.v4.media.session.a.j(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i9));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        d();
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        Drawable background = getBackground();
        if (background instanceof g) {
            ((g) background).j(f5);
        }
    }

    public void setExpanded(boolean z3) {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        f(z3, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z3) {
        this.f20045l = z3;
    }

    public void setLiftOnScrollTargetView(@Nullable View view) {
        this.f20046m = -1;
        if (view != null) {
            this.f20047n = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.f20047n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f20047n = null;
    }

    public void setLiftOnScrollTargetViewId(int i7) {
        this.f20046m = i7;
        WeakReference weakReference = this.f20047n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f20047n = null;
    }

    public void setLiftableOverrideEnabled(boolean z3) {
        this.f20044i = z3;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i7) {
        if (i7 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i7);
    }

    public void setStatusBarForeground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f20055v;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f20055v = drawableMutate;
            if (drawableMutate instanceof g) {
                numValueOf = Integer.valueOf(((g) drawableMutate).f8801u);
            } else {
                ColorStateList colorStateListM = AbstractC4550a.m(drawableMutate);
                if (colorStateListM != null) {
                    numValueOf = Integer.valueOf(colorStateListM.getDefaultColor());
                }
            }
            this.f20056w = numValueOf;
            Drawable drawable3 = this.f20055v;
            boolean z3 = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f20055v.setState(getDrawableState());
                }
                Drawable drawable4 = this.f20055v;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                F.b.b(drawable4, getLayoutDirection());
                this.f20055v.setVisible(getVisibility() == 0, false);
                this.f20055v.setCallback(this);
            }
            if (this.f20055v != null && getTopInset() > 0) {
                z3 = true;
            }
            setWillNotDraw(!z3);
            WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i7) {
        setStatusBarForeground(new ColorDrawable(i7));
    }

    public void setStatusBarForegroundResource(int i7) {
        setStatusBarForeground(AbstractC4550a.o(getContext(), i7));
    }

    @Deprecated
    public void setTargetElevation(float f5) {
        i.a(this, f5);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z3 = i7 == 0;
        Drawable drawable = this.f20055v;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f20055v;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }

    public static class BaseBehavior<T extends AppBarLayout> extends e {
        public int j;
        public int k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ValueAnimator f20059l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public d f20060m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public WeakReference f20061n;

        public BaseBehavior() {
            this.f2353f = -1;
            this.f2355h = -1;
        }

        public static View B(BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout) {
            baseBehavior.getClass();
            int childCount = coordinatorLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = coordinatorLayout.getChildAt(i7);
                if (((z.f) childAt.getLayoutParams()).f39830a instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        public static View D(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = coordinatorLayout.getChildAt(i7);
                if ((childAt instanceof InterfaceC0586t) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void H(androidx.coordinatorlayout.widget.CoordinatorLayout r8, com.google.android.material.appbar.AppBarLayout r9, int r10, int r11, boolean r12) {
            /*
                Method dump skipped, instruction units count: 209
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.H(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, int, int, boolean):void");
        }

        public final void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i7) {
            int iAbs = Math.abs(y() - i7);
            float fAbs = Math.abs(0.0f);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iY = y();
            if (iY == i7) {
                ValueAnimator valueAnimator = this.f20059l;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f20059l.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f20059l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f20059l = valueAnimator3;
                valueAnimator3.setInterpolator(D5.a.f1469e);
                this.f20059l.addUpdateListener(new a(coordinatorLayout, this, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f20059l.setDuration(Math.min(iRound, 600));
            this.f20059l.setIntValues(iY, i7);
            this.f20059l.start();
        }

        public final void E(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i7, int[] iArr) {
            int i9;
            int downNestedPreScrollRange;
            if (i7 != 0) {
                if (i7 < 0) {
                    i9 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i9;
                } else {
                    i9 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i10 = i9;
                int i11 = downNestedPreScrollRange;
                if (i10 != i11) {
                    iArr[1] = z(coordinatorLayout, appBarLayout, y() - i7, i10, i11);
                }
            }
            if (appBarLayout.f20045l) {
                appBarLayout.g(appBarLayout.h(view));
            }
        }

        public final d F(Parcelable parcelable, AppBarLayout appBarLayout) {
            int iW = w();
            int childCount = appBarLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = appBarLayout.getChildAt(i7);
                int bottom = childAt.getBottom() + iW;
                if (childAt.getTop() + iW <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbstractC3419b.EMPTY_STATE;
                    }
                    d dVar = new d(parcelable);
                    boolean z3 = iW == 0;
                    dVar.f20075b = z3;
                    dVar.f20074a = !z3 && (-iW) >= appBarLayout.getTotalScrollRange();
                    dVar.f20076c = i7;
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    dVar.f20078e = bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight();
                    dVar.f20077d = bottom / childAt.getHeight();
                    return dVar;
                }
            }
            return null;
        }

        public final void G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int paddingTop = appBarLayout.getPaddingTop() + appBarLayout.getTopInset();
            int iY = y() - paddingTop;
            int childCount = appBarLayout.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 >= childCount) {
                    i7 = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i7);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                E5.c cVar = (E5.c) childAt.getLayoutParams();
                if ((cVar.f2347a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) cVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) cVar).bottomMargin;
                }
                int i9 = -iY;
                if (top <= i9 && bottom >= i9) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 >= 0) {
                View childAt2 = appBarLayout.getChildAt(i7);
                E5.c cVar2 = (E5.c) childAt2.getLayoutParams();
                int i10 = cVar2.f2347a;
                if ((i10 & 17) == 17) {
                    int topInset = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i7 == 0) {
                        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                        if (appBarLayout.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                            topInset -= appBarLayout.getTopInset();
                        }
                    }
                    if ((i10 & 2) == 2) {
                        WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else if ((i10 & 5) == 5) {
                        WeakHashMap weakHashMap3 = AbstractC0561e0.f5514a;
                        int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                        if (iY < minimumHeight2) {
                            topInset = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if ((i10 & 32) == 32) {
                        topInset += ((LinearLayout.LayoutParams) cVar2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) cVar2).bottomMargin;
                    }
                    if (iY < (minimumHeight + topInset) / 2) {
                        topInset = minimumHeight;
                    }
                    C(coordinatorLayout, appBarLayout, android.support.v4.media.session.a.j(topInset + paddingTop, -appBarLayout.getTotalScrollRange(), 0));
                }
            }
        }

        @Override // E5.g, z.AbstractC4735c
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i7) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.l(coordinatorLayout, appBarLayout, i7);
            int pendingAction = appBarLayout.getPendingAction();
            d dVar = this.f20060m;
            if (dVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z3 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i9 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z3) {
                            C(coordinatorLayout, appBarLayout, i9);
                        } else {
                            A(coordinatorLayout, appBarLayout, i9);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z3) {
                            C(coordinatorLayout, appBarLayout, 0);
                        } else {
                            A(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (dVar.f20074a) {
                A(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (dVar.f20075b) {
                A(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(dVar.f20076c);
                int i10 = -childAt.getBottom();
                if (this.f20060m.f20078e) {
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    iRound = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i10;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.f20060m.f20077d) + i10;
                }
                A(coordinatorLayout, appBarLayout, iRound);
            }
            appBarLayout.f20041f = 0;
            this.f20060m = null;
            int iJ = android.support.v4.media.session.a.j(w(), -appBarLayout.getTotalScrollRange(), 0);
            E5.h hVar = this.f2361a;
            if (hVar == null) {
                this.f2362b = iJ;
            } else if (hVar.f2365c != iJ) {
                hVar.f2365c = iJ;
                hVar.a();
            }
            H(coordinatorLayout, appBarLayout, w(), 0, true);
            appBarLayout.e(w());
            if (AbstractC0561e0.d(coordinatorLayout) == null) {
                AbstractC0561e0.p(coordinatorLayout, new b(coordinatorLayout, this, appBarLayout));
            }
            return true;
        }

        @Override // z.AbstractC4735c
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i7, int i9, int i10) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((z.f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.r(i7, i9, View.MeasureSpec.makeMeasureSpec(0, 0), appBarLayout);
            return true;
        }

        @Override // z.AbstractC4735c
        public final /* bridge */ /* synthetic */ void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i9, int[] iArr, int i10) {
            E(coordinatorLayout, (AppBarLayout) view, view2, i9, iArr);
        }

        @Override // z.AbstractC4735c
        public final void p(CoordinatorLayout coordinatorLayout, View view, int i7, int i9, int i10, int[] iArr) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i10 < 0) {
                iArr[1] = z(coordinatorLayout, appBarLayout, y() - i10, -appBarLayout.getDownNestedScrollRange(), 0);
            }
            if (i10 == 0 && AbstractC0561e0.d(coordinatorLayout) == null) {
                AbstractC0561e0.p(coordinatorLayout, new b(coordinatorLayout, this, appBarLayout));
            }
        }

        @Override // z.AbstractC4735c
        public final void r(View view, Parcelable parcelable) {
            if (!(parcelable instanceof d)) {
                this.f20060m = null;
                return;
            }
            d dVar = (d) parcelable;
            this.f20060m = dVar;
            dVar.getSuperState();
        }

        @Override // z.AbstractC4735c
        public final Parcelable s(View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            d dVarF = F(absSavedState, (AppBarLayout) view);
            return dVarF == null ? absSavedState : dVarF;
        }

        @Override // z.AbstractC4735c
        public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i9) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z3 = (i7 & 2) != 0 && (appBarLayout.f20045l || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()));
            if (z3 && (valueAnimator = this.f20059l) != null) {
                valueAnimator.cancel();
            }
            this.f20061n = null;
            this.k = i9;
            return z3;
        }

        @Override // z.AbstractC4735c
        public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i7) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.k == 0 || i7 == 1) {
                G(coordinatorLayout, appBarLayout);
                if (appBarLayout.f20045l) {
                    appBarLayout.g(appBarLayout.h(view2));
                }
            }
            this.f20061n = new WeakReference(view2);
        }

        @Override // E5.e
        public final int y() {
            return w() + this.j;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0147  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0167  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0187  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0189  */
        @Override // E5.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int z(androidx.coordinatorlayout.widget.CoordinatorLayout r18, android.view.View r19, int r20, int r21, int r22) {
            /*
                Method dump skipped, instruction units count: 417
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.z(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int, int, int):int");
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            this.f2353f = -1;
            this.f2355h = -1;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        E5.c cVar = new E5.c(-1, -2);
        cVar.f2347a = 1;
        return cVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }
}
