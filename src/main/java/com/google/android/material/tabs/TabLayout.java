package com.google.android.material.tabs;

import I5.b;
import L.d;
import L.e;
import Lb.a;
import M.AbstractC0561e0;
import M.S;
import Yb.l;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.c;
import c6.C1072a;
import c6.C1073b;
import c6.InterfaceC1074c;
import c6.InterfaceC1075d;
import c6.f;
import c6.g;
import c6.h;
import c6.j;
import c6.k;
import com.applovin.impl.N;
import com.formal.shortsky.R;
import f6.AbstractC3470a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import k6.AbstractC3777b;
import r6.C4350b;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
@c
public class TabLayout extends HorizontalScrollView {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final e f20322V = new e(16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f20323A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f20324B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f20325C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f20326D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f20327E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f20328F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f20329G;
    public C4350b H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TimeInterpolator f20330I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public InterfaceC1074c f20331J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final ArrayList f20332K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public k f20333L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ValueAnimator f20334M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public ViewPager f20335N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public PagerAdapter f20336O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public a f20337P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public h f20338Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public C1073b f20339R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f20340S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f20341T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final d f20342U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f20344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f20345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f20346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f20349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f20351i;
    public final int j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f20352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f20353m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f20354n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f20355o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f20356p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f20357q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f20358r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f20359s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f20360t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f20361u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f20362v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f20363w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f20364x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f20365y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f20366z;

    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(AbstractC3470a.a(context, attributeSet, R.attr.tabStyle, 2131952485), attributeSet, R.attr.tabStyle);
        this.f20343a = -1;
        this.f20344b = new ArrayList();
        this.k = -1;
        this.f20356p = 0;
        this.f20360t = Integer.MAX_VALUE;
        this.f20327E = -1;
        this.f20332K = new ArrayList();
        this.f20342U = new d(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        f fVar = new f(this, context2);
        this.f20346d = fVar;
        super.addView(fVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayG = R5.k.g(context2, attributeSet, C5.a.f922E, R.attr.tabStyle, 2131952485, 24);
        ColorStateList colorStateListM = AbstractC4550a.m(getBackground());
        if (colorStateListM != null) {
            Z5.g gVar = new Z5.g();
            gVar.k(colorStateListM);
            gVar.i(context2);
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            gVar.j(S.i(this));
            setBackground(gVar);
        }
        setSelectedTabIndicator(AbstractC4550a.p(context2, typedArrayG, 5));
        setSelectedTabIndicatorColor(typedArrayG.getColor(8, 0));
        fVar.b(typedArrayG.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayG.getInt(10, 0));
        setTabIndicatorAnimationMode(typedArrayG.getInt(7, 0));
        setTabIndicatorFullWidth(typedArrayG.getBoolean(9, true));
        int dimensionPixelSize = typedArrayG.getDimensionPixelSize(16, 0);
        this.f20350h = dimensionPixelSize;
        this.f20349g = dimensionPixelSize;
        this.f20348f = dimensionPixelSize;
        this.f20347e = dimensionPixelSize;
        this.f20347e = typedArrayG.getDimensionPixelSize(19, dimensionPixelSize);
        this.f20348f = typedArrayG.getDimensionPixelSize(20, dimensionPixelSize);
        this.f20349g = typedArrayG.getDimensionPixelSize(18, dimensionPixelSize);
        this.f20350h = typedArrayG.getDimensionPixelSize(17, dimensionPixelSize);
        if (AbstractC3777b.w(context2, R.attr.isMaterial3Theme, false)) {
            this.f20351i = R.attr.textAppearanceTitleSmall;
        } else {
            this.f20351i = R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayG.getResourceId(24, 2131952120);
        this.j = resourceId;
        int[] iArr = h.a.f32497w;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f20357q = dimensionPixelSize2;
            this.f20352l = AbstractC4550a.l(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayG.hasValue(22)) {
                this.k = typedArrayG.getResourceId(22, resourceId);
            }
            int i7 = this.k;
            if (i7 != -1) {
                typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(i7, iArr);
                try {
                    typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList colorStateListL = AbstractC4550a.l(context2, typedArrayObtainStyledAttributes, 3);
                    if (colorStateListL != null) {
                        this.f20352l = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{colorStateListL.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListL.getDefaultColor()), this.f20352l.getDefaultColor()});
                    }
                } finally {
                }
            }
            if (typedArrayG.hasValue(25)) {
                this.f20352l = AbstractC4550a.l(context2, typedArrayG, 25);
            }
            if (typedArrayG.hasValue(23)) {
                this.f20352l = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayG.getColor(23, 0), this.f20352l.getDefaultColor()});
            }
            this.f20353m = AbstractC4550a.l(context2, typedArrayG, 3);
            R5.k.h(typedArrayG.getInt(4, -1), null);
            this.f20354n = AbstractC4550a.l(context2, typedArrayG, 21);
            this.f20366z = typedArrayG.getInt(6, 300);
            this.f20330I = AbstractC3777b.y(context2, R.attr.motionEasingEmphasizedInterpolator, D5.a.f1466b);
            this.f20361u = typedArrayG.getDimensionPixelSize(14, -1);
            this.f20362v = typedArrayG.getDimensionPixelSize(13, -1);
            this.f20359s = typedArrayG.getResourceId(0, 0);
            this.f20364x = typedArrayG.getDimensionPixelSize(1, 0);
            this.f20324B = typedArrayG.getInt(15, 1);
            this.f20365y = typedArrayG.getInt(2, 0);
            this.f20325C = typedArrayG.getBoolean(12, false);
            this.f20329G = typedArrayG.getBoolean(26, false);
            typedArrayG.recycle();
            Resources resources = getResources();
            this.f20358r = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.f20363w = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            b();
        } finally {
        }
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f20344b;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i7 = this.f20361u;
        if (i7 != -1) {
            return i7;
        }
        int i9 = this.f20324B;
        if (i9 == 0 || i9 == 2) {
            return this.f20363w;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f20346d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i7) {
        f fVar = this.f20346d;
        int childCount = fVar.getChildCount();
        if (i7 < childCount) {
            int i9 = 0;
            while (i9 < childCount) {
                View childAt = fVar.getChildAt(i9);
                if ((i9 != i7 || childAt.isSelected()) && (i9 == i7 || !childAt.isSelected())) {
                    childAt.setSelected(i9 == i7);
                    childAt.setActivated(i9 == i7);
                } else {
                    childAt.setSelected(i9 == i7);
                    childAt.setActivated(i9 == i7);
                    if (childAt instanceof j) {
                        ((j) childAt).f();
                    }
                }
                i9++;
            }
        }
    }

    public final void a(int i7) {
        if (i7 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (isLaidOut()) {
                f fVar = this.f20346d;
                int childCount = fVar.getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    if (fVar.getChildAt(i9).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iC = c(0.0f, i7);
                if (scrollX != iC) {
                    d();
                    this.f20334M.setIntValues(scrollX, iC);
                    this.f20334M.start();
                }
                ValueAnimator valueAnimator = fVar.f12147a;
                if (valueAnimator != null && valueAnimator.isRunning() && fVar.f12148b.f20343a != i7) {
                    fVar.f12147a.cancel();
                }
                fVar.d(i7, this.f20366z, true);
                return;
            }
        }
        h(i7, 0.0f, true, true, true);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void b() {
        int i7 = this.f20324B;
        int iMax = (i7 == 0 || i7 == 2) ? Math.max(0, this.f20364x - this.f20347e) : 0;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        f fVar = this.f20346d;
        fVar.setPaddingRelative(iMax, 0, 0, 0);
        int i9 = this.f20324B;
        if (i9 == 0) {
            int i10 = this.f20365y;
            if (i10 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i10 == 1) {
                fVar.setGravity(1);
            } else if (i10 == 2) {
            }
            fVar.setGravity(8388611);
        } else if (i9 == 1 || i9 == 2) {
            if (this.f20365y == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            fVar.setGravity(1);
        }
        j(true);
    }

    public final int c(float f5, int i7) {
        f fVar;
        View childAt;
        int i9 = this.f20324B;
        if ((i9 != 0 && i9 != 2) || (childAt = (fVar = this.f20346d).getChildAt(i7)) == null) {
            return 0;
        }
        int i10 = i7 + 1;
        View childAt2 = i10 < fVar.getChildCount() ? fVar.getChildAt(i10) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i11 = (int) ((width + width2) * 0.5f * f5);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        return getLayoutDirection() == 0 ? left + i11 : left - i11;
    }

    public final void d() {
        if (this.f20334M == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f20334M = valueAnimator;
            valueAnimator.setInterpolator(this.f20330I);
            this.f20334M.setDuration(this.f20366z);
            this.f20334M.addUpdateListener(new b(this, 3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11, types: [c6.j] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2, types: [android.view.View, c6.j] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e() {
        d dVar;
        CharSequence charSequence;
        e eVar;
        int currentItem;
        f fVar = this.f20346d;
        int childCount = fVar.getChildCount() - 1;
        while (true) {
            dVar = this.f20342U;
            charSequence = null;
            if (childCount < 0) {
                break;
            }
            j jVar = (j) fVar.getChildAt(childCount);
            fVar.removeViewAt(childCount);
            if (jVar != null) {
                jVar.setTab(null);
                jVar.setSelected(false);
                dVar.a(jVar);
            }
            requestLayout();
            childCount--;
        }
        ArrayList arrayList = this.f20344b;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            eVar = f20322V;
            if (!zHasNext) {
                break;
            }
            g gVar = (g) it.next();
            it.remove();
            gVar.f12152d = null;
            gVar.f12153e = null;
            gVar.f12154f = -1;
            gVar.f12149a = null;
            gVar.f12150b = -1;
            gVar.f12151c = null;
            eVar.a(gVar);
        }
        this.f20345c = null;
        PagerAdapter pagerAdapter = this.f20336O;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            int i7 = 0;
            while (i7 < count) {
                g gVar2 = (g) eVar.c();
                if (gVar2 == null) {
                    gVar2 = new g();
                    gVar2.f12150b = -1;
                    gVar2.f12154f = -1;
                }
                gVar2.f12152d = this;
                ?? jVar2 = dVar != null ? (j) dVar.c() : charSequence;
                if (jVar2 == 0) {
                    jVar2 = new j(this, getContext());
                }
                jVar2.setTab(gVar2);
                jVar2.setFocusable(true);
                jVar2.setMinimumWidth(getTabMinWidth());
                if (TextUtils.isEmpty(charSequence)) {
                    jVar2.setContentDescription(gVar2.f12149a);
                } else {
                    jVar2.setContentDescription(charSequence);
                }
                gVar2.f12153e = jVar2;
                int i9 = gVar2.f12154f;
                if (i9 != -1) {
                    jVar2.setId(i9);
                }
                CharSequence pageTitle = this.f20336O.getPageTitle(i7);
                if (TextUtils.isEmpty(charSequence) && !TextUtils.isEmpty(pageTitle)) {
                    gVar2.f12153e.setContentDescription(pageTitle);
                }
                gVar2.f12149a = pageTitle;
                j jVar3 = gVar2.f12153e;
                if (jVar3 != null) {
                    jVar3.d();
                }
                int size = arrayList.size();
                if (gVar2.f12152d != this) {
                    throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
                }
                gVar2.f12150b = size;
                arrayList.add(size, gVar2);
                int size2 = arrayList.size();
                int i10 = -1;
                for (int i11 = size + 1; i11 < size2; i11++) {
                    if (((g) arrayList.get(i11)).f12150b == this.f20343a) {
                        i10 = i11;
                    }
                    ((g) arrayList.get(i11)).f12150b = i11;
                }
                this.f20343a = i10;
                j jVar4 = gVar2.f12153e;
                jVar4.setSelected(false);
                jVar4.setActivated(false);
                int i12 = gVar2.f12150b;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                if (this.f20324B == 1 && this.f20365y == 0) {
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                } else {
                    layoutParams.width = -2;
                    layoutParams.weight = 0.0f;
                }
                fVar.addView(jVar4, i12, layoutParams);
                i7++;
                charSequence = null;
            }
            ViewPager viewPager = this.f20335N;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            f((currentItem < 0 || currentItem >= getTabCount()) ? null : (g) arrayList.get(currentItem), true);
        }
    }

    public final void f(g gVar, boolean z3) {
        g gVar2 = this.f20345c;
        ArrayList arrayList = this.f20332K;
        if (gVar2 == gVar) {
            if (gVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((InterfaceC1074c) arrayList.get(size)).getClass();
                }
                a(gVar.f12150b);
                return;
            }
            return;
        }
        int i7 = gVar != null ? gVar.f12150b : -1;
        if (z3) {
            if ((gVar2 == null || gVar2.f12150b == -1) && i7 != -1) {
                h(i7, 0.0f, true, true, true);
            } else {
                a(i7);
            }
            if (i7 != -1) {
                setSelectedTabView(i7);
            }
        }
        this.f20345c = gVar;
        if (gVar2 != null && gVar2.f12152d != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((InterfaceC1074c) arrayList.get(size2)).getClass();
            }
        }
        if (gVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                k kVar = (k) ((InterfaceC1074c) arrayList.get(size3));
                kVar.getClass();
                kVar.f12170a.setCurrentItem(gVar.f12150b);
            }
        }
    }

    public final void g(PagerAdapter pagerAdapter, boolean z3) {
        a aVar;
        PagerAdapter pagerAdapter2 = this.f20336O;
        if (pagerAdapter2 != null && (aVar = this.f20337P) != null) {
            pagerAdapter2.unregisterDataSetObserver(aVar);
        }
        this.f20336O = pagerAdapter;
        if (z3 && pagerAdapter != null) {
            if (this.f20337P == null) {
                this.f20337P = new a(this, 1);
            }
            pagerAdapter.registerDataSetObserver(this.f20337P);
        }
        e();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        g gVar = this.f20345c;
        if (gVar != null) {
            return gVar.f12150b;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f20344b.size();
    }

    public int getTabGravity() {
        return this.f20365y;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.f20353m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f20328F;
    }

    public int getTabIndicatorGravity() {
        return this.f20323A;
    }

    public int getTabMaxWidth() {
        return this.f20360t;
    }

    public int getTabMode() {
        return this.f20324B;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.f20354n;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f20355o;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f20352l;
    }

    public final void h(int i7, float f5, boolean z3, boolean z7, boolean z10) {
        float f10 = i7 + f5;
        int iRound = Math.round(f10);
        if (iRound >= 0) {
            f fVar = this.f20346d;
            if (iRound >= fVar.getChildCount()) {
                return;
            }
            if (z7) {
                fVar.f12148b.f20343a = Math.round(f10);
                ValueAnimator valueAnimator = fVar.f12147a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    fVar.f12147a.cancel();
                }
                fVar.c(fVar.getChildAt(i7), fVar.getChildAt(i7 + 1), f5);
            }
            ValueAnimator valueAnimator2 = this.f20334M;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f20334M.cancel();
            }
            int iC = c(f5, i7);
            int scrollX = getScrollX();
            boolean z11 = (i7 < getSelectedTabPosition() && iC >= scrollX) || (i7 > getSelectedTabPosition() && iC <= scrollX) || i7 == getSelectedTabPosition();
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (getLayoutDirection() == 1) {
                z11 = (i7 < getSelectedTabPosition() && iC <= scrollX) || (i7 > getSelectedTabPosition() && iC >= scrollX) || i7 == getSelectedTabPosition();
            }
            if (z11 || this.f20341T == 1 || z10) {
                if (i7 < 0) {
                    iC = 0;
                }
                scrollTo(iC, 0);
            }
            if (z3) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void i(ViewPager viewPager, boolean z3) {
        ViewPager viewPager2 = this.f20335N;
        if (viewPager2 != null) {
            h hVar = this.f20338Q;
            if (hVar != null) {
                viewPager2.removeOnPageChangeListener(hVar);
            }
            C1073b c1073b = this.f20339R;
            if (c1073b != null) {
                this.f20335N.removeOnAdapterChangeListener(c1073b);
            }
        }
        k kVar = this.f20333L;
        ArrayList arrayList = this.f20332K;
        if (kVar != null) {
            arrayList.remove(kVar);
            this.f20333L = null;
        }
        if (viewPager != null) {
            this.f20335N = viewPager;
            if (this.f20338Q == null) {
                this.f20338Q = new h(this);
            }
            h hVar2 = this.f20338Q;
            hVar2.f12157c = 0;
            hVar2.f12156b = 0;
            viewPager.addOnPageChangeListener(hVar2);
            k kVar2 = new k(viewPager);
            this.f20333L = kVar2;
            if (!arrayList.contains(kVar2)) {
                arrayList.add(kVar2);
            }
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                g(adapter, true);
            }
            if (this.f20339R == null) {
                this.f20339R = new C1073b(this);
            }
            C1073b c1073b2 = this.f20339R;
            c1073b2.f12141a = true;
            viewPager.addOnAdapterChangeListener(c1073b2);
            h(viewPager.getCurrentItem(), 0.0f, true, true, true);
        } else {
            this.f20335N = null;
            g(null, false);
        }
        this.f20340S = z3;
    }

    public final void j(boolean z3) {
        int i7 = 0;
        while (true) {
            f fVar = this.f20346d;
            if (i7 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i7);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.f20324B == 1 && this.f20365y == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z3) {
                childAt.requestLayout();
            }
            i7++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof Z5.g) {
            l.a0(this, (Z5.g) background);
        }
        if (this.f20335N == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                i((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f20340S) {
            setupWithViewPager(null);
            this.f20340S = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        j jVar;
        Drawable drawable;
        int i7 = 0;
        while (true) {
            f fVar = this.f20346d;
            if (i7 >= fVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = fVar.getChildAt(i7);
            if ((childAt instanceof j) && (drawable = (jVar = (j) childAt).f12169i) != null) {
                drawable.setBounds(jVar.getLeft(), jVar.getTop(), jVar.getRight(), jVar.getBottom());
                jVar.f12169i.draw(canvas);
            }
            i7++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = R5.k.d(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r8 = r8 + r0
            int r0 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r3)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.f20362v
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = R5.k.d(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.f20360t = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto La9
            android.view.View r7 = r6.getChildAt(r3)
            int r0 = r6.f20324B
            if (r0 == 0) goto L81
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L81
            goto La9
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto La9
            goto L8b
        L81:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto La9
        L8b:
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r1 = r1 + r0
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            int r0 = r0.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r1, r0)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            r7.measure(r0, r8)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        Drawable background = getBackground();
        if (background instanceof Z5.g) {
            ((Z5.g) background).j(f5);
        }
    }

    public void setInlineLabel(boolean z3) {
        if (this.f20325C == z3) {
            return;
        }
        this.f20325C = z3;
        int i7 = 0;
        while (true) {
            f fVar = this.f20346d;
            if (i7 >= fVar.getChildCount()) {
                b();
                return;
            }
            View childAt = fVar.getChildAt(i7);
            if (childAt instanceof j) {
                j jVar = (j) childAt;
                jVar.setOrientation(!jVar.k.f20325C ? 1 : 0);
                TextView textView = jVar.f12167g;
                if (textView == null && jVar.f12168h == null) {
                    jVar.g(jVar.f12162b, jVar.f12163c, true);
                } else {
                    jVar.g(textView, jVar.f12168h, false);
                }
            }
            i7++;
        }
    }

    public void setInlineLabelResource(int i7) {
        setInlineLabel(getResources().getBoolean(i7));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable InterfaceC1075d interfaceC1075d) {
        setOnTabSelectedListener((InterfaceC1074c) interfaceC1075d);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        d();
        this.f20334M.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.f20355o = drawableMutate;
        int i7 = this.f20356p;
        if (i7 != 0) {
            F.a.g(drawableMutate, i7);
        } else {
            F.a.h(drawableMutate, null);
        }
        int intrinsicHeight = this.f20327E;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f20355o.getIntrinsicHeight();
        }
        this.f20346d.b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i7) {
        this.f20356p = i7;
        Drawable drawable = this.f20355o;
        if (i7 != 0) {
            F.a.g(drawable, i7);
        } else {
            F.a.h(drawable, null);
        }
        j(false);
    }

    public void setSelectedTabIndicatorGravity(int i7) {
        if (this.f20323A != i7) {
            this.f20323A = i7;
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            this.f20346d.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i7) {
        this.f20327E = i7;
        this.f20346d.b(i7);
    }

    public void setTabGravity(int i7) {
        if (this.f20365y != i7) {
            this.f20365y = i7;
            b();
        }
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f20353m != colorStateList) {
            this.f20353m = colorStateList;
            ArrayList arrayList = this.f20344b;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                j jVar = ((g) arrayList.get(i7)).f12153e;
                if (jVar != null) {
                    jVar.d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i7) {
        setTabIconTint(C.h.getColorStateList(getContext(), i7));
    }

    public void setTabIndicatorAnimationMode(int i7) {
        this.f20328F = i7;
        if (i7 == 0) {
            this.H = new C4350b();
        } else if (i7 == 1) {
            this.H = new C1072a(0);
        } else {
            if (i7 != 2) {
                throw new IllegalArgumentException(N.i(i7, " is not a valid TabIndicatorAnimationMode"));
            }
            this.H = new C1072a(1);
        }
    }

    public void setTabIndicatorFullWidth(boolean z3) {
        this.f20326D = z3;
        int i7 = f.f12146c;
        f fVar = this.f20346d;
        fVar.a(fVar.f12148b.getSelectedTabPosition());
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        fVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i7) {
        if (i7 != this.f20324B) {
            this.f20324B = i7;
            b();
        }
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f20354n == colorStateList) {
            return;
        }
        this.f20354n = colorStateList;
        int i7 = 0;
        while (true) {
            f fVar = this.f20346d;
            if (i7 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i7);
            if (childAt instanceof j) {
                Context context = getContext();
                int i9 = j.f12160l;
                ((j) childAt).e(context);
            }
            i7++;
        }
    }

    public void setTabRippleColorResource(int i7) {
        setTabRippleColor(C.h.getColorStateList(getContext(), i7));
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f20352l != colorStateList) {
            this.f20352l = colorStateList;
            ArrayList arrayList = this.f20344b;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                j jVar = ((g) arrayList.get(i7)).f12153e;
                if (jVar != null) {
                    jVar.d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter pagerAdapter) {
        g(pagerAdapter, false);
    }

    public void setUnboundedRipple(boolean z3) {
        if (this.f20329G == z3) {
            return;
        }
        this.f20329G = z3;
        int i7 = 0;
        while (true) {
            f fVar = this.f20346d;
            if (i7 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i7);
            if (childAt instanceof j) {
                Context context = getContext();
                int i9 = j.f12160l;
                ((j) childAt).e(context);
            }
            i7++;
        }
    }

    public void setUnboundedRippleResource(int i7) {
        setUnboundedRipple(getResources().getBoolean(i7));
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        i(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i7) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable InterfaceC1074c interfaceC1074c) {
        InterfaceC1074c interfaceC1074c2 = this.f20331J;
        ArrayList arrayList = this.f20332K;
        if (interfaceC1074c2 != null) {
            arrayList.remove(interfaceC1074c2);
        }
        this.f20331J = interfaceC1074c;
        if (interfaceC1074c == null || arrayList.contains(interfaceC1074c)) {
            return;
        }
        arrayList.add(interfaceC1074c);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public void setSelectedTabIndicator(int i7) {
        if (i7 != 0) {
            setSelectedTabIndicator(AbstractC4550a.o(getContext(), i7));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
