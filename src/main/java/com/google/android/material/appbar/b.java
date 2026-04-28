package com.google.android.material.appbar;

import M.C0554b;
import N.i;
import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends C0554b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f20071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f20072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f20073c;

    public b(CoordinatorLayout coordinatorLayout, AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout) {
        this.f20073c = baseBehavior;
        this.f20071a = appBarLayout;
        this.f20072b = coordinatorLayout;
    }

    @Override // M.C0554b
    public final void onInitializeAccessibilityNodeInfo(View view, i iVar) {
        super.onInitializeAccessibilityNodeInfo(view, iVar);
        iVar.h(ScrollView.class.getName());
        AppBarLayout appBarLayout = this.f20071a;
        if (appBarLayout.getTotalScrollRange() == 0) {
            return;
        }
        CoordinatorLayout coordinatorLayout = this.f20072b;
        AppBarLayout.BaseBehavior baseBehavior = this.f20073c;
        View viewB = AppBarLayout.BaseBehavior.B(baseBehavior, coordinatorLayout);
        if (viewB == null) {
            return;
        }
        baseBehavior.getClass();
        int childCount = appBarLayout.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            if (((E5.c) appBarLayout.getChildAt(i7).getLayoutParams()).f2347a != 0) {
                if (baseBehavior.y() != (-appBarLayout.getTotalScrollRange())) {
                    iVar.b(N.d.f5833f);
                    iVar.k(true);
                }
                if (baseBehavior.y() != 0) {
                    if (!viewB.canScrollVertically(-1)) {
                        iVar.b(N.d.f5834g);
                        iVar.k(true);
                        return;
                    } else {
                        if ((-appBarLayout.getDownNestedPreScrollRange()) != 0) {
                            iVar.b(N.d.f5834g);
                            iVar.k(true);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
    }

    @Override // M.C0554b
    public final boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
        AppBarLayout appBarLayout = this.f20071a;
        if (i7 == 4096) {
            appBarLayout.setExpanded(false);
            return true;
        }
        if (i7 != 8192) {
            return super.performAccessibilityAction(view, i7, bundle);
        }
        AppBarLayout.BaseBehavior baseBehavior = this.f20073c;
        if (baseBehavior.y() != 0) {
            View viewB = AppBarLayout.BaseBehavior.B(baseBehavior, this.f20072b);
            if (!viewB.canScrollVertically(-1)) {
                appBarLayout.setExpanded(true);
                return true;
            }
            int i9 = -appBarLayout.getDownNestedPreScrollRange();
            if (i9 != 0) {
                CoordinatorLayout coordinatorLayout = this.f20072b;
                AppBarLayout appBarLayout2 = this.f20071a;
                this.f20073c.E(coordinatorLayout, appBarLayout2, viewB, i9, new int[]{0, 0});
                return true;
            }
        }
        return false;
    }
}
