package b6;

import D2.E;
import M.AbstractC0561e0;
import M.S;
import R5.k;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import com.formal.shortsky.R;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.SnackbarContentLayout;
import java.util.List;
import java.util.WeakHashMap;
import k6.AbstractC3777b;
import u0.C4480a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f11770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f11771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f11772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewGroup f11773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f11774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC0979e f11775i;
    public final SnackbarContentLayout j;
    public int k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11777m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11778n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11779o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11780p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11781q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11782r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AccessibilityManager f11783s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C4480a f11761u = D5.a.f1466b;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final LinearInterpolator f11762v = D5.a.f1465a;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C4480a f11763w = D5.a.f1468d;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f11765y = {R.attr.snackbarStyle};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f11766z = f.class.getSimpleName();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Handler f11764x = new Handler(Looper.getMainLooper(), new E(1));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RunnableC0977c f11776l = new RunnableC0977c(this, 0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0978d f11784t = new C0978d(this);

    public f(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        if (snackbarContentLayout == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (snackbarContentLayout2 == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f11773g = viewGroup;
        this.j = snackbarContentLayout2;
        this.f11774h = context;
        k.c(context, k.f7043a, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f11765y);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        AbstractC0979e abstractC0979e = (AbstractC0979e) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.f11775i = abstractC0979e;
        abstractC0979e.setBaseTransientBottomBar(this);
        float actionTextColorAlpha = abstractC0979e.getActionTextColorAlpha();
        if (actionTextColorAlpha != 1.0f) {
            snackbarContentLayout.f20319b.setTextColor(com.facebook.appevents.g.t(actionTextColorAlpha, com.facebook.appevents.g.p(R.attr.colorSurface, snackbarContentLayout), snackbarContentLayout.f20319b.getCurrentTextColor()));
        }
        snackbarContentLayout.setMaxInlineActionWidth(abstractC0979e.getMaxInlineActionWidth());
        abstractC0979e.addView(snackbarContentLayout);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        abstractC0979e.setAccessibilityLiveRegion(1);
        abstractC0979e.setImportantForAccessibility(1);
        abstractC0979e.setFitsSystemWindows(true);
        S.u(abstractC0979e, new V6.c(this, 25));
        AbstractC0561e0.p(abstractC0979e, new I5.i(this, 4));
        this.f11783s = (AccessibilityManager) context.getSystemService("accessibility");
        this.f11769c = AbstractC3777b.x(context, R.attr.motionDurationLong2, 250);
        this.f11767a = AbstractC3777b.x(context, R.attr.motionDurationLong2, 150);
        this.f11768b = AbstractC3777b.x(context, R.attr.motionDurationMedium1, 75);
        this.f11770d = AbstractC3777b.y(context, R.attr.motionEasingEmphasizedInterpolator, f11762v);
        this.f11772f = AbstractC3777b.y(context, R.attr.motionEasingEmphasizedInterpolator, f11763w);
        this.f11771e = AbstractC3777b.y(context, R.attr.motionEasingEmphasizedInterpolator, f11761u);
    }

    public final void a(int i7) {
        Y1.h hVarV = Y1.h.v();
        C0978d c0978d = this.f11784t;
        synchronized (hVarV.f8618b) {
            try {
                if (hVarV.x(c0978d)) {
                    hVarV.f((i) hVarV.f8620d, i7);
                } else {
                    i iVar = (i) hVarV.f8621e;
                    if (iVar != null && iVar.f11791a.get() == c0978d) {
                        hVarV.f((i) hVarV.f8621e, i7);
                    }
                }
            } finally {
            }
        }
    }

    public final void b() {
        Y1.h hVarV = Y1.h.v();
        C0978d c0978d = this.f11784t;
        synchronized (hVarV.f8618b) {
            try {
                if (hVarV.x(c0978d)) {
                    hVarV.f8620d = null;
                    if (((i) hVarV.f8621e) != null) {
                        hVarV.I();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ViewParent parent = this.f11775i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f11775i);
        }
    }

    public final void c() {
        Y1.h hVarV = Y1.h.v();
        C0978d c0978d = this.f11784t;
        synchronized (hVarV.f8618b) {
            try {
                if (hVarV.x(c0978d)) {
                    hVarV.G((i) hVarV.f8620d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z3 = true;
        AccessibilityManager accessibilityManager = this.f11783s;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z3 = false;
        }
        AbstractC0979e abstractC0979e = this.f11775i;
        if (z3) {
            abstractC0979e.post(new RunnableC0977c(this, 2));
            return;
        }
        if (abstractC0979e.getParent() != null) {
            abstractC0979e.setVisibility(0);
        }
        c();
    }

    public final void e() {
        AbstractC0979e abstractC0979e = this.f11775i;
        ViewGroup.LayoutParams layoutParams = abstractC0979e.getLayoutParams();
        boolean z3 = layoutParams instanceof ViewGroup.MarginLayoutParams;
        String str = f11766z;
        if (!z3) {
            Log.w(str, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (abstractC0979e.j == null) {
            Log.w(str, "Unable to update margins because original view margins are not set");
            return;
        }
        if (abstractC0979e.getParent() == null) {
            return;
        }
        int i7 = this.f11777m;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = abstractC0979e.j;
        int i9 = rect.bottom + i7;
        int i10 = rect.left + this.f11778n;
        int i11 = rect.right + this.f11779o;
        int i12 = rect.top;
        boolean z7 = (marginLayoutParams.bottomMargin == i9 && marginLayoutParams.leftMargin == i10 && marginLayoutParams.rightMargin == i11 && marginLayoutParams.topMargin == i12) ? false : true;
        if (z7) {
            marginLayoutParams.bottomMargin = i9;
            marginLayoutParams.leftMargin = i10;
            marginLayoutParams.rightMargin = i11;
            marginLayoutParams.topMargin = i12;
            abstractC0979e.requestLayout();
        }
        if ((z7 || this.f11781q != this.f11780p) && Build.VERSION.SDK_INT >= 29 && this.f11780p > 0) {
            ViewGroup.LayoutParams layoutParams2 = abstractC0979e.getLayoutParams();
            if ((layoutParams2 instanceof z.f) && (((z.f) layoutParams2).f39830a instanceof SwipeDismissBehavior)) {
                RunnableC0977c runnableC0977c = this.f11776l;
                abstractC0979e.removeCallbacks(runnableC0977c);
                abstractC0979e.post(runnableC0977c);
            }
        }
    }
}
