package b6;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import com.formal.shortsky.R;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: loaded from: classes3.dex */
public class h extends f {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f11788C = {R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final AccessibilityManager f11789A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f11790B;

    public h(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        super(context, viewGroup, snackbarContentLayout, snackbarContentLayout2);
        this.f11789A = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[LOOP:0: B:3:0x0002->B:35:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static b6.h f(android.view.View r7, java.lang.CharSequence r8, int r9) {
        /*
            r0 = 0
            r1 = r0
        L2:
            boolean r2 = r7 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            if (r2 == 0) goto L9
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            goto L2d
        L9:
            boolean r2 = r7 instanceof android.widget.FrameLayout
            if (r2 == 0) goto L1c
            int r1 = r7.getId()
            r2 = 16908290(0x1020002, float:2.3877235E-38)
            if (r1 != r2) goto L19
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            goto L2d
        L19:
            r1 = r7
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L1c:
            if (r7 == 0) goto L2a
            android.view.ViewParent r7 = r7.getParent()
            boolean r2 = r7 instanceof android.view.View
            if (r2 == 0) goto L29
            android.view.View r7 = (android.view.View) r7
            goto L2a
        L29:
            r7 = r0
        L2a:
            if (r7 != 0) goto L2
            r7 = r1
        L2d:
            if (r7 == 0) goto L73
            android.content.Context r0 = r7.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            int[] r2 = b6.h.f11788C
            android.content.res.TypedArray r2 = r0.obtainStyledAttributes(r2)
            r3 = 0
            r4 = -1
            int r5 = r2.getResourceId(r3, r4)
            r6 = 1
            int r6 = r2.getResourceId(r6, r4)
            r2.recycle()
            if (r5 == r4) goto L53
            if (r6 == r4) goto L53
            r2 = 2131493161(0x7f0c0129, float:1.8609794E38)
            goto L56
        L53:
            r2 = 2131492967(0x7f0c0067, float:1.86094E38)
        L56:
            android.view.View r1 = r1.inflate(r2, r7, r3)
            com.google.android.material.snackbar.SnackbarContentLayout r1 = (com.google.android.material.snackbar.SnackbarContentLayout) r1
            b6.h r2 = new b6.h
            r2.<init>(r0, r7, r1, r1)
            b6.e r7 = r2.f11775i
            android.view.View r7 = r7.getChildAt(r3)
            com.google.android.material.snackbar.SnackbarContentLayout r7 = (com.google.android.material.snackbar.SnackbarContentLayout) r7
            android.widget.TextView r7 = r7.getMessageView()
            r7.setText(r8)
            r2.k = r9
            return r2
        L73:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "No suitable parent found from the given view. Please provide a valid view."
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: b6.h.f(android.view.View, java.lang.CharSequence, int):b6.h");
    }

    public final void g(CharSequence charSequence, View.OnClickListener onClickListener) {
        Button actionView = ((SnackbarContentLayout) this.f11775i.getChildAt(0)).getActionView();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
            this.f11790B = false;
        } else {
            this.f11790B = true;
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new g(0, this, onClickListener));
        }
    }

    public final void h() {
        Y1.h hVarV = Y1.h.v();
        int i7 = this.k;
        boolean z3 = false;
        int recommendedTimeoutMillis = -2;
        if (i7 != -2) {
            int i9 = Build.VERSION.SDK_INT;
            AccessibilityManager accessibilityManager = this.f11789A;
            if (i9 >= 29) {
                recommendedTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(i7, (this.f11790B ? 4 : 0) | 3);
            } else {
                if (this.f11790B && accessibilityManager.isTouchExplorationEnabled()) {
                    i7 = -2;
                }
                recommendedTimeoutMillis = i7;
            }
        }
        C0978d c0978d = this.f11784t;
        synchronized (hVarV.f8618b) {
            try {
                if (hVarV.x(c0978d)) {
                    i iVar = (i) hVarV.f8620d;
                    iVar.f11792b = recommendedTimeoutMillis;
                    ((Handler) hVarV.f8619c).removeCallbacksAndMessages(iVar);
                    hVarV.G((i) hVarV.f8620d);
                    return;
                }
                i iVar2 = (i) hVarV.f8621e;
                if (iVar2 != null && iVar2.f11791a.get() == c0978d) {
                    z3 = true;
                }
                if (z3) {
                    ((i) hVarV.f8621e).f11792b = recommendedTimeoutMillis;
                } else {
                    hVarV.f8621e = new i(recommendedTimeoutMillis, c0978d);
                }
                i iVar3 = (i) hVarV.f8620d;
                if (iVar3 == null || !hVarV.f(iVar3, 4)) {
                    hVarV.f8620d = null;
                    hVarV.I();
                }
            } finally {
            }
        }
    }
}
