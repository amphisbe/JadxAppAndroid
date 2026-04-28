package K8;

import C1.p;
import F0.C0455b;
import M.AbstractC0561e0;
import M.C0587u;
import M.C0591y;
import M.InterfaceC0590x;
import M.S;
import W9.l;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.Scroller;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.drake.brv.PageRefreshLayout;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h extends ViewGroup implements L8.d, InterfaceC0590x {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static O8.a f4769L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public static O8.b f4770M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public static final ViewGroup.MarginLayoutParams f4771N0 = new ViewGroup.MarginLayoutParams(-1, -1);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int[] f4772A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public M8.b f4773A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f4774B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public M8.b f4775B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f4776C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public long f4777C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f4778D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f4779D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f4780E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f4781E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f4782F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f4783F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f4784G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public boolean f4785G0;
    public boolean H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public boolean f4786H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final boolean f4787I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public MotionEvent f4788I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final boolean f4789J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public Runnable f4790J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final boolean f4791K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public ValueAnimator f4792K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f4793L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f4794M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f4795N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final boolean f4796O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f4797P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f4798Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final boolean f4799R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final boolean f4800S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f4801T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f4802U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f4803V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f4804W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4805a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f4806a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4807b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public PageRefreshLayout f4808b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4809c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public PageRefreshLayout f4810c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4811d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public C0455b f4812d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4813e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f4814e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4815f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f4816f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4817g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int[] f4818g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4819h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final C0587u f4820h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4821i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final C0591y f4822i0;
    public float j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f4823j0;
    public float k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public M8.a f4824k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f4825l;
    public int l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public char f4826m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public M8.a f4827m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4828n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final int f4829n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4830o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int f4831o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4832p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final float f4833p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4834q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final float f4835q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4836r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final float f4837r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4838s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final float f4839s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4840t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final float f4841t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4842u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public L8.c f4843u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4844v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public L8.b f4845v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4846w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public R8.a f4847w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Scroller f4848x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public Paint f4849x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final VelocityTracker f4850y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final Handler f4851y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Q8.b f4852z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final V6.c f4853z0;

    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4813e = 300;
        this.f4815f = 300;
        this.f4825l = 0.5f;
        this.f4826m = 'n';
        this.f4834q = -1;
        this.f4836r = -1;
        this.f4838s = -1;
        this.f4840t = -1;
        this.f4774B = true;
        this.f4776C = false;
        this.f4778D = true;
        this.f4780E = true;
        this.f4782F = true;
        this.f4784G = true;
        this.H = false;
        this.f4787I = true;
        this.f4789J = true;
        this.f4791K = false;
        this.f4793L = true;
        this.f4794M = false;
        this.f4795N = true;
        this.f4796O = true;
        this.f4797P = true;
        this.f4798Q = true;
        this.f4799R = false;
        this.f4800S = false;
        this.f4801T = false;
        this.f4802U = false;
        this.f4803V = false;
        this.f4804W = false;
        this.f4806a0 = false;
        this.f4818g0 = new int[2];
        C0587u c0587u = new C0587u(this);
        this.f4820h0 = c0587u;
        this.f4822i0 = new C0591y();
        M8.a aVar = M8.a.f5777c;
        this.f4824k0 = aVar;
        this.f4827m0 = aVar;
        this.f4833p0 = 2.5f;
        this.f4835q0 = 2.5f;
        this.f4837r0 = 1.0f;
        this.f4839s0 = 1.0f;
        this.f4841t0 = 0.16666667f;
        this.f4853z0 = new V6.c(this, 14);
        M8.b bVar = M8.b.None;
        this.f4773A0 = bVar;
        this.f4775B0 = bVar;
        this.f4777C0 = 0L;
        this.f4779D0 = 0;
        this.f4781E0 = 0;
        this.f4785G0 = false;
        this.f4786H0 = false;
        this.f4788I0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f4851y0 = new Handler(Looper.getMainLooper());
        this.f4848x = new Scroller(context);
        this.f4850y = VelocityTracker.obtain();
        this.f4817g = context.getResources().getDisplayMetrics().heightPixels;
        this.f4852z = new Q8.b();
        this.f4805a = viewConfiguration.getScaledTouchSlop();
        this.f4842u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4844v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.l0 = Q8.b.c(60.0f);
        this.f4823j0 = Q8.b.c(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, N8.a.f5965a);
        if (!typedArrayObtainStyledAttributes.hasValue(1)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(0)) {
            super.setClipChildren(false);
        }
        this.f4825l = typedArrayObtainStyledAttributes.getFloat(5, 0.5f);
        this.f4833p0 = typedArrayObtainStyledAttributes.getFloat(32, 2.5f);
        this.f4835q0 = typedArrayObtainStyledAttributes.getFloat(27, 2.5f);
        this.f4837r0 = typedArrayObtainStyledAttributes.getFloat(34, 1.0f);
        this.f4839s0 = typedArrayObtainStyledAttributes.getFloat(29, 1.0f);
        this.f4774B = typedArrayObtainStyledAttributes.getBoolean(20, this.f4774B);
        this.f4815f = typedArrayObtainStyledAttributes.getInt(36, 300);
        this.f4776C = typedArrayObtainStyledAttributes.getBoolean(13, this.f4776C);
        this.f4823j0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(30, this.f4823j0);
        this.l0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(25, this.l0);
        this.f4829n0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(31, this.f4829n0);
        this.f4831o0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(26, this.f4831o0);
        this.f4799R = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f4800S = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.f4782F = typedArrayObtainStyledAttributes.getBoolean(12, this.f4782F);
        this.f4784G = typedArrayObtainStyledAttributes.getBoolean(11, this.f4784G);
        this.f4787I = typedArrayObtainStyledAttributes.getBoolean(18, true);
        this.f4793L = typedArrayObtainStyledAttributes.getBoolean(6, this.f4793L);
        this.f4789J = typedArrayObtainStyledAttributes.getBoolean(16, true);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.f4794M = z3;
        this.f4795N = typedArrayObtainStyledAttributes.getBoolean(21, this.f4795N);
        this.f4796O = typedArrayObtainStyledAttributes.getBoolean(22, true);
        this.f4797P = typedArrayObtainStyledAttributes.getBoolean(14, this.f4797P);
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(9, this.H);
        this.H = z7;
        this.H = typedArrayObtainStyledAttributes.getBoolean(10, z7);
        this.f4778D = typedArrayObtainStyledAttributes.getBoolean(8, true);
        this.f4780E = typedArrayObtainStyledAttributes.getBoolean(7, true);
        this.f4791K = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.f4834q = typedArrayObtainStyledAttributes.getResourceId(24, -1);
        this.f4836r = typedArrayObtainStyledAttributes.getResourceId(23, -1);
        this.f4838s = typedArrayObtainStyledAttributes.getResourceId(33, -1);
        this.f4840t = typedArrayObtainStyledAttributes.getResourceId(28, -1);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(15, this.f4798Q);
        this.f4798Q = z10;
        c0587u.g(z10);
        this.f4803V = this.f4803V || typedArrayObtainStyledAttributes.hasValue(13);
        this.f4804W = this.f4804W || typedArrayObtainStyledAttributes.hasValue(12);
        this.f4806a0 = this.f4806a0 || typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(30);
        M8.a aVar2 = M8.a.f5780f;
        this.f4824k0 = zHasValue ? aVar2 : this.f4824k0;
        this.f4827m0 = typedArrayObtainStyledAttributes.hasValue(25) ? aVar2 : this.f4827m0;
        int color = typedArrayObtainStyledAttributes.getColor(2, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(35, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f4772A = new int[]{color2, color};
            } else {
                this.f4772A = new int[]{color2};
            }
        } else if (color != 0) {
            this.f4772A = new int[]{0, color};
        }
        if (z3 && !this.f4803V && !this.f4776C) {
            this.f4776C = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void setDefaultRefreshFooterCreator(@NonNull O8.a aVar) {
        f4769L0 = aVar;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull O8.b bVar) {
        f4770M0 = bVar;
    }

    public static void setDefaultRefreshInitializer(@NonNull O8.c cVar) {
    }

    @Override // android.view.View
    public final void computeScroll() {
        M8.b bVar;
        Scroller scroller = this.f4848x;
        scroller.getCurrY();
        if (scroller.computeScrollOffset()) {
            int finalY = scroller.getFinalY();
            boolean z3 = this.f4791K;
            if ((finalY >= 0 || !((this.f4774B || z3) && this.f4847w0.b())) && (finalY <= 0 || !((this.f4776C || z3) && this.f4847w0.a()))) {
                this.f4786H0 = true;
                invalidate();
                return;
            }
            if (this.f4786H0) {
                float currVelocity = finalY > 0 ? -scroller.getCurrVelocity() : scroller.getCurrVelocity();
                if (this.f4792K0 == null) {
                    if (currVelocity > 0.0f && ((bVar = this.f4773A0) == M8.b.Refreshing || bVar == M8.b.TwoLevel)) {
                        this.f4790J0 = new e(this, currVelocity, this.f4823j0);
                    } else if (currVelocity < 0.0f && (this.f4773A0 == M8.b.Loading || ((this.H && this.f4801T && this.f4802U && s(this.f4776C)) || (this.f4793L && !this.f4801T && s(this.f4776C) && this.f4773A0 != M8.b.Refreshing)))) {
                        this.f4790J0 = new e(this, currVelocity, -this.l0);
                    } else if (this.f4807b == 0 && this.f4789J) {
                        this.f4790J0 = new e(this, currVelocity, 0);
                    }
                }
            }
            scroller.forceFinished(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x027a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instruction units count: 871
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: K8.h.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        R8.a aVar = this.f4847w0;
        View view2 = aVar != null ? aVar.f7067a : null;
        Object obj = this.f4843u0;
        M8.c cVar = M8.c.f5809e;
        M8.c cVar2 = M8.c.f5808d;
        boolean z3 = this.f4787I;
        if (obj != null && ((P8.a) obj).getView() == view) {
            if (!s(this.f4774B) || (!z3 && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getPaddingTop() + view2.getTop() + this.f4807b, view.getTop());
                int i7 = this.f4779D0;
                if (i7 != 0 && (paint2 = this.f4849x0) != null) {
                    paint2.setColor(i7);
                    if (((P8.a) this.f4843u0).getSpinnerStyle().f5815c) {
                        iMax = view.getBottom();
                    } else if (((P8.a) this.f4843u0).getSpinnerStyle() == cVar2) {
                        iMax = view.getBottom() + this.f4807b;
                    }
                    int i9 = iMax;
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), i9, this.f4849x0);
                    iMax = i9;
                }
                if ((this.f4778D && ((P8.a) this.f4843u0).getSpinnerStyle() == cVar) || ((P8.a) this.f4843u0).getSpinnerStyle().f5815c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        Object obj2 = this.f4845v0;
        if (obj2 != null && ((P8.a) obj2).getView() == view) {
            if (!s(this.f4776C) || (!z3 && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f4807b, view.getBottom());
                int i10 = this.f4781E0;
                if (i10 != 0 && (paint = this.f4849x0) != null) {
                    paint.setColor(i10);
                    if (((P8.a) this.f4845v0).getSpinnerStyle().f5815c) {
                        iMin = view.getTop();
                    } else if (((P8.a) this.f4845v0).getSpinnerStyle() == cVar2) {
                        iMin = view.getTop() + this.f4807b;
                    }
                    int i11 = iMin;
                    canvas.drawRect(0.0f, i11, getWidth(), view.getBottom(), this.f4849x0);
                    iMin = i11;
                }
                if ((this.f4780E && ((P8.a) this.f4845v0).getSpinnerStyle() == cVar) || ((P8.a) this.f4845v0).getSpinnerStyle().f5815c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        g gVar = new g(context, attributeSet);
        gVar.f4767a = 0;
        gVar.f4768b = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, N8.a.f5966b);
        gVar.f4767a = typedArrayObtainStyledAttributes.getColor(0, 0);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            gVar.f4768b = M8.c.f5812h[typedArrayObtainStyledAttributes.getInt(1, 0)];
        }
        typedArrayObtainStyledAttributes.recycle();
        return gVar;
    }

    @Override // L8.d
    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0591y c0591y = this.f4822i0;
        return c0591y.f5578b | c0591y.f5577a;
    }

    @Nullable
    public L8.b getRefreshFooter() {
        L8.b bVar = this.f4845v0;
        if (bVar != null) {
            return bVar;
        }
        return null;
    }

    @Nullable
    public L8.c getRefreshHeader() {
        L8.c cVar = this.f4843u0;
        if (cVar != null) {
            return cVar;
        }
        return null;
    }

    @NonNull
    public M8.b getState() {
        return this.f4773A0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f4798Q && (this.f4791K || this.f4774B || this.f4776C);
    }

    public final ValueAnimator m(int i7, int i9, Q8.b bVar, int i10) {
        if (this.f4807b == i7) {
            return null;
        }
        ValueAnimator valueAnimator = this.f4792K0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.f4792K0.cancel();
            this.f4792K0 = null;
        }
        this.f4790J0 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f4807b, i7);
        this.f4792K0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i10);
        this.f4792K0.setInterpolator(bVar);
        this.f4792K0.addListener(new G5.a(this, 2));
        this.f4792K0.addUpdateListener(new I5.b(this, 1));
        this.f4792K0.setStartDelay(i9);
        this.f4792K0.start();
        return this.f4792K0;
    }

    public final void n() {
        int i7 = this.f4783F0 ? 0 : 400;
        float f5 = (this.f4833p0 + this.f4837r0) / 2.0f;
        if (this.f4773A0 == M8.b.None && s(this.f4774B)) {
            d dVar = new d((PageRefreshLayout) this, f5, this.f4815f);
            setViceState(M8.b.Refreshing);
            if (i7 > 0) {
                this.f4851y0.postDelayed(dVar, i7);
            } else {
                dVar.run();
            }
        }
    }

    public abstract PageRefreshLayout o(int i7, boolean z3, boolean z7);

    /* JADX WARN: Removed duplicated region for block: B:104:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03d9  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttachedToWindow() {
        /*
            Method dump skipped, instruction units count: 1502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: K8.h.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4783F0 = false;
        this.f4803V = true;
        this.f4790J0 = null;
        ValueAnimator valueAnimator = this.f4792K0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f4792K0.removeAllUpdateListeners();
            this.f4792K0.setDuration(0L);
            this.f4792K0.cancel();
            this.f4792K0 = null;
        }
        L8.c cVar = this.f4843u0;
        if (cVar != null && this.f4773A0 == M8.b.Refreshing) {
            cVar.e(this, false);
        }
        L8.b bVar = this.f4845v0;
        if (bVar != null && this.f4773A0 == M8.b.Loading) {
            bVar.e(this, false);
        }
        if (this.f4807b != 0) {
            this.f4853z0.C(0, true);
        }
        M8.b bVar2 = this.f4773A0;
        M8.b bVar3 = M8.b.None;
        if (bVar2 != bVar3) {
            v(bVar3);
        }
        Handler handler = this.f4851y0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f4785G0 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L9e
            r2 = -1
            r3 = 0
            r5 = r2
            r4 = r3
            r6 = r4
        Lf:
            r7 = 1
            r8 = 2
            if (r4 >= r0) goto L33
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = Q8.b.d(r9)
            if (r10 == 0) goto L24
            if (r6 < r8) goto L21
            if (r4 != r7) goto L24
        L21:
            r5 = r4
            r6 = r8
            goto L30
        L24:
            boolean r8 = r9 instanceof L8.a
            if (r8 != 0) goto L30
            if (r6 >= r7) goto L30
            if (r4 <= 0) goto L2e
            r6 = r7
            goto L2f
        L2e:
            r6 = r3
        L2f:
            r5 = r4
        L30:
            int r4 = r4 + 1
            goto Lf
        L33:
            if (r5 < 0) goto L4d
            R8.a r4 = new R8.a
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.f4847w0 = r4
            if (r5 != r7) goto L48
            if (r0 != r1) goto L46
        L44:
            r1 = r3
            goto L4f
        L46:
            r8 = r2
            goto L44
        L48:
            if (r0 != r8) goto L4d
            r1 = r2
            r8 = r7
            goto L4f
        L4d:
            r1 = r2
            r8 = r1
        L4f:
            r4 = r3
        L50:
            if (r4 >= r0) goto L9d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L8b
            if (r4 == r8) goto L65
            if (r1 != r2) goto L65
            L8.c r6 = r11.f4843u0
            if (r6 != 0) goto L65
            boolean r6 = r5 instanceof L8.c
            if (r6 == 0) goto L65
            goto L8b
        L65:
            if (r4 == r8) goto L6d
            if (r8 != r2) goto L9a
            boolean r6 = r5 instanceof L8.b
            if (r6 == 0) goto L9a
        L6d:
            boolean r6 = r11.f4776C
            if (r6 != 0) goto L78
            boolean r6 = r11.f4803V
            if (r6 != 0) goto L76
            goto L78
        L76:
            r6 = r3
            goto L79
        L78:
            r6 = r7
        L79:
            r11.f4776C = r6
            boolean r6 = r5 instanceof L8.b
            if (r6 == 0) goto L82
            L8.b r5 = (L8.b) r5
            goto L88
        L82:
            R8.b r6 = new R8.b
            r6.<init>(r5)
            r5 = r6
        L88:
            r11.f4845v0 = r5
            goto L9a
        L8b:
            boolean r6 = r5 instanceof L8.c
            if (r6 == 0) goto L92
            L8.c r5 = (L8.c) r5
            goto L98
        L92:
            R8.c r6 = new R8.c
            r6.<init>(r5)
            r5 = r6
        L98:
            r11.f4843u0 = r5
        L9a:
            int r4 = r4 + 1
            goto L50
        L9d:
            return
        L9e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K8.h.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        int iMax;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = super.getChildAt(i12);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R.id.srl_tag))) {
                R8.a aVar = this.f4847w0;
                ViewGroup.MarginLayoutParams marginLayoutParams = f4771N0;
                boolean z7 = this.f4787I;
                if (aVar != null && aVar.f7067a == childAt) {
                    boolean z10 = isInEditMode() && z7 && s(this.f4774B) && this.f4843u0 != null;
                    View view = this.f4847w0.f7067a;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : marginLayoutParams;
                    int i13 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i14 = marginLayoutParams2.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i13;
                    int measuredHeight = view.getMeasuredHeight() + i14;
                    if (z10 && t(this.f4782F, this.f4843u0)) {
                        int i15 = this.f4823j0;
                        i14 += i15;
                        measuredHeight += i15;
                    }
                    view.layout(i13, i14, measuredWidth, measuredHeight);
                }
                Object obj = this.f4843u0;
                M8.c cVar = M8.c.f5808d;
                if (obj != null && ((P8.a) obj).getView() == childAt) {
                    boolean z11 = isInEditMode() && z7 && s(this.f4774B);
                    View view2 = ((P8.a) this.f4843u0).getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : marginLayoutParams;
                    int i16 = marginLayoutParams3.leftMargin;
                    int i17 = marginLayoutParams3.topMargin + this.f4829n0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i16;
                    int measuredHeight2 = view2.getMeasuredHeight() + i17;
                    if (!z11 && ((P8.a) this.f4843u0).getSpinnerStyle() == cVar) {
                        int i18 = this.f4823j0;
                        i17 -= i18;
                        measuredHeight2 -= i18;
                    }
                    view2.layout(i16, i17, measuredWidth2, measuredHeight2);
                }
                Object obj2 = this.f4845v0;
                if (obj2 != null && ((P8.a) obj2).getView() == childAt) {
                    boolean z12 = isInEditMode() && z7 && s(this.f4776C);
                    View view3 = ((P8.a) this.f4845v0).getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    }
                    M8.c spinnerStyle = ((P8.a) this.f4845v0).getSpinnerStyle();
                    int i19 = marginLayoutParams.leftMargin;
                    int measuredHeight3 = getMeasuredHeight() + marginLayoutParams.topMargin;
                    int i20 = this.f4831o0;
                    int measuredHeight4 = measuredHeight3 - i20;
                    if (this.f4801T && this.f4802U && this.H && this.f4847w0 != null && ((P8.a) this.f4845v0).getSpinnerStyle() == cVar && s(this.f4776C)) {
                        View view4 = this.f4847w0.f7067a;
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight4 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == M8.c.f5811g) {
                        measuredHeight4 = marginLayoutParams.topMargin - i20;
                    } else {
                        if (z12 || spinnerStyle == M8.c.f5810f || spinnerStyle == M8.c.f5809e) {
                            iMax = this.l0;
                        } else if (spinnerStyle.f5815c && this.f4807b < 0) {
                            iMax = Math.max(s(this.f4776C) ? -this.f4807b : 0, 0);
                        }
                        measuredHeight4 -= iMax;
                    }
                    view3.layout(i19, measuredHeight4, view3.getMeasuredWidth() + i19, view3.getMeasuredHeight() + measuredHeight4);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 906
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: K8.h.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f5, float f10, boolean z3) {
        return this.f4820h0.a(f5, f10, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f5, float f10) {
        return (this.f4785G0 && f10 > 0.0f) || y(-f10) || this.f4820h0.b(f5, f10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i7, int i9, int[] iArr) {
        int i10 = this.f4814e0;
        int i11 = 0;
        if (i9 * i10 > 0) {
            if (Math.abs(i9) > Math.abs(this.f4814e0)) {
                int i12 = this.f4814e0;
                this.f4814e0 = 0;
                i11 = i12;
            } else {
                this.f4814e0 -= i9;
                i11 = i9;
            }
            u(this.f4814e0);
        } else if (i9 > 0 && this.f4785G0) {
            int i13 = i10 - i9;
            this.f4814e0 = i13;
            u(i13);
            i11 = i9;
        }
        this.f4820h0.c(i7, i9 - i11, iArr, null, 0);
        iArr[1] = iArr[1] + i11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i7, int i9, int i10, int i11) {
        C0455b c0455b;
        ViewParent parent;
        C0455b c0455b2;
        boolean zD = this.f4820h0.d(i7, i9, i10, i11, this.f4818g0, 0, null);
        int i12 = i11 + this.f4818g0[1];
        boolean z3 = this.f4791K;
        if ((i12 < 0 && ((this.f4774B || z3) && (this.f4814e0 != 0 || (c0455b2 = this.f4812d0) == null || c0455b2.c(this.f4847w0.f7067a)))) || (i12 > 0 && ((this.f4776C || z3) && (this.f4814e0 != 0 || (c0455b = this.f4812d0) == null || c0455b.b(this.f4847w0.f7067a))))) {
            M8.b bVar = this.f4775B0;
            if (bVar == M8.b.None || bVar.f5805e) {
                this.f4853z0.G(i12 > 0 ? M8.b.PullUpToLoad : M8.b.PullDownToRefresh);
                if (!zD && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i13 = this.f4814e0 - i12;
            this.f4814e0 = i13;
            u(i13);
        }
        if (!this.f4785G0 || i9 >= 0) {
            return;
        }
        this.f4785G0 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i7) {
        this.f4822i0.f5577a = i7;
        this.f4820h0.h(i7 & 2, 0);
        this.f4814e0 = this.f4807b;
        this.f4816f0 = true;
        r(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i7) {
        return isEnabled() && isNestedScrollingEnabled() && (i7 & 2) != 0 && (this.f4791K || this.f4774B || this.f4776C);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.f4822i0.f5577a = 0;
        this.f4816f0 = false;
        this.f4814e0 = 0;
        w();
        this.f4820h0.i(0);
    }

    public abstract PageRefreshLayout p(int i7, boolean z3, Boolean bool);

    public final void q() {
        p(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f4777C0))), 300) << 16, true, Boolean.TRUE);
    }

    public final boolean r(int i7) {
        if (i7 == 0) {
            if (this.f4792K0 != null) {
                M8.b bVar = this.f4773A0;
                if (bVar.f5806f || bVar == M8.b.TwoLevelReleased || bVar == M8.b.RefreshReleased || bVar == M8.b.LoadReleased) {
                    return true;
                }
                M8.b bVar2 = M8.b.PullDownCanceled;
                V6.c cVar = this.f4853z0;
                if (bVar == bVar2) {
                    cVar.G(M8.b.PullDownToRefresh);
                } else if (bVar == M8.b.PullUpCanceled) {
                    cVar.G(M8.b.PullUpToLoad);
                }
                this.f4792K0.setDuration(0L);
                this.f4792K0.cancel();
                this.f4792K0 = null;
            }
            this.f4790J0 = null;
        }
        return this.f4792K0 != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        View view = this.f4847w0.f7069c;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (S.p(view)) {
            this.f4832p = z3;
            super.requestDisallowInterceptTouchEvent(z3);
        }
    }

    public final boolean s(boolean z3) {
        return z3 && !this.f4794M;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        this.f4798Q = z3;
        this.f4820h0.g(z3);
    }

    public void setStateDirectLoading(boolean z3) {
        M8.b bVar = this.f4773A0;
        M8.b bVar2 = M8.b.Loading;
        if (bVar != bVar2) {
            this.f4777C0 = System.currentTimeMillis();
            this.f4785G0 = true;
            v(bVar2);
            PageRefreshLayout pageRefreshLayout = this.f4810c0;
            if (pageRefreshLayout == null) {
                o(2000, true, false);
            } else if (z3) {
                Intrinsics.checkNotNullParameter(this, "refreshLayout");
                l lVar = pageRefreshLayout.f19157Z0;
                if (lVar != null) {
                    lVar.invoke(pageRefreshLayout);
                }
            }
            L8.b bVar3 = this.f4845v0;
            if (bVar3 != null) {
                float f5 = this.f4835q0;
                if (f5 < 10.0f) {
                    f5 *= this.l0;
                }
                bVar3.g(this, this.l0, (int) f5);
            }
        }
    }

    public void setStateLoading(boolean z3) {
        a aVar = new a(this, z3, 0);
        v(M8.b.LoadReleased);
        ValueAnimator valueAnimatorH = this.f4853z0.h(-this.l0);
        if (valueAnimatorH != null) {
            valueAnimatorH.addListener(aVar);
        }
        L8.b bVar = this.f4845v0;
        if (bVar != null) {
            float f5 = this.f4835q0;
            if (f5 < 10.0f) {
                f5 *= this.l0;
            }
            bVar.b(this, this.l0, (int) f5);
        }
        if (valueAnimatorH == null) {
            aVar.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z3) {
        a aVar = new a(this, z3, 1);
        v(M8.b.RefreshReleased);
        ValueAnimator valueAnimatorH = this.f4853z0.h(this.f4823j0);
        if (valueAnimatorH != null) {
            valueAnimatorH.addListener(aVar);
        }
        L8.c cVar = this.f4843u0;
        if (cVar != null) {
            float f5 = this.f4833p0;
            if (f5 < 10.0f) {
                f5 *= this.f4823j0;
            }
            cVar.b(this, this.f4823j0, (int) f5);
        }
        if (valueAnimatorH == null) {
            aVar.onAnimationEnd(null);
        }
    }

    public void setViceState(M8.b bVar) {
        M8.b bVar2 = this.f4773A0;
        if (bVar2.f5804d && bVar2.f5801a != bVar.f5801a) {
            v(M8.b.None);
        }
        if (this.f4775B0 != bVar) {
            this.f4775B0 = bVar;
        }
    }

    public final boolean t(boolean z3, L8.a aVar) {
        return z3 || this.f4794M || aVar == null || ((P8.a) aVar).getSpinnerStyle() == M8.c.f5809e;
    }

    public final void u(float f5) {
        M8.b bVar;
        float f10 = (!this.f4816f0 || this.f4797P || f5 >= 0.0f || this.f4847w0.a()) ? f5 : 0.0f;
        int i7 = this.f4817g;
        if (f10 > i7 * 5 && getTag() == null && getTag(R.id.srl_tag) == null) {
            float f11 = i7;
            if (this.k < f11 / 6.0f && this.j < f11 / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag(R.id.srl_tag, "你这么死拉，臣妾做不到啊！");
            }
        }
        M8.b bVar2 = this.f4773A0;
        M8.b bVar3 = M8.b.TwoLevel;
        V6.c cVar = this.f4853z0;
        if (bVar2 != bVar3 || f10 <= 0.0f) {
            M8.b bVar4 = M8.b.Refreshing;
            float f12 = this.f4833p0;
            float f13 = this.f4825l;
            if (bVar2 != bVar4 || f10 < 0.0f) {
                float f14 = this.f4835q0;
                if (f10 < 0.0f && (bVar2 == M8.b.Loading || ((this.H && this.f4801T && this.f4802U && s(this.f4776C)) || (this.f4793L && !this.f4801T && s(this.f4776C))))) {
                    int i9 = this.l0;
                    if (f10 > (-i9)) {
                        cVar.C((int) f10, true);
                    } else {
                        if (f14 < 10.0f) {
                            f14 *= i9;
                        }
                        double d9 = f14 - i9;
                        int iMax = Math.max((i7 * 4) / 3, getHeight());
                        int i10 = this.l0;
                        double d10 = iMax - i10;
                        double d11 = -Math.min(0.0f, (i10 + f10) * f13);
                        double d12 = -d11;
                        if (d10 == 0.0d) {
                            d10 = 1.0d;
                        }
                        cVar.C(((int) (-Math.min((1.0d - Math.pow(100.0d, d12 / d10)) * d9, d11))) - this.l0, true);
                    }
                } else if (f10 >= 0.0f) {
                    double d13 = f12 < 10.0f ? this.f4823j0 * f12 : f12;
                    double dMax = Math.max(i7 / 2, getHeight());
                    double dMax2 = Math.max(0.0f, f13 * f10);
                    double d14 = -dMax2;
                    if (dMax == 0.0d) {
                        dMax = 1.0d;
                    }
                    cVar.C((int) Math.min((1.0d - Math.pow(100.0d, d14 / dMax)) * d13, dMax2), true);
                } else {
                    double d15 = f14 < 10.0f ? this.l0 * f14 : f14;
                    double dMax3 = Math.max(i7 / 2, getHeight());
                    double d16 = -Math.min(0.0f, f13 * f10);
                    double d17 = -d16;
                    if (dMax3 == 0.0d) {
                        dMax3 = 1.0d;
                    }
                    cVar.C((int) (-Math.min((1.0d - Math.pow(100.0d, d17 / dMax3)) * d15, d16)), true);
                }
            } else {
                float f15 = this.f4823j0;
                if (f10 < f15) {
                    cVar.C((int) f10, true);
                } else {
                    if (f12 < 10.0f) {
                        f12 *= f15;
                    }
                    double d18 = f12 - f15;
                    int iMax2 = Math.max((i7 * 4) / 3, getHeight());
                    int i11 = this.f4823j0;
                    double d19 = iMax2 - i11;
                    double dMax4 = Math.max(0.0f, (f10 - i11) * f13);
                    double d20 = -dMax4;
                    if (d19 == 0.0d) {
                        d19 = 1.0d;
                    }
                    cVar.C(((int) Math.min(d18 * (1.0d - Math.pow(100.0d, d20 / d19)), dMax4)) + this.f4823j0, true);
                }
            }
        } else {
            cVar.C(Math.min((int) f10, getMeasuredHeight()), true);
        }
        if (!this.f4793L || this.f4801T || !s(this.f4776C) || f10 >= 0.0f || (bVar = this.f4773A0) == M8.b.Refreshing || bVar == M8.b.Loading || bVar == M8.b.LoadFinish) {
            return;
        }
        if (this.f4800S) {
            this.f4790J0 = null;
            cVar.h(-this.l0);
        }
        setStateDirectLoading(false);
        this.f4851y0.postDelayed(new p(this, 4), this.f4815f);
    }

    public final void v(M8.b bVar) {
        M8.b bVar2 = this.f4773A0;
        if (bVar2 == bVar) {
            if (this.f4775B0 != bVar2) {
                this.f4775B0 = bVar2;
                return;
            }
            return;
        }
        this.f4773A0 = bVar;
        this.f4775B0 = bVar;
        L8.c cVar = this.f4843u0;
        L8.b bVar3 = this.f4845v0;
        if (cVar != null) {
            cVar.d(this, bVar2, bVar);
        }
        if (bVar3 != null) {
            bVar3.d(this, bVar2, bVar);
        }
        if (bVar == M8.b.LoadFinish) {
            this.f4785G0 = false;
        }
    }

    public final void w() {
        M8.b bVar = this.f4773A0;
        M8.b bVar2 = M8.b.TwoLevel;
        V6.c cVar = this.f4853z0;
        if (bVar == bVar2) {
            if (this.f4846w > -1000 && this.f4807b > getHeight() / 2) {
                ValueAnimator valueAnimatorH = cVar.h(getHeight());
                if (valueAnimatorH != null) {
                    valueAnimatorH.setDuration(this.f4813e);
                    return;
                }
                return;
            }
            if (this.f4828n) {
                h hVar = (h) cVar.f7952b;
                if (hVar.f4773A0 == bVar2) {
                    hVar.f4853z0.G(M8.b.TwoLevelFinish);
                    if (hVar.f4807b != 0) {
                        cVar.h(0).setDuration(hVar.f4813e);
                        return;
                    } else {
                        cVar.C(0, false);
                        hVar.v(M8.b.None);
                        return;
                    }
                }
                return;
            }
            return;
        }
        M8.b bVar3 = M8.b.Loading;
        if (bVar == bVar3 || (this.H && this.f4801T && this.f4802U && this.f4807b < 0 && s(this.f4776C))) {
            int i7 = this.f4807b;
            int i9 = -this.l0;
            if (i7 < i9) {
                cVar.h(i9);
                return;
            } else {
                if (i7 > 0) {
                    cVar.h(0);
                    return;
                }
                return;
            }
        }
        M8.b bVar4 = this.f4773A0;
        M8.b bVar5 = M8.b.Refreshing;
        if (bVar4 == bVar5) {
            int i10 = this.f4807b;
            int i11 = this.f4823j0;
            if (i10 > i11) {
                cVar.h(i11);
                return;
            } else {
                if (i10 < 0) {
                    cVar.h(0);
                    return;
                }
                return;
            }
        }
        if (bVar4 == M8.b.PullDownToRefresh) {
            cVar.G(M8.b.PullDownCanceled);
            return;
        }
        if (bVar4 == M8.b.PullUpToLoad) {
            cVar.G(M8.b.PullUpCanceled);
            return;
        }
        if (bVar4 == M8.b.ReleaseToRefresh) {
            cVar.G(bVar5);
            return;
        }
        if (bVar4 == M8.b.ReleaseToLoad) {
            cVar.G(bVar3);
            return;
        }
        if (bVar4 == M8.b.ReleaseToTwoLevel) {
            cVar.G(M8.b.TwoLevelReleased);
            return;
        }
        if (bVar4 == M8.b.RefreshReleased) {
            if (this.f4792K0 == null) {
                cVar.h(this.f4823j0);
            }
        } else if (bVar4 == M8.b.LoadReleased) {
            if (this.f4792K0 == null) {
                cVar.h(-this.l0);
            }
        } else {
            if (bVar4 == M8.b.LoadFinish || this.f4807b == 0) {
                return;
            }
            cVar.h(0);
        }
    }

    public final void x(StateLayout stateLayout) {
        R8.a aVar = this.f4847w0;
        if (aVar != null) {
            super.removeView(aVar.f7067a);
        }
        g gVar = new g(-1, -1);
        ViewGroup.LayoutParams layoutParams = stateLayout.getLayoutParams();
        if (layoutParams instanceof g) {
            gVar = (g) layoutParams;
        }
        super.addView(stateLayout, getChildCount(), gVar);
        this.f4847w0 = new R8.a(stateLayout);
        if (this.f4783F0) {
            View viewFindViewById = findViewById(this.f4834q);
            View viewFindViewById2 = findViewById(this.f4836r);
            R8.a aVar2 = this.f4847w0;
            C0455b c0455b = this.f4812d0;
            if (c0455b != null) {
                aVar2.f7075i = c0455b;
            } else {
                aVar2.f7075i.f2751d = c0455b;
            }
            aVar2.f7075i.f2749b = this.f4797P;
            aVar2.f(this.f4853z0, viewFindViewById, viewFindViewById2);
        }
        Object obj = this.f4843u0;
        if (obj != null && ((P8.a) obj).getSpinnerStyle().f5814b) {
            super.bringChildToFront(((P8.a) this.f4843u0).getView());
        }
        Object obj2 = this.f4845v0;
        if (obj2 == null || !((P8.a) obj2).getSpinnerStyle().f5814b) {
            return;
        }
        super.bringChildToFront(((P8.a) this.f4845v0).getView());
    }

    public final boolean y(float f5) {
        M8.b bVar;
        if (f5 == 0.0f) {
            f5 = this.f4846w;
        }
        int i7 = 0;
        if (Math.abs(f5) > this.f4842u) {
            int i9 = this.f4807b;
            if (i9 * f5 < 0.0f) {
                M8.b bVar2 = this.f4773A0;
                M8.b bVar3 = M8.b.Refreshing;
                if (bVar2 == bVar3 || bVar2 == M8.b.Loading || (i9 < 0 && this.f4801T)) {
                    f fVar = new f(this, f5);
                    M8.b bVar4 = this.f4773A0;
                    if (bVar4.f5806f) {
                        fVar = null;
                    } else {
                        if (this.f4807b != 0 && ((!bVar4.f5805e && (!this.f4801T || !this.H || !this.f4802U || !s(this.f4776C))) || (((this.f4773A0 == M8.b.Loading || (this.f4801T && this.H && this.f4802U && s(this.f4776C))) && this.f4807b < (-this.l0)) || (this.f4773A0 == bVar3 && this.f4807b > this.f4823j0)))) {
                            int i10 = this.f4807b;
                            float fPow = fVar.f4763b;
                            int i11 = i10;
                            while (true) {
                                if (i10 * i11 <= 0) {
                                    break;
                                }
                                i7++;
                                fPow = (float) (Math.pow(0.98f, (i7 * 10) / 10.0f) * ((double) fPow));
                                float f10 = ((10 * 1.0f) / 1000.0f) * fPow;
                                if (Math.abs(f10) < 1.0f) {
                                    M8.b bVar5 = this.f4773A0;
                                    if (!bVar5.f5805e || ((bVar5 == (bVar = M8.b.Refreshing) && i11 > this.f4823j0) || (bVar5 != bVar && i11 < (-this.l0)))) {
                                    }
                                } else {
                                    i11 = (int) (i11 + f10);
                                }
                            }
                        }
                        fVar.f4764c = AnimationUtils.currentAnimationTimeMillis();
                        this.f4851y0.postDelayed(fVar, 10);
                    }
                    this.f4790J0 = fVar;
                    return true;
                }
                if (bVar2.f5807g) {
                    return true;
                }
            }
            boolean z3 = this.f4791K;
            boolean z7 = this.f4789J;
            if ((f5 < 0.0f && ((z7 && (this.f4776C || z3)) || ((this.f4773A0 == M8.b.Loading && i9 >= 0) || (this.f4793L && s(this.f4776C))))) || (f5 > 0.0f && ((z7 && this.f4774B) || z3 || (this.f4773A0 == M8.b.Refreshing && this.f4807b <= 0)))) {
                this.f4786H0 = false;
                Scroller scroller = this.f4848x;
                scroller.fling(0, 0, 0, (int) (-f5), 0, 0, -2147483647, Integer.MAX_VALUE);
                scroller.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }
}
