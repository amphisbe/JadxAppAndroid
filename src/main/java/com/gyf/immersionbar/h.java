package com.gyf.immersionbar;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.N;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f20723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Window f20724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f20725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewGroup f20726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f20727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f20729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f20730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f20731i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20732l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f20733m;

    public h(Activity activity) {
        this.f20728f = false;
        this.f20729g = false;
        this.j = 0;
        this.k = 0;
        new HashMap();
        this.f20732l = 0;
        this.f20733m = false;
        this.f20723a = activity;
        e(activity.getWindow());
    }

    public static boolean a(View view) {
        if (view == null) {
            return false;
        }
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                if (viewGroup.getChildAt(i7).getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b() {
        if (this.f20727e == null) {
            this.f20727e = m.f20737a.a(this.f20723a);
        }
        h hVar = this.f20727e;
        if (hVar == null || hVar.f20733m) {
            return;
        }
        hVar.d();
    }

    public final void c() {
        Integer num;
        if (OSUtils.isEMUI3_x()) {
            this.f20730h.getClass();
            f();
        } else if (a(this.f20725c.findViewById(R.id.content))) {
            g(0, 0, 0);
        } else {
            this.f20730h.getClass();
            this.f20730h.getClass();
            g(0, 0, 0);
        }
        b bVar = this.f20730h;
        int i7 = bVar.f20706f ? this.f20731i.f20695a : 0;
        int i9 = this.f20732l;
        Activity activity = this.f20723a;
        if (i9 == 1) {
            View[] viewArr = {bVar.f20705e};
            if (activity == null) {
                return;
            }
            if (i7 < 0) {
                i7 = 0;
            }
            View view = viewArr[0];
            if (view == null) {
                return;
            }
            Integer num2 = (Integer) view.getTag(com.formal.shortsky.R.id.immersion_fits_layout_overlap);
            num = num2 != null ? num2 : 0;
            if (num.intValue() != i7) {
                view.setTag(com.formal.shortsky.R.id.immersion_fits_layout_overlap, Integer.valueOf(i7));
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new ViewGroup.LayoutParams(-1, -2);
                }
                int i10 = layoutParams.height;
                if (i10 == -2 || i10 == -1) {
                    view.post(new g(layoutParams, view, i7, num));
                    return;
                }
                layoutParams.height = (i7 - num.intValue()) + i10;
                view.setPadding(view.getPaddingLeft(), (view.getPaddingTop() + i7) - num.intValue(), view.getPaddingRight(), view.getPaddingBottom());
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                return;
            }
            View[] viewArr2 = {null};
            if (activity == null) {
                return;
            }
            if (i7 < 0) {
                i7 = 0;
            }
            View view2 = viewArr2[0];
            if (view2 == null) {
                return;
            }
            Integer num3 = (Integer) view2.getTag(com.formal.shortsky.R.id.immersion_fits_layout_overlap);
            if ((num3 != null ? num3 : 0).intValue() != i7) {
                view2.setTag(com.formal.shortsky.R.id.immersion_fits_layout_overlap, Integer.valueOf(i7));
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new ViewGroup.LayoutParams(-1, 0);
                }
                layoutParams2.height = i7;
                view2.setLayoutParams(layoutParams2);
                return;
            }
            return;
        }
        View[] viewArr3 = {bVar.f20705e};
        if (activity == null) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        View view3 = viewArr3[0];
        if (view3 == null) {
            return;
        }
        Integer num4 = (Integer) view3.getTag(com.formal.shortsky.R.id.immersion_fits_layout_overlap);
        num = num4 != null ? num4 : 0;
        if (num.intValue() != i7) {
            view3.setTag(com.formal.shortsky.R.id.immersion_fits_layout_overlap, Integer.valueOf(i7));
            ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.MarginLayoutParams(-1, -2);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (marginLayoutParams.topMargin + i7) - num.intValue(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view3.setLayoutParams(marginLayoutParams);
        }
    }

    public final void d() {
        FrameLayout.LayoutParams layoutParams;
        int i7;
        WindowInsetsController windowInsetsController;
        if (this.f20730h.j) {
            this.f20730h.getClass();
            E.a.c(0.0f, 0, -16777216);
            this.f20730h.getClass();
            this.f20730h.getClass();
            this.f20730h.getClass();
            this.f20730h.getClass();
            E.a.c(0.0f, -16777216, -16777216);
            this.f20730h.getClass();
            boolean z3 = this.f20733m;
            boolean z7 = this.f20728f;
            if (!z3 || z7) {
                h();
            }
            h hVar = this.f20727e;
            if (hVar != null && z7) {
                hVar.f20730h = this.f20730h;
            }
            int i9 = Build.VERSION.SDK_INT;
            boolean zIsEMUI3_x = OSUtils.isEMUI3_x();
            Activity activity = this.f20723a;
            if (zIsEMUI3_x) {
                this.f20724b.addFlags(67108864);
                View viewFindViewById = this.f20725c.findViewById(com.formal.shortsky.R.id.immersion_status_bar_view);
                if (viewFindViewById == null) {
                    viewFindViewById = new View(activity);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, this.f20731i.f20695a);
                    layoutParams2.gravity = 48;
                    viewFindViewById.setLayoutParams(layoutParams2);
                    viewFindViewById.setVisibility(0);
                    viewFindViewById.setId(com.formal.shortsky.R.id.immersion_status_bar_view);
                    this.f20725c.addView(viewFindViewById);
                }
                if (this.f20730h.f20703c) {
                    viewFindViewById.setBackgroundColor(E.a.c(0.0f, 0, -16777216));
                } else {
                    viewFindViewById.setBackgroundColor(E.a.c(0.0f, 0, 0));
                }
                if (this.f20731i.f20696b || OSUtils.isEMUI3_x()) {
                    b bVar = this.f20730h;
                    if (bVar.f20707g && bVar.f20708h) {
                        this.f20724b.addFlags(134217728);
                    } else {
                        this.f20724b.clearFlags(134217728);
                    }
                    if (this.j == 0) {
                        this.j = this.f20731i.f20697c;
                    }
                    if (this.k == 0) {
                        this.k = this.f20731i.f20698d;
                    }
                    View viewFindViewById2 = this.f20725c.findViewById(com.formal.shortsky.R.id.immersion_navigation_bar_view);
                    if (viewFindViewById2 == null) {
                        viewFindViewById2 = new View(activity);
                        viewFindViewById2.setId(com.formal.shortsky.R.id.immersion_navigation_bar_view);
                        this.f20725c.addView(viewFindViewById2);
                    }
                    if (this.f20731i.c()) {
                        layoutParams = new FrameLayout.LayoutParams(-1, this.f20731i.f20697c);
                        layoutParams.gravity = 80;
                    } else {
                        layoutParams = new FrameLayout.LayoutParams(this.f20731i.f20698d, -1);
                        layoutParams.gravity = 8388613;
                    }
                    viewFindViewById2.setLayoutParams(layoutParams);
                    this.f20730h.getClass();
                    this.f20730h.getClass();
                    this.f20730h.getClass();
                    viewFindViewById2.setBackgroundColor(E.a.c(0.0f, -16777216, -16777216));
                    b bVar2 = this.f20730h;
                    if (bVar2.f20707g && bVar2.f20708h) {
                        viewFindViewById2.setVisibility(0);
                    } else {
                        viewFindViewById2.setVisibility(8);
                    }
                }
                i7 = 256;
            } else {
                if (i9 >= 28 && !this.f20733m) {
                    try {
                        WindowManager.LayoutParams attributes = this.f20724b.getAttributes();
                        attributes.layoutInDisplayCutoutMode = 1;
                        this.f20724b.setAttributes(attributes);
                    } catch (Exception unused) {
                    }
                }
                if (!this.f20733m) {
                    this.f20730h.f20701a = this.f20724b.getNavigationBarColor();
                }
                this.f20730h.getClass();
                this.f20724b.clearFlags(67108864);
                if (this.f20731i.f20696b) {
                    this.f20724b.clearFlags(134217728);
                }
                this.f20724b.addFlags(Integer.MIN_VALUE);
                if (this.f20730h.f20703c) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        this.f20724b.setStatusBarContrastEnforced(false);
                    }
                    Window window = this.f20724b;
                    this.f20730h.getClass();
                    this.f20730h.getClass();
                    this.f20730h.getClass();
                    window.setStatusBarColor(E.a.c(0.0f, 0, -16777216));
                } else {
                    this.f20724b.setStatusBarColor(E.a.c(0.0f, 0, 0));
                }
                b bVar3 = this.f20730h;
                if (bVar3.f20707g) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        this.f20724b.setNavigationBarContrastEnforced(false);
                    }
                    Window window2 = this.f20724b;
                    this.f20730h.getClass();
                    this.f20730h.getClass();
                    this.f20730h.getClass();
                    window2.setNavigationBarColor(E.a.c(0.0f, -16777216, -16777216));
                } else {
                    this.f20724b.setNavigationBarColor(bVar3.f20701a);
                }
                i7 = this.f20730h.f20702b ? 9472 : TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
                if (Build.VERSION.SDK_INT >= 30) {
                    WindowInsetsController windowInsetsController2 = this.f20726d.getWindowInsetsController();
                    if (this.f20730h.f20702b) {
                        Window window3 = this.f20724b;
                        if (window3 != null) {
                            View decorView = window3.getDecorView();
                            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
                        }
                        windowInsetsController2.setSystemBarsAppearance(8, 8);
                    } else {
                        windowInsetsController2.setSystemBarsAppearance(0, 8);
                    }
                    WindowInsetsController windowInsetsController3 = this.f20726d.getWindowInsetsController();
                    this.f20730h.getClass();
                    windowInsetsController3.setSystemBarsAppearance(0, 16);
                }
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 30) {
                this.f20730h.getClass();
                i7 |= 4096;
            }
            this.f20725c.setSystemUiVisibility(i7);
            if (OSUtils.isMIUI6Later()) {
                SpecialBarFontUtils.setMIUIBarDark(this.f20724b, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.f20730h.f20702b);
                if (this.f20730h.f20707g) {
                    SpecialBarFontUtils.setMIUIBarDark(this.f20724b, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", false);
                }
            }
            if (OSUtils.isFlymeOS4Later()) {
                this.f20730h.getClass();
                SpecialBarFontUtils.setStatusBarDarkIcon(activity, this.f20730h.f20702b);
            }
            if (i10 >= 30 && (windowInsetsController = this.f20726d.getWindowInsetsController()) != null) {
                this.f20730h.getClass();
                windowInsetsController.show(WindowInsets.Type.statusBars());
                windowInsetsController.show(WindowInsets.Type.navigationBars());
                windowInsetsController.setSystemBarsBehavior(2);
            }
            this.f20730h.getClass();
            c();
            if (z7) {
                h hVar2 = this.f20727e;
                if (hVar2 != null) {
                    hVar2.f20730h.getClass();
                }
            } else {
                this.f20730h.getClass();
            }
            if (this.f20730h.f20704d.size() != 0) {
                for (Map.Entry entry : this.f20730h.f20704d.entrySet()) {
                    View view = (View) entry.getKey();
                    Map map = (Map) entry.getValue();
                    this.f20730h.getClass();
                    Integer num = 0;
                    this.f20730h.getClass();
                    Integer num2 = -16777216;
                    for (Map.Entry entry2 : map.entrySet()) {
                        Integer num3 = (Integer) entry2.getKey();
                        num2 = (Integer) entry2.getValue();
                        num = num3;
                    }
                    if (view != null) {
                        this.f20730h.getClass();
                        if (Math.abs(0.0f) == 0.0f) {
                            int iIntValue = num.intValue();
                            int iIntValue2 = num2.intValue();
                            this.f20730h.getClass();
                            view.setBackgroundColor(E.a.c(0.0f, iIntValue, iIntValue2));
                        } else {
                            int iIntValue3 = num.intValue();
                            int iIntValue4 = num2.intValue();
                            this.f20730h.getClass();
                            view.setBackgroundColor(E.a.c(0.0f, iIntValue3, iIntValue4));
                        }
                    }
                }
            }
            this.f20733m = true;
        }
    }

    public final void e(Window window) {
        this.f20724b = window;
        b bVar = new b();
        bVar.f20701a = -16777216;
        bVar.f20702b = false;
        bVar.f20703c = true;
        bVar.f20704d = new HashMap();
        bVar.f20706f = true;
        bVar.f20707g = true;
        bVar.f20708h = true;
        bVar.f20709i = true;
        bVar.j = true;
        this.f20730h = bVar;
        ViewGroup viewGroup = (ViewGroup) this.f20724b.getDecorView();
        this.f20725c = viewGroup;
        this.f20726d = (ViewGroup) viewGroup.findViewById(R.id.content);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gyf.immersionbar.h.f():void");
    }

    public final void g(int i7, int i9, int i10) {
        ViewGroup viewGroup = this.f20726d;
        if (viewGroup != null) {
            viewGroup.setPadding(0, i7, i9, i10);
        }
    }

    public final void h() {
        this.f20731i = new a(this.f20723a);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f();
    }

    public h(Fragment fragment) {
        this.f20728f = false;
        this.f20729g = false;
        this.j = 0;
        this.k = 0;
        new HashMap();
        this.f20732l = 0;
        this.f20733m = false;
        this.f20728f = true;
        N activity = fragment.getActivity();
        this.f20723a = activity;
        b();
        e(activity.getWindow());
    }

    public h(android.app.Fragment fragment) {
        this.f20728f = false;
        this.f20729g = false;
        this.j = 0;
        this.k = 0;
        new HashMap();
        this.f20732l = 0;
        this.f20733m = false;
        this.f20728f = true;
        Activity activity = fragment.getActivity();
        this.f20723a = activity;
        b();
        e(activity.getWindow());
    }

    public h(DialogInterfaceOnCancelListenerC0786y dialogInterfaceOnCancelListenerC0786y) {
        this.f20728f = false;
        this.f20729g = false;
        this.j = 0;
        this.k = 0;
        new HashMap();
        this.f20732l = 0;
        this.f20733m = false;
        this.f20729g = true;
        this.f20723a = dialogInterfaceOnCancelListenerC0786y.getActivity();
        Dialog dialog = dialogInterfaceOnCancelListenerC0786y.getDialog();
        b();
        e(dialog.getWindow());
    }

    public h(DialogFragment dialogFragment) {
        this.f20728f = false;
        this.f20729g = false;
        this.j = 0;
        this.k = 0;
        new HashMap();
        this.f20732l = 0;
        this.f20733m = false;
        this.f20729g = true;
        this.f20723a = dialogFragment.getActivity();
        Dialog dialog = dialogFragment.getDialog();
        b();
        e(dialog.getWindow());
    }
}
