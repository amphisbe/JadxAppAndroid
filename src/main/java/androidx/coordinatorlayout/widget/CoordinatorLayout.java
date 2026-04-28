package androidx.coordinatorlayout.widget;

import F.b;
import L.e;
import M.AbstractC0561e0;
import M.C0591y;
import M.InterfaceC0588v;
import M.InterfaceC0589w;
import M.L0;
import M.P;
import M.S;
import R5.l;
import U2.d;
import Y1.h;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.formal.shortsky.R;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import r.k;
import y.AbstractC4637a;
import z.AbstractC4735c;
import z.C4733a;
import z.InterfaceC4734b;
import z.f;
import z.g;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC0588v, InterfaceC0589w {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f9655t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Class[] f9656u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final ThreadLocal f9657v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final l f9658w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final e f9659x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f9661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f9662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f9663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f9664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f9665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f9668i;
    public View j;
    public View k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f9669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9670m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public L0 f9671n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9672o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f9673p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f9674q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C4733a f9675r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0591y f9676s;

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f9655t = r02 != null ? r02.getName() : null;
        f9658w = new l(8);
        f9656u = new Class[]{Context.class, AttributeSet.class};
        f9657v = new ThreadLocal();
        f9659x = new e(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f9660a = new ArrayList();
        this.f9661b = new h(28);
        this.f9662c = new ArrayList();
        this.f9663d = new ArrayList();
        this.f9664e = new int[2];
        this.f9665f = new int[2];
        this.f9676s = new C0591y();
        int[] iArr = AbstractC4637a.f38904a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f9668i = intArray;
            float f5 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i7 = 0; i7 < length; i7++) {
                this.f9668i[i7] = (int) (r2[i7] * f5);
            }
        }
        this.f9673p = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        x();
        super.setOnHierarchyChangeListener(new z.e(this));
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect g() {
        Rect rect = (Rect) f9659x.c();
        return rect == null ? new Rect() : rect;
    }

    public static void l(int i7, Rect rect, Rect rect2, f fVar, int i9, int i10) {
        int i11 = fVar.f39832c;
        if (i11 == 0) {
            i11 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i11, i7);
        int i12 = fVar.f39833d;
        if ((i12 & 7) == 0) {
            i12 |= 8388611;
        }
        if ((i12 & 112) == 0) {
            i12 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i12, i7);
        int i13 = absoluteGravity & 7;
        int i14 = absoluteGravity & 112;
        int i15 = absoluteGravity2 & 7;
        int i16 = absoluteGravity2 & 112;
        int iWidth = i15 != 1 ? i15 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i16 != 16 ? i16 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i13 == 1) {
            iWidth -= i9 / 2;
        } else if (i13 != 5) {
            iWidth -= i9;
        }
        if (i14 == 16) {
            iHeight -= i10 / 2;
        } else if (i14 != 80) {
            iHeight -= i10;
        }
        rect2.set(iWidth, iHeight, i9 + iWidth, i10 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f n(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f39831b) {
            if (view instanceof InterfaceC4734b) {
                AbstractC4735c behavior = ((InterfaceC4734b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.b(behavior);
                fVar.f39831b = true;
            } else {
                z.d dVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    dVar = (z.d) superclass.getAnnotation(z.d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        fVar.b((AbstractC4735c) dVar.value().getDeclaredConstructor(null).newInstance(null));
                    } catch (Exception e2) {
                        Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e2);
                    }
                }
                fVar.f39831b = true;
            }
        }
        return fVar;
    }

    public static void v(int i7, View view) {
        f fVar = (f) view.getLayoutParams();
        int i9 = fVar.f39838i;
        if (i9 != i7) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            view.offsetLeftAndRight(i7 - i9);
            fVar.f39838i = i7;
        }
    }

    public static void w(int i7, View view) {
        f fVar = (f) view.getLayoutParams();
        int i9 = fVar.j;
        if (i9 != i7) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            view.offsetTopAndBottom(i7 - i9);
            fVar.j = i7;
        }
    }

    @Override // M.InterfaceC0588v
    public final void a(int i7, View view) {
        C0591y c0591y = this.f9676s;
        if (i7 == 1) {
            c0591y.f5578b = 0;
        } else {
            c0591y.f5577a = 0;
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i7)) {
                AbstractC4735c abstractC4735c = fVar.f39830a;
                if (abstractC4735c != null) {
                    abstractC4735c.u(this, childAt, view, i7);
                }
                if (i7 == 0) {
                    fVar.f39840m = false;
                } else if (i7 == 1) {
                    fVar.f39841n = false;
                }
                fVar.f39842o = false;
            }
        }
        this.k = null;
    }

    @Override // M.InterfaceC0588v
    public final void b(View view, View view2, int i7, int i9) {
        C0591y c0591y = this.f9676s;
        if (i9 == 1) {
            c0591y.f5578b = i7;
        } else {
            c0591y.f5577a = i7;
        }
        this.k = view2;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ((f) getChildAt(i10).getLayoutParams()).getClass();
        }
    }

    @Override // M.InterfaceC0588v
    public final void c(View view, int i7, int i9, int[] iArr, int i10) {
        AbstractC4735c abstractC4735c;
        int childCount = getChildCount();
        boolean z3 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i10) && (abstractC4735c = fVar.f39830a) != null) {
                    int[] iArr2 = this.f9664e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC4735c.o(this, childAt, view, i7, i9, iArr2, i10);
                    iMax = i7 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i9 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z3 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z3) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // M.InterfaceC0589w
    public final void d(View view, int i7, int i9, int i10, int i11, int i12, int[] iArr) {
        AbstractC4735c abstractC4735c;
        int childCount = getChildCount();
        boolean z3 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i12) && (abstractC4735c = fVar.f39830a) != null) {
                    int[] iArr2 = this.f9664e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC4735c.p(this, childAt, i9, i10, i11, iArr2);
                    iMax = i10 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i11 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z3 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z3) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        AbstractC4735c abstractC4735c = ((f) view.getLayoutParams()).f39830a;
        if (abstractC4735c != null) {
            abstractC4735c.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f9673p;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // M.InterfaceC0588v
    public final void e(View view, int i7, int i9, int i10, int i11, int i12) {
        d(view, i7, i9, i10, i11, 0, this.f9665f);
    }

    @Override // M.InterfaceC0588v
    public final boolean f(View view, View view2, int i7, int i9) {
        int childCount = getChildCount();
        boolean z3 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                AbstractC4735c abstractC4735c = fVar.f39830a;
                if (abstractC4735c != null) {
                    boolean zT = abstractC4735c.t(this, childAt, view, i7, i9);
                    z3 |= zT;
                    if (i9 == 0) {
                        fVar.f39840m = zT;
                    } else if (i9 == 1) {
                        fVar.f39841n = zT;
                    }
                } else if (i9 == 0) {
                    fVar.f39840m = false;
                } else if (i9 == 1) {
                    fVar.f39841n = false;
                }
            }
        }
        return z3;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        t();
        return Collections.unmodifiableList(this.f9660a);
    }

    public final L0 getLastWindowInsets() {
        return this.f9671n;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0591y c0591y = this.f9676s;
        return c0591y.f5578b | c0591y.f5577a;
    }

    public Drawable getStatusBarBackground() {
        return this.f9673p;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(f fVar, Rect rect, int i7, int i9) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i7) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i9) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i7 + iMax, i9 + iMax2);
    }

    public final void i(View view, Rect rect, boolean z3) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z3) {
            k(rect, view);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList j(View view) {
        k kVar = (k) this.f9661b.f8619c;
        int i7 = kVar.f36573c;
        ArrayList arrayList = null;
        for (int i9 = 0; i9 < i7; i9++) {
            ArrayList arrayList2 = (ArrayList) kVar.m(i9);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(kVar.i(i9));
            }
        }
        ArrayList arrayList3 = this.f9663d;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void k(Rect rect, View view) {
        ThreadLocal threadLocal = z.h.f39845a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = z.h.f39845a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        z.h.a(this, view, matrix);
        ThreadLocal threadLocal3 = z.h.f39846b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int m(int i7) {
        int[] iArr = this.f9668i;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i7);
            return 0;
        }
        if (i7 >= 0 && i7 < iArr.length) {
            return iArr[i7];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i7 + " out of range for " + this);
        return 0;
    }

    public final boolean o(View view, int i7, int i9) {
        e eVar = f9659x;
        Rect rectG = g();
        k(rectG, view);
        try {
            return rectG.contains(i7, i9);
        } finally {
            rectG.setEmpty();
            eVar.a(rectG);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u(false);
        if (this.f9670m) {
            if (this.f9669l == null) {
                this.f9669l = new d(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f9669l);
        }
        if (this.f9671n == null) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (getFitsSystemWindows()) {
                P.c(this);
            }
        }
        this.f9667h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u(false);
        if (this.f9670m && this.f9669l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f9669l);
        }
        View view = this.k;
        if (view != null) {
            a(0, view);
        }
        this.f9667h = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f9672o || this.f9673p == null) {
            return;
        }
        L0 l0 = this.f9671n;
        int iD = l0 != null ? l0.d() : 0;
        if (iD > 0) {
            this.f9673p.setBounds(0, 0, getWidth(), iD);
            this.f9673p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            u(true);
        }
        boolean zS = s(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            u(true);
        }
        return zS;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        AbstractC4735c abstractC4735c;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f9660a;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) arrayList.get(i12);
            if (view.getVisibility() != 8 && ((abstractC4735c = ((f) view.getLayoutParams()).f39830a) == null || !abstractC4735c.l(this, view, layoutDirection))) {
                q(layoutDirection, view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0189  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 515
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f5, float f10, boolean z3) {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    AbstractC4735c abstractC4735c = fVar.f39830a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f5, float f10) {
        AbstractC4735c abstractC4735c;
        int childCount = getChildCount();
        boolean zN = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (abstractC4735c = fVar.f39830a) != null) {
                    zN |= abstractC4735c.n(view);
                }
            }
        }
        return zN;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i7, int i9, int[] iArr) {
        c(view, i7, i9, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i7, int i9, int i10, int i11) {
        e(view, i7, i9, i10, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i7) {
        b(view, view2, i7, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        SparseArray sparseArray = gVar.f39844a;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            int id = childAt.getId();
            AbstractC4735c abstractC4735c = n(childAt).f39830a;
            if (id != -1 && abstractC4735c != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                abstractC4735c.r(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableS;
        g gVar = new g(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            int id = childAt.getId();
            AbstractC4735c abstractC4735c = ((f) childAt.getLayoutParams()).f39830a;
            if (id != -1 && abstractC4735c != null && (parcelableS = abstractC4735c.s(childAt)) != null) {
                sparseArray.append(id, parcelableS);
            }
        }
        gVar.f39844a = sparseArray;
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i7) {
        return f(view, view2, i7, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        a(0, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.j
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.s(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = r5
            goto L2a
        L17:
            r3 = r5
        L18:
            android.view.View r6 = r0.j
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            z.f r6 = (z.f) r6
            z.c r6 = r6.f39830a
            if (r6 == 0) goto L15
            android.view.View r7 = r0.j
            boolean r6 = r6.v(r0, r7, r1)
        L2a:
            android.view.View r7 = r0.j
            r8 = 0
            if (r7 != 0) goto L35
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L48
        L35:
            if (r3 == 0) goto L48
            long r11 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L48:
            if (r8 == 0) goto L4d
            r8.recycle()
        L4d:
            if (r2 == r4) goto L52
            r1 = 3
            if (r2 != r1) goto L55
        L52:
            r0.u(r5)
        L55:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0044 A[EDGE_INSN: B:146:0x0044->B:10:0x0044 BREAK  A[LOOP:2: B:122:0x02d4->B:139:0x030d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(int r26) {
        /*
            Method dump skipped, instruction units count: 824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.p(int):void");
    }

    public final void q(int i7, View view) {
        Rect rectG;
        Rect rectG2;
        f fVar = (f) view.getLayoutParams();
        View view2 = fVar.k;
        if (view2 == null && fVar.f39835f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        e eVar = f9659x;
        if (view2 != null) {
            rectG = g();
            rectG2 = g();
            try {
                k(rectG, view2);
                f fVar2 = (f) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                l(i7, rectG, rectG2, fVar2, measuredWidth, measuredHeight);
                h(fVar2, rectG2, measuredWidth, measuredHeight);
                view.layout(rectG2.left, rectG2.top, rectG2.right, rectG2.bottom);
                return;
            } finally {
                rectG.setEmpty();
                eVar.a(rectG);
                rectG2.setEmpty();
                eVar.a(rectG2);
            }
        }
        int i9 = fVar.f39834e;
        if (i9 < 0) {
            f fVar3 = (f) view.getLayoutParams();
            rectG = g();
            rectG.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin);
            if (this.f9671n != null) {
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectG.left = this.f9671n.b() + rectG.left;
                    rectG.top = this.f9671n.d() + rectG.top;
                    rectG.right -= this.f9671n.c();
                    rectG.bottom -= this.f9671n.a();
                }
            }
            rectG2 = g();
            int i10 = fVar3.f39832c;
            if ((i10 & 7) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            Gravity.apply(i10, view.getMeasuredWidth(), view.getMeasuredHeight(), rectG, rectG2, i7);
            view.layout(rectG2.left, rectG2.top, rectG2.right, rectG2.bottom);
            return;
        }
        f fVar4 = (f) view.getLayoutParams();
        int i11 = fVar4.f39832c;
        if (i11 == 0) {
            i11 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i11, i7);
        int i12 = absoluteGravity & 7;
        int i13 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i7 == 1) {
            i9 = width - i9;
        }
        int iM = m(i9) - measuredWidth2;
        if (i12 == 1) {
            iM += measuredWidth2 / 2;
        } else if (i12 == 5) {
            iM += measuredWidth2;
        }
        int i14 = i13 != 16 ? i13 != 80 ? 0 : measuredHeight2 : measuredHeight2 / 2;
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, Math.min(iM, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, Math.min(i14, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    public final void r(int i7, int i9, int i10, View view) {
        measureChildWithMargins(view, i7, i9, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        AbstractC4735c abstractC4735c = ((f) view.getLayoutParams()).f39830a;
        if (abstractC4735c == null || !abstractC4735c.q(this, view, rect, z3)) {
            return super.requestChildRectangleOnScreen(view, rect, z3);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        super.requestDisallowInterceptTouchEvent(z3);
        if (!z3 || this.f9666g) {
            return;
        }
        u(false);
        this.f9666g = true;
    }

    public final boolean s(MotionEvent motionEvent, int i7) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f9662c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i9 = childCount - 1; i9 >= 0; i9--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i9) : i9));
        }
        l lVar = f9658w;
        if (lVar != null) {
            Collections.sort(arrayList, lVar);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zK = false;
        for (int i10 = 0; i10 < size; i10++) {
            View view = (View) arrayList.get(i10);
            AbstractC4735c abstractC4735c = ((f) view.getLayoutParams()).f39830a;
            if (zK && actionMasked != 0) {
                if (abstractC4735c != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i7 == 0) {
                        abstractC4735c.k(this, view, motionEventObtain);
                    } else if (i7 == 1) {
                        abstractC4735c.v(this, view, motionEventObtain);
                    }
                }
            } else if (!zK && abstractC4735c != null) {
                if (i7 == 0) {
                    zK = abstractC4735c.k(this, view, motionEvent);
                } else if (i7 == 1) {
                    zK = abstractC4735c.v(this, view, motionEvent);
                }
                if (zK) {
                    this.j = view;
                }
            }
        }
        arrayList.clear();
        return zK;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z3) {
        super.setFitsSystemWindows(z3);
        x();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f9674q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f9673p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f9673p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f9673p.setState(getDrawableState());
                }
                Drawable drawable3 = this.f9673p;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                b.b(drawable3, getLayoutDirection());
                this.f9673p.setVisible(getVisibility() == 0, false);
                this.f9673p.setCallback(this);
            }
            WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i7) {
        setStatusBarBackground(new ColorDrawable(i7));
    }

    public void setStatusBarBackgroundResource(int i7) {
        setStatusBarBackground(i7 != 0 ? C.h.getDrawable(getContext(), i7) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z3 = i7 == 0;
        Drawable drawable = this.f9673p;
        if (drawable == null || drawable.isVisible() == z3) {
            return;
        }
        this.f9673p.setVisible(z3, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t() {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.t():void");
    }

    public final void u(boolean z3) {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            AbstractC4735c abstractC4735c = ((f) childAt.getLayoutParams()).f39830a;
            if (abstractC4735c != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z3) {
                    abstractC4735c.k(this, childAt, motionEventObtain);
                } else {
                    abstractC4735c.v(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            ((f) getChildAt(i9).getLayoutParams()).getClass();
        }
        this.j = null;
        this.f9666g = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f9673p;
    }

    public final void x() {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (!getFitsSystemWindows()) {
            S.u(this, null);
            return;
        }
        if (this.f9675r == null) {
            this.f9675r = new C4733a(this);
        }
        S.u(this, this.f9675r);
        setSystemUiVisibility(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }
}
